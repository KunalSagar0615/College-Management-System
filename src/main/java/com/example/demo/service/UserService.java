package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ================= REGISTER =================
    public User register(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered ❌");
        }

        validateRoll(user, null);

        // 🔥 TOTAL FEES FORMULA
        Double paid =
                user.getPaidFees() == null
                ? 0
                : user.getPaidFees();

        Double remaining =
                user.getRemainingFees() == null
                ? 0
                : user.getRemainingFees();

        user.setTotalFees(
                paid + remaining
        );

        return userRepository.save(user);
    }

    // ================= LOGIN =================
    public Optional<User> login(String email, String password) {

        Optional<User> user = userRepository.findByEmail(email);

        if (user.isPresent() &&
                user.get().getPassword().equals(password)) {

            return user;
        }

        return Optional.empty();
    }

    // ================= GET ALL STUDENTS =================
    public List<User> getAllStudents() {
        return userRepository.findAll();
    }

    // ================= GET STUDENT BY ID =================
    public User getStudentById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student Not Found ❌"));
    }

    // ================= ADD STUDENT =================
    public User addStudent(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists ❌");
        }

        validateRoll(user, null);

        // 🔥 TOTAL FEES FORMULA
        Double paid =
                user.getPaidFees() == null
                ? 0
                : user.getPaidFees();

        Double remaining =
                user.getRemainingFees() == null
                ? 0
                : user.getRemainingFees();

        user.setTotalFees(
                paid + remaining
        );

        return userRepository.save(user);
    }

    // ================= UPDATE STUDENT =================
    public User updateStudent(Long id, User user) {

        User existing = getStudentById(id);

        validateRoll(user, id);

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setMobile(user.getMobile());
        existing.setCourse(user.getCourse());
        existing.setPassword(user.getPassword());

        existing.setSemester(user.getSemester());
        existing.setFatherName(user.getFatherName());
        existing.setMotherName(user.getMotherName());
        existing.setGender(user.getGender());

        existing.setTenthSchool(user.getTenthSchool());
        existing.setTenthMarks(user.getTenthMarks());

        existing.setTwelfthCollege(user.getTwelfthCollege());
        existing.setTwelfthMarks(user.getTwelfthMarks());

        existing.setDegree(user.getDegree());
        existing.setCgpa(user.getCgpa());
        existing.setHobbies(user.getHobbies());
        existing.setAddress(user.getAddress());

        existing.setRollNumber(user.getRollNumber());
        existing.setDivision(user.getDivision());
        existing.setYear(user.getYear());

        // 🔥 FEES
        existing.setPaidFees(user.getPaidFees());
        existing.setRemainingFees(user.getRemainingFees());

        // 🔥 TOTAL FEES FORMULA
        Double paid =
                user.getPaidFees() == null
                ? 0
                : user.getPaidFees();

        Double remaining =
                user.getRemainingFees() == null
                ? 0
                : user.getRemainingFees();

        existing.setTotalFees(
                paid + remaining
        );

        return userRepository.save(existing);
    }

    // ================= DELETE STUDENT =================
    public void deleteStudent(Long id) {

        User existing = getStudentById(id);

        userRepository.delete(existing);
    }

    // ================= VALIDATION =================
    private void validateRoll(User user, Long id) {

        if (user.getRollNumber() == null ||
                user.getDivision() == null ||
                user.getCourse() == null ||
                user.getYear() == null) {

            throw new RuntimeException(
                    "Roll No, Division, Course & Year required ❌"
            );
        }

        user.setCourse(user.getCourse().trim().toUpperCase());
        user.setDivision(user.getDivision().trim().toUpperCase());
        user.setYear(user.getYear().trim());
        user.setRollNumber(user.getRollNumber().trim());

        Optional<User> existing = userRepository
                .findByRollNumberAndDivisionAndCourseAndYear(
                        user.getRollNumber(),
                        user.getDivision(),
                        user.getCourse(),
                        user.getYear()
                );

        if (existing.isPresent() &&
                (id == null ||
                        !existing.get().getId().equals(id))) {

            throw new RuntimeException(
                    "Roll Number already exists in this Course, Division & Year ❌"
            );
        }
    }
}