package com.bpm.beanlifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.*;

@Slf4j
public class LibraryManager
        implements BeanNameAware, BeanClassLoaderAware, BeanFactoryAware, InitializingBean, DisposableBean {

    private String beanName;
    private static final Logger logger = LoggerFactory.getLogger(LibraryManager.class);

    @Override
    public void setBeanName(String name) {
        beanName = name;
        logger.info("Bean name set to: {}", name);
    }

    @Override
    public void setBeanClassLoader(ClassLoader classLoader) {
        logger.info("ClassLoader set to: {}", classLoader);
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        logger.info("BeanFactory set to: {}", beanFactory);
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        logger.info("Properties are set");
    }

    @PostConstruct
    public void exampleConstructMethod() {
        logger.info("Method with @PostConstruct annotation");
    }

    @Override
    public void destroy() throws Exception {
        logger.info("Method destroy has been called");
    }

    @PreDestroy
    public void exampleDestroyMethod() {
        logger.info("Method with @PreDestroy annotation");
    }
}
