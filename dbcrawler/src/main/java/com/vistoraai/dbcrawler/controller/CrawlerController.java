package com.vistoraai.dbcrawler.controller;

import com.vistoraai.dbcrawler.crawler.DbCrawlerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.vistoraai.dbcrawler.crawler.ModelGenerator;

import java.util.List;
import java.util.Map;

@RestController
public class CrawlerController {

    DbCrawlerService crawlerService = new DbCrawlerService();

    @GetMapping("/crawler/metadata")
    public Map<String, Object> getFullMetadata() {
        return crawlerService.crawlDatabase();
    }

    @GetMapping("/crawler/tables")
    public List<String> getTables() {
        return (List<String>) crawlerService.crawlDatabase().get("tables");
    }

    @GetMapping("/crawler/columns/{table}")
    public Object getColumns(@PathVariable String table) {
        Map<String, Object> data = crawlerService.crawlDatabase();
        Map<String, Object> columns = (Map<String, Object>) data.get("columns");
        return columns.get(table);
    }
    @GetMapping("/crawler/generate-models")
    public String generateModels() {
        DbCrawlerService service = new DbCrawlerService();
        ModelGenerator generator = new ModelGenerator();

        generator.generateModels(service.crawlDatabase());

        return "Model classes generated successfully!";
    }



}

