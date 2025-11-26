package com.dushyant.electronicStore.ElectronicStore.services.impl;

import com.dushyant.electronicStore.ElectronicStore.exceptions.BadApiRequestException;
import com.dushyant.electronicStore.ElectronicStore.services.FileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

public class FileServiceImpl implements FileService {

    private Logger logger = LoggerFactory.getLogger(FileServiceImpl.class);

    @Override
    public String uploadFile(MultipartFile file, String path) throws IOException {
        String originalFileName = file.getOriginalFilename();
        logger.info("File name : {} ", originalFileName);
        String fileName = UUID.randomUUID().toString();
        String extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        String fileNameWithExtension = fileName + extension;
        String fullPathWithFileName = path + fileNameWithExtension;

        logger.info("Full image path : {} ",fullPathWithFileName);

        if (!(extension.equalsIgnoreCase(".png")
                || extension.equalsIgnoreCase(".jpg")
                || extension.equalsIgnoreCase(".jpeg"))) {
            throw new BadApiRequestException("File with this " + extension + "not allowed !!");
        }

        logger.info("File extension :{} ", extension);
        File folder = new File(path);
        if (!folder.exists()) {
            //Create the folder
            folder.mkdirs();
        }

        //upload
        Files.copy(file.getInputStream(), Paths.get(fullPathWithFileName));
        return fileNameWithExtension;

    }

    @Override
    public InputStream getResource(String path, String name) throws FileNotFoundException {

        String fullPath = path + File.separator + name;

        InputStream inputStream = new FileInputStream((fullPath));

        return inputStream;
    }
}
