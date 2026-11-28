.class public Lcom/sun/jersey/api/uri/UriTemplate;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final COMPARATOR:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lcom/sun/jersey/api/uri/UriTemplate;",
            ">;"
        }
    .end annotation
.end field

.field public static final EMPTY:Lcom/sun/jersey/api/uri/UriTemplate;

.field private static final TEMPLATE_NAMES_PATTERN:Ljava/util/regex/Pattern;


# instance fields
.field private final endsWithSlash:Z

.field private final normalizedTemplate:Ljava/lang/String;

.field private final numOfCharacters:I

.field private final numOfExplicitRegexes:I

.field private final pattern:Lcom/sun/jersey/api/uri/UriPattern;

.field private final template:Ljava/lang/String;

.field private final templateVariables:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/api/uri/UriTemplate$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/api/uri/UriTemplate$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/sun/jersey/api/uri/UriTemplate;->COMPARATOR:Ljava/util/Comparator;

    .line 7
    .line 8
    const-string v0, "\\{(\\w[-\\w\\.]*)\\}"

    .line 9
    .line 10
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/sun/jersey/api/uri/UriTemplate;->TEMPLATE_NAMES_PATTERN:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    new-instance v0, Lcom/sun/jersey/api/uri/UriTemplate;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/sun/jersey/api/uri/UriTemplate;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/sun/jersey/api/uri/UriTemplate;->EMPTY:Lcom/sun/jersey/api/uri/UriTemplate;

    .line 22
    .line 23
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, ""

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->normalizedTemplate:Ljava/lang/String;

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->template:Ljava/lang/String;

    .line 3
    sget-object v0, Lcom/sun/jersey/api/uri/UriPattern;->EMPTY:Lcom/sun/jersey/api/uri/UriPattern;

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->endsWithSlash:Z

    .line 5
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariables:Ljava/util/List;

    .line 6
    iput v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->numOfCharacters:I

    iput v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->numOfExplicitRegexes:I

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/api/uri/UriTemplateParser;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/regex/PatternSyntaxException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getTemplate()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->template:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getNormalizedTemplate()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->normalizedTemplate:Ljava/lang/String;

    .line 11
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/uri/UriTemplate;->createUriPattern(Lcom/sun/jersey/api/uri/UriTemplateParser;)Lcom/sun/jersey/api/uri/UriPattern;

    move-result-object v1

    iput-object v1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    .line 12
    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getNumberOfExplicitRegexes()I

    move-result v1

    iput v1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->numOfExplicitRegexes:I

    .line 13
    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getNumberOfLiteralCharacters()I

    move-result v1

    iput v1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->numOfCharacters:I

    .line 14
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x2f

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lcom/sun/jersey/api/uri/UriTemplate;->endsWithSlash:Z

    .line 15
    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getNames()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariables:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/regex/PatternSyntaxException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 7
    new-instance v0, Lcom/sun/jersey/api/uri/UriTemplateParser;

    invoke-direct {v0, p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/uri/UriTemplate;-><init>(Lcom/sun/jersey/api/uri/UriTemplateParser;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/sun/jersey/api/uri/UriTemplate;)Lcom/sun/jersey/api/uri/UriPattern;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final createURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;Z)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 26
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 27
    invoke-interface/range {p8 .. p8}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 28
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 29
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v8, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move/from16 v9, p9

    .line 30
    invoke-static/range {v0 .. v9}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIWithStringValues(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final createURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Z)Ljava/lang/String;
    .locals 12

    move-object/from16 v0, p8

    .line 32
    array-length v1, v0

    new-array v10, v1, [Ljava/lang/String;

    const/4 v1, 0x0

    .line 33
    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_1

    .line 34
    aget-object v2, v0, v1

    if-eqz v2, :cond_0

    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v10, v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move/from16 v11, p9

    .line 36
    invoke-static/range {v2 .. v11}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIWithStringValues(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final createURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;Z)",
            "Ljava/lang/String;"
        }
    .end annotation

    const/4 v1, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    .line 25
    invoke-static/range {v0 .. v9}, Lcom/sun/jersey/api/uri/UriTemplate;->createURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final createURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Z)Ljava/lang/String;
    .locals 10

    const/4 v1, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    .line 31
    invoke-static/range {v0 .. v9}, Lcom/sun/jersey/api/uri/UriTemplate;->createURI(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/uri/UriComponent$Type;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            "IZ",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/StringBuilder;",
            ")I"
        }
    .end annotation

    const/16 v0, 0x7b

    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    .line 15
    invoke-virtual {p6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return p3

    .line 16
    :cond_0
    new-instance v0, Lcom/sun/jersey/api/uri/UriTemplateParser;

    invoke-direct {v0, p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getNormalizedTemplate()Ljava/lang/String;

    move-result-object p1

    .line 17
    sget-object v0, Lcom/sun/jersey/api/uri/UriTemplate;->TEMPLATE_NAMES_PATTERN:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-eqz v2, :cond_5

    .line 19
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    move-result v2

    invoke-virtual {p6, p1, v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v1

    .line 21
    invoke-interface {p5, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_1

    .line 22
    invoke-virtual {p6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    .line 23
    :cond_1
    array-length v2, p2

    if-ge p3, v2, :cond_4

    add-int/lit8 v2, p3, 0x1

    .line 24
    aget-object p3, p2, p3

    if-eqz p3, :cond_3

    if-eqz p4, :cond_2

    .line 25
    invoke-static {p3, p0}, Lcom/sun/jersey/api/uri/UriComponent;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    move-result-object p3

    goto :goto_1

    .line 26
    :cond_2
    invoke-static {p3, p0}, Lcom/sun/jersey/api/uri/UriComponent;->contextualEncode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    move-result-object p3

    .line 27
    :goto_1
    invoke-interface {p5, v1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    invoke-virtual {p6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move p3, v2

    .line 29
    :goto_2
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    move-result v1

    goto :goto_0

    .line 30
    :cond_3
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariableHasNoValue(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0

    .line 31
    :cond_4
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariableHasNoValue(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0

    .line 32
    :cond_5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p0

    invoke-virtual {p6, p1, v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    return p3
.end method

.method private static createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/uri/UriComponent$Type;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;Z",
            "Ljava/lang/StringBuilder;",
            ")",
            "Ljava/lang/StringBuilder;"
        }
    .end annotation

    const/16 v0, 0x7b

    .line 1
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    .line 2
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-object p4

    .line 3
    :cond_0
    new-instance v0, Lcom/sun/jersey/api/uri/UriTemplateParser;

    invoke-direct {v0, p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getNormalizedTemplate()Ljava/lang/String;

    move-result-object p1

    .line 4
    sget-object v0, Lcom/sun/jersey/api/uri/UriTemplate;->TEMPLATE_NAMES_PATTERN:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    const/4 v1, 0x0

    .line 5
    :goto_0
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-eqz v2, :cond_3

    .line 6
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    move-result v2

    invoke-virtual {p4, p1, v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_2

    if-eqz p3, :cond_1

    .line 8
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p0}, Lcom/sun/jersey/api/uri/UriComponent;->encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    .line 9
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p0}, Lcom/sun/jersey/api/uri/UriComponent;->contextualEncode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    move-result-object v1

    .line 10
    :goto_1
    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    move-result v1

    goto :goto_0

    .line 12
    :cond_2
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariableHasNoValue(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;

    move-result-object p0

    throw p0

    .line 13
    :cond_3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p0

    invoke-virtual {p4, p1, v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    return-object p4
.end method

.method public static final createURIWithStringValues(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;Z)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v1, 0x3a

    const/4 v2, 0x0

    if-eqz p0, :cond_0

    .line 3
    sget-object v3, Lcom/sun/jersey/api/uri/UriComponent$Type;->SCHEME:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {v3, p0, p8, v2, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 4
    :cond_0
    const-string p0, "//"

    if-nez p2, :cond_2

    if-nez p3, :cond_2

    if-eqz p4, :cond_1

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_5

    .line 5
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    sget-object p0, Lcom/sun/jersey/api/uri/UriComponent$Type;->AUTHORITY:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {p0, p1, p8, p9, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    goto :goto_1

    .line 7
    :cond_2
    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_3

    .line 8
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p0

    if-lez p0, :cond_3

    .line 9
    sget-object p0, Lcom/sun/jersey/api/uri/UriComponent$Type;->USER_INFO:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {p0, p2, p8, p9, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    move-result-object p0

    const/16 p1, 0x40

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_3
    if-eqz p3, :cond_4

    .line 10
    sget-object p0, Lcom/sun/jersey/api/uri/UriComponent$Type;->HOST:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {p0, p3, p8, p9, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    :cond_4
    if-eqz p4, :cond_5

    .line 11
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p0

    if-lez p0, :cond_5

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 13
    sget-object p0, Lcom/sun/jersey/api/uri/UriComponent$Type;->PORT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {p0, p4, p8, v2, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    :cond_5
    :goto_1
    if-eqz p5, :cond_6

    .line 14
    sget-object p0, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {p0, p5, p8, p9, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    :cond_6
    if-eqz p6, :cond_7

    .line 15
    invoke-virtual {p6}, Ljava/lang/String;->length()I

    move-result p0

    if-lez p0, :cond_7

    const/16 p0, 0x3f

    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 17
    sget-object p0, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {p0, p6, p8, p9, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    :cond_7
    if-eqz p7, :cond_8

    .line 18
    invoke-virtual {p7}, Ljava/lang/String;->length()I

    move-result p0

    if-lez p0, :cond_8

    const/16 p0, 0x23

    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    sget-object p0, Lcom/sun/jersey/api/uri/UriComponent$Type;->FRAGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    invoke-static {p0, p7, p8, p9, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 21
    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final createURIWithStringValues(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z)Ljava/lang/String;
    .locals 10

    .line 23
    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 24
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v9, 0x3a

    const/4 v3, 0x0

    if-eqz p0, :cond_0

    .line 25
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->SCHEME:Lcom/sun/jersey/api/uri/UriComponent$Type;

    const/4 v4, 0x0

    move-object v1, p0

    move-object/from16 v2, p8

    move-object v5, v7

    move-object v6, v8

    invoke-static/range {v0 .. v6}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I

    move-result v0

    .line 26
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move v3, v0

    .line 27
    :cond_0
    const-string v0, "//"

    if-nez p2, :cond_2

    if-nez p3, :cond_2

    if-eqz p4, :cond_1

    goto :goto_1

    :cond_1
    if-eqz p1, :cond_5

    .line 28
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->AUTHORITY:Lcom/sun/jersey/api/uri/UriComponent$Type;

    move-object v1, p1

    move-object/from16 v2, p8

    move/from16 v4, p9

    move-object v5, v7

    move-object v6, v8

    invoke-static/range {v0 .. v6}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I

    move-result v0

    :goto_0
    move v3, v0

    goto :goto_2

    .line 30
    :cond_2
    :goto_1
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_3

    .line 31
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_3

    .line 32
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->USER_INFO:Lcom/sun/jersey/api/uri/UriComponent$Type;

    move-object v1, p2

    move-object/from16 v2, p8

    move/from16 v4, p9

    move-object v5, v7

    move-object v6, v8

    invoke-static/range {v0 .. v6}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I

    move-result v0

    const/16 v1, 0x40

    .line 33
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move v3, v0

    :cond_3
    if-eqz p3, :cond_4

    .line 34
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->HOST:Lcom/sun/jersey/api/uri/UriComponent$Type;

    move-object v1, p3

    move-object/from16 v2, p8

    move/from16 v4, p9

    move-object v5, v7

    move-object v6, v8

    invoke-static/range {v0 .. v6}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I

    move-result v0

    move v3, v0

    :cond_4
    if-eqz p4, :cond_5

    .line 35
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_5

    .line 36
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 37
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->PORT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    const/4 v4, 0x0

    move-object v1, p4

    move-object/from16 v2, p8

    move-object v5, v7

    move-object v6, v8

    invoke-static/range {v0 .. v6}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I

    move-result v0

    goto :goto_0

    :cond_5
    :goto_2
    if-eqz p5, :cond_6

    .line 38
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH:Lcom/sun/jersey/api/uri/UriComponent$Type;

    move-object v1, p5

    move-object/from16 v2, p8

    move/from16 v4, p9

    move-object v5, v7

    move-object v6, v8

    invoke-static/range {v0 .. v6}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I

    move-result v0

    move v3, v0

    :cond_6
    if-eqz p6, :cond_7

    .line 39
    invoke-virtual/range {p6 .. p6}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_7

    const/16 v0, 0x3f

    .line 40
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    move-object/from16 v1, p6

    move-object/from16 v2, p8

    move/from16 v4, p9

    move-object v5, v7

    move-object v6, v8

    invoke-static/range {v0 .. v6}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I

    move-result v0

    goto :goto_3

    :cond_7
    move v0, v3

    :goto_3
    if-eqz p7, :cond_8

    .line 42
    invoke-virtual/range {p7 .. p7}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_8

    const/16 v1, 0x23

    .line 43
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 44
    sget-object v1, Lcom/sun/jersey/api/uri/UriComponent$Type;->FRAGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    move-object p0, v1

    move-object/from16 p1, p7

    move-object/from16 p2, p8

    move p3, v0

    move/from16 p4, p9

    move-object p5, v7

    move-object/from16 p6, v8

    invoke-static/range {p0 .. p6}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIComponent(Lcom/sun/jersey/api/uri/UriComponent$Type;Ljava/lang/String;[Ljava/lang/String;IZLjava/util/Map;Ljava/lang/StringBuilder;)I

    .line 45
    :cond_8
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final createURIWithStringValues(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;Z)",
            "Ljava/lang/String;"
        }
    .end annotation

    const/4 v1, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    .line 1
    invoke-static/range {v0 .. v9}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIWithStringValues(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final createURIWithStringValues(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z)Ljava/lang/String;
    .locals 10

    const/4 v1, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    .line 22
    invoke-static/range {v0 .. v9}, Lcom/sun/jersey/api/uri/UriTemplate;->createURIWithStringValues(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static templateVariableHasNoValue(Ljava/lang/String;)Ljava/lang/IllegalArgumentException;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "The template variable, "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p0, ", has no value"

    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public final createURI(Ljava/util/Map;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    sget-object v1, Lcom/sun/jersey/api/uri/UriTemplate;->TEMPLATE_NAMES_PATTERN:Ljava/util/regex/Pattern;

    iget-object v2, p0, Lcom/sun/jersey/api/uri/UriTemplate;->normalizedTemplate:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v1

    const/4 v2, 0x0

    .line 3
    :goto_0
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->find()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 4
    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriTemplate;->normalizedTemplate:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/util/regex/Matcher;->start()I

    move-result v4

    invoke-virtual {v0, v3, v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    const/4 v2, 0x1

    .line 5
    invoke-virtual {v1, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_0

    .line 6
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    :cond_0
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->end()I

    move-result v2

    goto :goto_0

    .line 8
    :cond_1
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->normalizedTemplate:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    invoke-virtual {v0, p1, v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final varargs createURI([Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 10
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lcom/sun/jersey/api/uri/UriTemplate;->createURI([Ljava/lang/String;II)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final createURI([Ljava/lang/String;II)Ljava/lang/String;
    .locals 6

    .line 11
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    sget-object v2, Lcom/sun/jersey/api/uri/UriTemplate;->TEMPLATE_NAMES_PATTERN:Ljava/util/regex/Pattern;

    iget-object v3, p0, Lcom/sun/jersey/api/uri/UriTemplate;->normalizedTemplate:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    add-int/2addr p3, p2

    const/4 v3, 0x0

    .line 14
    :goto_0
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    move-result v4

    if-eqz v4, :cond_3

    .line 15
    iget-object v4, p0, Lcom/sun/jersey/api/uri/UriTemplate;->normalizedTemplate:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/util/regex/Matcher;->start()I

    move-result v5

    invoke-virtual {v1, v4, v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    const/4 v3, 0x1

    .line 16
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v3

    .line 17
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_0

    .line 18
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    if-ge p2, p3, :cond_2

    add-int/lit8 v4, p2, 0x1

    .line 19
    aget-object p2, p1, p2

    if-eqz p2, :cond_1

    .line 20
    invoke-interface {v0, v3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    move p2, v4

    .line 22
    :cond_2
    :goto_1
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->end()I

    move-result v3

    goto :goto_0

    .line 23
    :cond_3
    iget-object p1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->normalizedTemplate:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    invoke-virtual {v1, p1, v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public createUriPattern(Lcom/sun/jersey/api/uri/UriTemplateParser;)Lcom/sun/jersey/api/uri/UriPattern;
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/api/uri/UriPattern;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getPattern()Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Lcom/sun/jersey/api/uri/UriTemplateParser;->getGroupIndexes()[I

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, v1, p1}, Lcom/sun/jersey/api/uri/UriPattern;-><init>(Ljava/util/regex/Pattern;[I)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final endsWithSlash()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->endsWithSlash:Z

    .line 2
    .line 3
    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/sun/jersey/api/uri/UriTemplate;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/sun/jersey/api/uri/UriTemplate;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/uri/UriPattern;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final getNumberOfExplicitCharacters()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->numOfCharacters:I

    .line 2
    .line 3
    return v0
.end method

.method public final getNumberOfExplicitRegexes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->numOfExplicitRegexes:I

    .line 2
    .line 3
    return v0
.end method

.method public final getNumberOfTemplateVariables()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariables:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final getPattern()Lcom/sun/jersey/api/uri/UriPattern;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getTemplate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->template:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getTemplateVariables()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariables:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/api/uri/UriPattern;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final isTemplateVariablePresent(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariables:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public final match(Ljava/lang/CharSequence;Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    invoke-virtual {v0, p1, p2}, Lcom/sun/jersey/api/uri/UriPattern;->match(Ljava/lang/CharSequence;Ljava/util/List;)Z

    move-result p1

    return p1

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public final match(Ljava/lang/CharSequence;Ljava/util/Map;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriTemplate;->templateVariables:Ljava/util/List;

    invoke-virtual {v0, p1, v1, p2}, Lcom/sun/jersey/api/uri/UriPattern;->match(Ljava/lang/CharSequence;Ljava/util/List;Ljava/util/Map;)Z

    move-result p1

    return p1

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplate;->pattern:Lcom/sun/jersey/api/uri/UriPattern;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/api/uri/UriPattern;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
