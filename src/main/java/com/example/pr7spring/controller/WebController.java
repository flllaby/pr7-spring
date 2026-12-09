//package com.example.pr7spring.controller;
//
//import com.example.pr7spring.model.*;
//import com.example.pr7spring.repository.*;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.List;
//import java.util.Optional;
//
//@Controller
//public class WebController {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private GroupRepository groupRepository;
//
//    @Autowired
//    private DisciplineRepository disciplineRepository;
//
//    @Autowired
//    private FinansRepository finansRepository;
//
//    @Autowired
//    private TeachingRepository teachingRepository;
//
//    @Autowired
//    private EnrollmentRepository enrollmentRepository;
//
//    @Autowired
//    private DatasetRepository datasetRepository;
//
//    @Autowired
//    private RoleRepository roleRepository;
//
//    @GetMapping({"/", "/index"})
//    public String index() {
//        return "index";
//    }
//
//    @GetMapping("/users")
//    public String users(Model model) {
//        model.addAttribute("users", userRepository.findAll());
//        return "userList";
//    }
//
//    @GetMapping("/users/search/id")
//    public String searchUserById(@RequestParam Long id, Model model) {
//        Optional<User> user = userRepository.findById(id);
//        model.addAttribute("users", user.isPresent() ? List.of(user.get()) : List.of());
//        model.addAttribute("searchParam", id);
//        return "userList";
//    }
//
//    @GetMapping("/users/search/username")
//    public String searchUserByUsername(@RequestParam String username, Model model) {
//        List<User> users = userRepository.findAll().stream()
//                .filter(u -> u.getUsername() != null && u.getUsername().toLowerCase().contains(username.toLowerCase()))
//                .toList();
//        model.addAttribute("users", users);
//        model.addAttribute("searchParam", username);
//        return "userList";
//    }
//
//    @PostMapping("/users/add")
//    public String addUser(@RequestParam String username,
//                          @RequestParam String password,
//                          @RequestParam String email,
//                          @RequestParam(required = false) Long finansId) {
//        User user = new User();
//        user.setUsername(username);
//        user.setPassword(password);
//        user.setEmail(email);
//        user.setFinansId(finansId);
//        userRepository.save(user);
//        return "redirect:/users";
//    }
//
//    @PostMapping("/users/update")
//    public String updateUser(@RequestParam Long id,
//                             @RequestParam String username,
//                             @RequestParam String password,
//                             @RequestParam String email,
//                             @RequestParam(required = false) Long finansId) {
//        User user = userRepository.findById(id).orElse(new User());
//        user.setUsername(username);
//        user.setPassword(password);
//        user.setEmail(email);
//        user.setFinansId(finansId);
//        userRepository.save(user);
//        return "redirect:/users";
//    }
//
//    @PostMapping("/users/delete")
//    public String deleteUser(@RequestParam Long id) {
//        userRepository.deleteById(id);
//        return "redirect:/users";
//    }
//
//    @GetMapping("/groups")
//    public String groups(Model model) {
//        model.addAttribute("groups", groupRepository.findAll());
//        return "groupList";
//    }
//
//    @GetMapping("/groups/search/id")
//    public String searchGroupById(@RequestParam Long id, Model model) {
//        Optional<Group> group = groupRepository.findById(id);
//        model.addAttribute("groups", group.isPresent() ? List.of(group.get()) : List.of());
//        model.addAttribute("searchParam", id);
//        return "groupList";
//    }
//
//    @GetMapping("/groups/search/name")
//    public String searchGroupByName(@RequestParam String groupName, Model model) {
//        List<Group> groups = groupRepository.findAll().stream()
//                .filter(g -> g.getGroupName() != null && g.getGroupName().toLowerCase().contains(groupName.toLowerCase()))
//                .toList();
//        model.addAttribute("groups", groups);
//        model.addAttribute("searchParam", groupName);
//        return "groupList";
//    }
//
//    @PostMapping("/groups/add")
//    public String addGroup(@RequestParam String groupName,
//                           @RequestParam(required = false) Integer course,
//                           @RequestParam(required = false) Integer yearOfStudy) {
//        Group group = new Group();
//        group.setGroupName(groupName);
//        group.setCourse(course);
//        group.setYearOfStudy(yearOfStudy);
//        groupRepository.save(group);
//        return "redirect:/groups";
//    }
//
//    @PostMapping("/groups/update")
//    public String updateGroup(@RequestParam Long id,
//                              @RequestParam String groupName,
//                              @RequestParam(required = false) Integer course,
//                              @RequestParam(required = false) Integer yearOfStudy) {
//        Group group = groupRepository.findById(id).orElse(new Group());
//        group.setGroupName(groupName);
//        group.setCourse(course);
//        group.setYearOfStudy(yearOfStudy);
//        groupRepository.save(group);
//        return "redirect:/groups";
//    }
//
//    @PostMapping("/groups/delete")
//    public String deleteGroup(@RequestParam Long id) {
//        groupRepository.deleteById(id);
//        return "redirect:/groups";
//    }
//
//    @GetMapping("/disciplines")
//    public String disciplines(Model model) {
//        model.addAttribute("disciplines", disciplineRepository.findAll());
//        return "disciplineList";
//    }
//
//    @GetMapping("/disciplines/search/id")
//    public String searchDisciplineById(@RequestParam Long id, Model model) {
//        Optional<Discipline> discipline = disciplineRepository.findById(id);
//        model.addAttribute("disciplines", discipline.isPresent() ? List.of(discipline.get()) : List.of());
//        model.addAttribute("searchParam", id);
//        return "disciplineList";
//    }
//
//    @GetMapping("/disciplines/search/name")
//    public String searchDisciplineByName(@RequestParam String disciplineName, Model model) {
//        List<Discipline> disciplines = disciplineRepository.findAll().stream()
//                .filter(d -> d.getDisciplineName() != null && d.getDisciplineName().toLowerCase().contains(disciplineName.toLowerCase()))
//                .toList();
//        model.addAttribute("disciplines", disciplines);
//        model.addAttribute("searchParam", disciplineName);
//        return "disciplineList";
//    }
//
//    @PostMapping("/disciplines/add")
//    public String addDiscipline(@RequestParam String disciplineName,
//                                @RequestParam(required = false) Integer hoursTotal,
//                                @RequestParam(required = false) String description) {
//        Discipline discipline = new Discipline();
//        discipline.setDisciplineName(disciplineName);
//        discipline.setHoursTotal(hoursTotal);
//        discipline.setDescription(description);
//        disciplineRepository.save(discipline);
//        return "redirect:/disciplines";
//    }
//
//    @PostMapping("/disciplines/update")
//    public String updateDiscipline(@RequestParam Long id,
//                                   @RequestParam String disciplineName,
//                                   @RequestParam(required = false) Integer hoursTotal,
//                                   @RequestParam(required = false) String description) {
//        Discipline discipline = disciplineRepository.findById(id).orElse(new Discipline());
//        discipline.setDisciplineName(disciplineName);
//        discipline.setHoursTotal(hoursTotal);
//        discipline.setDescription(description);
//        disciplineRepository.save(discipline);
//        return "redirect:/disciplines";
//    }
//
//    @PostMapping("/disciplines/delete")
//    public String deleteDiscipline(@RequestParam Long id) {
//        disciplineRepository.deleteById(id);
//        return "redirect:/disciplines";
//    }
//
//    @GetMapping("/finances")
//    public String finances(Model model) {
//        model.addAttribute("finances", finansRepository.findAll());
//        return "financesList";
//    }
//
//    @GetMapping("/finances/search/id")
//    public String searchFinansById(@RequestParam Long id, Model model) {
//        Optional<Finans> finans = finansRepository.findById(id);
//        model.addAttribute("finances", finans.isPresent() ? List.of(finans.get()) : List.of());
//        model.addAttribute("searchParam", id);
//        return "financesList";
//    }
//
//    @GetMapping("/finances/search/amount")
//    public String searchFinansByAmount(@RequestParam BigDecimal amount, Model model) {
//        List<Finans> finances = finansRepository.findAll().stream()
//                .filter(f -> f.getColVoDeneg() != null && f.getColVoDeneg().compareTo(amount) == 0)
//                .toList();
//        model.addAttribute("finances", finances);
//        model.addAttribute("searchParam", amount);
//        return "financesList";
//    }
//
//    @PostMapping("/finances/add")
//    public String addFinans(@RequestParam BigDecimal colVoDeneg) {
//        Finans finans = new Finans();
//        finans.setColVoDeneg(colVoDeneg);
//        finansRepository.save(finans);
//        return "redirect:/finances";
//    }
//
//    @PostMapping("/finances/update")
//    public String updateFinans(@RequestParam Long id, @RequestParam BigDecimal colVoDeneg) {
//        Finans finans = finansRepository.findById(id).orElse(new Finans());
//        finans.setColVoDeneg(colVoDeneg);
//        finansRepository.save(finans);
//        return "redirect:/finances";
//    }
//
//    @PostMapping("/finances/delete")
//    public String deleteFinans(@RequestParam Long id) {
//        finansRepository.deleteById(id);
//        return "redirect:/finances";
//    }
//
//    @GetMapping("/teachings")
//    public String teachings(Model model) {
//        model.addAttribute("teachings", teachingRepository.findAll());
//        return "teachingList";
//    }
//
//    @GetMapping("/teachings/search/id")
//    public String searchTeachingById(@RequestParam Long id, Model model) {
//        Optional<Teaching> teaching = teachingRepository.findById(id);
//        model.addAttribute("teachings", teaching.isPresent() ? List.of(teaching.get()) : List.of());
//        model.addAttribute("searchParam", id);
//        return "teachingList";
//    }
//
//    @PostMapping("/teachings/add")
//    public String addTeaching(@RequestParam(required = false) Integer academicYear,
//                              @RequestParam(required = false) Long teacherId,
//                              @RequestParam(required = false) Long groupId,
//                              @RequestParam(required = false) Long disciplineId) {
//        Teaching teaching = new Teaching();
//        teaching.setAcademicYear(academicYear);
//        teaching.setTeacherId(teacherId);
//        teaching.setGroupId(groupId);
//        teaching.setDisciplineId(disciplineId);
//        teachingRepository.save(teaching);
//        return "redirect:/teachings";
//    }
//
//    @PostMapping("/teachings/update")
//    public String updateTeaching(@RequestParam Long id,
//                                 @RequestParam(required = false) Integer academicYear,
//                                 @RequestParam(required = false) Long teacherId,
//                                 @RequestParam(required = false) Long groupId,
//                                 @RequestParam(required = false) Long disciplineId) {
//        Teaching teaching = teachingRepository.findById(id).orElse(new Teaching());
//        teaching.setAcademicYear(academicYear);
//        teaching.setTeacherId(teacherId);
//        teaching.setGroupId(groupId);
//        teaching.setDisciplineId(disciplineId);
//        teachingRepository.save(teaching);
//        return "redirect:/teachings";
//    }
//
//    @PostMapping("/teachings/delete")
//    public String deleteTeaching(@RequestParam Long id) {
//        teachingRepository.deleteById(id);
//        return "redirect:/teachings";
//    }
//
//    @GetMapping("/enrollments")
//    public String enrollments(Model model) {
//        model.addAttribute("enrollments", enrollmentRepository.findAll());
//        return "enrollmentList";
//    }
//
//    @GetMapping("/enrollments/search/id")
//    public String searchEnrollmentById(@RequestParam Long id, Model model) {
//        Optional<Enrollment> enrollment = enrollmentRepository.findById(id);
//        model.addAttribute("enrollments", enrollment.isPresent() ? List.of(enrollment.get()) : List.of());
//        model.addAttribute("searchParam", id);
//        return "enrollmentList";
//    }
//
//    @PostMapping("/enrollments/add")
//    public String addEnrollment(@RequestParam(required = false) Integer grade,
//                                @RequestParam(required = false) String examDate,
//                                @RequestParam(required = false) Integer semester,
//                                @RequestParam(required = false) Long studentId,
//                                @RequestParam(required = false) Long disciplineId) {
//        Enrollment enrollment = new Enrollment();
//        enrollment.setGrade(grade);
//        if (examDate != null && !examDate.isEmpty()) {
//            enrollment.setExamDate(LocalDate.parse(examDate));
//        }
//        enrollment.setSemester(semester);
//        enrollment.setStudentId(studentId);
//        enrollment.setDisciplineId(disciplineId);
//        enrollmentRepository.save(enrollment);
//        return "redirect:/enrollments";
//    }
//
//    @PostMapping("/enrollments/update")
//    public String updateEnrollment(@RequestParam Long id,
//                                   @RequestParam(required = false) Integer grade,
//                                   @RequestParam(required = false) String examDate,
//                                   @RequestParam(required = false) Integer semester,
//                                   @RequestParam(required = false) Long studentId,
//                                   @RequestParam(required = false) Long disciplineId) {
//        Enrollment enrollment = enrollmentRepository.findById(id).orElse(new Enrollment());
//        enrollment.setGrade(grade);
//        if (examDate != null && !examDate.isEmpty()) {
//            enrollment.setExamDate(LocalDate.parse(examDate));
//        }
//        enrollment.setSemester(semester);
//        enrollment.setStudentId(studentId);
//        enrollment.setDisciplineId(disciplineId);
//        enrollmentRepository.save(enrollment);
//        return "redirect:/enrollments";
//    }
//
//    @PostMapping("/enrollments/delete")
//    public String deleteEnrollment(@RequestParam Long id) {
//        enrollmentRepository.deleteById(id);
//        return "redirect:/enrollments";
//    }
//
//    @GetMapping("/datasets")
//    public String datasets(Model model) {
//        model.addAttribute("datasets", datasetRepository.findAll());
//        return "datasetList";
//    }
//
//    @GetMapping("/datasets/search/id")
//    public String searchDatasetById(@RequestParam Long id, Model model) {
//        Optional<Dataset> dataset = datasetRepository.findById(id);
//        model.addAttribute("datasets", dataset.isPresent() ? List.of(dataset.get()) : List.of());
//        model.addAttribute("searchParam", id);
//        return "datasetList";
//    }
//
//    @GetMapping("/datasets/search/user")
//    public String searchDatasetByUser(@RequestParam Long userId, Model model) {
//        List<Dataset> datasets = datasetRepository.findAll().stream()
//                .filter(d -> d.getUserId() != null && d.getUserId().equals(userId))
//                .toList();
//        model.addAttribute("datasets", datasets);
//        model.addAttribute("searchParam", userId);
//        return "datasetList";
//    }
//
//    @GetMapping("/datasets/search/snils")
//    public String searchDatasetBySnils(@RequestParam String snils, Model model) {
//        List<Dataset> datasets = datasetRepository.findAll().stream()
//                .filter(d -> d.getSnils() != null && d.getSnils().equals(snils))
//                .toList();
//        model.addAttribute("datasets", datasets);
//        model.addAttribute("searchParam", snils);
//        return "datasetList";
//    }
//
//    @PostMapping("/datasets/add")
//    public String addDataset(@RequestParam(required = false) String snils,
//                             @RequestParam(required = false) String phone,
//                             @RequestParam(required = false) String pussport,
//                             @RequestParam(required = false) Integer course,
//                             @RequestParam(required = false) Long userId) {
//        Dataset dataset = new Dataset();
//        dataset.setSnils(snils);
//        dataset.setPhone(phone);
//        dataset.setPussport(pussport);
//        dataset.setCourse(course);
//        dataset.setUserId(userId);
//        datasetRepository.save(dataset);
//        return "redirect:/datasets";
//    }
//
//    @PostMapping("/datasets/update")
//    public String updateDataset(@RequestParam Long id,
//                                @RequestParam(required = false) String snils,
//                                @RequestParam(required = false) String phone,
//                                @RequestParam(required = false) String pussport,
//                                @RequestParam(required = false) Integer course,
//                                @RequestParam(required = false) Long userId) {
//        Dataset dataset = datasetRepository.findById(id).orElse(new Dataset());
//        dataset.setSnils(snils);
//        dataset.setPhone(phone);
//        dataset.setPussport(pussport);
//        dataset.setCourse(course);
//        dataset.setUserId(userId);
//        datasetRepository.save(dataset);
//        return "redirect:/datasets";
//    }
//
//    @PostMapping("/datasets/delete")
//    public String deleteDataset(@RequestParam Long id) {
//        datasetRepository.deleteById(id);
//        return "redirect:/datasets";
//    }
//
//
//    @GetMapping("/roles")
//    public String roles(Model model) {
//        model.addAttribute("roles", roleRepository.findAll());
//        return "rolesList";
//    }
//
//    @GetMapping("/roles/search/id")
//    public String searchRoleById(@RequestParam Long id, Model model) {
//        Optional<Role> role = roleRepository.findById(id);
//        model.addAttribute("roles", role.isPresent() ? List.of(role.get()) : List.of());
//        model.addAttribute("searchParam", id);
//        return "rolesList";
//    }
//
//    @GetMapping("/roles/search/name")
//    public String searchRoleByName(@RequestParam String name, Model model) {
//        List<Role> roles = roleRepository.findAll().stream()
//                .filter(r -> r.getName() != null && r.getName().toLowerCase().contains(name.toLowerCase()))
//                .toList();
//        model.addAttribute("roles", roles);
//        model.addAttribute("searchParam", name);
//        return "rolesList";
//    }
//
//    @PostMapping("/roles/add")
//    public String addRole(@RequestParam String name) {
//        Role role = new Role();
//        role.setName(name);
//        roleRepository.save(role);
//        return "redirect:/roles";
//    }
//
//    @PostMapping("/roles/update")
//    public String updateRole(@RequestParam Long id, @RequestParam String name) {
//        Role role = roleRepository.findById(id).orElse(new Role());
//        role.setName(name);
//        roleRepository.save(role);
//        return "redirect:/roles";
//    }
//
//    @PostMapping("/roles/delete")
//    public String deleteRole(@RequestParam Long id) {
//        roleRepository.deleteById(id);
//        return "redirect:/roles";
//    }
//}