.class public Lcom/sun/jersey/api/uri/UriPattern;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;,
        Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;
    }
.end annotation


# static fields
.field public static final EMPTY:Lcom/sun/jersey/api/uri/UriPattern;

.field private static final EMPTY_STRING_MATCH_RESULT:Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;


# instance fields
.field private final groupIndexes:[I

.field private final regex:Ljava/lang/String;

.field private final regexPattern:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/api/uri/UriPattern;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/api/uri/UriPattern;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/sun/jersey/api/uri/UriPattern;->EMPTY:Lcom/sun/jersey/api/uri/UriPattern;

    .line 7
    .line 8
    new-instance v0, Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;-><init>(Lcom/sun/jersey/api/uri/UriPattern$1;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/sun/jersey/api/uri/UriPattern;->EMPTY_STRING_MATCH_RESULT:Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, ""

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->regex:Ljava/lang/String;

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->regexPattern:Ljava/util/regex/Pattern;

    .line 4
    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->groupIndexes:[I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 5
    sget-object v0, Lcom/sun/jersey/api/uri/UriTemplateParser;->EMPTY_INT_ARRAY:[I

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriPattern;-><init>(Ljava/lang/String;[I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[I)V
    .locals 0

    .line 6
    invoke-static {p1}, Lcom/sun/jersey/api/uri/UriPattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/api/uri/UriPattern;-><init>(Ljava/util/regex/Pattern;[I)V

    return-void
.end method

.method public constructor <init>(Ljava/util/regex/Pattern;)V
    .locals 1

    .line 7
    sget-object v0, Lcom/sun/jersey/api/uri/UriTemplateParser;->EMPTY_INT_ARRAY:[I

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriPattern;-><init>(Ljava/util/regex/Pattern;[I)V

    return-void
.end method

.method public constructor <init>(Ljava/util/regex/Pattern;[I)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1}, Ljava/util/regex/Pattern;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->regex:Ljava/lang/String;

    .line 10
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriPattern;->regexPattern:Ljava/util/regex/Pattern;

    .line 11
    iput-object p2, p0, Lcom/sun/jersey/api/uri/UriPattern;->groupIndexes:[I

    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public static synthetic access$100(Lcom/sun/jersey/api/uri/UriPattern;)[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/sun/jersey/api/uri/UriPattern;->groupIndexes:[I

    .line 2
    .line 3
    return-object p0
.end method

.method private static compile(Ljava/lang/String;)Ljava/util/regex/Pattern;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 16
    :goto_1
    return-object p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    check-cast p1, Lcom/sun/jersey/api/uri/UriPattern;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriPattern;->regex:Ljava/lang/String;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/sun/jersey/api/uri/UriPattern;->regex:Ljava/lang/String;

    .line 21
    .line 22
    if-eq v1, p1, :cond_3

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_3

    .line 31
    .line 32
    :cond_2
    return v0

    .line 33
    :cond_3
    const/4 p1, 0x1

    .line 34
    return p1
.end method

.method public final getGroupIndexes()[I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->groupIndexes:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRegex()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->regex:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->regex:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final match(Ljava/lang/CharSequence;)Ljava/util/regex/MatchResult;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_4

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriPattern;->regexPattern:Ljava/util/regex/Pattern;

    if-nez v1, :cond_1

    return-object v0

    .line 3
    :cond_1
    invoke-virtual {v1, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    .line 4
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    move-result v1

    if-nez v1, :cond_2

    return-object v0

    .line 5
    :cond_2
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->groupIndexes:[I

    array-length v0, v0

    if-lez v0, :cond_3

    new-instance v0, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;

    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/api/uri/UriPattern$GroupIndexMatchResult;-><init>(Lcom/sun/jersey/api/uri/UriPattern;Ljava/util/regex/MatchResult;)V

    move-object p1, v0

    :cond_3
    return-object p1

    .line 6
    :cond_4
    :goto_0
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriPattern;->regexPattern:Ljava/util/regex/Pattern;

    if-nez p1, :cond_5

    sget-object v0, Lcom/sun/jersey/api/uri/UriPattern;->EMPTY_STRING_MATCH_RESULT:Lcom/sun/jersey/api/uri/UriPattern$EmptyStringMatchResult;

    :cond_5
    return-object v0
.end method

.method public final match(Ljava/lang/CharSequence;Ljava/util/List;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    if-eqz p2, :cond_7

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_5

    .line 7
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_2

    .line 8
    :cond_0
    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriPattern;->regexPattern:Ljava/util/regex/Pattern;

    if-nez v2, :cond_1

    return v0

    .line 9
    :cond_1
    invoke-virtual {v2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    .line 10
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    move-result v2

    if-nez v2, :cond_2

    return v0

    .line 11
    :cond_2
    invoke-interface {p2}, Ljava/util/List;->clear()V

    .line 12
    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriPattern;->groupIndexes:[I

    array-length v2, v2

    if-lez v2, :cond_3

    .line 13
    :goto_0
    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriPattern;->groupIndexes:[I

    array-length v3, v2

    sub-int/2addr v3, v1

    if-ge v0, v3, :cond_4

    .line 14
    aget v2, v2, v0

    invoke-virtual {p1, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    const/4 v0, 0x1

    .line 15
    :goto_1
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->groupCount()I

    move-result v2

    if-gt v0, v2, :cond_4

    .line 16
    invoke-virtual {p1, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_4
    return v1

    .line 17
    :cond_5
    :goto_2
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriPattern;->regexPattern:Ljava/util/regex/Pattern;

    if-nez p1, :cond_6

    const/4 v0, 0x1

    :cond_6
    return v0

    .line 18
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public final match(Ljava/lang/CharSequence;Ljava/util/List;Ljava/util/Map;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    if-eqz p3, :cond_8

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_6

    .line 19
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_2

    .line 20
    :cond_0
    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriPattern;->regexPattern:Ljava/util/regex/Pattern;

    if-nez v2, :cond_1

    return v1

    .line 21
    :cond_1
    invoke-virtual {v2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    .line 22
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    move-result v2

    if-nez v2, :cond_2

    return v1

    .line 23
    :cond_2
    invoke-interface {p3}, Ljava/util/Map;->clear()V

    const/4 v2, 0x0

    .line 24
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_5

    .line 25
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 26
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriPattern;->groupIndexes:[I

    array-length v5, v4

    if-lez v5, :cond_3

    aget v4, v4, v2

    goto :goto_1

    :cond_3
    add-int/lit8 v4, v2, 0x1

    :goto_1
    invoke-virtual {p1, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v4

    .line 27
    invoke-interface {p3, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_4

    .line 28
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    return v1

    .line 29
    :cond_4
    invoke-interface {p3, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_5
    return v0

    .line 30
    :cond_6
    :goto_2
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriPattern;->regexPattern:Ljava/util/regex/Pattern;

    if-nez p1, :cond_7

    goto :goto_3

    :cond_7
    const/4 v0, 0x0

    :goto_3
    return v0

    .line 31
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriPattern;->regex:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
