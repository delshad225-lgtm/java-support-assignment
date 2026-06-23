private static final Logger logger =
        LoggerFactory.getLogger(DocumentValidator.class);

public ValidationResult validate(Document doc) {

    try {

        if (doc == null) {

            // FIX: Added validation log
            logger.warn("Document is null");

            return null;
        }

        String content = doc.extractContent();

        if (content == null || content.isEmpty()) {

            // FIX: Added validation log
            logger.warn("Document content is empty");

            return null;
        }

        return runValidationRules(content);

    } catch (Exception e) {

        // FIX: Added error logging
        logger.error("Error while validating document", e);

        return null;
    }
}

public void validateBatch(List<Document> docs) {

    for (Document doc : docs) {

        try {

            ValidationResult r = validate(doc);

            // FIX: Added null check
            if (r != null && r.isValid()) {

                saveResult(r);
            }

        } catch (Exception e) {

            // FIX: Added batch processing log
            logger.error("Error while processing document", e);
        }
    }
}