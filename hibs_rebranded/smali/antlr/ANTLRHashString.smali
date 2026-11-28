.class public Lantlr/ANTLRHashString;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final prime:I = 0x97


# instance fields
.field private buf:[C

.field private len:I

.field private lexer:Lantlr/CharScanner;

.field private s:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lantlr/CharScanner;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lantlr/CharScanner;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p2, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    .line 8
    invoke-virtual {p0, p1}, Lantlr/ANTLRHashString;->setString(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>([CILantlr/CharScanner;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p3, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    .line 3
    invoke-virtual {p0, p1, p2}, Lantlr/ANTLRHashString;->setBuffer([CI)V

    return-void
.end method

.method private final charAt(I)C
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ANTLRHashString;->s:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lantlr/ANTLRHashString;->buf:[C

    .line 11
    .line 12
    aget-char p1, v0, p1

    .line 13
    .line 14
    :goto_0
    return p1
.end method

.method private final length()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ANTLRHashString;->s:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Lantlr/ANTLRHashString;->len:I

    .line 11
    .line 12
    :goto_0
    return v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    instance-of v0, p1, Lantlr/ANTLRHashString;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    instance-of v0, p1, Ljava/lang/String;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    instance-of v0, p1, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v0, Lantlr/ANTLRHashString;

    .line 16
    .line 17
    check-cast p1, Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    .line 20
    .line 21
    invoke-direct {v0, p1, v2}, Lantlr/ANTLRHashString;-><init>(Ljava/lang/String;Lantlr/CharScanner;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move-object v0, p1

    .line 26
    check-cast v0, Lantlr/ANTLRHashString;

    .line 27
    .line 28
    :goto_0
    invoke-direct {p0}, Lantlr/ANTLRHashString;->length()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-direct {v0}, Lantlr/ANTLRHashString;->length()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eq v2, p1, :cond_2

    .line 37
    .line 38
    return v1

    .line 39
    :cond_2
    iget-object v2, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    .line 40
    .line 41
    invoke-virtual {v2}, Lantlr/CharScanner;->getCaseSensitiveLiterals()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_5

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    :goto_1
    if-lt v2, p1, :cond_3

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    invoke-direct {p0, v2}, Lantlr/ANTLRHashString;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-direct {v0, v2}, Lantlr/ANTLRHashString;->charAt(I)C

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eq v3, v4, :cond_4

    .line 60
    .line 61
    return v1

    .line 62
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_5
    const/4 v2, 0x0

    .line 66
    :goto_2
    if-lt v2, p1, :cond_6

    .line 67
    .line 68
    :goto_3
    const/4 p1, 0x1

    .line 69
    return p1

    .line 70
    :cond_6
    iget-object v3, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    .line 71
    .line 72
    invoke-direct {p0, v2}, Lantlr/ANTLRHashString;->charAt(I)C

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-virtual {v3, v4}, Lantlr/CharScanner;->toLower(C)C

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    iget-object v4, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    .line 81
    .line 82
    invoke-direct {v0, v2}, Lantlr/ANTLRHashString;->charAt(I)C

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    invoke-virtual {v4, v5}, Lantlr/CharScanner;->toLower(C)C

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eq v3, v4, :cond_7

    .line 91
    .line 92
    return v1

    .line 93
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 94
    .line 95
    goto :goto_2
.end method

.method public hashCode()I
    .locals 5

    .line 1
    invoke-direct {p0}, Lantlr/ANTLRHashString;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    .line 6
    .line 7
    invoke-virtual {v1}, Lantlr/CharScanner;->getCaseSensitiveLiterals()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-lt v2, v0, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    mul-int/lit16 v1, v1, 0x97

    .line 19
    .line 20
    invoke-direct {p0, v2}, Lantlr/ANTLRHashString;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    add-int/2addr v1, v3

    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    :goto_1
    if-lt v2, v0, :cond_2

    .line 30
    .line 31
    :goto_2
    return v1

    .line 32
    :cond_2
    mul-int/lit16 v1, v1, 0x97

    .line 33
    .line 34
    iget-object v3, p0, Lantlr/ANTLRHashString;->lexer:Lantlr/CharScanner;

    .line 35
    .line 36
    invoke-direct {p0, v2}, Lantlr/ANTLRHashString;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    invoke-virtual {v3, v4}, Lantlr/CharScanner;->toLower(C)C

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    add-int/2addr v1, v3

    .line 45
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_1
.end method

.method public setBuffer([CI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/ANTLRHashString;->buf:[C

    .line 2
    .line 3
    iput p2, p0, Lantlr/ANTLRHashString;->len:I

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lantlr/ANTLRHashString;->s:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public setString(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/ANTLRHashString;->s:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lantlr/ANTLRHashString;->buf:[C

    .line 5
    .line 6
    return-void
.end method
