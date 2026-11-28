.class public Lcom/sun/jersey/api/uri/UriComponent;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;,
        Lcom/sun/jersey/api/uri/UriComponent$Type;
    }
.end annotation


# static fields
.field private static final ENCODING_TABLES:[[Z

.field private static final HEX_DIGITS:[C

.field private static final HEX_TABLE:[I

.field private static final SCHEME:[Ljava/lang/String;

.field private static final SUB_DELIMS:[Ljava/lang/String;

.field private static final UNRESERVED:[Ljava/lang/String;

.field private static final UTF_8_CHARSET:Ljava/nio/charset/Charset;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent;->HEX_DIGITS:[C

    .line 9
    .line 10
    const-string v5, "-"

    .line 11
    .line 12
    const-string v6, "."

    .line 13
    .line 14
    const-string v1, "0-9"

    .line 15
    .line 16
    const-string v2, "A-Z"

    .line 17
    .line 18
    const-string v3, "a-z"

    .line 19
    .line 20
    const-string v4, "+"

    .line 21
    .line 22
    filled-new-array/range {v1 .. v6}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent;->SCHEME:[Ljava/lang/String;

    .line 27
    .line 28
    const-string v6, "_"

    .line 29
    .line 30
    const-string v7, "~"

    .line 31
    .line 32
    const-string v1, "0-9"

    .line 33
    .line 34
    const-string v2, "A-Z"

    .line 35
    .line 36
    const-string v3, "a-z"

    .line 37
    .line 38
    const-string v4, "-"

    .line 39
    .line 40
    const-string v5, "."

    .line 41
    .line 42
    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent;->UNRESERVED:[Ljava/lang/String;

    .line 47
    .line 48
    const-string v10, ";"

    .line 49
    .line 50
    const-string v11, "="

    .line 51
    .line 52
    const-string v1, "!"

    .line 53
    .line 54
    const-string v2, "$"

    .line 55
    .line 56
    const-string v3, "&"

    .line 57
    .line 58
    const-string v4, "\'"

    .line 59
    .line 60
    const-string v5, "("

    .line 61
    .line 62
    const-string v6, ")"

    .line 63
    .line 64
    const-string v7, "*"

    .line 65
    .line 66
    const-string v8, "+"

    .line 67
    .line 68
    const-string v9, ","

    .line 69
    .line 70
    filled-new-array/range {v1 .. v11}, [Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent;->SUB_DELIMS:[Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTables()[[Z

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent;->ENCODING_TABLES:[[Z

    .line 81
    .line 82
    const-string v0, "UTF-8"

    .line 83
    .line 84
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent;->UTF_8_CHARSET:Ljava/nio/charset/Charset;

    .line 89
    .line 90
    invoke-static {}, Lcom/sun/jersey/api/uri/UriComponent;->initHexTable()[I

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent;->HEX_TABLE:[I

    .line 95
    .line 96
    return-void

    .line 97
    :array_0
    .array-data 2
        0x30s
        0x31s
        0x32s
        0x33s
        0x34s
        0x35s
        0x36s
        0x37s
        0x38s
        0x39s
        0x41s
        0x42s
        0x43s
        0x44s
        0x45s
        0x46s
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static _encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;ZZ)Ljava/lang/String;
    .locals 10

    .line 1
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent;->ENCODING_TABLES:[[Z

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget-object v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-ge v3, v4, :cond_9

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/16 v5, 0x80

    .line 23
    .line 24
    if-ge v4, v5, :cond_0

    .line 25
    .line 26
    aget-boolean v6, v0, v4

    .line 27
    .line 28
    if-eqz v6, :cond_0

    .line 29
    .line 30
    if-eqz v1, :cond_8

    .line 31
    .line 32
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    goto/16 :goto_1

    .line 36
    .line 37
    :cond_0
    if-eqz p2, :cond_2

    .line 38
    .line 39
    const/16 v6, 0x7b

    .line 40
    .line 41
    if-eq v4, v6, :cond_1

    .line 42
    .line 43
    const/16 v6, 0x7d

    .line 44
    .line 45
    if-ne v4, v6, :cond_2

    .line 46
    .line 47
    :cond_1
    if-eqz v1, :cond_8

    .line 48
    .line 49
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    if-eqz p3, :cond_4

    .line 54
    .line 55
    const/16 v6, 0x25

    .line 56
    .line 57
    if-ne v4, v6, :cond_4

    .line 58
    .line 59
    add-int/lit8 v7, v3, 0x2

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-ge v7, v8, :cond_4

    .line 66
    .line 67
    add-int/lit8 v8, v3, 0x1

    .line 68
    .line 69
    invoke-virtual {p0, v8}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    invoke-static {v9}, Lcom/sun/jersey/api/uri/UriComponent;->isHexCharacter(C)Z

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    if-eqz v9, :cond_4

    .line 78
    .line 79
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    invoke-static {v9}, Lcom/sun/jersey/api/uri/UriComponent;->isHexCharacter(C)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-eqz v9, :cond_4

    .line 88
    .line 89
    if-eqz v1, :cond_3

    .line 90
    .line 91
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v8}, Ljava/lang/String;->charAt(I)C

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    :cond_3
    move v3, v7

    .line 109
    goto :goto_1

    .line 110
    :cond_4
    if-nez v1, :cond_5

    .line 111
    .line 112
    new-instance v1, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    :cond_5
    if-ge v4, v5, :cond_7

    .line 125
    .line 126
    const/16 v5, 0x20

    .line 127
    .line 128
    if-ne v4, v5, :cond_6

    .line 129
    .line 130
    sget-object v5, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 131
    .line 132
    if-ne p1, v5, :cond_6

    .line 133
    .line 134
    const/16 v4, 0x2b

    .line 135
    .line 136
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_6
    invoke-static {v1, v4}, Lcom/sun/jersey/api/uri/UriComponent;->appendPercentEncodedOctet(Ljava/lang/StringBuilder;I)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_7
    invoke-static {v1, v4}, Lcom/sun/jersey/api/uri/UriComponent;->appendUTF8EncodedCharacter(Ljava/lang/StringBuilder;C)V

    .line 145
    .line 146
    .line 147
    :cond_8
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 148
    .line 149
    goto/16 :goto_0

    .line 150
    .line 151
    :cond_9
    if-nez v1, :cond_a

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_a
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    :goto_2
    return-object p0
.end method

.method private static _valid(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)I
    .locals 4

    .line 1
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent;->ENCODING_TABLES:[[Z

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget-object p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_4

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0x80

    .line 21
    .line 22
    if-ge v1, v2, :cond_0

    .line 23
    .line 24
    const/16 v3, 0x25

    .line 25
    .line 26
    if-eq v1, v3, :cond_0

    .line 27
    .line 28
    aget-boolean v3, p1, v1

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    :cond_0
    if-lt v1, v2, :cond_3

    .line 33
    .line 34
    :cond_1
    if-eqz p2, :cond_2

    .line 35
    .line 36
    const/16 v2, 0x7b

    .line 37
    .line 38
    if-eq v1, v2, :cond_3

    .line 39
    .line 40
    const/16 v2, 0x7d

    .line 41
    .line 42
    if-eq v1, v2, :cond_3

    .line 43
    .line 44
    :cond_2
    return v0

    .line 45
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    const/4 p0, -0x1

    .line 49
    return p0
.end method

.method private static appendPercentEncodedOctet(Ljava/lang/StringBuilder;I)V
    .locals 2

    .line 1
    const/16 v0, 0x25

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent;->HEX_DIGITS:[C

    .line 7
    .line 8
    shr-int/lit8 v1, p1, 0x4

    .line 9
    .line 10
    aget-char v1, v0, v1

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    and-int/lit8 p1, p1, 0xf

    .line 16
    .line 17
    aget-char p1, v0, p1

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private static appendUTF8EncodedCharacter(Ljava/lang/StringBuilder;C)V
    .locals 3

    .line 1
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent;->UTF_8_CHARSET:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Ljava/nio/charset/Charset;->encode(Ljava/lang/String;)Ljava/nio/ByteBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :goto_0
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    and-int/lit16 v0, v0, 0xff

    .line 35
    .line 36
    invoke-static {p0, v0}, Lcom/sun/jersey/api/uri/UriComponent;->appendPercentEncodedOctet(Ljava/lang/StringBuilder;I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method

.method public static contextualEncode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-static {p0, p1, v0, v1}, Lcom/sun/jersey/api/uri/UriComponent;->_encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;ZZ)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static contextualEncode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Lcom/sun/jersey/api/uri/UriComponent;->_encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;ZZ)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static decode(Ljava/lang/String;I)Ljava/lang/String;
    .locals 5

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, p1, :cond_1

    add-int/lit8 v3, v2, 0x1

    .line 15
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x25

    if-eq v2, v4, :cond_0

    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move v2, v3

    goto :goto_0

    .line 17
    :cond_0
    invoke-static {p0, v3, v1}, Lcom/sun/jersey/api/uri/UriComponent;->decodePercentEncodedOctets(Ljava/lang/String;ILjava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v1

    .line 18
    invoke-static {v3, v1, v0}, Lcom/sun/jersey/api/uri/UriComponent;->decodeOctets(ILjava/nio/ByteBuffer;Ljava/lang/StringBuilder;)I

    move-result v2

    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static decode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;
    .locals 5

    if-eqz p0, :cond_9

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    const/16 v1, 0x25

    .line 2
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    const/4 v3, 0x2

    if-gez v2, :cond_2

    .line 3
    sget-object v1, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    if-ne p1, v1, :cond_1

    const/16 v1, 0x2b

    .line 4
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-gez v1, :cond_3

    :cond_1
    return-object p0

    :cond_2
    if-lt v0, v3, :cond_8

    add-int/lit8 v2, v0, -0x2

    .line 5
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-eq v4, v1, :cond_7

    :cond_3
    if-nez p1, :cond_4

    .line 6
    invoke-static {p0, v0}, Lcom/sun/jersey/api/uri/UriComponent;->decode(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 7
    :cond_4
    sget-object v1, Lcom/sun/jersey/api/uri/UriComponent$1;->$SwitchMap$com$sun$jersey$api$uri$UriComponent$Type:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_6

    if-eq p1, v3, :cond_5

    .line 8
    invoke-static {p0, v0}, Lcom/sun/jersey/api/uri/UriComponent;->decode(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 9
    :cond_5
    invoke-static {p0, v0}, Lcom/sun/jersey/api/uri/UriComponent;->decodeQueryParam(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 10
    :cond_6
    invoke-static {p0, v0}, Lcom/sun/jersey/api/uri/UriComponent;->decodeHost(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 11
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Malformed percent-encoded octet at index "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 12
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Malformed percent-encoded octet at index 1"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 13
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method private static decodeHex(C)I
    .locals 1

    const/16 v0, 0x80

    if-ge p0, v0, :cond_0

    .line 3
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent;->HEX_TABLE:[I

    aget p0, v0, p0

    goto :goto_0

    :cond_0
    const/4 p0, -0x1

    :goto_0
    return p0
.end method

.method private static decodeHex(Ljava/lang/String;I)I
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    invoke-static {v0}, Lcom/sun/jersey/api/uri/UriComponent;->decodeHex(C)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Malformed percent-encoded octet at index "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", invalid hexadecimal digit \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p0, "\'"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static decodeHost(Ljava/lang/String;I)Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    :goto_0
    if-ge v3, p1, :cond_4

    .line 11
    .line 12
    add-int/lit8 v5, v3, 0x1

    .line 13
    .line 14
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/16 v6, 0x5b

    .line 19
    .line 20
    if-ne v3, v6, :cond_0

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    if-eqz v4, :cond_1

    .line 25
    .line 26
    const/16 v6, 0x5d

    .line 27
    .line 28
    if-ne v3, v6, :cond_1

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    :cond_1
    :goto_1
    const/16 v6, 0x25

    .line 32
    .line 33
    if-ne v3, v6, :cond_3

    .line 34
    .line 35
    if-eqz v4, :cond_2

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-static {p0, v5, v1}, Lcom/sun/jersey/api/uri/UriComponent;->decodePercentEncodedOctets(Ljava/lang/String;ILjava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v5, v1, v0}, Lcom/sun/jersey/api/uri/UriComponent;->decodeOctets(ILjava/nio/ByteBuffer;Ljava/lang/StringBuilder;)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    :goto_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    move v3, v5

    .line 51
    goto :goto_0

    .line 52
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static decodeMatrix(Ljava/lang/String;Z)Ljavax/ws/rs/core/MultivaluedMap;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/MultivaluedMapImpl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/core/util/MultivaluedMapImpl;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x3b

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 13
    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-ne v2, v3, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->indexOf(II)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v4, -0x1

    .line 28
    if-ne v3, v4, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v0, v2, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodeMatrixParam(Ljavax/ws/rs/core/MultivaluedMap;Ljava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    if-le v3, v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v0, v2, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodeMatrixParam(Ljavax/ws/rs/core/MultivaluedMap;Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    add-int/lit8 v2, v3, 0x1

    .line 48
    .line 49
    if-lez v2, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-lt v2, v3, :cond_0

    .line 56
    .line 57
    :cond_3
    :goto_1
    return-object v0
.end method

.method private static decodeMatrixParam(Ljavax/ws/rs/core/MultivaluedMap;Ljava/lang/String;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    const/16 v0, 0x3d

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 15
    .line 16
    invoke-static {v1, v2}, Lcom/sun/jersey/api/uri/UriComponent;->decode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-static {p1, v2}, Lcom/sun/jersey/api/uri/UriComponent;->decode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :cond_0
    invoke-interface {p0, v1, p1}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    if-nez v0, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-lez p2, :cond_3

    .line 44
    .line 45
    sget-object p2, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 46
    .line 47
    invoke-static {p1, p2}, Lcom/sun/jersey/api/uri/UriComponent;->decode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string p2, ""

    .line 52
    .line 53
    invoke-interface {p0, p1, p2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    :goto_0
    return-void
.end method

.method private static decodeOctets(ILjava/nio/ByteBuffer;Ljava/lang/StringBuilder;)I
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    and-int/lit16 v2, v2, 0xff

    .line 14
    .line 15
    const/16 v3, 0x80

    .line 16
    .line 17
    if-ge v2, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->get(I)B

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    int-to-char p1, p1

    .line 24
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    add-int/lit8 p0, p0, 0x2

    .line 28
    .line 29
    return p0

    .line 30
    :cond_0
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent;->UTF_8_CHARSET:Ljava/nio/charset/Charset;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/nio/charset/Charset;->decode(Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Ljava/nio/CharBuffer;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    mul-int/lit8 p1, p1, 0x3

    .line 48
    .line 49
    add-int/2addr p0, p1

    .line 50
    sub-int/2addr p0, v1

    .line 51
    return p0
.end method

.method public static decodePath(Ljava/lang/String;Z)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/PathSegment;",
            ">;"
        }
    .end annotation

    .line 5
    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    const/4 v1, -0x1

    const/4 v2, -0x1

    :goto_0
    add-int/lit8 v2, v2, 0x1

    const/16 v3, 0x2f

    .line 6
    invoke-virtual {p0, v3, v2}, Ljava/lang/String;->indexOf(II)I

    move-result v3

    if-le v3, v2, :cond_1

    .line 7
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodePathSegment(Ljava/util/List;Ljava/lang/String;Z)V

    goto :goto_1

    :cond_1
    if-ne v3, v2, :cond_2

    .line 8
    invoke-static {}, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;->access$000()Ljavax/ws/rs/core/PathSegment;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_1
    if-ne v3, v1, :cond_4

    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-ge v2, v1, :cond_3

    .line 10
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodePathSegment(Ljava/util/List;Ljava/lang/String;Z)V

    goto :goto_2

    .line 11
    :cond_3
    invoke-static {}, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;->access$000()Ljavax/ws/rs/core/PathSegment;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_2
    return-object v0

    :cond_4
    move v2, v3

    goto :goto_0
.end method

.method public static decodePath(Ljava/net/URI;Z)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URI;",
            "Z)",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/PathSegment;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/net/URI;->getRawPath()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x2f

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    .line 4
    :cond_0
    invoke-static {p0, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodePath(Ljava/lang/String;Z)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static decodePathSegment(Ljava/util/List;Ljava/lang/String;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/PathSegment;",
            ">;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    const/16 v0, 0x3b

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    new-instance v1, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const-string v0, ""

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-static {p1, p2}, Lcom/sun/jersey/api/uri/UriComponent;->decodeMatrix(Ljava/lang/String;Z)Ljavax/ws/rs/core/MultivaluedMap;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v1, v0, p2, p1}, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;-><init>(Ljava/lang/String;ZLjavax/ws/rs/core/MultivaluedMap;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    new-instance v0, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;

    .line 34
    .line 35
    invoke-direct {v0, p1, p2}, Lcom/sun/jersey/api/uri/UriComponent$PathSegmentImpl;-><init>(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    :goto_1
    return-void
.end method

.method private static decodePercentEncodedOctets(Ljava/lang/String;ILjava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    invoke-static {p2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 10
    .line 11
    .line 12
    :cond_1
    :goto_0
    add-int/lit8 v0, p1, 0x1

    .line 13
    .line 14
    invoke-static {p0, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodeHex(Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    shl-int/lit8 v1, v1, 0x4

    .line 19
    .line 20
    add-int/lit8 v2, p1, 0x2

    .line 21
    .line 22
    invoke-static {p0, v0}, Lcom/sun/jersey/api/uri/UriComponent;->decodeHex(Ljava/lang/String;I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    or-int/2addr v0, v1

    .line 27
    int-to-byte v0, v0

    .line 28
    invoke-virtual {p2, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-ne v2, v0, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    add-int/lit8 p1, p1, 0x3

    .line 39
    .line 40
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/16 v1, 0x25

    .line 45
    .line 46
    if-eq v0, v1, :cond_3

    .line 47
    .line 48
    :goto_1
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 49
    .line 50
    .line 51
    return-object p2

    .line 52
    :cond_3
    invoke-virtual {p2}, Ljava/nio/Buffer;->position()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {p2}, Ljava/nio/Buffer;->capacity()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-ne v0, v1, :cond_1

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    div-int/lit8 v0, v0, 0x3

    .line 70
    .line 71
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0, p2}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 76
    .line 77
    .line 78
    move-object p2, v0

    .line 79
    goto :goto_0
.end method

.method public static decodeQuery(Ljava/lang/String;Z)Ljavax/ws/rs/core/MultivaluedMap;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/core/util/MultivaluedMapImpl;

    invoke-direct {v0}, Lcom/sun/jersey/core/util/MultivaluedMapImpl;-><init>()V

    if-eqz p0, :cond_4

    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    :cond_1
    const/16 v2, 0x26

    .line 4
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->indexOf(II)I

    move-result v2

    const/4 v3, -0x1

    if-ne v2, v3, :cond_2

    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodeQueryParam(Ljavax/ws/rs/core/MultivaluedMap;Ljava/lang/String;Z)V

    goto :goto_0

    :cond_2
    if-le v2, v1, :cond_3

    .line 6
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodeQueryParam(Ljavax/ws/rs/core/MultivaluedMap;Ljava/lang/String;Z)V

    :cond_3
    :goto_0
    add-int/lit8 v1, v2, 0x1

    if-lez v1, :cond_4

    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-lt v1, v2, :cond_1

    :cond_4
    :goto_1
    return-object v0
.end method

.method public static decodeQuery(Ljava/net/URI;Z)Ljavax/ws/rs/core/MultivaluedMap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URI;",
            "Z)",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/net/URI;->getRawQuery()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p1}, Lcom/sun/jersey/api/uri/UriComponent;->decodeQuery(Ljava/lang/String;Z)Ljavax/ws/rs/core/MultivaluedMap;

    move-result-object p0

    return-object p0
.end method

.method private static decodeQueryParam(Ljava/lang/String;I)Ljava/lang/String;
    .locals 5

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, p1, :cond_2

    add-int/lit8 v3, v2, 0x1

    .line 8
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x25

    if-eq v2, v4, :cond_1

    const/16 v4, 0x2b

    if-eq v2, v4, :cond_0

    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    const/16 v2, 0x20

    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :goto_1
    move v2, v3

    goto :goto_0

    .line 11
    :cond_1
    invoke-static {p0, v3, v1}, Lcom/sun/jersey/api/uri/UriComponent;->decodePercentEncodedOctets(Ljava/lang/String;ILjava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object v1

    .line 12
    invoke-static {v3, v1, v0}, Lcom/sun/jersey/api/uri/UriComponent;->decodeOctets(ILjava/nio/ByteBuffer;Ljava/lang/StringBuilder;)I

    move-result v2

    goto :goto_0

    .line 13
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static decodeQueryParam(Ljavax/ws/rs/core/MultivaluedMap;Ljava/lang/String;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    const/16 v0, 0x3d

    .line 1
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    const-string v1, "UTF-8"

    if-lez v0, :cond_1

    const/4 v2, 0x0

    .line 3
    :try_start_1
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    add-int/lit8 v0, v0, 0x1

    if-eqz p2, :cond_0

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_2

    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-interface {p0, v2, p1}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    if-nez v0, :cond_2

    goto :goto_1

    .line 4
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-lez p2, :cond_3

    .line 5
    invoke-static {p1, v1}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, ""

    invoke-interface {p0, p1, p2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_0

    :cond_3
    :goto_1
    return-void

    .line 6
    :goto_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0, v0}, Lcom/sun/jersey/api/uri/UriComponent;->_encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;ZZ)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Lcom/sun/jersey/api/uri/UriComponent;->_encode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;ZZ)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static encodeTemplateNames(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/16 v0, 0x7b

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
    const-string v0, "{"

    .line 11
    .line 12
    const-string v2, "%7B"

    .line 13
    .line 14
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :cond_0
    const/16 v0, 0x7d

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    const-string v0, "}"

    .line 27
    .line 28
    const-string v1, "%7D"

    .line 29
    .line 30
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    :cond_1
    return-object p0
.end method

.method private static initEncodingTable(Ljava/util/List;)[Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)[Z"
        }
    .end annotation

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    new-array v0, v0, [Z

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x1

    .line 27
    if-ne v2, v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    aput-boolean v4, v0, v1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/4 v5, 0x3

    .line 41
    if-ne v2, v5, :cond_0

    .line 42
    .line 43
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/16 v5, 0x2d

    .line 48
    .line 49
    if-ne v2, v5, :cond_0

    .line 50
    .line 51
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    :goto_1
    const/4 v3, 0x2

    .line 56
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-gt v2, v3, :cond_0

    .line 61
    .line 62
    aput-boolean v4, v0, v2

    .line 63
    .line 64
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    return-object v0
.end method

.method private static initEncodingTables()[[Z
    .locals 7

    .line 1
    invoke-static {}, Lcom/sun/jersey/api/uri/UriComponent$Type;->values()[Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [[Z

    .line 7
    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent;->SCHEME:[Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 20
    .line 21
    .line 22
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->SCHEME:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    aput-object v3, v0, v2

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 35
    .line 36
    .line 37
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent;->UNRESERVED:[Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 44
    .line 45
    .line 46
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->UNRESERVED:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    aput-object v3, v0, v2

    .line 57
    .line 58
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent;->SUB_DELIMS:[Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-interface {v1, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 65
    .line 66
    .line 67
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->HOST:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    aput-object v3, v0, v2

    .line 78
    .line 79
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->PORT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    const-string v3, "0-9"

    .line 86
    .line 87
    filled-new-array {v3}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-static {v3}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    aput-object v3, v0, v2

    .line 100
    .line 101
    const-string v2, ":"

    .line 102
    .line 103
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->USER_INFO:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    aput-object v3, v0, v2

    .line 117
    .line 118
    const-string v2, "@"

    .line 119
    .line 120
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->AUTHORITY:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    aput-object v3, v0, v2

    .line 134
    .line 135
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH_SEGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    aput-object v4, v0, v3

    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    aget-object v3, v0, v3

    .line 152
    .line 153
    const/16 v4, 0x3b

    .line 154
    .line 155
    const/4 v5, 0x0

    .line 156
    aput-boolean v5, v3, v4

    .line 157
    .line 158
    sget-object v3, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 159
    .line 160
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    aget-object v2, v0, v2

    .line 169
    .line 170
    invoke-virtual {v2}, [Z->clone()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    check-cast v2, [Z

    .line 175
    .line 176
    aput-object v2, v0, v4

    .line 177
    .line 178
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    aget-object v2, v0, v2

    .line 183
    .line 184
    const/16 v3, 0x3d

    .line 185
    .line 186
    aput-boolean v5, v2, v3

    .line 187
    .line 188
    const-string v2, "/"

    .line 189
    .line 190
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    aput-object v4, v0, v2

    .line 204
    .line 205
    const-string v2, "?"

    .line 206
    .line 207
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    aput-object v6, v0, v4

    .line 221
    .line 222
    sget-object v4, Lcom/sun/jersey/api/uri/UriComponent$Type;->FRAGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 223
    .line 224
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    aget-object v2, v0, v2

    .line 233
    .line 234
    aput-object v2, v0, v4

    .line 235
    .line 236
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 237
    .line 238
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    invoke-static {v1}, Lcom/sun/jersey/api/uri/UriComponent;->initEncodingTable(Ljava/util/List;)[Z

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    aput-object v1, v0, v4

    .line 247
    .line 248
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    aget-object v1, v0, v1

    .line 253
    .line 254
    aput-boolean v5, v1, v3

    .line 255
    .line 256
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    aget-object v1, v0, v1

    .line 261
    .line 262
    const/16 v3, 0x2b

    .line 263
    .line 264
    aput-boolean v5, v1, v3

    .line 265
    .line 266
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    aget-object v1, v0, v1

    .line 271
    .line 272
    const/16 v2, 0x26

    .line 273
    .line 274
    aput-boolean v5, v1, v2

    .line 275
    .line 276
    return-object v0
.end method

.method private static initHexTable()[I
    .locals 3

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0x30

    .line 10
    .line 11
    :goto_0
    const/16 v2, 0x39

    .line 12
    .line 13
    if-gt v1, v2, :cond_0

    .line 14
    .line 15
    add-int/lit8 v2, v1, -0x30

    .line 16
    .line 17
    aput v2, v0, v1

    .line 18
    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    int-to-char v1, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v1, 0x41

    .line 24
    .line 25
    :goto_1
    const/16 v2, 0x46

    .line 26
    .line 27
    if-gt v1, v2, :cond_1

    .line 28
    .line 29
    add-int/lit8 v2, v1, -0x37

    .line 30
    .line 31
    aput v2, v0, v1

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    int-to-char v1, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v1, 0x61

    .line 38
    .line 39
    :goto_2
    const/16 v2, 0x66

    .line 40
    .line 41
    if-gt v1, v2, :cond_2

    .line 42
    .line 43
    add-int/lit8 v2, v1, -0x57

    .line 44
    .line 45
    aput v2, v0, v1

    .line 46
    .line 47
    add-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    int-to-char v1, v1

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    return-object v0
.end method

.method private static isHexCharacter(C)Z
    .locals 1

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    if-ge p0, v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent;->HEX_TABLE:[I

    .line 6
    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    :goto_0
    return p0
.end method

.method public static valid(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriComponent;->valid(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)Z

    move-result p0

    return p0
.end method

.method public static valid(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)Z
    .locals 0

    .line 2
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/api/uri/UriComponent;->_valid(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)I

    move-result p0

    const/4 p1, -0x1

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static validate(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lcom/sun/jersey/api/uri/UriComponent;->validate(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)V

    return-void
.end method

.method public static validate(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)V
    .locals 3

    .line 2
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/api/uri/UriComponent;->_valid(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;Z)I

    move-result p2

    const/4 v0, -0x1

    if-gt p2, v0, :cond_0

    return-void

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "The string \'"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\' for the URI component "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " contains an invalid character, \'"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p2}, Ljava/lang/String;->charAt(I)C

    move-result p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string p0, "\', at index "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
