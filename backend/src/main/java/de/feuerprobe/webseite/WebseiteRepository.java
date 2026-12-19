package de.feuerprobe.webseite;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WebseiteRepository extends JpaRepository<Webseite, Long> {

    List<Webseite> findAllByOrderByAngelegtAmDesc();
}
