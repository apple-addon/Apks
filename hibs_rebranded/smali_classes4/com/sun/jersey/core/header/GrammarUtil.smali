.class public final Lcom/sun/jersey/core/header/GrammarUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final COMMENT:I = 0x2

.field public static final CONTROL:I = 0x4

.field public static final IS_TOKEN:[Z

.field public static final IS_WHITE_SPACE:[Z

.field public static final QUOTED_STRING:I = 0x1

.field public static final SEPARATOR:I = 0x3

.field public static final SEPARATORS:[C

.field public static final TOKEN:I

.field public static final TYPE_TABLE:[I

.field public static final WHITE_SPACE:[C


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [C

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->WHITE_SPACE:[C

    .line 8
    .line 9
    const/16 v0, 0x13

    .line 10
    .line 11
    new-array v0, v0, [C

    .line 12
    .line 13
    fill-array-data v0, :array_1

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->SEPARATORS:[C

    .line 17
    .line 18
    invoke-static {}, Lcom/sun/jersey/core/header/GrammarUtil;->createEventTable()[I

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->TYPE_TABLE:[I

    .line 23
    .line 24
    invoke-static {}, Lcom/sun/jersey/core/header/GrammarUtil;->createWhiteSpaceTable()[Z

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sput-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->IS_WHITE_SPACE:[Z

    .line 29
    .line 30
    invoke-static {}, Lcom/sun/jersey/core/header/GrammarUtil;->createTokenTable()[Z

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->IS_TOKEN:[Z

    .line 35
    .line 36
    return-void

    .line 37
    :array_0
    .array-data 2
        0x9s
        0xds
        0xas
        0x20s
    .end array-data

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    :array_1
    .array-data 2
        0x28s
        0x29s
        0x3cs
        0x3es
        0x40s
        0x2cs
        0x3bs
        0x3as
        0x5cs
        0x22s
        0x2fs
        0x5bs
        0x5ds
        0x3fs
        0x3ds
        0x7bs
        0x7ds
        0x20s
        0x9s
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static containsWhiteSpace(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v0, :cond_1

    .line 9
    .line 10
    aget-char v3, p0, v2

    .line 11
    .line 12
    invoke-static {v3}, Lcom/sun/jersey/core/header/GrammarUtil;->isWhiteSpace(C)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return v1
.end method

.method private static createEventTable()[I
    .locals 8

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    const/16 v3, 0x7f

    .line 8
    .line 9
    if-ge v2, v3, :cond_0

    .line 10
    .line 11
    aput v1, v0, v2

    .line 12
    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v2, Lcom/sun/jersey/core/header/GrammarUtil;->SEPARATORS:[C

    .line 17
    .line 18
    array-length v4, v2

    .line 19
    const/4 v5, 0x0

    .line 20
    :goto_1
    if-ge v5, v4, :cond_1

    .line 21
    .line 22
    aget-char v6, v2, v5

    .line 23
    .line 24
    const/4 v7, 0x3

    .line 25
    aput v7, v0, v6

    .line 26
    .line 27
    add-int/lit8 v5, v5, 0x1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/16 v2, 0x28

    .line 31
    .line 32
    const/4 v4, 0x2

    .line 33
    aput v4, v0, v2

    .line 34
    .line 35
    const/16 v2, 0x22

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    aput v4, v0, v2

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    :goto_2
    const/16 v4, 0x20

    .line 42
    .line 43
    const/4 v5, 0x4

    .line 44
    if-ge v2, v4, :cond_2

    .line 45
    .line 46
    aput v5, v0, v2

    .line 47
    .line 48
    add-int/lit8 v2, v2, 0x1

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    aput v5, v0, v3

    .line 52
    .line 53
    sget-object v2, Lcom/sun/jersey/core/header/GrammarUtil;->WHITE_SPACE:[C

    .line 54
    .line 55
    array-length v3, v2

    .line 56
    :goto_3
    if-ge v1, v3, :cond_3

    .line 57
    .line 58
    aget-char v4, v2, v1

    .line 59
    .line 60
    const/4 v5, -0x1

    .line 61
    aput v5, v0, v4

    .line 62
    .line 63
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    return-object v0
.end method

.method private static createTokenTable()[Z
    .locals 5

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    new-array v1, v0, [Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    if-ge v3, v0, :cond_1

    .line 8
    .line 9
    sget-object v4, Lcom/sun/jersey/core/header/GrammarUtil;->TYPE_TABLE:[I

    .line 10
    .line 11
    aget v4, v4, v3

    .line 12
    .line 13
    if-nez v4, :cond_0

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const/4 v4, 0x0

    .line 18
    :goto_1
    aput-boolean v4, v1, v3

    .line 19
    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-object v1
.end method

.method private static createWhiteSpaceTable()[Z
    .locals 6

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    new-array v0, v0, [Z

    .line 4
    .line 5
    sget-object v1, Lcom/sun/jersey/core/header/GrammarUtil;->WHITE_SPACE:[C

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v2, :cond_0

    .line 10
    .line 11
    aget-char v4, v1, v3

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    aput-boolean v5, v0, v4

    .line 15
    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-object v0
.end method

.method public static filterToken(Ljava/lang/String;II)Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge p1, p2, :cond_4

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/16 v5, 0xa

    .line 16
    .line 17
    if-ne v4, v5, :cond_0

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    :goto_1
    const/4 v2, 0x0

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    if-nez v3, :cond_3

    .line 24
    .line 25
    const/16 v2, 0x5c

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    if-ne v4, v2, :cond_1

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x1

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    const/16 v2, 0xd

    .line 34
    .line 35
    if-ne v4, v2, :cond_2

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    const/4 v3, 0x0

    .line 48
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public static isToken(C)Z
    .locals 1

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    if-ge p0, v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->IS_TOKEN:[Z

    .line 6
    .line 7
    aget-boolean p0, v0, p0

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    :goto_0
    return p0
.end method

.method public static isTokenString(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v0, :cond_1

    .line 9
    .line 10
    aget-char v3, p0, v2

    .line 11
    .line 12
    invoke-static {v3}, Lcom/sun/jersey/core/header/GrammarUtil;->isToken(C)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method public static isWhiteSpace(C)Z
    .locals 1

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    if-ge p0, v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->IS_WHITE_SPACE:[Z

    .line 6
    .line 7
    aget-boolean p0, v0, p0

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    :goto_0
    return p0
.end method
