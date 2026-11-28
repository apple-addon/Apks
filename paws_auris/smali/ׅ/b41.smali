.class public final Lׅ/b41;
.super Lorg/xml/sax/helpers/DefaultHandler;
.source "_"

# interfaces
.implements Lorg/xml/sax/XMLReader;
.implements Lorg/xml/sax/ext/LexicalHandler;


# instance fields
.field public A:Lorg/xml/sax/ErrorHandler;

.field public B:Lorg/xml/sax/ext/LexicalHandler;

.field public C:Ljava/lang/String;

.field public H:Z

.field public K:Z

.field public O:Ljava/lang/String;

.field public P:Z

.field public X:Lׅ/nn1;

.field public a:Lׅ/lz;

.field public b:Lׅ/lz;

.field public c:Ljava/lang/String;

.field public d:Z

.field public o:Ljava/lang/String;

.field public p:Ljava/util/HashMap;

.field public x:Lׅ/a41;

.field public y:Z

.field public А:Lorg/xml/sax/DTDHandler;

.field public В:Lorg/xml/sax/ContentHandler;

.field public К:Z

.field public Н:Z

.field public О:Lׅ/lz;

.field public Р:Z

.field public С:Ljava/lang/String;

.field public Х:Lׅ/za0;

.field public о:Z

.field public р:Z

.field public с:Lׅ/lz;

.field public у:Z

.field public х:Lorg/xml/sax/EntityResolver;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static К(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x3a

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const-string p0, ""

    .line 17
    .line 18
    return-object p0
.end method

.method public static р(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    sub-int/2addr v0, v2

    .line 18
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-ne v1, v0, :cond_3

    .line 23
    .line 24
    const/16 v0, 0x27

    .line 25
    .line 26
    if-eq v1, v0, :cond_2

    .line 27
    .line 28
    const/16 v0, 0x22

    .line 29
    .line 30
    if-ne v1, v0, :cond_3

    .line 31
    .line 32
    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    sub-int/2addr v0, v2

    .line 37
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :cond_3
    :goto_0
    return-object p0
.end method


# virtual methods
.method public final A(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/za0;->А:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public final B([CI)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/b41;->O:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_5

    .line 10
    .line 11
    :cond_0
    new-instance v0, Ljava/lang/String;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p1, v1, p2}, Ljava/lang/String;-><init>([CII)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    new-array p2, p1, [C

    .line 22
    .line 23
    const/4 v2, -0x1

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, -0x1

    .line 27
    :goto_0
    if-ge v3, p1, :cond_8

    .line 28
    .line 29
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    add-int/lit8 v7, v4, 0x1

    .line 34
    .line 35
    aput-char v6, p2, v4

    .line 36
    .line 37
    const/16 v4, 0x26

    .line 38
    .line 39
    if-ne v6, v4, :cond_1

    .line 40
    .line 41
    if-ne v5, v2, :cond_1

    .line 42
    .line 43
    move v4, v7

    .line 44
    move v5, v4

    .line 45
    goto :goto_4

    .line 46
    :cond_1
    if-ne v5, v2, :cond_2

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_2
    invoke-static {v6}, Ljava/lang/Character;->isLetter(C)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-nez v4, :cond_7

    .line 54
    .line 55
    invoke-static {v6}, Ljava/lang/Character;->isDigit(C)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-nez v4, :cond_7

    .line 60
    .line 61
    const/16 v4, 0x23

    .line 62
    .line 63
    if-ne v6, v4, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    const/16 v4, 0x3b

    .line 67
    .line 68
    if-ne v6, v4, :cond_6

    .line 69
    .line 70
    sub-int v4, v7, v5

    .line 71
    .line 72
    add-int/lit8 v4, v4, -0x1

    .line 73
    .line 74
    invoke-virtual {p0, p2, v5, v4}, Lׅ/b41;->Х([CII)I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    const v6, 0xffff

    .line 79
    .line 80
    .line 81
    if-le v4, v6, :cond_4

    .line 82
    .line 83
    const/high16 v6, 0x10000

    .line 84
    .line 85
    sub-int/2addr v4, v6

    .line 86
    add-int/lit8 v6, v5, -0x1

    .line 87
    .line 88
    shr-int/lit8 v7, v4, 0xa

    .line 89
    .line 90
    const v8, 0xd800

    .line 91
    .line 92
    .line 93
    add-int/2addr v7, v8

    .line 94
    int-to-char v7, v7

    .line 95
    aput-char v7, p2, v6

    .line 96
    .line 97
    and-int/lit16 v4, v4, 0x3ff

    .line 98
    .line 99
    const v6, 0xdc00

    .line 100
    .line 101
    .line 102
    add-int/2addr v4, v6

    .line 103
    int-to-char v4, v4

    .line 104
    aput-char v4, p2, v5

    .line 105
    .line 106
    add-int/lit8 v5, v5, 0x1

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    if-eqz v4, :cond_5

    .line 110
    .line 111
    add-int/lit8 v6, v5, -0x1

    .line 112
    .line 113
    int-to-char v4, v4

    .line 114
    aput-char v4, p2, v6

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    move v5, v7

    .line 118
    :goto_1
    move v4, v5

    .line 119
    :goto_2
    const/4 v5, -0x1

    .line 120
    goto :goto_4

    .line 121
    :cond_6
    move v4, v7

    .line 122
    goto :goto_2

    .line 123
    :cond_7
    :goto_3
    move v4, v7

    .line 124
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_8
    new-instance p1, Ljava/lang/String;

    .line 128
    .line 129
    invoke-direct {p1, p2, v1, v4}, Ljava/lang/String;-><init>([CII)V

    .line 130
    .line 131
    .line 132
    iget-object p2, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 133
    .line 134
    iget-object v0, p0, Lׅ/b41;->O:Ljava/lang/String;

    .line 135
    .line 136
    iget-object v1, p2, Lׅ/lz;->B:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v1, Lׅ/mz;

    .line 139
    .line 140
    iget-object p2, p2, Lׅ/lz;->А:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast p2, Lׅ/v9;

    .line 143
    .line 144
    const/4 v2, 0x0

    .line 145
    invoke-virtual {v1, p2, v0, v2, p1}, Lׅ/mz;->А(Lׅ/v9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    iput-object v2, p0, Lׅ/b41;->O:Ljava/lang/String;

    .line 149
    .line 150
    :cond_9
    :goto_5
    return-void
.end method

.method public final H(Lׅ/lz;)V
    .locals 2

    .line 1
    :goto_0
    iget-object v0, p0, Lׅ/b41;->a:Lׅ/lz;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/lz;->В(Lׅ/lz;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lׅ/b41;->a:Lׅ/lz;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lׅ/lz;->В(Lׅ/lz;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lׅ/b41;->a:Lׅ/lz;

    .line 24
    .line 25
    iget-object v1, v0, Lׅ/lz;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Lׅ/lz;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lׅ/b41;->K(Lׅ/lz;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lׅ/b41;->a:Lׅ/lz;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method public final K(Lׅ/lz;)V
    .locals 10

    .line 1
    iget-object v0, p1, Lׅ/lz;->B:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/mz;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/mz;->В:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/mz;->А:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/mz;->B:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v1}, Lׅ/b41;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget-object v4, p1, Lׅ/lz;->А:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v4, Lׅ/v9;

    .line 18
    .line 19
    iget v5, v4, Lׅ/v9;->В:I

    .line 20
    .line 21
    add-int/lit8 v5, v5, -0x1

    .line 22
    .line 23
    :goto_0
    if-ltz v5, :cond_2

    .line 24
    .line 25
    invoke-virtual {v4, v5}, Lׅ/v9;->getLocalName(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-virtual {v4, v5}, Lׅ/v9;->getValue(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    if-eqz v7, :cond_0

    .line 34
    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-nez v6, :cond_1

    .line 42
    .line 43
    :cond_0
    invoke-virtual {v4, v5}, Lׅ/v9;->В(I)V

    .line 44
    .line 45
    .line 46
    :cond_1
    add-int/lit8 v5, v5, -0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-boolean v5, p0, Lׅ/b41;->y:Z

    .line 50
    .line 51
    if-nez v5, :cond_3

    .line 52
    .line 53
    const-string v2, ""

    .line 54
    .line 55
    move-object v0, v2

    .line 56
    :cond_3
    iget-boolean v5, p0, Lׅ/b41;->d:Z

    .line 57
    .line 58
    if-eqz v5, :cond_4

    .line 59
    .line 60
    iget-object v5, p0, Lׅ/b41;->С:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_4

    .line 67
    .line 68
    :try_start_0
    iget-object v5, p0, Lׅ/b41;->х:Lorg/xml/sax/EntityResolver;

    .line 69
    .line 70
    iget-object v6, p0, Lׅ/b41;->o:Ljava/lang/String;

    .line 71
    .line 72
    iget-object v7, p0, Lׅ/b41;->C:Ljava/lang/String;

    .line 73
    .line 74
    invoke-interface {v5, v6, v7}, Lorg/xml/sax/EntityResolver;->resolveEntity(Ljava/lang/String;Ljava/lang/String;)Lorg/xml/sax/InputSource;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_0
    nop

    .line 79
    :cond_4
    :goto_1
    invoke-virtual {p0, v3, v0}, Lׅ/b41;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-eqz v5, :cond_5

    .line 84
    .line 85
    iget-object v5, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 86
    .line 87
    invoke-interface {v5, v3, v0}, Lorg/xml/sax/ContentHandler;->startPrefixMapping(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_5
    iget v3, v4, Lׅ/v9;->В:I

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    const/4 v6, 0x0

    .line 94
    :goto_2
    if-ge v6, v3, :cond_7

    .line 95
    .line 96
    invoke-virtual {v4, v6}, Lׅ/v9;->getURI(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    invoke-virtual {v4, v6}, Lׅ/v9;->getQName(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    invoke-static {v8}, Lׅ/b41;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    invoke-virtual {p0, v8, v7}, Lׅ/b41;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    if-eqz v9, :cond_6

    .line 113
    .line 114
    iget-object v9, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 115
    .line 116
    invoke-interface {v9, v8, v7}, Lorg/xml/sax/ContentHandler;->startPrefixMapping(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_7
    iget-object v3, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 123
    .line 124
    invoke-interface {v3, v0, v2, v1, v4}, Lorg/xml/sax/ContentHandler;->startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 128
    .line 129
    iput-object v0, p1, Lׅ/lz;->A:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object p1, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 132
    .line 133
    iput-boolean v5, p0, Lׅ/b41;->d:Z

    .line 134
    .line 135
    iget-boolean v0, p0, Lׅ/b41;->р:Z

    .line 136
    .line 137
    if-eqz v0, :cond_8

    .line 138
    .line 139
    iget-object p1, p1, Lׅ/lz;->B:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p1, Lׅ/mz;

    .line 142
    .line 143
    iget p1, p1, Lׅ/mz;->Х:I

    .line 144
    .line 145
    :cond_8
    return-void
.end method

.method public final P([CI)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0, v0}, Lׅ/b41;->Н(Lׅ/lz;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/lz;->B:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/mz;

    .line 14
    .line 15
    iget v0, v0, Lׅ/mz;->A:I

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Lׅ/b41;->А([CI)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public final X([CI)Ljava/lang/String;
    .locals 10

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    add-int/lit8 v1, p2, 0x2

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_0
    add-int/lit8 v6, p2, -0x1

    .line 14
    .line 15
    const/16 v7, 0x3a

    .line 16
    .line 17
    const/16 v8, 0x5f

    .line 18
    .line 19
    if-lez p2, :cond_8

    .line 20
    .line 21
    aget-char p2, p1, v3

    .line 22
    .line 23
    invoke-static {p2}, Ljava/lang/Character;->isLetter(C)Z

    .line 24
    .line 25
    .line 26
    move-result v9

    .line 27
    if-nez v9, :cond_6

    .line 28
    .line 29
    if-ne p2, v8, :cond_0

    .line 30
    .line 31
    goto :goto_4

    .line 32
    :cond_0
    invoke-static {p2}, Ljava/lang/Character;->isDigit(C)Z

    .line 33
    .line 34
    .line 35
    move-result v9

    .line 36
    if-nez v9, :cond_4

    .line 37
    .line 38
    const/16 v9, 0x2d

    .line 39
    .line 40
    if-eq p2, v9, :cond_4

    .line 41
    .line 42
    const/16 v9, 0x2e

    .line 43
    .line 44
    if-ne p2, v9, :cond_1

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_1
    if-ne p2, v7, :cond_7

    .line 48
    .line 49
    if-nez v5, :cond_7

    .line 50
    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-boolean v4, p0, Lׅ/b41;->H:Z

    .line 57
    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    move v8, p2

    .line 62
    :goto_1
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    const/4 v4, 0x1

    .line 66
    const/4 v5, 0x1

    .line 67
    goto :goto_5

    .line 68
    :cond_4
    :goto_2
    if-eqz v4, :cond_5

    .line 69
    .line 70
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    :cond_5
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 74
    .line 75
    .line 76
    :goto_3
    const/4 v4, 0x0

    .line 77
    goto :goto_5

    .line 78
    :cond_6
    :goto_4
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_7
    :goto_5
    add-int/lit8 v3, v3, 0x1

    .line 83
    .line 84
    move p2, v6

    .line 85
    goto :goto_0

    .line 86
    :cond_8
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->length()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_9

    .line 91
    .line 92
    sub-int/2addr p1, v2

    .line 93
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->charAt(I)C

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-ne p1, v7, :cond_a

    .line 98
    .line 99
    :cond_9
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 100
    .line 101
    .line 102
    :cond_a
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Ljava/lang/String;->intern()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    return-object p1
.end method

.method public final comment([CII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final endCDATA()V
    .locals 0

    .line 1
    return-void
.end method

.method public final endDTD()V
    .locals 0

    .line 1
    return-void
.end method

.method public final endEntity(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final getContentHandler()Lorg/xml/sax/ContentHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 2
    .line 3
    if-ne v0, p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    return-object v0
.end method

.method public final getDTDHandler()Lorg/xml/sax/DTDHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/b41;->А:Lorg/xml/sax/DTDHandler;

    .line 2
    .line 3
    if-ne v0, p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    return-object v0
.end method

.method public final getEntityResolver()Lorg/xml/sax/EntityResolver;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/b41;->х:Lorg/xml/sax/EntityResolver;

    .line 2
    .line 3
    if-ne v0, p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    return-object v0
.end method

.method public final getErrorHandler()Lorg/xml/sax/ErrorHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/b41;->A:Lorg/xml/sax/ErrorHandler;

    .line 2
    .line 3
    if-ne v0, p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :cond_0
    return-object v0
.end method

.method public final getFeature(Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/b41;->p:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    new-instance v0, Lorg/xml/sax/SAXNotRecognizedException;

    .line 17
    .line 18
    const-string v1, "Unknown feature "

    .line 19
    .line 20
    invoke-static {v1, p1}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXNotRecognizedException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public final getProperty(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-string v0, "http://xml.org/sax/properties/lexical-handler"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/b41;->B:Lorg/xml/sax/ext/LexicalHandler;

    .line 10
    .line 11
    if-ne p1, p0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    :cond_0
    return-object p1

    .line 15
    :cond_1
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/properties/scanner"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, Lׅ/b41;->X:Lׅ/nn1;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_2
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/properties/schema"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    iget-object p1, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_3
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/properties/auto-detector"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    iget-object p1, p0, Lׅ/b41;->x:Lׅ/a41;

    .line 46
    .line 47
    return-object p1

    .line 48
    :cond_4
    new-instance v0, Lorg/xml/sax/SAXNotRecognizedException;

    .line 49
    .line 50
    const-string v1, "Unknown property "

    .line 51
    .line 52
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXNotRecognizedException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0
.end method

.method public final parse(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lorg/xml/sax/InputSource;

    invoke-direct {v0, p1}, Lorg/xml/sax/InputSource;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lׅ/b41;->parse(Lorg/xml/sax/InputSource;)V

    return-void
.end method

.method public final parse(Lorg/xml/sax/InputSource;)V
    .locals 17

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, Lׅ/b41;->Х:Lׅ/za0;

    if-nez v1, :cond_0

    new-instance v1, Lׅ/za0;

    invoke-direct {v1}, Lׅ/za0;-><init>()V

    iput-object v1, v0, Lׅ/b41;->Х:Lׅ/za0;

    .line 3
    :cond_0
    iget-object v1, v0, Lׅ/b41;->X:Lׅ/nn1;

    const/16 v2, 0x20

    if-nez v1, :cond_1

    new-instance v1, Lׅ/ya0;

    .line 4
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/16 v3, 0xc8

    .line 5
    new-array v3, v3, [C

    iput-object v3, v1, Lׅ/ya0;->y:[C

    .line 6
    new-array v3, v2, [I

    fill-array-data v3, :array_0

    iput-object v3, v1, Lׅ/ya0;->К:[I

    .line 7
    iput-object v1, v0, Lׅ/b41;->X:Lׅ/nn1;

    .line 8
    :cond_1
    iget-object v1, v0, Lׅ/b41;->x:Lׅ/a41;

    if-nez v1, :cond_2

    .line 9
    new-instance v1, Lׅ/a41;

    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object v1, v0, Lׅ/b41;->x:Lׅ/a41;

    .line 12
    :cond_2
    new-instance v1, Lׅ/lz;

    iget-object v3, v0, Lׅ/b41;->Х:Lׅ/za0;

    const-string v4, "<root>"

    invoke-virtual {v3, v4}, Lׅ/za0;->B(Ljava/lang/String;)Lׅ/mz;

    move-result-object v3

    iget-boolean v4, v0, Lׅ/b41;->Н:Z

    invoke-direct {v1, v3, v4}, Lׅ/lz;-><init>(Lׅ/mz;Z)V

    iput-object v1, v0, Lׅ/b41;->с:Lׅ/lz;

    .line 13
    new-instance v1, Lׅ/lz;

    iget-object v3, v0, Lׅ/b41;->Х:Lׅ/za0;

    const-string v4, "<pcdata>"

    invoke-virtual {v3, v4}, Lׅ/za0;->B(Ljava/lang/String;)Lׅ/mz;

    move-result-object v3

    iget-boolean v4, v0, Lׅ/b41;->Н:Z

    invoke-direct {v1, v3, v4}, Lׅ/lz;-><init>(Lׅ/mz;Z)V

    iput-object v1, v0, Lׅ/b41;->b:Lׅ/lz;

    const/4 v1, 0x0

    .line 14
    iput-object v1, v0, Lׅ/b41;->О:Lׅ/lz;

    .line 15
    iput-object v1, v0, Lׅ/b41;->O:Ljava/lang/String;

    .line 16
    iput-object v1, v0, Lׅ/b41;->c:Ljava/lang/String;

    .line 17
    iput-object v1, v0, Lׅ/b41;->a:Lׅ/lz;

    const/4 v3, 0x1

    .line 18
    iput-boolean v3, v0, Lׅ/b41;->d:Z

    .line 19
    iput-object v1, v0, Lׅ/b41;->C:Ljava/lang/String;

    iput-object v1, v0, Lׅ/b41;->o:Ljava/lang/String;

    iput-object v1, v0, Lׅ/b41;->С:Ljava/lang/String;

    .line 20
    invoke-virtual/range {p1 .. p1}, Lorg/xml/sax/InputSource;->getCharacterStream()Ljava/io/Reader;

    move-result-object v4

    .line 21
    invoke-virtual/range {p1 .. p1}, Lorg/xml/sax/InputSource;->getByteStream()Ljava/io/InputStream;

    move-result-object v5

    .line 22
    invoke-virtual/range {p1 .. p1}, Lorg/xml/sax/InputSource;->getEncoding()Ljava/lang/String;

    move-result-object v6

    .line 23
    invoke-virtual/range {p1 .. p1}, Lorg/xml/sax/InputSource;->getPublicId()Ljava/lang/String;

    .line 24
    invoke-virtual/range {p1 .. p1}, Lorg/xml/sax/InputSource;->getSystemId()Ljava/lang/String;

    move-result-object v7

    .line 25
    const-string v8, ""

    if-nez v4, :cond_5

    if-nez v5, :cond_3

    .line 26
    new-instance v4, Ljava/net/URL;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "user.dir"

    invoke-static {v9}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, "/."

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v9, "file"

    invoke-direct {v4, v9, v8, v5}, Ljava/net/URL;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    new-instance v5, Ljava/net/URL;

    invoke-direct {v5, v4, v7}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V

    .line 28
    invoke-virtual {v5}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v4

    .line 29
    invoke-virtual {v4}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v5

    :cond_3
    if-nez v6, :cond_4

    .line 30
    iget-object v4, v0, Lׅ/b41;->x:Lׅ/a41;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    new-instance v4, Ljava/io/InputStreamReader;

    invoke-direct {v4, v5}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    goto :goto_0

    .line 32
    :cond_4
    :try_start_0
    new-instance v4, Ljava/io/InputStreamReader;

    invoke-direct {v4, v5, v6}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 33
    :catch_0
    new-instance v4, Ljava/io/InputStreamReader;

    invoke-direct {v4, v5}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 34
    :cond_5
    :goto_0
    iget-object v5, v0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    invoke-interface {v5}, Lorg/xml/sax/ContentHandler;->startDocument()V

    .line 35
    iget-object v5, v0, Lׅ/b41;->X:Lׅ/nn1;

    invoke-virtual/range {p1 .. p1}, Lorg/xml/sax/InputSource;->getPublicId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p1 .. p1}, Lorg/xml/sax/InputSource;->getSystemId()Ljava/lang/String;

    move-result-object v7

    check-cast v5, Lׅ/ya0;

    .line 36
    iput-object v6, v5, Lׅ/ya0;->В:Ljava/lang/String;

    .line 37
    iput-object v7, v5, Lׅ/ya0;->B:Ljava/lang/String;

    const/4 v6, 0x0

    .line 38
    iput v6, v5, Lׅ/ya0;->Х:I

    iput v6, v5, Lׅ/ya0;->х:I

    iput v6, v5, Lׅ/ya0;->A:I

    iput v6, v5, Lׅ/ya0;->А:I

    .line 39
    iget-object v5, v0, Lׅ/b41;->X:Lׅ/nn1;

    instance-of v7, v5, Lorg/xml/sax/Locator;

    if-eqz v7, :cond_6

    .line 40
    iget-object v7, v0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    check-cast v5, Lorg/xml/sax/Locator;

    invoke-interface {v7, v5}, Lorg/xml/sax/ContentHandler;->setDocumentLocator(Lorg/xml/sax/Locator;)V

    .line 41
    :cond_6
    iget-object v5, v0, Lׅ/b41;->Х:Lׅ/za0;

    .line 42
    iget-object v5, v5, Lׅ/za0;->А:Ljava/lang/String;

    .line 43
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    .line 44
    iget-object v5, v0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    iget-object v7, v0, Lׅ/b41;->Х:Lׅ/za0;

    .line 45
    iget-object v9, v7, Lׅ/za0;->A:Ljava/lang/String;

    .line 46
    iget-object v7, v7, Lׅ/za0;->А:Ljava/lang/String;

    .line 47
    invoke-interface {v5, v9, v7}, Lorg/xml/sax/ContentHandler;->startPrefixMapping(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    :cond_7
    iget-object v5, v0, Lׅ/b41;->X:Lׅ/nn1;

    check-cast v5, Lׅ/ya0;

    .line 49
    iget-object v7, v5, Lׅ/ya0;->К:[I

    const/16 v9, 0x1c

    .line 50
    iput v9, v5, Lׅ/ya0;->X:I

    .line 51
    instance-of v10, v4, Ljava/io/BufferedReader;

    const/4 v11, 0x5

    if-eqz v10, :cond_8

    .line 52
    new-instance v10, Ljava/io/PushbackReader;

    invoke-direct {v10, v4, v11}, Ljava/io/PushbackReader;-><init>(Ljava/io/Reader;I)V

    goto :goto_1

    .line 53
    :cond_8
    new-instance v10, Ljava/io/PushbackReader;

    new-instance v12, Ljava/io/BufferedReader;

    invoke-direct {v12, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    invoke-direct {v10, v12, v11}, Ljava/io/PushbackReader;-><init>(Ljava/io/Reader;I)V

    .line 54
    :goto_1
    invoke-virtual {v10}, Ljava/io/PushbackReader;->read()I

    move-result v4

    const v11, 0xfeff

    const/4 v12, -0x1

    if-eq v4, v11, :cond_9

    if-eq v4, v12, :cond_9

    .line 55
    invoke-virtual {v10, v4}, Ljava/io/PushbackReader;->unread(I)V

    .line 56
    :cond_9
    :goto_2
    iget v4, v5, Lׅ/ya0;->X:I

    const/16 v11, 0x15

    if-eq v4, v11, :cond_3c

    .line 57
    invoke-virtual {v10}, Ljava/io/PushbackReader;->read()I

    move-result v4

    const/16 v11, 0x9f

    const/16 v13, 0x80

    if-lt v4, v13, :cond_a

    if-gt v4, v11, :cond_a

    add-int/lit8 v4, v4, -0x80

    .line 58
    aget v4, v7, v4

    :cond_a
    const/16 v14, 0xd

    const/16 v15, 0xa

    if-ne v4, v14, :cond_c

    .line 59
    invoke-virtual {v10}, Ljava/io/PushbackReader;->read()I

    move-result v4

    if-eq v4, v15, :cond_c

    if-eq v4, v12, :cond_b

    .line 60
    invoke-virtual {v10, v4}, Ljava/io/PushbackReader;->unread(I)V

    :cond_b
    const/16 v4, 0xa

    :cond_c
    if-ne v4, v15, :cond_d

    .line 61
    iget v14, v5, Lׅ/ya0;->х:I

    add-int/2addr v14, v3

    iput v14, v5, Lׅ/ya0;->х:I

    .line 62
    iput v6, v5, Lׅ/ya0;->Х:I

    goto :goto_3

    .line 63
    :cond_d
    iget v14, v5, Lׅ/ya0;->Х:I

    add-int/2addr v14, v3

    iput v14, v5, Lׅ/ya0;->Х:I

    :goto_3
    if-ge v4, v2, :cond_e

    if-eq v4, v15, :cond_e

    const/16 v14, 0x9

    if-eq v4, v14, :cond_e

    if-eq v4, v12, :cond_e

    goto :goto_2

    :cond_e
    if-lt v4, v12, :cond_f

    .line 64
    sget v14, Lׅ/ya0;->H:I

    if-ge v4, v14, :cond_f

    move v14, v4

    goto :goto_4

    :cond_f
    const/4 v14, -0x2

    .line 65
    :goto_4
    sget-object v15, Lׅ/ya0;->Н:[[S

    iget v1, v5, Lׅ/ya0;->X:I

    aget-object v1, v15, v1

    const/4 v15, 0x2

    add-int/2addr v14, v15

    aget-short v1, v1, v14

    if-eq v1, v12, :cond_10

    .line 66
    sget-object v14, Lׅ/ya0;->K:[I

    add-int/lit8 v16, v1, 0x2

    aget v16, v14, v16

    add-int/lit8 v1, v1, 0x3

    .line 67
    aget v1, v14, v1

    iput v1, v5, Lׅ/ya0;->x:I

    move/from16 v1, v16

    goto :goto_5

    :cond_10
    const/4 v1, 0x0

    :goto_5
    const/16 v14, 0x5f

    const/16 p1, 0x2

    const/16 v15, 0x3a

    const/16 v9, 0x3c

    const/16 v11, 0x2d

    packed-switch v1, :pswitch_data_0

    .line 68
    new-instance v2, Ljava/lang/Error;

    const-string v3, "Can\'t process state "

    .line 69
    invoke-static {v1, v3}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 70
    invoke-direct {v2, v1}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw v2

    .line 71
    :pswitch_0
    iget v1, v5, Lׅ/ya0;->у:I

    if-lez v1, :cond_11

    add-int/lit8 v1, v1, -0x1

    iput v1, v5, Lׅ/ya0;->у:I

    .line 72
    :cond_11
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v4}, Lׅ/b41;->x([CI)V

    .line 73
    iput v6, v5, Lׅ/ya0;->у:I

    :goto_6
    :pswitch_1
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    goto/16 :goto_19

    :pswitch_2
    if-eq v4, v12, :cond_12

    .line 74
    invoke-virtual {v10, v4}, Ljava/io/PushbackReader;->unread(I)V

    .line 75
    :cond_12
    iget v1, v5, Lׅ/ya0;->Х:I

    sub-int/2addr v1, v3

    iput v1, v5, Lׅ/ya0;->Х:I

    goto :goto_6

    .line 76
    :pswitch_3
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v4}, Lׅ/b41;->P([CI)V

    .line 77
    iput v6, v5, Lׅ/ya0;->у:I

    goto :goto_6

    .line 78
    :pswitch_4
    invoke-virtual {v5, v2, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto :goto_6

    .line 79
    :pswitch_5
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto :goto_6

    .line 80
    :pswitch_6
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    .line 81
    iget-object v9, v0, Lׅ/b41;->О:Lׅ/lz;

    if-eqz v9, :cond_13

    goto :goto_7

    .line 82
    :cond_13
    invoke-virtual {v0, v1, v4}, Lׅ/b41;->X([CI)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v15, v14}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lׅ/b41;->c:Ljava/lang/String;

    .line 83
    :goto_7
    iput v6, v5, Lׅ/ya0;->у:I

    .line 84
    iget-object v1, v5, Lׅ/ya0;->y:[C

    invoke-virtual {v0, v1, v6}, Lׅ/b41;->y([CI)V

    goto :goto_6

    .line 85
    :pswitch_7
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    .line 86
    iget-object v9, v0, Lׅ/b41;->О:Lׅ/lz;

    if-eqz v9, :cond_14

    goto :goto_8

    .line 87
    :cond_14
    invoke-virtual {v0, v1, v4}, Lׅ/b41;->X([CI)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v15, v14}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lׅ/b41;->c:Ljava/lang/String;

    .line 88
    :goto_8
    iput v6, v5, Lׅ/ya0;->у:I

    goto :goto_6

    .line 89
    :pswitch_8
    invoke-virtual {v5}, Lׅ/ya0;->В()V

    .line 90
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v4}, Lׅ/b41;->y([CI)V

    .line 91
    iput v6, v5, Lׅ/ya0;->у:I

    goto :goto_6

    .line 92
    :pswitch_9
    invoke-virtual {v5}, Lׅ/ya0;->В()V

    .line 93
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v4}, Lׅ/b41;->x([CI)V

    .line 94
    iput v6, v5, Lׅ/ya0;->у:I

    goto :goto_6

    .line 95
    :pswitch_a
    invoke-virtual {v5, v11, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    .line 96
    invoke-virtual {v5, v2, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto :goto_6

    .line 97
    :pswitch_b
    invoke-virtual {v5, v11, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    .line 98
    invoke-virtual {v5, v2, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    .line 99
    :pswitch_c
    invoke-virtual {v5, v11, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    .line 100
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto/16 :goto_6

    .line 101
    :pswitch_d
    invoke-virtual {v5}, Lׅ/ya0;->В()V

    .line 102
    invoke-virtual {v5, v9, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    .line 103
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v4}, Lׅ/b41;->x([CI)V

    .line 104
    iput v6, v5, Lׅ/ya0;->у:I

    goto/16 :goto_6

    .line 105
    :pswitch_e
    invoke-virtual {v5}, Lׅ/ya0;->В()V

    .line 106
    invoke-virtual {v5, v9, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    .line 107
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto/16 :goto_6

    .line 108
    :pswitch_f
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v4}, Lׅ/b41;->х([CI)V

    .line 109
    iput v6, v5, Lׅ/ya0;->у:I

    .line 110
    iget-object v1, v5, Lׅ/ya0;->y:[C

    invoke-virtual {v0, v1, v6}, Lׅ/b41;->P([CI)V

    goto/16 :goto_6

    .line 111
    :pswitch_10
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v4}, Lׅ/b41;->х([CI)V

    .line 112
    iput v6, v5, Lׅ/ya0;->у:I

    goto/16 :goto_6

    .line 113
    :pswitch_11
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    .line 114
    iget-object v9, v0, Lׅ/b41;->с:Lׅ/lz;

    .line 115
    iget-object v9, v9, Lׅ/lz;->B:Ljava/lang/Object;

    check-cast v9, Lׅ/mz;

    .line 116
    iget-object v9, v9, Lׅ/mz;->В:Ljava/lang/String;

    .line 117
    invoke-virtual {v0, v1, v4}, Lׅ/b41;->А([CI)V

    .line 118
    iput v6, v5, Lׅ/ya0;->у:I

    goto/16 :goto_6

    .line 119
    :pswitch_12
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v9, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v9}, Lׅ/b41;->x([CI)V

    .line 120
    iput v6, v5, Lׅ/ya0;->у:I

    .line 121
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto/16 :goto_6

    .line 122
    :pswitch_13
    invoke-virtual {v5}, Lׅ/ya0;->В()V

    int-to-char v1, v4

    .line 123
    iget v9, v5, Lׅ/ya0;->X:I

    const/16 v11, 0x17

    const/16 v14, 0x1b

    const/16 v15, 0x23

    if-ne v9, v11, :cond_15

    if-ne v1, v15, :cond_15

    .line 124
    iput v14, v5, Lׅ/ya0;->x:I

    .line 125
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto/16 :goto_6

    :cond_15
    if-ne v9, v14, :cond_17

    const/16 v2, 0x78

    if-eq v1, v2, :cond_16

    const/16 v2, 0x58

    if-ne v1, v2, :cond_17

    .line 126
    :cond_16
    iput v15, v5, Lׅ/ya0;->x:I

    .line 127
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto/16 :goto_6

    :cond_17
    if-ne v9, v11, :cond_18

    .line 128
    invoke-static {v1}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    move-result v2

    if-eqz v2, :cond_18

    .line 129
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto/16 :goto_6

    .line 130
    :cond_18
    iget v2, v5, Lׅ/ya0;->X:I

    if-ne v2, v14, :cond_19

    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    move-result v2

    if-eqz v2, :cond_19

    .line 131
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto/16 :goto_6

    .line 132
    :cond_19
    iget v2, v5, Lׅ/ya0;->X:I

    if-ne v2, v15, :cond_1b

    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    move-result v2

    if-nez v2, :cond_1a

    const-string v2, "abcdefABCDEF"

    invoke-virtual {v2, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-eq v1, v12, :cond_1b

    .line 133
    :cond_1a
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto/16 :goto_6

    .line 134
    :cond_1b
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v2, v5, Lׅ/ya0;->у:I

    sub-int/2addr v2, v3

    .line 135
    invoke-virtual {v0, v1, v3, v2}, Lׅ/b41;->Х([CII)I

    move-result v1

    if-eqz v1, :cond_22

    .line 136
    iput v6, v5, Lׅ/ya0;->у:I

    if-lt v1, v13, :cond_1c

    const/16 v2, 0x9f

    if-gt v1, v2, :cond_1c

    add-int/lit8 v1, v1, -0x80

    .line 137
    aget v1, v7, v1

    :cond_1c
    const/16 v2, 0x20

    if-ge v1, v2, :cond_1d

    goto :goto_9

    :cond_1d
    const v2, 0xd800

    if-lt v1, v2, :cond_1e

    const v9, 0xdfff

    if-gt v1, v9, :cond_1e

    goto :goto_9

    :cond_1e
    const v9, 0xffff

    if-gt v1, v9, :cond_1f

    .line 138
    invoke-virtual {v5, v1, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto :goto_9

    :cond_1f
    const/high16 v9, 0x10000

    sub-int/2addr v1, v9

    shr-int/lit8 v9, v1, 0xa

    add-int/2addr v9, v2

    .line 139
    invoke-virtual {v5, v9, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    and-int/lit16 v1, v1, 0x3ff

    const v2, 0xdc00

    add-int/2addr v1, v2

    .line 140
    invoke-virtual {v5, v1, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    :goto_9
    const/16 v1, 0x3b

    if-eq v4, v1, :cond_21

    if-eq v4, v12, :cond_20

    .line 141
    invoke-virtual {v10, v4}, Ljava/io/PushbackReader;->unread(I)V

    .line 142
    :cond_20
    iget v1, v5, Lׅ/ya0;->Х:I

    sub-int/2addr v1, v3

    iput v1, v5, Lׅ/ya0;->Х:I

    :cond_21
    :goto_a
    const/16 v1, 0x1c

    goto :goto_b

    :cond_22
    if-eq v4, v12, :cond_23

    .line 143
    invoke-virtual {v10, v4}, Ljava/io/PushbackReader;->unread(I)V

    .line 144
    :cond_23
    iget v1, v5, Lׅ/ya0;->Х:I

    sub-int/2addr v1, v3

    iput v1, v5, Lׅ/ya0;->Х:I

    goto :goto_a

    .line 145
    :goto_b
    iput v1, v5, Lׅ/ya0;->x:I

    goto/16 :goto_6

    :pswitch_14
    const/16 v1, 0x1c

    .line 146
    invoke-virtual {v5}, Lׅ/ya0;->В()V

    .line 147
    iget v2, v5, Lׅ/ya0;->у:I

    if-lez v2, :cond_24

    iget-object v4, v5, Lׅ/ya0;->y:[C

    invoke-virtual {v0, v4, v2}, Lׅ/b41;->х([CI)V

    .line 148
    :cond_24
    iput v6, v5, Lׅ/ya0;->у:I

    .line 149
    iget-object v2, v5, Lׅ/ya0;->y:[C

    .line 150
    iget-object v4, v0, Lׅ/b41;->О:Lׅ/lz;

    if-nez v4, :cond_25

    goto/16 :goto_6

    .line 151
    :cond_25
    invoke-virtual {v0, v4}, Lׅ/b41;->Н(Lׅ/lz;)V

    .line 152
    invoke-virtual {v0, v2, v6}, Lׅ/b41;->А([CI)V

    goto/16 :goto_6

    :pswitch_15
    const/16 v1, 0x1c

    .line 153
    iget-object v2, v5, Lׅ/ya0;->y:[C

    iget v4, v5, Lׅ/ya0;->у:I

    .line 154
    new-instance v9, Ljava/lang/String;

    invoke-direct {v9, v2, v6, v4}, Ljava/lang/String;-><init>([CII)V

    .line 155
    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 156
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_26

    .line 157
    new-array v2, v6, [Ljava/lang/String;

    goto/16 :goto_f

    .line 158
    :cond_26
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 159
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v9

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    :goto_c
    if-ge v11, v9, :cond_2c

    .line 160
    invoke-virtual {v2, v11}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v12, 0x5c

    if-nez v14, :cond_27

    const/16 v3, 0x27

    if-ne v1, v3, :cond_27

    if-eq v15, v12, :cond_27

    xor-int/lit8 v16, v16, 0x1

    if-gez v13, :cond_2b

    :goto_d
    move v13, v11

    goto :goto_e

    :cond_27
    if-nez v16, :cond_28

    const/16 v3, 0x22

    if-ne v1, v3, :cond_28

    if-eq v15, v12, :cond_28

    xor-int/lit8 v14, v14, 0x1

    if-gez v13, :cond_2b

    goto :goto_d

    :cond_28
    if-nez v16, :cond_2b

    if-nez v14, :cond_2b

    .line 161
    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v3

    if-eqz v3, :cond_2a

    if-ltz v13, :cond_29

    .line 162
    invoke-virtual {v2, v13, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_29
    const/4 v13, -0x1

    goto :goto_e

    :cond_2a
    if-gez v13, :cond_2b

    const/16 v3, 0x20

    if-eq v1, v3, :cond_2b

    goto :goto_d

    :cond_2b
    :goto_e
    add-int/lit8 v11, v11, 0x1

    move v15, v1

    const/16 v1, 0x1c

    const/4 v3, 0x1

    const/4 v12, -0x1

    goto :goto_c

    .line 163
    :cond_2c
    invoke-virtual {v2, v13, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 164
    new-array v1, v6, [Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, [Ljava/lang/String;

    .line 165
    :goto_f
    array-length v1, v2

    if-lez v1, :cond_32

    const-string v1, "DOCTYPE"

    aget-object v3, v2, v6

    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_32

    .line 166
    iget-boolean v1, v0, Lׅ/b41;->о:Z

    if-eqz v1, :cond_2e

    :cond_2d
    const/16 v11, 0x20

    const/4 v15, -0x1

    goto/16 :goto_14

    :cond_2e
    const/4 v1, 0x1

    .line 167
    iput-boolean v1, v0, Lׅ/b41;->о:Z

    .line 168
    array-length v3, v2

    if-le v3, v1, :cond_32

    .line 169
    aget-object v3, v2, v1

    .line 170
    array-length v1, v2

    const/4 v4, 0x3

    if-le v1, v4, :cond_2f

    const-string v1, "SYSTEM"

    aget-object v9, v2, p1

    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2f

    .line 171
    aget-object v1, v2, v4

    move-object v2, v1

    const/4 v1, 0x0

    goto :goto_10

    .line 172
    :cond_2f
    array-length v1, v2

    if-le v1, v4, :cond_31

    const-string v1, "PUBLIC"

    aget-object v9, v2, p1

    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31

    .line 173
    aget-object v1, v2, v4

    .line 174
    array-length v4, v2

    const/4 v9, 0x4

    if-le v4, v9, :cond_30

    .line 175
    aget-object v2, v2, v9

    goto :goto_10

    :cond_30
    move-object v2, v8

    goto :goto_10

    :cond_31
    const/4 v1, 0x0

    const/4 v2, 0x0

    goto :goto_10

    :cond_32
    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 176
    :goto_10
    invoke-static {v1}, Lׅ/b41;->р(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 177
    invoke-static {v2}, Lׅ/b41;->р(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v3, :cond_2d

    if-nez v1, :cond_33

    const/4 v1, 0x0

    const/16 v11, 0x20

    const/4 v15, -0x1

    goto :goto_13

    .line 178
    :cond_33
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    .line 179
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-direct {v9, v4}, Ljava/lang/StringBuffer;-><init>(I)V

    const/4 v11, 0x1

    const/4 v12, 0x0

    :goto_11
    if-ge v12, v4, :cond_36

    .line 180
    invoke-virtual {v1, v12}, Ljava/lang/String;->charAt(I)C

    move-result v13

    .line 181
    const-string v14, "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-\'()+,./:=?;!*#@$_%"

    invoke-virtual {v14, v13}, Ljava/lang/String;->indexOf(I)I

    move-result v14

    const/4 v15, -0x1

    if-eq v14, v15, :cond_34

    .line 182
    invoke-virtual {v9, v13}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    const/16 v11, 0x20

    const/4 v13, 0x0

    goto :goto_12

    :cond_34
    if-eqz v11, :cond_35

    move v13, v11

    const/16 v11, 0x20

    goto :goto_12

    :cond_35
    const/16 v11, 0x20

    .line 183
    invoke-virtual {v9, v11}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    const/4 v13, 0x1

    :goto_12
    add-int/lit8 v12, v12, 0x1

    move v11, v13

    goto :goto_11

    :cond_36
    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 184
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    .line 185
    :goto_13
    iget-object v4, v0, Lׅ/b41;->B:Lorg/xml/sax/ext/LexicalHandler;

    invoke-interface {v4, v3, v1, v2}, Lorg/xml/sax/ext/LexicalHandler;->startDTD(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    iget-object v4, v0, Lׅ/b41;->B:Lorg/xml/sax/ext/LexicalHandler;

    invoke-interface {v4}, Lorg/xml/sax/ext/LexicalHandler;->endDTD()V

    .line 187
    iput-object v3, v0, Lׅ/b41;->С:Ljava/lang/String;

    .line 188
    iput-object v1, v0, Lׅ/b41;->o:Ljava/lang/String;

    .line 189
    iget-object v1, v0, Lׅ/b41;->X:Lׅ/nn1;

    instance-of v3, v1, Lorg/xml/sax/Locator;

    if-eqz v3, :cond_37

    .line 190
    check-cast v1, Lorg/xml/sax/Locator;

    invoke-interface {v1}, Lorg/xml/sax/Locator;->getSystemId()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lׅ/b41;->C:Ljava/lang/String;

    .line 191
    :try_start_1
    new-instance v1, Ljava/net/URL;

    new-instance v3, Ljava/net/URL;

    iget-object v4, v0, Lׅ/b41;->C:Ljava/lang/String;

    invoke-direct {v3, v4}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v3, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lׅ/b41;->C:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 192
    :catch_1
    :cond_37
    :goto_14
    iput v6, v5, Lׅ/ya0;->у:I

    :goto_15
    const/4 v2, 0x1

    goto/16 :goto_19

    :pswitch_16
    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 193
    invoke-virtual {v5}, Lׅ/ya0;->В()V

    .line 194
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v2, v5, Lׅ/ya0;->у:I

    .line 195
    iget-object v3, v0, Lׅ/b41;->B:Lorg/xml/sax/ext/LexicalHandler;

    .line 196
    invoke-interface {v3, v1, v6, v2}, Lorg/xml/sax/ext/LexicalHandler;->comment([CII)V

    .line 197
    iput v6, v5, Lׅ/ya0;->у:I

    goto :goto_15

    :pswitch_17
    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 198
    invoke-virtual {v5}, Lׅ/ya0;->В()V

    .line 199
    iget v1, v5, Lׅ/ya0;->у:I

    const/4 v2, 0x1

    if-le v1, v2, :cond_38

    add-int/lit8 v1, v1, -0x2

    iput v1, v5, Lׅ/ya0;->у:I

    .line 200
    :cond_38
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v3, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v3}, Lׅ/b41;->x([CI)V

    .line 201
    iput v6, v5, Lׅ/ya0;->у:I

    goto/16 :goto_19

    :pswitch_18
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 202
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v3, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v3}, Lׅ/b41;->B([CI)V

    .line 203
    iput v6, v5, Lׅ/ya0;->у:I

    .line 204
    iget-object v1, v5, Lׅ/ya0;->y:[C

    invoke-virtual {v0, v1, v6}, Lׅ/b41;->P([CI)V

    goto/16 :goto_19

    :pswitch_19
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 205
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v3, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v3}, Lׅ/b41;->B([CI)V

    .line 206
    iput v6, v5, Lׅ/ya0;->у:I

    goto/16 :goto_19

    :pswitch_1a
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 207
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v3, v5, Lׅ/ya0;->у:I

    .line 208
    iget-object v4, v0, Lׅ/b41;->О:Lׅ/lz;

    if-nez v4, :cond_39

    goto :goto_16

    .line 209
    :cond_39
    invoke-virtual {v0, v1, v3}, Lׅ/b41;->X([CI)Ljava/lang/String;

    move-result-object v1

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lׅ/b41;->O:Ljava/lang/String;

    .line 210
    :goto_16
    iput v6, v5, Lׅ/ya0;->у:I

    .line 211
    invoke-virtual {v0}, Lׅ/b41;->В()V

    .line 212
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v3, v5, Lׅ/ya0;->у:I

    invoke-virtual {v0, v1, v3}, Lׅ/b41;->P([CI)V

    goto :goto_19

    :pswitch_1b
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 213
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v3, v5, Lׅ/ya0;->у:I

    .line 214
    iget-object v4, v0, Lׅ/b41;->О:Lׅ/lz;

    if-nez v4, :cond_3a

    goto :goto_17

    .line 215
    :cond_3a
    invoke-virtual {v0, v1, v3}, Lׅ/b41;->X([CI)Ljava/lang/String;

    move-result-object v1

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lׅ/b41;->O:Ljava/lang/String;

    .line 216
    :goto_17
    iput v6, v5, Lׅ/ya0;->у:I

    .line 217
    invoke-virtual {v0}, Lׅ/b41;->В()V

    goto :goto_19

    :pswitch_1c
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 218
    iget-object v1, v5, Lׅ/ya0;->y:[C

    iget v3, v5, Lׅ/ya0;->у:I

    .line 219
    iget-object v4, v0, Lׅ/b41;->О:Lׅ/lz;

    if-nez v4, :cond_3b

    goto :goto_18

    .line 220
    :cond_3b
    invoke-virtual {v0, v1, v3}, Lׅ/b41;->X([CI)Ljava/lang/String;

    move-result-object v1

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lׅ/b41;->O:Ljava/lang/String;

    .line 221
    :goto_18
    iput v6, v5, Lׅ/ya0;->у:I

    goto :goto_19

    :pswitch_1d
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 222
    invoke-virtual {v0}, Lׅ/b41;->В()V

    .line 223
    iput v6, v5, Lׅ/ya0;->у:I

    .line 224
    iget-object v1, v5, Lׅ/ya0;->y:[C

    invoke-virtual {v0, v1, v6}, Lׅ/b41;->P([CI)V

    goto :goto_19

    :pswitch_1e
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 225
    invoke-virtual {v0}, Lׅ/b41;->В()V

    .line 226
    iput v6, v5, Lׅ/ya0;->у:I

    .line 227
    invoke-virtual {v5, v4, v0}, Lׅ/ya0;->B(ILׅ/b41;)V

    goto :goto_19

    :pswitch_1f
    const/4 v2, 0x1

    const/16 v11, 0x20

    const/4 v15, -0x1

    .line 228
    invoke-virtual {v0}, Lׅ/b41;->В()V

    .line 229
    iput v6, v5, Lׅ/ya0;->у:I

    .line 230
    :goto_19
    iget v1, v5, Lׅ/ya0;->x:I

    iput v1, v5, Lׅ/ya0;->X:I

    const/4 v1, 0x0

    const/16 v2, 0x20

    const/4 v3, 0x1

    const/16 v9, 0x1c

    const/4 v12, -0x1

    goto/16 :goto_2

    .line 231
    :pswitch_20
    new-instance v1, Ljava/lang/Error;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "HTMLScanner can\'t cope with "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 232
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " in state "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v5, Lׅ/ya0;->X:I

    .line 233
    invoke-static {v3}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw v1

    .line 234
    :cond_3c
    iget-boolean v1, v0, Lׅ/b41;->d:Z

    if-eqz v1, :cond_3d

    .line 235
    iget-object v1, v0, Lׅ/b41;->b:Lׅ/lz;

    invoke-virtual {v0, v1}, Lׅ/b41;->Н(Lׅ/lz;)V

    .line 236
    :cond_3d
    :goto_1a
    iget-object v1, v0, Lׅ/b41;->с:Lׅ/lz;

    .line 237
    iget-object v1, v1, Lׅ/lz;->A:Ljava/lang/Object;

    check-cast v1, Lׅ/lz;

    if-eqz v1, :cond_3e

    .line 238
    invoke-virtual {v0}, Lׅ/b41;->у()V

    goto :goto_1a

    .line 239
    :cond_3e
    iget-object v1, v0, Lׅ/b41;->Х:Lׅ/za0;

    .line 240
    iget-object v1, v1, Lׅ/za0;->А:Ljava/lang/String;

    .line 241
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3f

    .line 242
    iget-object v1, v0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    iget-object v2, v0, Lׅ/b41;->Х:Lׅ/za0;

    .line 243
    iget-object v2, v2, Lׅ/za0;->A:Ljava/lang/String;

    .line 244
    invoke-interface {v1, v2}, Lorg/xml/sax/ContentHandler;->endPrefixMapping(Ljava/lang/String;)V

    .line 245
    :cond_3f
    iget-object v1, v0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    invoke-interface {v1}, Lorg/xml/sax/ContentHandler;->endDocument()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
    .end packed-switch

    :array_0
    .array-data 4
        0x20ac
        0xfffd
        0x201a
        0x192
        0x201e
        0x2026
        0x2020
        0x2021
        0x2c6
        0x2030
        0x160
        0x2039
        0x152
        0xfffd
        0x17d
        0xfffd
        0xfffd
        0x2018
        0x2019
        0x201c
        0x201d
        0x2022
        0x2013
        0x2014
        0x2dc
        0x2122
        0x161
        0x203a
        0x153
        0xfffd
        0x17e
        0x178
    .end array-data
.end method

.method public final setContentHandler(Lorg/xml/sax/ContentHandler;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    move-object p1, p0

    .line 4
    :cond_0
    iput-object p1, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 5
    .line 6
    return-void
.end method

.method public final setDTDHandler(Lorg/xml/sax/DTDHandler;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    move-object p1, p0

    .line 4
    :cond_0
    iput-object p1, p0, Lׅ/b41;->А:Lorg/xml/sax/DTDHandler;

    .line 5
    .line 6
    return-void
.end method

.method public final setEntityResolver(Lorg/xml/sax/EntityResolver;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    move-object p1, p0

    .line 4
    :cond_0
    iput-object p1, p0, Lׅ/b41;->х:Lorg/xml/sax/EntityResolver;

    .line 5
    .line 6
    return-void
.end method

.method public final setErrorHandler(Lorg/xml/sax/ErrorHandler;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    move-object p1, p0

    .line 4
    :cond_0
    iput-object p1, p0, Lׅ/b41;->A:Lorg/xml/sax/ErrorHandler;

    .line 5
    .line 6
    return-void
.end method

.method public final setFeature(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/b41;->p:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Boolean;

    .line 8
    .line 9
    if-eqz v1, :cond_a

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    :goto_0
    const-string v0, "http://xml.org/sax/features/namespaces"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iput-boolean p2, p0, Lׅ/b41;->y:Z

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/features/ignore-bogons"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iput-boolean p2, p0, Lׅ/b41;->у:Z

    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/features/bogons-empty"

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    iput-boolean p2, p0, Lׅ/b41;->К:Z

    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/features/root-bogons"

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    iput-boolean p2, p0, Lׅ/b41;->K:Z

    .line 66
    .line 67
    return-void

    .line 68
    :cond_4
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/features/default-attributes"

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    iput-boolean p2, p0, Lׅ/b41;->Н:Z

    .line 77
    .line 78
    return-void

    .line 79
    :cond_5
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/features/translate-colons"

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_6

    .line 86
    .line 87
    iput-boolean p2, p0, Lׅ/b41;->H:Z

    .line 88
    .line 89
    return-void

    .line 90
    :cond_6
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/features/restart-elements"

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_7

    .line 97
    .line 98
    iput-boolean p2, p0, Lׅ/b41;->Р:Z

    .line 99
    .line 100
    return-void

    .line 101
    :cond_7
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/features/ignorable-whitespace"

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_8

    .line 108
    .line 109
    iput-boolean p2, p0, Lׅ/b41;->P:Z

    .line 110
    .line 111
    return-void

    .line 112
    :cond_8
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/features/cdata-elements"

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_9

    .line 119
    .line 120
    iput-boolean p2, p0, Lׅ/b41;->р:Z

    .line 121
    .line 122
    :cond_9
    return-void

    .line 123
    :cond_a
    new-instance p2, Lorg/xml/sax/SAXNotRecognizedException;

    .line 124
    .line 125
    const-string v0, "Unknown feature "

    .line 126
    .line 127
    invoke-static {v0, p1}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-direct {p2, p1}, Lorg/xml/sax/SAXNotRecognizedException;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p2
.end method

.method public final setProperty(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "http://xml.org/sax/properties/lexical-handler"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    iput-object p0, p0, Lׅ/b41;->B:Lorg/xml/sax/ext/LexicalHandler;

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    instance-of p1, p2, Lorg/xml/sax/ext/LexicalHandler;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    check-cast p2, Lorg/xml/sax/ext/LexicalHandler;

    .line 19
    .line 20
    iput-object p2, p0, Lׅ/b41;->B:Lorg/xml/sax/ext/LexicalHandler;

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXNotSupportedException;

    .line 24
    .line 25
    const-string p2, "Your lexical handler is not a LexicalHandler"

    .line 26
    .line 27
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1

    .line 31
    :cond_2
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/properties/scanner"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    instance-of p1, p2, Lׅ/nn1;

    .line 40
    .line 41
    if-eqz p1, :cond_3

    .line 42
    .line 43
    check-cast p2, Lׅ/nn1;

    .line 44
    .line 45
    iput-object p2, p0, Lׅ/b41;->X:Lׅ/nn1;

    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    new-instance p1, Lorg/xml/sax/SAXNotSupportedException;

    .line 49
    .line 50
    const-string p2, "Your scanner is not a Scanner"

    .line 51
    .line 52
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_4
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/properties/schema"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    instance-of p1, p2, Lׅ/za0;

    .line 65
    .line 66
    if-eqz p1, :cond_5

    .line 67
    .line 68
    check-cast p2, Lׅ/za0;

    .line 69
    .line 70
    iput-object p2, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 71
    .line 72
    return-void

    .line 73
    :cond_5
    new-instance p1, Lorg/xml/sax/SAXNotSupportedException;

    .line 74
    .line 75
    const-string p2, "Your schema is not a Schema"

    .line 76
    .line 77
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p1

    .line 81
    :cond_6
    const-string v0, "http://www.ccil.org/~cowan/tagsoup/properties/auto-detector"

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_8

    .line 88
    .line 89
    instance-of p1, p2, Lׅ/a41;

    .line 90
    .line 91
    if-eqz p1, :cond_7

    .line 92
    .line 93
    check-cast p2, Lׅ/a41;

    .line 94
    .line 95
    iput-object p2, p0, Lׅ/b41;->x:Lׅ/a41;

    .line 96
    .line 97
    return-void

    .line 98
    :cond_7
    new-instance p1, Lorg/xml/sax/SAXNotSupportedException;

    .line 99
    .line 100
    const-string p2, "Your auto-detector is not an AutoDetector"

    .line 101
    .line 102
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p1

    .line 106
    :cond_8
    new-instance p2, Lorg/xml/sax/SAXNotRecognizedException;

    .line 107
    .line 108
    const-string v0, "Unknown property "

    .line 109
    .line 110
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-direct {p2, p1}, Lorg/xml/sax/SAXNotRecognizedException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p2
.end method

.method public final startCDATA()V
    .locals 0

    .line 1
    return-void
.end method

.method public final startDTD(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final startEntity(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final x([CI)V
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, p2, :cond_2

    .line 8
    .line 9
    aget-char v3, p1, v2

    .line 10
    .line 11
    invoke-static {v3}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_2
    if-eqz v1, :cond_4

    .line 22
    .line 23
    iget-object v1, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/b41;->b:Lׅ/lz;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lׅ/lz;->В(Lׅ/lz;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_4

    .line 32
    .line 33
    iget-boolean v1, p0, Lׅ/b41;->P:Z

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    iget-object v1, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 38
    .line 39
    invoke-interface {v1, p1, v0, p2}, Lorg/xml/sax/ContentHandler;->ignorableWhitespace([CII)V

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_1
    return-void

    .line 43
    :cond_4
    iget-object v1, p0, Lׅ/b41;->b:Lׅ/lz;

    .line 44
    .line 45
    invoke-virtual {p0, v1}, Lׅ/b41;->Н(Lׅ/lz;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 49
    .line 50
    invoke-interface {v1, p1, v0, p2}, Lorg/xml/sax/ContentHandler;->characters([CII)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final y([CI)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/b41;->c:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v1, "xml"

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-lez p2, :cond_2

    .line 20
    .line 21
    add-int/lit8 v0, p2, -0x1

    .line 22
    .line 23
    aget-char v0, p1, v0

    .line 24
    .line 25
    const/16 v1, 0x3f

    .line 26
    .line 27
    if-ne v0, v1, :cond_2

    .line 28
    .line 29
    add-int/lit8 p2, p2, -0x1

    .line 30
    .line 31
    :cond_2
    iget-object v0, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 32
    .line 33
    iget-object v1, p0, Lׅ/b41;->c:Ljava/lang/String;

    .line 34
    .line 35
    new-instance v2, Ljava/lang/String;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-direct {v2, p1, v3, p2}, Ljava/lang/String;-><init>([CII)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0, v1, v2}, Lorg/xml/sax/ContentHandler;->processingInstruction(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    iput-object p1, p0, Lׅ/b41;->c:Ljava/lang/String;

    .line 46
    .line 47
    :cond_3
    :goto_0
    return-void
.end method

.method public final А([CI)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 3
    .line 4
    if-eqz p2, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lׅ/b41;->X([CI)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Lׅ/za0;->B(Ljava/lang/String;)Lׅ/mz;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    goto :goto_5

    .line 19
    :cond_0
    iget-object p1, p1, Lׅ/mz;->В:Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p1, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/lz;->B:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Lׅ/mz;

    .line 27
    .line 28
    iget-object p1, p1, Lׅ/mz;->В:Ljava/lang/String;

    .line 29
    .line 30
    :goto_0
    iget-object p2, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 31
    .line 32
    :goto_1
    if-eqz p2, :cond_3

    .line 33
    .line 34
    iget-object v1, p2, Lׅ/lz;->B:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lׅ/mz;

    .line 37
    .line 38
    iget-object v1, v1, Lׅ/mz;->В:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    iget-object p2, p2, Lׅ/lz;->A:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p2, Lׅ/lz;

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_2
    if-nez p2, :cond_4

    .line 53
    .line 54
    goto :goto_5

    .line 55
    :cond_4
    iget-object p1, p2, Lׅ/lz;->A:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Lׅ/lz;

    .line 58
    .line 59
    if-eqz p1, :cond_8

    .line 60
    .line 61
    iget-object p1, p1, Lׅ/lz;->A:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p1, Lׅ/lz;

    .line 64
    .line 65
    if-nez p1, :cond_5

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_5
    :goto_3
    iget-object p1, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 69
    .line 70
    if-eq p1, p2, :cond_6

    .line 71
    .line 72
    invoke-virtual {p0}, Lׅ/b41;->Р()V

    .line 73
    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_6
    invoke-virtual {p0}, Lׅ/b41;->у()V

    .line 77
    .line 78
    .line 79
    :goto_4
    iget-object p1, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 80
    .line 81
    iget-boolean p1, p1, Lׅ/lz;->В:Z

    .line 82
    .line 83
    if-eqz p1, :cond_7

    .line 84
    .line 85
    invoke-virtual {p0}, Lׅ/b41;->у()V

    .line 86
    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_7
    invoke-virtual {p0, v0}, Lׅ/b41;->H(Lׅ/lz;)V

    .line 90
    .line 91
    .line 92
    :cond_8
    :goto_5
    return-void
.end method

.method public final В()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/b41;->O:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v2, v0, Lׅ/lz;->B:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Lׅ/mz;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/lz;->А:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lׅ/v9;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v2, v0, v1, v3, v1}, Lׅ/mz;->А(Lׅ/v9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object v3, p0, Lׅ/b41;->O:Ljava/lang/String;

    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method public final Н(Lׅ/lz;)V
    .locals 3

    .line 1
    :goto_0
    iget-object v0, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 2
    .line 3
    :goto_1
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/lz;->В(Lׅ/lz;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    iget-object v0, v0, Lׅ/lz;->A:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lׅ/lz;

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_2
    if-eqz v0, :cond_2

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_2
    iget-object v1, p1, Lׅ/lz;->B:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lׅ/mz;

    .line 23
    .line 24
    iget-object v1, v1, Lׅ/mz;->x:Lׅ/mz;

    .line 25
    .line 26
    if-nez v1, :cond_8

    .line 27
    .line 28
    :goto_3
    if-nez v0, :cond_3

    .line 29
    .line 30
    return-void

    .line 31
    :cond_3
    :goto_4
    iget-object v1, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 32
    .line 33
    if-eq v1, v0, :cond_5

    .line 34
    .line 35
    if-eqz v1, :cond_5

    .line 36
    .line 37
    iget-object v1, v1, Lׅ/lz;->A:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Lׅ/lz;

    .line 40
    .line 41
    if-eqz v1, :cond_5

    .line 42
    .line 43
    iget-object v1, v1, Lׅ/lz;->A:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, Lׅ/lz;

    .line 46
    .line 47
    if-nez v1, :cond_4

    .line 48
    .line 49
    goto :goto_5

    .line 50
    :cond_4
    invoke-virtual {p0}, Lׅ/b41;->Р()V

    .line 51
    .line 52
    .line 53
    goto :goto_4

    .line 54
    :cond_5
    :goto_5
    if-eqz p1, :cond_7

    .line 55
    .line 56
    iget-object v0, p1, Lׅ/lz;->A:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lׅ/lz;

    .line 59
    .line 60
    iget-object v1, p1, Lׅ/lz;->B:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Lׅ/mz;

    .line 63
    .line 64
    iget-object v1, v1, Lׅ/mz;->В:Ljava/lang/String;

    .line 65
    .line 66
    const-string v2, "<pcdata>"

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_6

    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lׅ/b41;->K(Lׅ/lz;)V

    .line 75
    .line 76
    .line 77
    :cond_6
    invoke-virtual {p0, v0}, Lׅ/b41;->H(Lׅ/lz;)V

    .line 78
    .line 79
    .line 80
    move-object p1, v0

    .line 81
    goto :goto_5

    .line 82
    :cond_7
    const/4 p1, 0x0

    .line 83
    iput-object p1, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 84
    .line 85
    return-void

    .line 86
    :cond_8
    new-instance v0, Lׅ/lz;

    .line 87
    .line 88
    iget-boolean v2, p0, Lׅ/b41;->Н:Z

    .line 89
    .line 90
    invoke-direct {v0, v1, v2}, Lׅ/lz;-><init>(Lׅ/mz;Z)V

    .line 91
    .line 92
    .line 93
    iput-object p1, v0, Lׅ/lz;->A:Ljava/lang/Object;

    .line 94
    .line 95
    move-object p1, v0

    .line 96
    goto :goto_0
.end method

.method public final Р()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/b41;->у()V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, p0, Lׅ/b41;->Р:Z

    .line 7
    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/lz;->B:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/mz;

    .line 13
    .line 14
    iget v1, v1, Lׅ/mz;->Х:I

    .line 15
    .line 16
    and-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    if-eqz v1, :cond_3

    .line 19
    .line 20
    iget-object v1, v0, Lׅ/lz;->А:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v1, Lׅ/v9;

    .line 23
    .line 24
    iget v2, v1, Lׅ/v9;->В:I

    .line 25
    .line 26
    add-int/lit8 v2, v2, -0x1

    .line 27
    .line 28
    :goto_0
    if-ltz v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Lׅ/v9;->getType(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "ID"

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Lׅ/v9;->getQName(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const-string v4, "name"

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    :cond_0
    invoke-virtual {v1, v2}, Lׅ/v9;->В(I)V

    .line 55
    .line 56
    .line 57
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    iget-object v1, p0, Lׅ/b41;->a:Lׅ/lz;

    .line 61
    .line 62
    iput-object v1, v0, Lׅ/lz;->A:Ljava/lang/Object;

    .line 63
    .line 64
    iput-object v0, p0, Lׅ/b41;->a:Lׅ/lz;

    .line 65
    .line 66
    :cond_3
    return-void
.end method

.method public final Х([CII)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ge p3, v1, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    aget-char v2, p1, p2

    .line 7
    .line 8
    const/16 v3, 0x23

    .line 9
    .line 10
    if-ne v2, v3, :cond_3

    .line 11
    .line 12
    if-le p3, v1, :cond_2

    .line 13
    .line 14
    add-int/lit8 v2, p2, 0x1

    .line 15
    .line 16
    aget-char v2, p1, v2

    .line 17
    .line 18
    const/16 v3, 0x78

    .line 19
    .line 20
    if-eq v2, v3, :cond_1

    .line 21
    .line 22
    const/16 v3, 0x58

    .line 23
    .line 24
    if-ne v2, v3, :cond_2

    .line 25
    .line 26
    :cond_1
    :try_start_0
    new-instance v1, Ljava/lang/String;

    .line 27
    .line 28
    add-int/lit8 p2, p2, 0x2

    .line 29
    .line 30
    add-int/lit8 p3, p3, -0x2

    .line 31
    .line 32
    invoke-direct {v1, p1, p2, p3}, Ljava/lang/String;-><init>([CII)V

    .line 33
    .line 34
    .line 35
    const/16 p1, 0x10

    .line 36
    .line 37
    invoke-static {v1, p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 38
    .line 39
    .line 40
    move-result p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    return p1

    .line 42
    :catch_0
    return v0

    .line 43
    :cond_2
    :try_start_1
    new-instance v2, Ljava/lang/String;

    .line 44
    .line 45
    add-int/2addr p2, v1

    .line 46
    sub-int/2addr p3, v1

    .line 47
    invoke-direct {v2, p1, p2, p3}, Ljava/lang/String;-><init>([CII)V

    .line 48
    .line 49
    .line 50
    const/16 p1, 0xa

    .line 51
    .line 52
    invoke-static {v2, p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 53
    .line 54
    .line 55
    move-result p1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 56
    return p1

    .line 57
    :catch_1
    return v0

    .line 58
    :cond_3
    iget-object v1, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 59
    .line 60
    new-instance v2, Ljava/lang/String;

    .line 61
    .line 62
    invoke-direct {v2, p1, p2, p3}, Ljava/lang/String;-><init>([CII)V

    .line 63
    .line 64
    .line 65
    iget-object p1, v1, Lׅ/za0;->В:Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Ljava/lang/Integer;

    .line 72
    .line 73
    if-nez p1, :cond_4

    .line 74
    .line 75
    return v0

    .line 76
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    return p1
.end method

.method public final у()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, v0, Lׅ/lz;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/mz;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/mz;->В:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v2, v0, Lׅ/mz;->А:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/mz;->B:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v1}, Lׅ/b41;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget-boolean v4, p0, Lׅ/b41;->y:Z

    .line 21
    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    const-string v2, ""

    .line 25
    .line 26
    move-object v0, v2

    .line 27
    :cond_1
    iget-object v4, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 28
    .line 29
    invoke-interface {v4, v0, v2, v1}, Lorg/xml/sax/ContentHandler;->endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v3, v0}, Lׅ/b41;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 39
    .line 40
    invoke-interface {v0, v3}, Lorg/xml/sax/ContentHandler;->endPrefixMapping(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-object v0, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 44
    .line 45
    iget-object v0, v0, Lׅ/lz;->А:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lׅ/v9;

    .line 48
    .line 49
    iget v1, v0, Lׅ/v9;->В:I

    .line 50
    .line 51
    add-int/lit8 v1, v1, -0x1

    .line 52
    .line 53
    :goto_0
    if-ltz v1, :cond_4

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lׅ/v9;->getURI(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v0, v1}, Lׅ/v9;->getQName(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-static {v3}, Lׅ/b41;->К(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {p0, v3, v2}, Lׅ/b41;->A(Ljava/lang/String;Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    iget-object v2, p0, Lׅ/b41;->В:Lorg/xml/sax/ContentHandler;

    .line 74
    .line 75
    invoke-interface {v2, v3}, Lorg/xml/sax/ContentHandler;->endPrefixMapping(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    add-int/lit8 v1, v1, -0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_4
    iget-object v0, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 82
    .line 83
    iget-object v0, v0, Lׅ/lz;->A:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v0, Lׅ/lz;

    .line 86
    .line 87
    iput-object v0, p0, Lׅ/b41;->с:Lׅ/lz;

    .line 88
    .line 89
    return-void
.end method

.method public final х([CI)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/b41;->X([CI)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object p2, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Lׅ/za0;->B(Ljava/lang/String;)Lׅ/mz;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-nez p2, :cond_6

    .line 20
    .line 21
    iget-boolean p2, p0, Lׅ/b41;->у:Z

    .line 22
    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    :goto_0
    return-void

    .line 26
    :cond_2
    iget-boolean p2, p0, Lׅ/b41;->К:Z

    .line 27
    .line 28
    const/4 v0, -0x1

    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz p2, :cond_3

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    const/4 p2, -0x1

    .line 35
    :goto_1
    iget-boolean v2, p0, Lׅ/b41;->K:Z

    .line 36
    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_4
    const v0, 0x7fffffff

    .line 41
    .line 42
    .line 43
    :goto_2
    iget-object v2, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 44
    .line 45
    invoke-virtual {v2, p1, p2, v0, v1}, Lׅ/za0;->В(Ljava/lang/String;III)V

    .line 46
    .line 47
    .line 48
    iget-boolean p2, p0, Lׅ/b41;->K:Z

    .line 49
    .line 50
    if-nez p2, :cond_5

    .line 51
    .line 52
    iget-object p2, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 53
    .line 54
    iget-object v0, p2, Lׅ/za0;->х:Lׅ/mz;

    .line 55
    .line 56
    iget-object v0, v0, Lׅ/mz;->В:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p2, p1, v0}, Lׅ/za0;->А(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_5
    iget-object p2, p0, Lׅ/b41;->Х:Lׅ/za0;

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Lׅ/za0;->B(Ljava/lang/String;)Lׅ/mz;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    :cond_6
    new-instance p1, Lׅ/lz;

    .line 68
    .line 69
    iget-boolean v0, p0, Lׅ/b41;->Н:Z

    .line 70
    .line 71
    invoke-direct {p1, p2, v0}, Lׅ/lz;-><init>(Lׅ/mz;Z)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lׅ/b41;->О:Lׅ/lz;

    .line 75
    .line 76
    return-void
.end method
