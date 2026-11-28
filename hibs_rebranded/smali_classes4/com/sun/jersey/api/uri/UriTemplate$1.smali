.class final Lcom/sun/jersey/api/uri/UriTemplate$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/uri/UriTemplate;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/sun/jersey/api/uri/UriTemplate;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public compare(Lcom/sun/jersey/api/uri/UriTemplate;Lcom/sun/jersey/api/uri/UriTemplate;)I
    .locals 4

    const/4 v0, 0x0

    if-nez p1, :cond_0

    if-nez p2, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x1

    if-nez p1, :cond_1

    return v1

    :cond_1
    const/4 v2, -0x1

    if-nez p2, :cond_2

    return v2

    .line 2
    :cond_2
    sget-object v3, Lcom/sun/jersey/api/uri/UriTemplate;->EMPTY:Lcom/sun/jersey/api/uri/UriTemplate;

    if-ne p1, v3, :cond_3

    if-ne p2, v3, :cond_3

    return v0

    :cond_3
    if-ne p1, v3, :cond_4

    return v1

    :cond_4
    if-ne p2, v3, :cond_5

    return v2

    .line 3
    :cond_5
    invoke-virtual {p2}, Lcom/sun/jersey/api/uri/UriTemplate;->getNumberOfExplicitCharacters()I

    move-result v0

    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplate;->getNumberOfExplicitCharacters()I

    move-result v1

    sub-int/2addr v0, v1

    if-eqz v0, :cond_6

    return v0

    .line 4
    :cond_6
    invoke-virtual {p2}, Lcom/sun/jersey/api/uri/UriTemplate;->getNumberOfTemplateVariables()I

    move-result v0

    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplate;->getNumberOfTemplateVariables()I

    move-result v1

    sub-int/2addr v0, v1

    if-eqz v0, :cond_7

    return v0

    .line 5
    :cond_7
    invoke-virtual {p2}, Lcom/sun/jersey/api/uri/UriTemplate;->getNumberOfExplicitRegexes()I

    move-result v0

    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplate;->getNumberOfExplicitRegexes()I

    move-result v1

    sub-int/2addr v0, v1

    if-eqz v0, :cond_8

    return v0

    .line 6
    :cond_8
    invoke-static {p2}, Lcom/sun/jersey/api/uri/UriTemplate;->access$000(Lcom/sun/jersey/api/uri/UriTemplate;)Lcom/sun/jersey/api/uri/UriPattern;

    move-result-object p2

    invoke-virtual {p2}, Lcom/sun/jersey/api/uri/UriPattern;->getRegex()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1}, Lcom/sun/jersey/api/uri/UriTemplate;->access$000(Lcom/sun/jersey/api/uri/UriTemplate;)Lcom/sun/jersey/api/uri/UriPattern;

    move-result-object p1

    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriPattern;->getRegex()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/sun/jersey/api/uri/UriTemplate;

    check-cast p2, Lcom/sun/jersey/api/uri/UriTemplate;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/api/uri/UriTemplate$1;->compare(Lcom/sun/jersey/api/uri/UriTemplate;Lcom/sun/jersey/api/uri/UriTemplate;)I

    move-result p1

    return p1
.end method
