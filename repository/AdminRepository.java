package org.uberapp.slitprojectspring.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.uberapp.slitprojectspring.admin.model.Admin;

public interface AdminRepository extends JpaRepository<Admin ,Long> {


}
