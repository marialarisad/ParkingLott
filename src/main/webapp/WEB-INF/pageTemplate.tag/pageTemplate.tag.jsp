<%@tag description="base page template" pageEncoding="UTF-8"%>
<%@attribute name="pageTitle" %>

<!DOCTYPE html>
<html>
<head>
    <title>${pageTitle}</title>
</head>
<body>
    <jsp:include page="/WEB-INF/pages/menu.jsp" />
    <main class="container-fluid mt-5 pt-3">
        <jsp:doBody/>
    </main>
    <main class="container-fluid mt-5 pt-3">
            <jsp:doBody/>
        </main>

        <jsp:include page="/WEB-INF/pages/footer.jsp" />
    </body>
    </html>
</body>
</html>