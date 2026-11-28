.class public final Lcom/alibaba/fastjson/parser/JSONLexer;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final CA:[C

.field public static final END:I = 0x4

.field public static final EOI:C = '\u001a'

.field static final IA:[I

.field public static final NOT_MATCH:I = -0x1

.field public static final NOT_MATCH_NAME:I = -0x2

.field public static final UNKNOWN:I = 0x0

.field private static V6:Z = false

.field public static final VALUE:I = 0x3

.field protected static final digits:[I

.field public static final firstIdentifierFlags:[Z

.field public static final identifierFlags:[Z

.field private static final sbufLocal:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "[C>;"
        }
    .end annotation
.end field


# instance fields
.field protected bp:I

.field public calendar:Ljava/util/Calendar;

.field protected ch:C

.field public disableCircularReferenceDetect:Z

.field protected eofPos:I

.field protected exp:Z

.field public features:I

.field protected fieldHash:J

.field protected hasSpecial:Z

.field protected isDouble:Z

.field protected final len:I

.field public locale:Ljava/util/Locale;

.field public matchStat:I

.field protected np:I

.field protected pos:I

.field protected sbuf:[C

.field protected sp:I

.field protected stringDefaultValue:Ljava/lang/String;

.field protected final text:Ljava/lang/String;

.field public timeZone:Ljava/util/TimeZone;

.field protected token:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    :try_start_0
    const-string v2, "android.os.Build$VERSION"

    .line 4
    .line 5
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "SDK_INT"

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    .line 17
    .line 18
    .line 19
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    const/16 v3, 0x17

    .line 21
    .line 22
    if-lt v2, v3, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    :cond_0
    const/4 v2, 0x0

    .line 27
    :goto_0
    sput-boolean v2, Lcom/alibaba/fastjson/parser/JSONLexer;->V6:Z

    .line 28
    .line 29
    new-instance v2, Ljava/lang/ThreadLocal;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/ThreadLocal;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v2, Lcom/alibaba/fastjson/parser/JSONLexer;->sbufLocal:Ljava/lang/ThreadLocal;

    .line 35
    .line 36
    const/16 v2, 0x67

    .line 37
    .line 38
    new-array v2, v2, [I

    .line 39
    .line 40
    sput-object v2, Lcom/alibaba/fastjson/parser/JSONLexer;->digits:[I

    .line 41
    .line 42
    const/16 v2, 0x30

    .line 43
    .line 44
    const/16 v3, 0x30

    .line 45
    .line 46
    :goto_1
    const/16 v4, 0x39

    .line 47
    .line 48
    if-gt v3, v4, :cond_1

    .line 49
    .line 50
    sget-object v4, Lcom/alibaba/fastjson/parser/JSONLexer;->digits:[I

    .line 51
    .line 52
    add-int/lit8 v5, v3, -0x30

    .line 53
    .line 54
    aput v5, v4, v3

    .line 55
    .line 56
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const/16 v3, 0x61

    .line 60
    .line 61
    const/16 v5, 0x61

    .line 62
    .line 63
    :goto_2
    const/16 v6, 0x66

    .line 64
    .line 65
    if-gt v5, v6, :cond_2

    .line 66
    .line 67
    sget-object v6, Lcom/alibaba/fastjson/parser/JSONLexer;->digits:[I

    .line 68
    .line 69
    add-int/lit8 v7, v5, -0x57

    .line 70
    .line 71
    aput v7, v6, v5

    .line 72
    .line 73
    add-int/lit8 v5, v5, 0x1

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const/16 v5, 0x41

    .line 77
    .line 78
    const/16 v6, 0x41

    .line 79
    .line 80
    :goto_3
    const/16 v7, 0x46

    .line 81
    .line 82
    if-gt v6, v7, :cond_3

    .line 83
    .line 84
    sget-object v7, Lcom/alibaba/fastjson/parser/JSONLexer;->digits:[I

    .line 85
    .line 86
    add-int/lit8 v8, v6, -0x37

    .line 87
    .line 88
    aput v8, v7, v6

    .line 89
    .line 90
    add-int/lit8 v6, v6, 0x1

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_3
    const-string v6, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    .line 94
    .line 95
    invoke-virtual {v6}, Ljava/lang/String;->toCharArray()[C

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    sput-object v6, Lcom/alibaba/fastjson/parser/JSONLexer;->CA:[C

    .line 100
    .line 101
    const/16 v7, 0x100

    .line 102
    .line 103
    new-array v8, v7, [I

    .line 104
    .line 105
    sput-object v8, Lcom/alibaba/fastjson/parser/JSONLexer;->IA:[I

    .line 106
    .line 107
    const/4 v9, -0x1

    .line 108
    invoke-static {v8, v9}, Ljava/util/Arrays;->fill([II)V

    .line 109
    .line 110
    .line 111
    array-length v6, v6

    .line 112
    const/4 v8, 0x0

    .line 113
    :goto_4
    if-ge v8, v6, :cond_4

    .line 114
    .line 115
    sget-object v9, Lcom/alibaba/fastjson/parser/JSONLexer;->IA:[I

    .line 116
    .line 117
    sget-object v10, Lcom/alibaba/fastjson/parser/JSONLexer;->CA:[C

    .line 118
    .line 119
    aget-char v10, v10, v8

    .line 120
    .line 121
    aput v8, v9, v10

    .line 122
    .line 123
    add-int/lit8 v8, v8, 0x1

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_4
    sget-object v6, Lcom/alibaba/fastjson/parser/JSONLexer;->IA:[I

    .line 127
    .line 128
    const/16 v8, 0x3d

    .line 129
    .line 130
    aput v0, v6, v8

    .line 131
    .line 132
    new-array v6, v7, [Z

    .line 133
    .line 134
    sput-object v6, Lcom/alibaba/fastjson/parser/JSONLexer;->firstIdentifierFlags:[Z

    .line 135
    .line 136
    const/4 v6, 0x0

    .line 137
    :goto_5
    sget-object v8, Lcom/alibaba/fastjson/parser/JSONLexer;->firstIdentifierFlags:[Z

    .line 138
    .line 139
    array-length v9, v8

    .line 140
    const/16 v10, 0x7a

    .line 141
    .line 142
    const/16 v11, 0x5f

    .line 143
    .line 144
    const/16 v12, 0x5a

    .line 145
    .line 146
    if-ge v6, v9, :cond_8

    .line 147
    .line 148
    if-lt v6, v5, :cond_5

    .line 149
    .line 150
    if-gt v6, v12, :cond_5

    .line 151
    .line 152
    aput-boolean v1, v8, v6

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_5
    if-lt v6, v3, :cond_6

    .line 156
    .line 157
    if-gt v6, v10, :cond_6

    .line 158
    .line 159
    aput-boolean v1, v8, v6

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_6
    if-ne v6, v11, :cond_7

    .line 163
    .line 164
    aput-boolean v1, v8, v6

    .line 165
    .line 166
    :cond_7
    :goto_6
    add-int/lit8 v6, v6, 0x1

    .line 167
    .line 168
    int-to-char v6, v6

    .line 169
    goto :goto_5

    .line 170
    :cond_8
    new-array v6, v7, [Z

    .line 171
    .line 172
    sput-object v6, Lcom/alibaba/fastjson/parser/JSONLexer;->identifierFlags:[Z

    .line 173
    .line 174
    :goto_7
    sget-object v6, Lcom/alibaba/fastjson/parser/JSONLexer;->identifierFlags:[Z

    .line 175
    .line 176
    array-length v7, v6

    .line 177
    if-ge v0, v7, :cond_d

    .line 178
    .line 179
    if-lt v0, v5, :cond_9

    .line 180
    .line 181
    if-gt v0, v12, :cond_9

    .line 182
    .line 183
    aput-boolean v1, v6, v0

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_9
    if-lt v0, v3, :cond_a

    .line 187
    .line 188
    if-gt v0, v10, :cond_a

    .line 189
    .line 190
    aput-boolean v1, v6, v0

    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_a
    if-ne v0, v11, :cond_b

    .line 194
    .line 195
    aput-boolean v1, v6, v0

    .line 196
    .line 197
    goto :goto_8

    .line 198
    :cond_b
    if-lt v0, v2, :cond_c

    .line 199
    .line 200
    if-gt v0, v4, :cond_c

    .line 201
    .line 202
    aput-boolean v1, v6, v0

    .line 203
    .line 204
    :cond_c
    :goto_8
    add-int/lit8 v0, v0, 0x1

    .line 205
    .line 206
    int-to-char v0, v0

    .line 207
    goto :goto_7

    .line 208
    :cond_d
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget v0, Lcom/alibaba/fastjson/JSON;->DEFAULT_PARSER_FEATURE:I

    invoke-direct {p0, p1, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 5

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    sget v0, Lcom/alibaba/fastjson/JSON;->DEFAULT_PARSER_FEATURE:I

    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->exp:Z

    .line 7
    iput-boolean v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->isDouble:Z

    .line 8
    sget-object v1, Lcom/alibaba/fastjson/JSON;->defaultTimeZone:Ljava/util/TimeZone;

    iput-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->timeZone:Ljava/util/TimeZone;

    .line 9
    sget-object v1, Lcom/alibaba/fastjson/JSON;->defaultLocale:Ljava/util/Locale;

    iput-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->locale:Ljava/util/Locale;

    const/4 v1, 0x0

    .line 10
    iput-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 11
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 12
    sget-object v2, Lcom/alibaba/fastjson/parser/JSONLexer;->sbufLocal:Ljava/lang/ThreadLocal;

    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [C

    iput-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    if-nez v2, :cond_0

    const/16 v2, 0x200

    .line 13
    new-array v2, v2, [C

    iput-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 14
    :cond_0
    iput p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 15
    iput-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    iput v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    const/4 v3, -0x1

    const/4 v4, 0x1

    add-int/2addr v3, v4

    .line 17
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    if-lt v3, v2, :cond_1

    const/16 p1, 0x1a

    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    move-result p1

    :goto_0
    iput-char p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    const v2, 0xfeff

    if-ne p1, v2, :cond_2

    .line 19
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 20
    :cond_2
    sget-object p1, Lcom/alibaba/fastjson/parser/Feature;->InitStringFieldAsEmpty:Lcom/alibaba/fastjson/parser/Feature;

    iget p1, p1, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    and-int/2addr p1, p2

    if-eqz p1, :cond_3

    const-string v1, ""

    :cond_3
    iput-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->stringDefaultValue:Ljava/lang/String;

    .line 21
    sget-object p1, Lcom/alibaba/fastjson/parser/Feature;->DisableCircularReferenceDetect:Lcom/alibaba/fastjson/parser/Feature;

    iget p1, p1, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    and-int/2addr p1, p2

    if-eqz p1, :cond_4

    const/4 v0, 0x1

    :cond_4
    iput-boolean v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->disableCircularReferenceDetect:Z

    return-void
.end method

.method public constructor <init>([CI)V
    .locals 1

    .line 2
    sget v0, Lcom/alibaba/fastjson/JSON;->DEFAULT_PARSER_FEATURE:I

    invoke-direct {p0, p1, p2, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;-><init>([CII)V

    return-void
.end method

.method public constructor <init>([CII)V
    .locals 2

    .line 3
    new-instance v0, Ljava/lang/String;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1, p2}, Ljava/lang/String;-><init>([CII)V

    invoke-direct {p0, v0, p3}, Lcom/alibaba/fastjson/parser/JSONLexer;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static checkDate(CCCCCCII)Z
    .locals 4

    const/4 v0, 0x0

    const/16 v1, 0x31

    if-lt p0, v1, :cond_d

    const/16 v2, 0x33

    if-le p0, v2, :cond_0

    goto :goto_1

    :cond_0
    const/16 p0, 0x30

    if-lt p1, p0, :cond_d

    const/16 v3, 0x39

    if-le p1, v3, :cond_1

    goto :goto_1

    :cond_1
    if-lt p2, p0, :cond_d

    if-le p2, v3, :cond_2

    goto :goto_1

    :cond_2
    if-lt p3, p0, :cond_d

    if-le p3, v3, :cond_3

    goto :goto_1

    :cond_3
    const/16 p1, 0x32

    if-ne p4, p0, :cond_5

    if-lt p5, v1, :cond_4

    if-le p5, v3, :cond_6

    :cond_4
    return v0

    :cond_5
    if-ne p4, v1, :cond_d

    if-eq p5, p0, :cond_6

    if-eq p5, v1, :cond_6

    if-eq p5, p1, :cond_6

    return v0

    :cond_6
    if-ne p6, p0, :cond_8

    if-lt p7, v1, :cond_7

    if-le p7, v3, :cond_c

    :cond_7
    return v0

    :cond_8
    if-eq p6, v1, :cond_b

    if-ne p6, p1, :cond_9

    goto :goto_0

    :cond_9
    if-ne p6, v2, :cond_a

    if-eq p7, p0, :cond_c

    if-eq p7, v1, :cond_c

    :cond_a
    return v0

    :cond_b
    :goto_0
    if-lt p7, p0, :cond_d

    if-le p7, v3, :cond_c

    goto :goto_1

    :cond_c
    const/4 p0, 0x1

    return p0

    :cond_d
    :goto_1
    return v0
.end method

.method public static checkTime(CCCCCC)Z
    .locals 4

    const/16 v0, 0x39

    const/4 v1, 0x0

    const/16 v2, 0x30

    if-ne p0, v2, :cond_1

    if-lt p1, v2, :cond_0

    if-le p1, v0, :cond_4

    :cond_0
    return v1

    :cond_1
    const/16 v3, 0x31

    if-ne p0, v3, :cond_3

    if-lt p1, v2, :cond_2

    if-le p1, v0, :cond_4

    :cond_2
    return v1

    :cond_3
    const/16 v3, 0x32

    if-ne p0, v3, :cond_b

    if-lt p1, v2, :cond_b

    const/16 p0, 0x34

    if-le p1, p0, :cond_4

    goto :goto_0

    :cond_4
    const/16 p0, 0x36

    const/16 p1, 0x35

    if-lt p2, v2, :cond_6

    if-gt p2, p1, :cond_6

    if-lt p3, v2, :cond_5

    if-le p3, v0, :cond_7

    :cond_5
    return v1

    :cond_6
    if-ne p2, p0, :cond_b

    if-eq p3, v2, :cond_7

    return v1

    :cond_7
    if-lt p4, v2, :cond_9

    if-gt p4, p1, :cond_9

    if-lt p5, v2, :cond_8

    if-le p5, v0, :cond_a

    :cond_8
    return v1

    :cond_9
    if-ne p4, p0, :cond_b

    if-eq p5, v2, :cond_a

    return v1

    :cond_a
    const/4 p0, 0x1

    return p0

    :cond_b
    :goto_0
    return v1
.end method

.method public static final decodeFast(Ljava/lang/String;II)[B
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-array v0, v2, [B

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    add-int v3, p1, v1

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    sub-int/2addr v3, v4

    .line 15
    move/from16 v5, p1

    .line 16
    .line 17
    :goto_0
    if-ge v5, v3, :cond_1

    .line 18
    .line 19
    sget-object v6, Lcom/alibaba/fastjson/parser/JSONLexer;->IA:[I

    .line 20
    .line 21
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    aget v6, v6, v7

    .line 26
    .line 27
    if-gez v6, :cond_1

    .line 28
    .line 29
    add-int/lit8 v5, v5, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    if-lez v3, :cond_2

    .line 33
    .line 34
    sget-object v6, Lcom/alibaba/fastjson/parser/JSONLexer;->IA:[I

    .line 35
    .line 36
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    aget v6, v6, v7

    .line 41
    .line 42
    if-gez v6, :cond_2

    .line 43
    .line 44
    add-int/lit8 v3, v3, -0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    const/16 v7, 0x3d

    .line 52
    .line 53
    if-ne v6, v7, :cond_4

    .line 54
    .line 55
    add-int/lit8 v6, v3, -0x1

    .line 56
    .line 57
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-ne v6, v7, :cond_3

    .line 62
    .line 63
    const/4 v6, 0x2

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    const/4 v6, 0x1

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/4 v6, 0x0

    .line 68
    :goto_2
    sub-int v7, v3, v5

    .line 69
    .line 70
    add-int/2addr v7, v4

    .line 71
    const/16 v8, 0x4c

    .line 72
    .line 73
    if-le v1, v8, :cond_6

    .line 74
    .line 75
    invoke-virtual {v0, v8}, Ljava/lang/String;->charAt(I)C

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    const/16 v8, 0xd

    .line 80
    .line 81
    if-ne v1, v8, :cond_5

    .line 82
    .line 83
    div-int/lit8 v1, v7, 0x4e

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_5
    const/4 v1, 0x0

    .line 87
    :goto_3
    shl-int/2addr v1, v4

    .line 88
    goto :goto_4

    .line 89
    :cond_6
    const/4 v1, 0x0

    .line 90
    :goto_4
    sub-int/2addr v7, v1

    .line 91
    mul-int/lit8 v7, v7, 0x6

    .line 92
    .line 93
    shr-int/lit8 v7, v7, 0x3

    .line 94
    .line 95
    sub-int/2addr v7, v6

    .line 96
    new-array v8, v7, [B

    .line 97
    .line 98
    div-int/lit8 v9, v7, 0x3

    .line 99
    .line 100
    mul-int/lit8 v9, v9, 0x3

    .line 101
    .line 102
    const/4 v10, 0x0

    .line 103
    const/4 v11, 0x0

    .line 104
    :goto_5
    if-ge v10, v9, :cond_8

    .line 105
    .line 106
    sget-object v12, Lcom/alibaba/fastjson/parser/JSONLexer;->IA:[I

    .line 107
    .line 108
    add-int/lit8 v13, v5, 0x1

    .line 109
    .line 110
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 111
    .line 112
    .line 113
    move-result v14

    .line 114
    aget v14, v12, v14

    .line 115
    .line 116
    shl-int/lit8 v14, v14, 0x12

    .line 117
    .line 118
    add-int/lit8 v15, v5, 0x2

    .line 119
    .line 120
    invoke-virtual {v0, v13}, Ljava/lang/String;->charAt(I)C

    .line 121
    .line 122
    .line 123
    move-result v13

    .line 124
    aget v13, v12, v13

    .line 125
    .line 126
    shl-int/lit8 v13, v13, 0xc

    .line 127
    .line 128
    or-int/2addr v13, v14

    .line 129
    add-int/lit8 v14, v5, 0x3

    .line 130
    .line 131
    invoke-virtual {v0, v15}, Ljava/lang/String;->charAt(I)C

    .line 132
    .line 133
    .line 134
    move-result v15

    .line 135
    aget v15, v12, v15

    .line 136
    .line 137
    shl-int/lit8 v15, v15, 0x6

    .line 138
    .line 139
    or-int/2addr v13, v15

    .line 140
    add-int/lit8 v15, v5, 0x4

    .line 141
    .line 142
    invoke-virtual {v0, v14}, Ljava/lang/String;->charAt(I)C

    .line 143
    .line 144
    .line 145
    move-result v14

    .line 146
    aget v12, v12, v14

    .line 147
    .line 148
    or-int/2addr v12, v13

    .line 149
    add-int/lit8 v13, v10, 0x1

    .line 150
    .line 151
    shr-int/lit8 v14, v12, 0x10

    .line 152
    .line 153
    int-to-byte v14, v14

    .line 154
    aput-byte v14, v8, v10

    .line 155
    .line 156
    add-int/lit8 v14, v10, 0x2

    .line 157
    .line 158
    shr-int/lit8 v2, v12, 0x8

    .line 159
    .line 160
    int-to-byte v2, v2

    .line 161
    aput-byte v2, v8, v13

    .line 162
    .line 163
    add-int/lit8 v10, v10, 0x3

    .line 164
    .line 165
    int-to-byte v2, v12

    .line 166
    aput-byte v2, v8, v14

    .line 167
    .line 168
    if-lez v1, :cond_7

    .line 169
    .line 170
    add-int/lit8 v11, v11, 0x1

    .line 171
    .line 172
    const/16 v2, 0x13

    .line 173
    .line 174
    if-ne v11, v2, :cond_7

    .line 175
    .line 176
    add-int/lit8 v5, v5, 0x6

    .line 177
    .line 178
    const/4 v11, 0x0

    .line 179
    goto :goto_6

    .line 180
    :cond_7
    move v5, v15

    .line 181
    :goto_6
    const/4 v2, 0x0

    .line 182
    goto :goto_5

    .line 183
    :cond_8
    if-ge v10, v7, :cond_a

    .line 184
    .line 185
    const/4 v2, 0x0

    .line 186
    const/16 v16, 0x0

    .line 187
    .line 188
    :goto_7
    sub-int v1, v3, v6

    .line 189
    .line 190
    if-gt v5, v1, :cond_9

    .line 191
    .line 192
    sget-object v1, Lcom/alibaba/fastjson/parser/JSONLexer;->IA:[I

    .line 193
    .line 194
    add-int/lit8 v9, v5, 0x1

    .line 195
    .line 196
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    aget v1, v1, v5

    .line 201
    .line 202
    mul-int/lit8 v5, v16, 0x6

    .line 203
    .line 204
    rsub-int/lit8 v5, v5, 0x12

    .line 205
    .line 206
    shl-int/2addr v1, v5

    .line 207
    or-int/2addr v2, v1

    .line 208
    add-int/lit8 v16, v16, 0x1

    .line 209
    .line 210
    move v5, v9

    .line 211
    goto :goto_7

    .line 212
    :cond_9
    const/16 v0, 0x10

    .line 213
    .line 214
    :goto_8
    if-ge v10, v7, :cond_a

    .line 215
    .line 216
    add-int/lit8 v1, v10, 0x1

    .line 217
    .line 218
    shr-int v3, v2, v0

    .line 219
    .line 220
    int-to-byte v3, v3

    .line 221
    aput-byte v3, v8, v10

    .line 222
    .line 223
    add-int/lit8 v0, v0, -0x8

    .line 224
    .line 225
    move v10, v1

    .line 226
    goto :goto_8

    .line 227
    :cond_a
    return-object v8
.end method

.method private matchFieldHash(J)I
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-char v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x1

    .line 7
    :goto_0
    const/16 v4, 0x22

    .line 8
    .line 9
    const/16 v7, 0x9

    .line 10
    .line 11
    const/16 v8, 0xd

    .line 12
    .line 13
    const/16 v9, 0xa

    .line 14
    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v11, -0x2

    .line 17
    const/16 v12, 0x20

    .line 18
    .line 19
    if-ne v1, v4, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/16 v4, 0x27

    .line 23
    .line 24
    if-ne v1, v4, :cond_9

    .line 25
    .line 26
    :goto_1
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 27
    .line 28
    add-int/2addr v4, v3

    .line 29
    const-wide v14, -0x340d631b7bdddcdbL    # -7.302176725335867E57

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    :goto_2
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 35
    .line 36
    if-ge v4, v13, :cond_2

    .line 37
    .line 38
    iget-object v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v13, v4}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v13

    .line 44
    if-ne v13, v1, :cond_1

    .line 45
    .line 46
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 47
    .line 48
    sub-int/2addr v4, v1

    .line 49
    sub-int/2addr v4, v3

    .line 50
    add-int/2addr v3, v4

    .line 51
    goto :goto_3

    .line 52
    :cond_1
    int-to-long v5, v13

    .line 53
    xor-long/2addr v5, v14

    .line 54
    const-wide v13, 0x100000001b3L

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    mul-long v14, v5, v13

    .line 60
    .line 61
    add-int/lit8 v4, v4, 0x1

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_2
    :goto_3
    cmp-long v1, v14, p1

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iput-wide v14, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    .line 69
    .line 70
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 71
    .line 72
    return v10

    .line 73
    :cond_3
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 74
    .line 75
    add-int/2addr v3, v2

    .line 76
    add-int/2addr v1, v3

    .line 77
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 78
    .line 79
    if-lt v1, v4, :cond_4

    .line 80
    .line 81
    const/16 v1, 0x1a

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v4, v1}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    :goto_4
    const/16 v4, 0x3a

    .line 91
    .line 92
    if-ne v1, v4, :cond_5

    .line 93
    .line 94
    add-int/2addr v3, v2

    .line 95
    return v3

    .line 96
    :cond_5
    if-gt v1, v12, :cond_8

    .line 97
    .line 98
    if-eq v1, v12, :cond_6

    .line 99
    .line 100
    if-eq v1, v9, :cond_6

    .line 101
    .line 102
    if-eq v1, v8, :cond_6

    .line 103
    .line 104
    if-eq v1, v7, :cond_6

    .line 105
    .line 106
    const/16 v4, 0xc

    .line 107
    .line 108
    if-eq v1, v4, :cond_6

    .line 109
    .line 110
    const/16 v4, 0x8

    .line 111
    .line 112
    if-ne v1, v4, :cond_8

    .line 113
    .line 114
    :cond_6
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 115
    .line 116
    add-int/lit8 v4, v3, 0x1

    .line 117
    .line 118
    add-int/2addr v1, v3

    .line 119
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 120
    .line 121
    if-lt v1, v3, :cond_7

    .line 122
    .line 123
    const/16 v1, 0x1a

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_7
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    :goto_5
    move v3, v4

    .line 133
    goto :goto_4

    .line 134
    :cond_8
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    .line 135
    .line 136
    const-string v2, "match feild error expect \':\'"

    .line 137
    .line 138
    invoke-direct {v1, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw v1

    .line 142
    :cond_9
    if-eq v1, v12, :cond_b

    .line 143
    .line 144
    if-eq v1, v9, :cond_b

    .line 145
    .line 146
    if-eq v1, v8, :cond_b

    .line 147
    .line 148
    if-eq v1, v7, :cond_b

    .line 149
    .line 150
    const/16 v4, 0xc

    .line 151
    .line 152
    if-eq v1, v4, :cond_b

    .line 153
    .line 154
    const/16 v4, 0x8

    .line 155
    .line 156
    if-ne v1, v4, :cond_a

    .line 157
    .line 158
    goto :goto_6

    .line 159
    :cond_a
    const-wide/16 v1, 0x0

    .line 160
    .line 161
    iput-wide v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    .line 162
    .line 163
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 164
    .line 165
    return v10

    .line 166
    :cond_b
    :goto_6
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 167
    .line 168
    add-int/lit8 v4, v3, 0x1

    .line 169
    .line 170
    add-int/2addr v1, v3

    .line 171
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 172
    .line 173
    if-lt v1, v3, :cond_c

    .line 174
    .line 175
    const/16 v1, 0x1a

    .line 176
    .line 177
    goto :goto_7

    .line 178
    :cond_c
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    :goto_7
    move v3, v4

    .line 185
    goto/16 :goto_0
.end method

.method private static readString([CI)Ljava/lang/String;
    .locals 17

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x4

    .line 5
    const/4 v3, 0x3

    .line 6
    const/4 v4, 0x2

    .line 7
    const/4 v5, 0x1

    .line 8
    new-array v6, v0, [C

    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v8, 0x0

    .line 12
    const/4 v9, 0x0

    .line 13
    :goto_0
    if-ge v8, v0, :cond_9

    .line 14
    .line 15
    aget-char v10, p0, v8

    .line 16
    .line 17
    const/16 v11, 0x5c

    .line 18
    .line 19
    if-eq v10, v11, :cond_0

    .line 20
    .line 21
    add-int/lit8 v11, v9, 0x1

    .line 22
    .line 23
    aput-char v10, v6, v9

    .line 24
    .line 25
    move v9, v11

    .line 26
    :goto_1
    const/4 v12, 0x5

    .line 27
    goto/16 :goto_6

    .line 28
    .line 29
    :cond_0
    add-int/lit8 v10, v8, 0x1

    .line 30
    .line 31
    aget-char v12, p0, v10

    .line 32
    .line 33
    const/16 v13, 0x22

    .line 34
    .line 35
    if-eq v12, v13, :cond_8

    .line 36
    .line 37
    const/16 v13, 0x27

    .line 38
    .line 39
    if-eq v12, v13, :cond_7

    .line 40
    .line 41
    const/16 v13, 0x46

    .line 42
    .line 43
    if-eq v12, v13, :cond_4

    .line 44
    .line 45
    if-eq v12, v11, :cond_6

    .line 46
    .line 47
    const/16 v11, 0x62

    .line 48
    .line 49
    if-eq v12, v11, :cond_5

    .line 50
    .line 51
    const/16 v11, 0x66

    .line 52
    .line 53
    if-eq v12, v11, :cond_4

    .line 54
    .line 55
    const/16 v11, 0x6e

    .line 56
    .line 57
    if-eq v12, v11, :cond_3

    .line 58
    .line 59
    const/16 v11, 0x72

    .line 60
    .line 61
    if-eq v12, v11, :cond_2

    .line 62
    .line 63
    const/16 v11, 0x78

    .line 64
    .line 65
    const/16 v13, 0x10

    .line 66
    .line 67
    if-eq v12, v11, :cond_1

    .line 68
    .line 69
    packed-switch v12, :pswitch_data_0

    .line 70
    .line 71
    .line 72
    packed-switch v12, :pswitch_data_1

    .line 73
    .line 74
    .line 75
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 76
    .line 77
    const-string v1, "unclosed.str.lit"

    .line 78
    .line 79
    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v0

    .line 83
    :pswitch_0
    add-int/lit8 v8, v9, 0x1

    .line 84
    .line 85
    const/16 v11, 0xb

    .line 86
    .line 87
    aput-char v11, v6, v9

    .line 88
    .line 89
    move v9, v8

    .line 90
    :goto_2
    move v8, v10

    .line 91
    goto :goto_1

    .line 92
    :pswitch_1
    add-int/lit8 v10, v9, 0x1

    .line 93
    .line 94
    new-instance v11, Ljava/lang/String;

    .line 95
    .line 96
    add-int/lit8 v12, v8, 0x2

    .line 97
    .line 98
    aget-char v12, p0, v12

    .line 99
    .line 100
    add-int/lit8 v14, v8, 0x3

    .line 101
    .line 102
    aget-char v14, p0, v14

    .line 103
    .line 104
    add-int/lit8 v15, v8, 0x4

    .line 105
    .line 106
    aget-char v15, p0, v15

    .line 107
    .line 108
    add-int/2addr v8, v1

    .line 109
    aget-char v16, p0, v8

    .line 110
    .line 111
    new-array v1, v2, [C

    .line 112
    .line 113
    aput-char v12, v1, v7

    .line 114
    .line 115
    aput-char v14, v1, v5

    .line 116
    .line 117
    aput-char v15, v1, v4

    .line 118
    .line 119
    aput-char v16, v1, v3

    .line 120
    .line 121
    invoke-direct {v11, v1}, Ljava/lang/String;-><init>([C)V

    .line 122
    .line 123
    .line 124
    invoke-static {v11, v13}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    int-to-char v1, v1

    .line 129
    aput-char v1, v6, v9

    .line 130
    .line 131
    move v9, v10

    .line 132
    goto :goto_1

    .line 133
    :pswitch_2
    add-int/lit8 v1, v9, 0x1

    .line 134
    .line 135
    const/16 v8, 0x9

    .line 136
    .line 137
    aput-char v8, v6, v9

    .line 138
    .line 139
    :goto_3
    move v9, v1

    .line 140
    goto :goto_2

    .line 141
    :pswitch_3
    add-int/lit8 v1, v9, 0x1

    .line 142
    .line 143
    const/4 v8, 0x7

    .line 144
    aput-char v8, v6, v9

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :pswitch_4
    add-int/lit8 v1, v9, 0x1

    .line 148
    .line 149
    const/4 v8, 0x6

    .line 150
    aput-char v8, v6, v9

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :pswitch_5
    add-int/lit8 v1, v9, 0x1

    .line 154
    .line 155
    const/4 v12, 0x5

    .line 156
    aput-char v12, v6, v9

    .line 157
    .line 158
    :goto_4
    move v9, v1

    .line 159
    move v8, v10

    .line 160
    goto/16 :goto_6

    .line 161
    .line 162
    :pswitch_6
    const/4 v12, 0x5

    .line 163
    add-int/lit8 v1, v9, 0x1

    .line 164
    .line 165
    aput-char v2, v6, v9

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :pswitch_7
    const/4 v12, 0x5

    .line 169
    add-int/lit8 v1, v9, 0x1

    .line 170
    .line 171
    aput-char v3, v6, v9

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :pswitch_8
    const/4 v12, 0x5

    .line 175
    add-int/lit8 v1, v9, 0x1

    .line 176
    .line 177
    aput-char v4, v6, v9

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :pswitch_9
    const/4 v12, 0x5

    .line 181
    add-int/lit8 v1, v9, 0x1

    .line 182
    .line 183
    aput-char v5, v6, v9

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :pswitch_a
    const/4 v12, 0x5

    .line 187
    add-int/lit8 v1, v9, 0x1

    .line 188
    .line 189
    aput-char v7, v6, v9

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :pswitch_b
    const/4 v12, 0x5

    .line 193
    add-int/lit8 v1, v9, 0x1

    .line 194
    .line 195
    const/16 v8, 0x2f

    .line 196
    .line 197
    aput-char v8, v6, v9

    .line 198
    .line 199
    goto :goto_4

    .line 200
    :cond_1
    const/4 v12, 0x5

    .line 201
    add-int/lit8 v1, v9, 0x1

    .line 202
    .line 203
    sget-object v10, Lcom/alibaba/fastjson/parser/JSONLexer;->digits:[I

    .line 204
    .line 205
    add-int/lit8 v11, v8, 0x2

    .line 206
    .line 207
    aget-char v11, p0, v11

    .line 208
    .line 209
    aget v11, v10, v11

    .line 210
    .line 211
    mul-int/lit8 v11, v11, 0x10

    .line 212
    .line 213
    add-int/2addr v8, v3

    .line 214
    aget-char v13, p0, v8

    .line 215
    .line 216
    aget v10, v10, v13

    .line 217
    .line 218
    add-int/2addr v11, v10

    .line 219
    int-to-char v10, v11

    .line 220
    aput-char v10, v6, v9

    .line 221
    .line 222
    move v9, v1

    .line 223
    goto :goto_6

    .line 224
    :cond_2
    const/4 v12, 0x5

    .line 225
    add-int/lit8 v1, v9, 0x1

    .line 226
    .line 227
    const/16 v8, 0xd

    .line 228
    .line 229
    aput-char v8, v6, v9

    .line 230
    .line 231
    goto :goto_4

    .line 232
    :cond_3
    const/4 v12, 0x5

    .line 233
    add-int/lit8 v1, v9, 0x1

    .line 234
    .line 235
    const/16 v8, 0xa

    .line 236
    .line 237
    aput-char v8, v6, v9

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_4
    const/4 v12, 0x5

    .line 241
    goto :goto_5

    .line 242
    :cond_5
    const/4 v12, 0x5

    .line 243
    add-int/lit8 v1, v9, 0x1

    .line 244
    .line 245
    const/16 v8, 0x8

    .line 246
    .line 247
    aput-char v8, v6, v9

    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_6
    const/4 v12, 0x5

    .line 251
    add-int/lit8 v1, v9, 0x1

    .line 252
    .line 253
    aput-char v11, v6, v9

    .line 254
    .line 255
    goto :goto_4

    .line 256
    :goto_5
    add-int/lit8 v1, v9, 0x1

    .line 257
    .line 258
    const/16 v8, 0xc

    .line 259
    .line 260
    aput-char v8, v6, v9

    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_7
    const/4 v12, 0x5

    .line 264
    add-int/lit8 v1, v9, 0x1

    .line 265
    .line 266
    aput-char v13, v6, v9

    .line 267
    .line 268
    goto :goto_4

    .line 269
    :cond_8
    const/4 v12, 0x5

    .line 270
    add-int/lit8 v1, v9, 0x1

    .line 271
    .line 272
    aput-char v13, v6, v9

    .line 273
    .line 274
    goto :goto_4

    .line 275
    :goto_6
    add-int/2addr v8, v5

    .line 276
    const/4 v1, 0x5

    .line 277
    goto/16 :goto_0

    .line 278
    .line 279
    :cond_9
    new-instance v0, Ljava/lang/String;

    .line 280
    .line 281
    invoke-direct {v0, v6, v7, v9}, Ljava/lang/String;-><init>([CII)V

    .line 282
    .line 283
    .line 284
    return-object v0

    .line 285
    :pswitch_data_0
    .packed-switch 0x2f
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    :pswitch_data_1
    .packed-switch 0x74
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private scanIdent()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->hasSpecial:Z

    .line 9
    .line 10
    :goto_0
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 17
    .line 18
    .line 19
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->stringVal()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "null"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    const/16 v0, 0x8

    .line 41
    .line 42
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const-string v1, "true"

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    const/4 v0, 0x6

    .line 54
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    const-string v1, "false"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    const/4 v0, 0x7

    .line 66
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const-string v1, "new"

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    const/16 v0, 0x9

    .line 78
    .line 79
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    const-string v1, "undefined"

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_5

    .line 89
    .line 90
    const/16 v0, 0x17

    .line 91
    .line 92
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_5
    const-string v1, "Set"

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_6

    .line 102
    .line 103
    const/16 v0, 0x15

    .line 104
    .line 105
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    const-string v1, "TreeSet"

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_7

    .line 115
    .line 116
    const/16 v0, 0x16

    .line 117
    .line 118
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_7
    const/16 v0, 0x12

    .line 122
    .line 123
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 124
    .line 125
    :goto_1
    return-void
.end method

.method private setCalendar(CCCCCCCC)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->timeZone:Ljava/util/TimeZone;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->locale:Ljava/util/Locale;

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;Ljava/util/Locale;)Ljava/util/Calendar;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 10
    .line 11
    add-int/lit8 p1, p1, -0x30

    .line 12
    .line 13
    mul-int/lit16 p1, p1, 0x3e8

    .line 14
    .line 15
    add-int/lit8 p2, p2, -0x30

    .line 16
    .line 17
    mul-int/lit8 p2, p2, 0x64

    .line 18
    .line 19
    add-int/2addr p1, p2

    .line 20
    add-int/lit8 p3, p3, -0x30

    .line 21
    .line 22
    mul-int/lit8 p3, p3, 0xa

    .line 23
    .line 24
    add-int/2addr p1, p3

    .line 25
    add-int/lit8 p4, p4, -0x30

    .line 26
    .line 27
    add-int/2addr p1, p4

    .line 28
    add-int/lit8 p5, p5, -0x30

    .line 29
    .line 30
    mul-int/lit8 p5, p5, 0xa

    .line 31
    .line 32
    add-int/lit8 p6, p6, -0x30

    .line 33
    .line 34
    add-int/2addr p5, p6

    .line 35
    const/4 p2, 0x1

    .line 36
    sub-int/2addr p5, p2

    .line 37
    add-int/lit8 p7, p7, -0x30

    .line 38
    .line 39
    mul-int/lit8 p7, p7, 0xa

    .line 40
    .line 41
    add-int/lit8 p8, p8, -0x30

    .line 42
    .line 43
    add-int/2addr p7, p8

    .line 44
    invoke-virtual {v0, p2, p1}, Ljava/util/Calendar;->set(II)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 48
    .line 49
    const/4 p2, 0x2

    .line 50
    invoke-virtual {p1, p2, p5}, Ljava/util/Calendar;->set(II)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 54
    .line 55
    const/4 p2, 0x5

    .line 56
    invoke-virtual {p1, p2, p7}, Ljava/util/Calendar;->set(II)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private final subString(II)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ge p2, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 8
    .line 9
    add-int v3, p1, p2

    .line 10
    .line 11
    invoke-virtual {v1, p1, v3, v0, v2}, Ljava/lang/String;->getChars(II[CI)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 17
    .line 18
    invoke-direct {p1, v0, v2, p2}, Ljava/lang/String;-><init>([CII)V

    .line 19
    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    new-array v0, p2, [C

    .line 23
    .line 24
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 25
    .line 26
    add-int/2addr p2, p1

    .line 27
    invoke-virtual {v1, p1, p2, v0, v2}, Ljava/lang/String;->getChars(II[CI)V

    .line 28
    .line 29
    .line 30
    new-instance p1, Ljava/lang/String;

    .line 31
    .line 32
    invoke-direct {p1, v0}, Ljava/lang/String;-><init>([C)V

    .line 33
    .line 34
    .line 35
    return-object p1
.end method


# virtual methods
.method public bytesValue()[B
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, 0x1

    .line 6
    .line 7
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->decodeFast(Ljava/lang/String;II)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public charAt(I)C
    .locals 1

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x1a

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    :goto_0
    return p1
.end method

.method public close()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/16 v2, 0x2004

    .line 5
    .line 6
    if-gt v1, v2, :cond_0

    .line 7
    .line 8
    sget-object v1, Lcom/alibaba/fastjson/parser/JSONLexer;->sbufLocal:Ljava/lang/ThreadLocal;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 15
    .line 16
    return-void
.end method

.method public final config(Lcom/alibaba/fastjson/parser/Feature;Z)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 4
    .line 5
    iget v1, p1, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    .line 6
    .line 7
    or-int/2addr v0, v1

    .line 8
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 12
    .line 13
    iget v1, p1, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    .line 14
    .line 15
    not-int v1, v1

    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 18
    .line 19
    :goto_0
    sget-object v0, Lcom/alibaba/fastjson/parser/Feature;->InitStringFieldAsEmpty:Lcom/alibaba/fastjson/parser/Feature;

    .line 20
    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    const-string p1, ""

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    :goto_1
    iput-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->stringDefaultValue:Ljava/lang/String;

    .line 30
    .line 31
    :cond_2
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 32
    .line 33
    sget-object p2, Lcom/alibaba/fastjson/parser/Feature;->DisableCircularReferenceDetect:Lcom/alibaba/fastjson/parser/Feature;

    .line 34
    .line 35
    iget p2, p2, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    .line 36
    .line 37
    and-int/2addr p1, p2

    .line 38
    if-eqz p1, :cond_3

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    goto :goto_2

    .line 42
    :cond_3
    const/4 p1, 0x0

    .line 43
    :goto_2
    iput-boolean p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->disableCircularReferenceDetect:Z

    .line 44
    .line 45
    return-void
.end method

.method public final decimalValue(Z)Ljava/lang/Number;
    .locals 8

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    add-int/2addr v0, v1

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    .line 2
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt v0, v2, :cond_0

    const/16 v0, 0x1a

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 3
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    :goto_0
    const/16 v2, 0x46

    if-ne v0, v2, :cond_1

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    goto/16 :goto_5

    :cond_1
    const/16 v3, 0x44

    if-ne v0, v3, :cond_2

    .line 5
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    return-object p1

    :cond_2
    if-eqz p1, :cond_3

    .line 6
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->decimalValue()Ljava/math/BigDecimal;

    move-result-object p1

    return-object p1

    .line 7
    :cond_3
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    add-int/2addr p1, v0

    sub-int/2addr p1, v1

    .line 8
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    move-result p1

    .line 9
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    const/16 v4, 0x4c

    if-eq p1, v4, :cond_4

    const/16 v4, 0x53

    if-eq p1, v4, :cond_4

    const/16 v4, 0x42

    if-eq p1, v4, :cond_4

    if-eq p1, v2, :cond_4

    if-ne p1, v3, :cond_5

    :cond_4
    add-int/lit8 v0, v0, -0x1

    .line 10
    :cond_5
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 11
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    array-length v3, v2

    const/4 v4, 0x0

    if-ge v0, v3, :cond_6

    .line 12
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    add-int v5, p1, v0

    invoke-virtual {v3, p1, v5, v2, v4}, Ljava/lang/String;->getChars(II[CI)V

    .line 13
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    goto :goto_1

    .line 14
    :cond_6
    new-array v2, v0, [C

    .line 15
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    add-int v5, p1, v0

    invoke-virtual {v3, p1, v5, v2, v4}, Ljava/lang/String;->getChars(II[CI)V

    move-object p1, v2

    :goto_1
    const/16 v2, 0x9

    if-gt v0, v2, :cond_d

    .line 16
    iget-boolean v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->exp:Z

    if-nez v2, :cond_d

    .line 17
    aget-char v2, p1, v4

    const/16 v3, 0x2d

    const/4 v5, 0x2

    if-ne v2, v3, :cond_7

    .line 18
    aget-char v2, p1, v1

    const/4 v3, 0x1

    goto :goto_2

    :cond_7
    const/16 v3, 0x2b

    if-ne v2, v3, :cond_8

    .line 19
    aget-char v2, p1, v1

    const/4 v3, 0x0

    goto :goto_2

    :cond_8
    const/4 v3, 0x0

    const/4 v5, 0x1

    :goto_2
    add-int/lit8 v2, v2, -0x30

    :goto_3
    if-ge v5, v0, :cond_b

    .line 20
    aget-char v6, p1, v5

    const/16 v7, 0x2e

    if-ne v6, v7, :cond_9

    const/4 v4, 0x1

    goto :goto_4

    :cond_9
    add-int/lit8 v6, v6, -0x30

    mul-int/lit8 v2, v2, 0xa

    add-int/2addr v2, v6

    if-eqz v4, :cond_a

    mul-int/lit8 v4, v4, 0xa

    :cond_a
    :goto_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_b
    int-to-double v0, v2

    int-to-double v4, v4

    div-double/2addr v0, v4

    if-eqz v3, :cond_c

    neg-double v0, v0

    .line 21
    :cond_c
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    return-object p1

    .line 22
    :cond_d
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, p1, v4, v0}, Ljava/lang/String;-><init>([CII)V

    .line 23
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    .line 24
    :goto_5
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final decimalValue()Ljava/math/BigDecimal;
    .locals 6

    .line 25
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    add-int/2addr v0, v1

    add-int/lit8 v0, v0, -0x1

    .line 26
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    .line 27
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    const/16 v2, 0x4c

    if-eq v0, v2, :cond_0

    const/16 v2, 0x53

    if-eq v0, v2, :cond_0

    const/16 v2, 0x42

    if-eq v0, v2, :cond_0

    const/16 v2, 0x46

    if-eq v0, v2, :cond_0

    const/16 v2, 0x44

    if-ne v0, v2, :cond_1

    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 28
    :cond_1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 29
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    array-length v3, v2

    const/4 v4, 0x0

    if-ge v1, v3, :cond_2

    .line 30
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    add-int v5, v0, v1

    invoke-virtual {v3, v0, v5, v2, v4}, Ljava/lang/String;->getChars(II[CI)V

    .line 31
    new-instance v0, Ljava/math/BigDecimal;

    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    invoke-direct {v0, v2, v4, v1}, Ljava/math/BigDecimal;-><init>([CII)V

    return-object v0

    .line 32
    :cond_2
    new-array v2, v1, [C

    .line 33
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    add-int/2addr v1, v0

    invoke-virtual {v3, v0, v1, v2, v4}, Ljava/lang/String;->getChars(II[CI)V

    .line 34
    new-instance v0, Ljava/math/BigDecimal;

    invoke-direct {v0, v2}, Ljava/math/BigDecimal;-><init>([C)V

    return-object v0
.end method

.method public info()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "pos "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", json : "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 22
    .line 23
    const/high16 v2, 0x10000

    .line 24
    .line 25
    if-ge v1, v2, :cond_0

    .line 26
    .line 27
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-virtual {v1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method

.method public final intValue()I
    .locals 10

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 2
    .line 3
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 4
    .line 5
    add-int/2addr v1, v0

    .line 6
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-lt v0, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/16 v5, 0x2d

    .line 20
    .line 21
    if-ne v2, v5, :cond_1

    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    const/high16 v2, -0x80000000

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    const v2, -0x7fffffff

    .line 30
    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    :goto_1
    const/16 v6, 0x1a

    .line 34
    .line 35
    if-ge v0, v1, :cond_3

    .line 36
    .line 37
    add-int/lit8 v4, v0, 0x1

    .line 38
    .line 39
    iget v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 40
    .line 41
    if-lt v0, v7, :cond_2

    .line 42
    .line 43
    const/16 v0, 0x1a

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    iget-object v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v7, v0}, Ljava/lang/String;->charAt(I)C

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    :goto_2
    add-int/lit8 v0, v0, -0x30

    .line 53
    .line 54
    neg-int v0, v0

    .line 55
    move v9, v4

    .line 56
    move v4, v0

    .line 57
    move v0, v9

    .line 58
    :cond_3
    :goto_3
    if-ge v0, v1, :cond_9

    .line 59
    .line 60
    add-int/lit8 v7, v0, 0x1

    .line 61
    .line 62
    iget v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 63
    .line 64
    if-lt v0, v8, :cond_4

    .line 65
    .line 66
    const/16 v0, 0x1a

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_4
    iget-object v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v8, v0}, Ljava/lang/String;->charAt(I)C

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    :goto_4
    const/16 v8, 0x4c

    .line 76
    .line 77
    if-eq v0, v8, :cond_8

    .line 78
    .line 79
    const/16 v8, 0x53

    .line 80
    .line 81
    if-eq v0, v8, :cond_8

    .line 82
    .line 83
    const/16 v8, 0x42

    .line 84
    .line 85
    if-ne v0, v8, :cond_5

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_5
    add-int/lit8 v0, v0, -0x30

    .line 89
    .line 90
    const v8, -0xccccccc

    .line 91
    .line 92
    .line 93
    if-lt v4, v8, :cond_7

    .line 94
    .line 95
    mul-int/lit8 v4, v4, 0xa

    .line 96
    .line 97
    add-int v8, v2, v0

    .line 98
    .line 99
    if-lt v4, v8, :cond_6

    .line 100
    .line 101
    sub-int/2addr v4, v0

    .line 102
    move v0, v7

    .line 103
    goto :goto_3

    .line 104
    :cond_6
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v0

    .line 114
    :cond_7
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw v0

    .line 124
    :cond_8
    :goto_5
    move v0, v7

    .line 125
    :cond_9
    if-eqz v5, :cond_b

    .line 126
    .line 127
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 128
    .line 129
    add-int/2addr v1, v3

    .line 130
    if-le v0, v1, :cond_a

    .line 131
    .line 132
    return v4

    .line 133
    :cond_a
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 134
    .line 135
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v0

    .line 143
    :cond_b
    neg-int v0, v4

    .line 144
    return v0
.end method

.method public final integerValue()Ljava/lang/Number;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/NumberFormatException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 4
    .line 5
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 6
    .line 7
    add-int/2addr v2, v1

    .line 8
    add-int/lit8 v3, v2, -0x1

    .line 9
    .line 10
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 11
    .line 12
    if-lt v3, v4, :cond_0

    .line 13
    .line 14
    const/16 v3, 0x1a

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    :goto_0
    const/16 v4, 0x53

    .line 24
    .line 25
    const/16 v6, 0x4c

    .line 26
    .line 27
    const/16 v7, 0x42

    .line 28
    .line 29
    if-eq v3, v7, :cond_3

    .line 30
    .line 31
    if-eq v3, v6, :cond_2

    .line 32
    .line 33
    if-eq v3, v4, :cond_1

    .line 34
    .line 35
    const/16 v3, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 39
    .line 40
    const/16 v3, 0x53

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    add-int/lit8 v2, v2, -0x1

    .line 44
    .line 45
    const/16 v3, 0x4c

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    add-int/lit8 v2, v2, -0x1

    .line 49
    .line 50
    const/16 v3, 0x42

    .line 51
    .line 52
    :goto_1
    iget v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 53
    .line 54
    iget v9, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 55
    .line 56
    const/4 v10, 0x1

    .line 57
    if-lt v8, v9, :cond_4

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    iget-object v9, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v9, v8}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    const/16 v9, 0x2d

    .line 67
    .line 68
    if-ne v8, v9, :cond_5

    .line 69
    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 71
    .line 72
    const-wide/high16 v8, -0x8000000000000000L

    .line 73
    .line 74
    move-wide v11, v8

    .line 75
    const/4 v8, 0x1

    .line 76
    goto :goto_3

    .line 77
    :cond_5
    :goto_2
    const/4 v8, 0x0

    .line 78
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    :goto_3
    if-ge v1, v2, :cond_7

    .line 84
    .line 85
    add-int/lit8 v9, v1, 0x1

    .line 86
    .line 87
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 88
    .line 89
    if-lt v1, v13, :cond_6

    .line 90
    .line 91
    const/16 v1, 0x1a

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_6
    iget-object v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v13, v1}, Ljava/lang/String;->charAt(I)C

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    :goto_4
    add-int/lit8 v1, v1, -0x30

    .line 101
    .line 102
    neg-int v1, v1

    .line 103
    int-to-long v13, v1

    .line 104
    move v1, v9

    .line 105
    goto :goto_5

    .line 106
    :cond_7
    const-wide/16 v13, 0x0

    .line 107
    .line 108
    :goto_5
    if-ge v1, v2, :cond_b

    .line 109
    .line 110
    add-int/lit8 v9, v1, 0x1

    .line 111
    .line 112
    iget v15, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 113
    .line 114
    if-lt v1, v15, :cond_8

    .line 115
    .line 116
    const/16 v1, 0x1a

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_8
    iget-object v15, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v15, v1}, Ljava/lang/String;->charAt(I)C

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    :goto_6
    add-int/lit8 v1, v1, -0x30

    .line 126
    .line 127
    const-wide v15, -0xcccccccccccccccL

    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    cmp-long v17, v13, v15

    .line 133
    .line 134
    if-gez v17, :cond_9

    .line 135
    .line 136
    new-instance v1, Ljava/math/BigInteger;

    .line 137
    .line 138
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-direct {v1, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    return-object v1

    .line 146
    :cond_9
    const-wide/16 v15, 0xa

    .line 147
    .line 148
    mul-long v13, v13, v15

    .line 149
    .line 150
    int-to-long v4, v1

    .line 151
    add-long v17, v11, v4

    .line 152
    .line 153
    cmp-long v1, v13, v17

    .line 154
    .line 155
    if-gez v1, :cond_a

    .line 156
    .line 157
    new-instance v1, Ljava/math/BigInteger;

    .line 158
    .line 159
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-direct {v1, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    return-object v1

    .line 167
    :cond_a
    sub-long/2addr v13, v4

    .line 168
    move v1, v9

    .line 169
    const/16 v4, 0x53

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_b
    if-eqz v8, :cond_10

    .line 173
    .line 174
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 175
    .line 176
    add-int/2addr v2, v10

    .line 177
    if-le v1, v2, :cond_f

    .line 178
    .line 179
    const-wide/32 v1, -0x80000000

    .line 180
    .line 181
    .line 182
    cmp-long v4, v13, v1

    .line 183
    .line 184
    if-ltz v4, :cond_e

    .line 185
    .line 186
    if-eq v3, v6, :cond_e

    .line 187
    .line 188
    const/16 v1, 0x53

    .line 189
    .line 190
    if-ne v3, v1, :cond_c

    .line 191
    .line 192
    long-to-int v1, v13

    .line 193
    int-to-short v1, v1

    .line 194
    invoke-static {v1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    return-object v1

    .line 199
    :cond_c
    if-ne v3, v7, :cond_d

    .line 200
    .line 201
    long-to-int v1, v13

    .line 202
    int-to-byte v1, v1

    .line 203
    invoke-static {v1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    return-object v1

    .line 208
    :cond_d
    long-to-int v1, v13

    .line 209
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    return-object v1

    .line 214
    :cond_e
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    return-object v1

    .line 219
    :cond_f
    new-instance v1, Ljava/lang/NumberFormatException;

    .line 220
    .line 221
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-direct {v1, v2}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw v1

    .line 229
    :cond_10
    neg-long v1, v13

    .line 230
    const-wide/32 v4, 0x7fffffff

    .line 231
    .line 232
    .line 233
    cmp-long v8, v1, v4

    .line 234
    .line 235
    if-gtz v8, :cond_13

    .line 236
    .line 237
    if-eq v3, v6, :cond_13

    .line 238
    .line 239
    const/16 v4, 0x53

    .line 240
    .line 241
    if-ne v3, v4, :cond_11

    .line 242
    .line 243
    long-to-int v2, v1

    .line 244
    int-to-short v1, v2

    .line 245
    invoke-static {v1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    return-object v1

    .line 250
    :cond_11
    if-ne v3, v7, :cond_12

    .line 251
    .line 252
    long-to-int v2, v1

    .line 253
    int-to-byte v1, v2

    .line 254
    invoke-static {v1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    return-object v1

    .line 259
    :cond_12
    long-to-int v2, v1

    .line 260
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    return-object v1

    .line 265
    :cond_13
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    return-object v1
.end method

.method public final isBlankInput()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    const/16 v3, 0x1a

    .line 8
    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/16 v3, 0x20

    .line 14
    .line 15
    if-gt v2, v3, :cond_2

    .line 16
    .line 17
    if-eq v2, v3, :cond_1

    .line 18
    .line 19
    const/16 v3, 0xa

    .line 20
    .line 21
    if-eq v2, v3, :cond_1

    .line 22
    .line 23
    const/16 v3, 0xd

    .line 24
    .line 25
    if-eq v2, v3, :cond_1

    .line 26
    .line 27
    const/16 v3, 0x9

    .line 28
    .line 29
    if-eq v2, v3, :cond_1

    .line 30
    .line 31
    const/16 v3, 0xc

    .line 32
    .line 33
    if-eq v2, v3, :cond_1

    .line 34
    .line 35
    const/16 v3, 0x8

    .line 36
    .line 37
    if-ne v2, v3, :cond_2

    .line 38
    .line 39
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return v0
.end method

.method public final isEnabled(Lcom/alibaba/fastjson/parser/Feature;)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 2
    .line 3
    iget p1, p1, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    .line 4
    .line 5
    and-int/2addr p1, v0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public final longValue()J
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/NumberFormatException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 2
    .line 3
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 4
    .line 5
    add-int/2addr v1, v0

    .line 6
    invoke-virtual {p0, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/16 v3, 0x2d

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    const-wide/high16 v2, -0x8000000000000000L

    .line 18
    .line 19
    move-wide v5, v2

    .line 20
    const/4 v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x0

    .line 23
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    :goto_0
    if-ge v0, v1, :cond_1

    .line 29
    .line 30
    add-int/lit8 v3, v0, 0x1

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    add-int/lit8 v0, v0, -0x30

    .line 37
    .line 38
    neg-int v0, v0

    .line 39
    int-to-long v7, v0

    .line 40
    :goto_1
    move v0, v3

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    const-wide/16 v7, 0x0

    .line 43
    .line 44
    :goto_2
    if-ge v0, v1, :cond_7

    .line 45
    .line 46
    add-int/lit8 v3, v0, 0x1

    .line 47
    .line 48
    iget v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 49
    .line 50
    if-lt v0, v9, :cond_2

    .line 51
    .line 52
    const/16 v0, 0x1a

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_2
    iget-object v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v9, v0}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    :goto_3
    const/16 v9, 0x4c

    .line 62
    .line 63
    if-eq v0, v9, :cond_6

    .line 64
    .line 65
    const/16 v9, 0x53

    .line 66
    .line 67
    if-eq v0, v9, :cond_6

    .line 68
    .line 69
    const/16 v9, 0x42

    .line 70
    .line 71
    if-ne v0, v9, :cond_3

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_3
    add-int/lit8 v0, v0, -0x30

    .line 75
    .line 76
    const-wide v9, -0xcccccccccccccccL

    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    cmp-long v11, v7, v9

    .line 82
    .line 83
    if-ltz v11, :cond_5

    .line 84
    .line 85
    const-wide/16 v9, 0xa

    .line 86
    .line 87
    mul-long v7, v7, v9

    .line 88
    .line 89
    int-to-long v9, v0

    .line 90
    add-long v11, v5, v9

    .line 91
    .line 92
    cmp-long v0, v7, v11

    .line 93
    .line 94
    if-ltz v0, :cond_4

    .line 95
    .line 96
    sub-long/2addr v7, v9

    .line 97
    goto :goto_1

    .line 98
    :cond_4
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v0

    .line 108
    :cond_5
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :cond_6
    :goto_4
    move v0, v3

    .line 119
    :cond_7
    if-eqz v2, :cond_9

    .line 120
    .line 121
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 122
    .line 123
    add-int/2addr v1, v4

    .line 124
    if-le v0, v1, :cond_8

    .line 125
    .line 126
    return-wide v7

    .line 127
    :cond_8
    new-instance v0, Ljava/lang/NumberFormatException;

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->numberString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-direct {v0, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw v0

    .line 137
    :cond_9
    neg-long v0, v7

    .line 138
    return-wide v0
.end method

.method public matchField(J)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-char v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 4
    .line 5
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    add-int/2addr v2, v3

    .line 9
    const/4 v4, 0x1

    .line 10
    :goto_0
    const/16 v5, 0x22

    .line 11
    .line 12
    const/16 v9, 0xa

    .line 13
    .line 14
    const/4 v10, 0x0

    .line 15
    const/4 v11, -0x2

    .line 16
    const/16 v12, 0xc

    .line 17
    .line 18
    const/16 v13, 0x20

    .line 19
    .line 20
    if-ne v1, v5, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/16 v5, 0x27

    .line 24
    .line 25
    if-ne v1, v5, :cond_f

    .line 26
    .line 27
    :goto_1
    const-wide v15, -0x340d631b7bdddcdbL    # -7.302176725335867E57

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    move v5, v2

    .line 33
    move-wide v14, v15

    .line 34
    :goto_2
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 35
    .line 36
    if-ge v5, v6, :cond_2

    .line 37
    .line 38
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v6, v5}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-ne v6, v1, :cond_1

    .line 45
    .line 46
    sub-int/2addr v5, v2

    .line 47
    add-int/2addr v5, v3

    .line 48
    add-int/2addr v4, v5

    .line 49
    goto :goto_3

    .line 50
    :cond_1
    int-to-long v7, v6

    .line 51
    xor-long v6, v14, v7

    .line 52
    .line 53
    const-wide v14, 0x100000001b3L

    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    mul-long v14, v14, v6

    .line 59
    .line 60
    add-int/lit8 v5, v5, 0x1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    :goto_3
    cmp-long v1, v14, p1

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 68
    .line 69
    iput-wide v14, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    .line 70
    .line 71
    return v10

    .line 72
    :cond_3
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 73
    .line 74
    add-int/lit8 v2, v4, 0x1

    .line 75
    .line 76
    add-int/2addr v1, v4

    .line 77
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 78
    .line 79
    if-lt v1, v4, :cond_4

    .line 80
    .line 81
    const/16 v1, 0x1a

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v4, v1}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    :goto_4
    const/16 v4, 0x3a

    .line 91
    .line 92
    if-ne v1, v4, :cond_b

    .line 93
    .line 94
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 95
    .line 96
    add-int/2addr v1, v2

    .line 97
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 98
    .line 99
    if-lt v1, v2, :cond_5

    .line 100
    .line 101
    const/16 v2, 0x1a

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_5
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    :goto_5
    const/16 v4, 0x7b

    .line 111
    .line 112
    if-ne v2, v4, :cond_7

    .line 113
    .line 114
    add-int/2addr v1, v3

    .line 115
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 116
    .line 117
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 118
    .line 119
    if-lt v1, v2, :cond_6

    .line 120
    .line 121
    const/16 v14, 0x1a

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_6
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 127
    .line 128
    .line 129
    move-result v14

    .line 130
    :goto_6
    iput-char v14, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 131
    .line 132
    iput v12, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_7
    const/16 v4, 0x5b

    .line 136
    .line 137
    if-ne v2, v4, :cond_9

    .line 138
    .line 139
    add-int/2addr v1, v3

    .line 140
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 141
    .line 142
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 143
    .line 144
    if-lt v1, v2, :cond_8

    .line 145
    .line 146
    const/16 v14, 0x1a

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_8
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 152
    .line 153
    .line 154
    move-result v14

    .line 155
    :goto_7
    iput-char v14, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 156
    .line 157
    const/16 v1, 0xe

    .line 158
    .line 159
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :cond_9
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 163
    .line 164
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 165
    .line 166
    if-lt v1, v2, :cond_a

    .line 167
    .line 168
    const/16 v14, 0x1a

    .line 169
    .line 170
    goto :goto_8

    .line 171
    :cond_a
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 174
    .line 175
    .line 176
    move-result v14

    .line 177
    :goto_8
    iput-char v14, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 178
    .line 179
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 180
    .line 181
    .line 182
    :goto_9
    return v3

    .line 183
    :cond_b
    if-gt v1, v13, :cond_e

    .line 184
    .line 185
    if-eq v1, v13, :cond_c

    .line 186
    .line 187
    if-eq v1, v9, :cond_c

    .line 188
    .line 189
    const/16 v4, 0xd

    .line 190
    .line 191
    if-eq v1, v4, :cond_c

    .line 192
    .line 193
    const/16 v4, 0x9

    .line 194
    .line 195
    if-eq v1, v4, :cond_c

    .line 196
    .line 197
    if-eq v1, v12, :cond_c

    .line 198
    .line 199
    const/16 v4, 0x8

    .line 200
    .line 201
    if-ne v1, v4, :cond_e

    .line 202
    .line 203
    :cond_c
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 204
    .line 205
    add-int/lit8 v4, v2, 0x1

    .line 206
    .line 207
    add-int/2addr v1, v2

    .line 208
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 209
    .line 210
    if-lt v1, v2, :cond_d

    .line 211
    .line 212
    const/16 v1, 0x1a

    .line 213
    .line 214
    goto :goto_a

    .line 215
    :cond_d
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    :goto_a
    move v2, v4

    .line 222
    goto/16 :goto_4

    .line 223
    .line 224
    :cond_e
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    .line 225
    .line 226
    const-string v2, "match feild error expect \':\'"

    .line 227
    .line 228
    invoke-direct {v1, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw v1

    .line 232
    :cond_f
    if-gt v1, v13, :cond_12

    .line 233
    .line 234
    if-eq v1, v13, :cond_10

    .line 235
    .line 236
    if-eq v1, v9, :cond_10

    .line 237
    .line 238
    const/16 v5, 0xd

    .line 239
    .line 240
    if-eq v1, v5, :cond_10

    .line 241
    .line 242
    const/16 v5, 0x9

    .line 243
    .line 244
    if-eq v1, v5, :cond_10

    .line 245
    .line 246
    if-eq v1, v12, :cond_10

    .line 247
    .line 248
    const/16 v5, 0x8

    .line 249
    .line 250
    if-ne v1, v5, :cond_12

    .line 251
    .line 252
    :cond_10
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 253
    .line 254
    add-int/lit8 v5, v4, 0x1

    .line 255
    .line 256
    add-int/2addr v1, v4

    .line 257
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 258
    .line 259
    if-lt v1, v4, :cond_11

    .line 260
    .line 261
    const/16 v1, 0x1a

    .line 262
    .line 263
    goto :goto_b

    .line 264
    :cond_11
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 265
    .line 266
    invoke-virtual {v4, v1}, Ljava/lang/String;->charAt(I)C

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    :goto_b
    move v4, v5

    .line 271
    goto/16 :goto_0

    .line 272
    .line 273
    :cond_12
    const-wide/16 v1, 0x0

    .line 274
    .line 275
    iput-wide v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    .line 276
    .line 277
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 278
    .line 279
    return v10
.end method

.method public next()C
    .locals 2

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 6
    .line 7
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    const/16 v0, 0x1a

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 21
    .line 22
    return v0
.end method

.method public final nextIdent()V
    .locals 2

    .line 1
    :goto_0
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    if-gt v0, v1, :cond_1

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/16 v1, 0xa

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const/16 v1, 0xd

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    const/16 v1, 0x9

    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    const/16 v1, 0xc

    .line 22
    .line 23
    if-eq v0, v1, :cond_0

    .line 24
    .line 25
    const/16 v1, 0x8

    .line 26
    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/16 v1, 0x5f

    .line 34
    .line 35
    if-eq v0, v1, :cond_3

    .line 36
    .line 37
    invoke-static {v0}, Ljava/lang/Character;->isLetter(C)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    :goto_1
    invoke-direct {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanIdent()V

    .line 49
    .line 50
    .line 51
    :goto_2
    return-void
.end method

.method public final nextToken()V
    .locals 16

    move-object/from16 v0, p0

    const/4 v1, 0x0

    .line 1
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 2
    :goto_0
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->pos:I

    .line 3
    iget-char v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    const/16 v4, 0x2f

    if-ne v3, v4, :cond_0

    .line 4
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->skipComment()V

    goto :goto_0

    :cond_0
    const/16 v4, 0x22

    if-ne v3, v4, :cond_1

    .line 5
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanString()V

    return-void

    :cond_1
    const/16 v4, 0x30

    if-lt v3, v4, :cond_2

    const/16 v4, 0x39

    if-le v3, v4, :cond_3

    :cond_2
    const/16 v4, 0x2d

    if-ne v3, v4, :cond_4

    .line 6
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanNumber()V

    return-void

    :cond_4
    const/16 v4, 0x2c

    if-ne v3, v4, :cond_5

    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    const/16 v1, 0x10

    .line 8
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    :cond_5
    const/16 v5, 0xc

    if-eq v3, v5, :cond_1f

    const/16 v6, 0xd

    if-eq v3, v6, :cond_1f

    const/16 v7, 0x20

    if-eq v3, v7, :cond_1f

    const/16 v8, 0x3a

    if-eq v3, v8, :cond_1e

    const/16 v9, 0x5b

    const/4 v10, 0x1

    const/16 v11, 0x1a

    if-eq v3, v9, :cond_1c

    const/16 v9, 0x5d

    if-eq v3, v9, :cond_1b

    const/16 v12, 0x66

    const/16 v13, 0x8

    const/16 v14, 0x9

    const/16 v15, 0xa

    const/16 v1, 0x7d

    if-eq v3, v12, :cond_18

    const/16 v12, 0x6e

    if-eq v3, v12, :cond_13

    const/16 v12, 0x7b

    if-eq v3, v12, :cond_11

    if-eq v3, v1, :cond_f

    const/16 v12, 0x53

    if-eq v3, v12, :cond_e

    const/16 v12, 0x54

    if-eq v3, v12, :cond_e

    const/16 v12, 0x74

    if-eq v3, v12, :cond_b

    const/16 v1, 0x75

    if-eq v3, v1, :cond_e

    packed-switch v3, :pswitch_data_0

    packed-switch v3, :pswitch_data_1

    .line 9
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-eq v2, v1, :cond_9

    if-ne v3, v11, :cond_6

    add-int/lit8 v2, v2, 0x1

    if-ne v2, v1, :cond_6

    goto :goto_2

    :cond_6
    const/16 v1, 0x1f

    if-le v3, v1, :cond_8

    const/16 v1, 0x7f

    if-ne v3, v1, :cond_7

    goto :goto_1

    .line 10
    :cond_7
    iput v10, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 11
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    goto :goto_3

    .line 12
    :cond_8
    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    goto/16 :goto_8

    .line 13
    :cond_9
    :goto_2
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/16 v2, 0x14

    if-eq v1, v2, :cond_a

    .line 14
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 15
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->eofPos:I

    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->pos:I

    :goto_3
    return-void

    .line 16
    :cond_a
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    const-string v2, "EOF error"

    invoke-direct {v1, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 17
    :pswitch_0
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    const/16 v1, 0xb

    .line 18
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 19
    :pswitch_1
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 20
    iput v15, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 21
    :pswitch_2
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanString()V

    return-void

    .line 22
    :cond_b
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    const-string v10, "true"

    invoke-virtual {v3, v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 23
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v2, v2, 0x4

    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 24
    invoke-virtual {v0, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    iput-char v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-eq v2, v7, :cond_c

    if-eq v2, v4, :cond_c

    if-eq v2, v1, :cond_c

    if-eq v2, v9, :cond_c

    if-eq v2, v15, :cond_c

    if-eq v2, v6, :cond_c

    if-eq v2, v14, :cond_c

    if-eq v2, v11, :cond_c

    if-eq v2, v5, :cond_c

    if-eq v2, v13, :cond_c

    if-ne v2, v8, :cond_d

    :cond_c
    const/4 v1, 0x6

    .line 25
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 26
    :cond_d
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    const-string v2, "scan true error"

    invoke-direct {v1, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 27
    :cond_e
    invoke-direct/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanIdent()V

    return-void

    :cond_f
    add-int/2addr v2, v10

    .line 28
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 29
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt v2, v1, :cond_10

    goto :goto_4

    :cond_10
    iget-object v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v11

    :goto_4
    iput-char v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 31
    iput v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    :cond_11
    add-int/2addr v2, v10

    .line 32
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 33
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt v2, v1, :cond_12

    goto :goto_5

    :cond_12
    iget-object v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v11

    :goto_5
    iput-char v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 35
    iput v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 36
    :cond_13
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    const-string v8, "null"

    invoke-virtual {v3, v8, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_14

    .line 37
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v2, v2, 0x4

    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/16 v2, 0x8

    goto :goto_6

    .line 38
    :cond_14
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    const-string v3, "new"

    iget v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    invoke-virtual {v2, v3, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_15

    .line 39
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v2, v2, 0x3

    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/16 v2, 0x9

    goto :goto_6

    :cond_15
    const/4 v2, 0x0

    :goto_6
    if-eqz v2, :cond_17

    .line 40
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    invoke-virtual {v0, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v3

    iput-char v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-eq v3, v7, :cond_16

    if-eq v3, v4, :cond_16

    if-eq v3, v1, :cond_16

    if-eq v3, v9, :cond_16

    if-eq v3, v15, :cond_16

    if-eq v3, v6, :cond_16

    if-eq v3, v14, :cond_16

    if-eq v3, v11, :cond_16

    if-eq v3, v5, :cond_16

    if-ne v3, v13, :cond_17

    .line 41
    :cond_16
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 42
    :cond_17
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    const-string v2, "scan null/new error"

    invoke-direct {v1, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 43
    :cond_18
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    const-string v10, "false"

    invoke-virtual {v3, v10, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_1a

    .line 44
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v2, v2, 0x5

    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 45
    invoke-virtual {v0, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    iput-char v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-eq v2, v7, :cond_19

    if-eq v2, v4, :cond_19

    if-eq v2, v1, :cond_19

    if-eq v2, v9, :cond_19

    if-eq v2, v15, :cond_19

    if-eq v2, v6, :cond_19

    if-eq v2, v14, :cond_19

    if-eq v2, v11, :cond_19

    if-eq v2, v5, :cond_19

    if-eq v2, v13, :cond_19

    if-ne v2, v8, :cond_1a

    :cond_19
    const/4 v1, 0x7

    .line 46
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 47
    :cond_1a
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    const-string v2, "scan false error"

    invoke-direct {v1, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 48
    :cond_1b
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    const/16 v1, 0xf

    .line 49
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    :cond_1c
    add-int/2addr v2, v10

    .line 50
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 51
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt v2, v1, :cond_1d

    goto :goto_7

    :cond_1d
    iget-object v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v11

    :goto_7
    iput-char v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    const/16 v1, 0xe

    .line 53
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 54
    :cond_1e
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    const/16 v1, 0x11

    .line 55
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 56
    :cond_1f
    :pswitch_3
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    :goto_8
    const/4 v1, 0x0

    goto/16 :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x27
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final nextToken(I)V
    .locals 10

    const/4 v0, 0x0

    .line 57
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    :goto_0
    const/4 v0, 0x2

    const/16 v1, 0x39

    const/16 v2, 0x30

    const/16 v3, 0x22

    const/16 v4, 0xd

    const/16 v5, 0xe

    const/16 v6, 0x5b

    const/16 v7, 0x7b

    const/16 v8, 0xc

    if-eq p1, v0, :cond_11

    const/4 v0, 0x4

    const/16 v9, 0x1a

    if-eq p1, v0, :cond_d

    if-eq p1, v8, :cond_9

    const/16 v0, 0x12

    if-eq p1, v0, :cond_8

    const/16 v0, 0x14

    if-eq p1, v0, :cond_7

    const/16 v1, 0xf

    const/16 v2, 0x5d

    packed-switch p1, :pswitch_data_0

    goto/16 :goto_7

    .line 58
    :pswitch_0
    iget-char v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    const/16 v5, 0x2c

    if-ne v3, v5, :cond_1

    const/16 p1, 0x10

    .line 59
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 60
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 61
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt p1, v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v9

    :goto_1
    iput-char v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    return-void

    :cond_1
    const/16 v5, 0x7d

    if-ne v3, v5, :cond_3

    .line 63
    iput v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 64
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 65
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt p1, v0, :cond_2

    goto :goto_2

    :cond_2
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 66
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v9

    :goto_2
    iput-char v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    return-void

    :cond_3
    if-ne v3, v2, :cond_5

    .line 67
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 68
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 69
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt p1, v0, :cond_4

    goto :goto_3

    :cond_4
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 70
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v9

    :goto_3
    iput-char v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    return-void

    :cond_5
    if-ne v3, v9, :cond_15

    .line 71
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 72
    :pswitch_1
    iget-char v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-ne v3, v2, :cond_7

    .line 73
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 74
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    return-void

    .line 75
    :pswitch_2
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-ne v0, v6, :cond_6

    .line 76
    iput v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 77
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    return-void

    :cond_6
    if-ne v0, v7, :cond_15

    .line 78
    iput v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 79
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    return-void

    .line 80
    :cond_7
    iget-char v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-ne v1, v9, :cond_15

    .line 81
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-void

    .line 82
    :cond_8
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextIdent()V

    return-void

    .line 83
    :cond_9
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-ne v0, v7, :cond_b

    .line 84
    iput v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 85
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 86
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt p1, v0, :cond_a

    goto :goto_4

    :cond_a
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 87
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v9

    :goto_4
    iput-char v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    return-void

    :cond_b
    if-ne v0, v6, :cond_15

    .line 88
    iput v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 89
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 90
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt p1, v0, :cond_c

    goto :goto_5

    :cond_c
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 91
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v9

    :goto_5
    iput-char v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    return-void

    .line 92
    :cond_d
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-ne v0, v3, :cond_e

    .line 93
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->pos:I

    .line 94
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanString()V

    return-void

    :cond_e
    if-lt v0, v2, :cond_f

    if-gt v0, v1, :cond_f

    .line 95
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->pos:I

    .line 96
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanNumber()V

    return-void

    :cond_f
    if-ne v0, v7, :cond_15

    .line 97
    iput v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 98
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 99
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt p1, v0, :cond_10

    goto :goto_6

    :cond_10
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 100
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v9

    :goto_6
    iput-char v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    return-void

    .line 101
    :cond_11
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    if-lt v0, v2, :cond_12

    if-gt v0, v1, :cond_12

    .line 102
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->pos:I

    .line 103
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanNumber()V

    return-void

    :cond_12
    if-ne v0, v3, :cond_13

    .line 104
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->pos:I

    .line 105
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanString()V

    return-void

    :cond_13
    if-ne v0, v6, :cond_14

    .line 106
    iput v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 107
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    return-void

    :cond_14
    if-ne v0, v7, :cond_15

    .line 108
    iput v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 109
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    return-void

    .line 110
    :cond_15
    :goto_7
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    const/16 v1, 0x20

    if-eq v0, v1, :cond_17

    const/16 v1, 0xa

    if-eq v0, v1, :cond_17

    if-eq v0, v4, :cond_17

    const/16 v1, 0x9

    if-eq v0, v1, :cond_17

    if-eq v0, v8, :cond_17

    const/16 v1, 0x8

    if-ne v0, v1, :cond_16

    goto :goto_8

    .line 111
    :cond_16
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    return-void

    .line 112
    :cond_17
    :goto_8
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    goto/16 :goto_0

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final nextTokenWithChar(C)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 3
    .line 4
    :goto_0
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 5
    .line 6
    if-ne v0, p1, :cond_1

    .line 7
    .line 8
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 9
    .line 10
    add-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 13
    .line 14
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 15
    .line 16
    if-lt p1, v0, :cond_0

    .line 17
    .line 18
    const/16 p1, 0x1a

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    :goto_1
    iput-char p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    const/16 v1, 0x20

    .line 34
    .line 35
    if-eq v0, v1, :cond_3

    .line 36
    .line 37
    const/16 v1, 0xa

    .line 38
    .line 39
    if-eq v0, v1, :cond_3

    .line 40
    .line 41
    const/16 v1, 0xd

    .line 42
    .line 43
    if-eq v0, v1, :cond_3

    .line 44
    .line 45
    const/16 v1, 0x9

    .line 46
    .line 47
    if-eq v0, v1, :cond_3

    .line 48
    .line 49
    const/16 v1, 0xc

    .line 50
    .line 51
    if-eq v0, v1, :cond_3

    .line 52
    .line 53
    const/16 v1, 0x8

    .line 54
    .line 55
    if-ne v0, v1, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 59
    .line 60
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v2, "not match "

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string p1, " - "

    .line 74
    .line 75
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-char p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 79
    .line 80
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-direct {v0, p1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :cond_3
    :goto_2
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 92
    .line 93
    .line 94
    goto :goto_0
.end method

.method public final numberString()Ljava/lang/String;
    .locals 3

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 2
    .line 3
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 15
    .line 16
    const/16 v2, 0x4c

    .line 17
    .line 18
    if-eq v0, v2, :cond_0

    .line 19
    .line 20
    const/16 v2, 0x53

    .line 21
    .line 22
    if-eq v0, v2, :cond_0

    .line 23
    .line 24
    const/16 v2, 0x42

    .line 25
    .line 26
    if-eq v0, v2, :cond_0

    .line 27
    .line 28
    const/16 v2, 0x46

    .line 29
    .line 30
    if-eq v0, v2, :cond_0

    .line 31
    .line 32
    const/16 v2, 0x44

    .line 33
    .line 34
    if-ne v0, v2, :cond_1

    .line 35
    .line 36
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 37
    .line 38
    :cond_1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 39
    .line 40
    invoke-direct {p0, v0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method

.method public scanBoolean()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "false"

    .line 4
    .line 5
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x5

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 17
    .line 18
    const-string v2, "true"

    .line 19
    .line 20
    iget v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 21
    .line 22
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v2, 0x1

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    :goto_0
    const/4 v1, 0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 33
    .line 34
    const/16 v3, 0x31

    .line 35
    .line 36
    if-ne v0, v3, :cond_2

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/16 v3, 0x30

    .line 41
    .line 42
    if-ne v0, v3, :cond_3

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    :goto_1
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 46
    .line 47
    add-int/2addr v2, v0

    .line 48
    iput v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 55
    .line 56
    return v1

    .line 57
    :cond_3
    const/4 v0, -0x1

    .line 58
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 59
    .line 60
    return v1
.end method

.method public scanFieldBoolean(J)Z
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 12
    .line 13
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 14
    .line 15
    add-int/2addr v1, p1

    .line 16
    const-string v2, "false"

    .line 17
    .line 18
    invoke-virtual {p2, v2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    const/4 v1, 0x4

    .line 23
    const/4 v2, -0x1

    .line 24
    const/4 v3, 0x3

    .line 25
    const/4 v4, 0x1

    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    add-int/lit8 p1, p1, 0x5

    .line 29
    .line 30
    :goto_0
    const/4 p2, 0x0

    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_1
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 34
    .line 35
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 36
    .line 37
    add-int/2addr v5, p1

    .line 38
    const-string v6, "true"

    .line 39
    .line 40
    invoke-virtual {p2, v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-eqz p2, :cond_2

    .line 45
    .line 46
    add-int/2addr p1, v1

    .line 47
    :goto_1
    const/4 p2, 0x1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 50
    .line 51
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 52
    .line 53
    add-int/2addr v5, p1

    .line 54
    const-string v6, "\"false\""

    .line 55
    .line 56
    invoke-virtual {p2, v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_3

    .line 61
    .line 62
    add-int/lit8 p1, p1, 0x7

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 66
    .line 67
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 68
    .line 69
    add-int/2addr v5, p1

    .line 70
    const-string v6, "\"true\""

    .line 71
    .line 72
    invoke-virtual {p2, v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_4

    .line 77
    .line 78
    add-int/lit8 p1, p1, 0x6

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_4
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 82
    .line 83
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 84
    .line 85
    add-int/2addr v5, p1

    .line 86
    invoke-virtual {p2, v5}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    const/16 v5, 0x31

    .line 91
    .line 92
    if-ne p2, v5, :cond_5

    .line 93
    .line 94
    add-int/2addr p1, v4

    .line 95
    goto :goto_1

    .line 96
    :cond_5
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 97
    .line 98
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 99
    .line 100
    add-int/2addr v5, p1

    .line 101
    invoke-virtual {p2, v5}, Ljava/lang/String;->charAt(I)C

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    const/16 v5, 0x30

    .line 106
    .line 107
    if-ne p2, v5, :cond_6

    .line 108
    .line 109
    add-int/2addr p1, v4

    .line 110
    goto :goto_0

    .line 111
    :cond_6
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 112
    .line 113
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 114
    .line 115
    add-int/2addr v5, p1

    .line 116
    const-string v6, "\"1\""

    .line 117
    .line 118
    invoke-virtual {p2, v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-eqz p2, :cond_7

    .line 123
    .line 124
    add-int/2addr p1, v3

    .line 125
    goto :goto_1

    .line 126
    :cond_7
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 127
    .line 128
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 129
    .line 130
    add-int/2addr v5, p1

    .line 131
    const-string v6, "\"0\""

    .line 132
    .line 133
    invoke-virtual {p2, v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    if-eqz p2, :cond_16

    .line 138
    .line 139
    add-int/2addr p1, v3

    .line 140
    goto :goto_0

    .line 141
    :goto_2
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 142
    .line 143
    add-int/lit8 v6, p1, 0x1

    .line 144
    .line 145
    add-int/2addr v5, p1

    .line 146
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 147
    .line 148
    const/16 v7, 0x1a

    .line 149
    .line 150
    if-lt v5, p1, :cond_8

    .line 151
    .line 152
    const/16 p1, 0x1a

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_8
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 156
    .line 157
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    :goto_3
    const/16 v5, 0x10

    .line 162
    .line 163
    const/16 v8, 0x2c

    .line 164
    .line 165
    if-ne p1, v8, :cond_a

    .line 166
    .line 167
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 168
    .line 169
    sub-int/2addr v6, v4

    .line 170
    add-int/2addr p1, v6

    .line 171
    add-int/2addr p1, v4

    .line 172
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 173
    .line 174
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 175
    .line 176
    if-lt p1, v0, :cond_9

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_9
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 180
    .line 181
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 182
    .line 183
    .line 184
    move-result v7

    .line 185
    :goto_4
    iput-char v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 186
    .line 187
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 188
    .line 189
    iput v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 190
    .line 191
    return p2

    .line 192
    :cond_a
    const/16 v9, 0xd

    .line 193
    .line 194
    const/16 v10, 0x7d

    .line 195
    .line 196
    if-eq p1, v10, :cond_d

    .line 197
    .line 198
    const/16 v11, 0x20

    .line 199
    .line 200
    if-eq p1, v11, :cond_b

    .line 201
    .line 202
    const/16 v11, 0xa

    .line 203
    .line 204
    if-eq p1, v11, :cond_b

    .line 205
    .line 206
    if-eq p1, v9, :cond_b

    .line 207
    .line 208
    const/16 v11, 0x9

    .line 209
    .line 210
    if-eq p1, v11, :cond_b

    .line 211
    .line 212
    const/16 v11, 0xc

    .line 213
    .line 214
    if-eq p1, v11, :cond_b

    .line 215
    .line 216
    const/16 v11, 0x8

    .line 217
    .line 218
    if-ne p1, v11, :cond_d

    .line 219
    .line 220
    :cond_b
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 221
    .line 222
    add-int/lit8 v5, v6, 0x1

    .line 223
    .line 224
    add-int/2addr p1, v6

    .line 225
    iget v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 226
    .line 227
    if-lt p1, v6, :cond_c

    .line 228
    .line 229
    const/16 p1, 0x1a

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_c
    iget-object v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {v6, p1}, Ljava/lang/String;->charAt(I)C

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    :goto_5
    move v6, v5

    .line 239
    goto :goto_3

    .line 240
    :cond_d
    if-ne p1, v10, :cond_15

    .line 241
    .line 242
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 243
    .line 244
    add-int/2addr p1, v6

    .line 245
    invoke-virtual {p0, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 246
    .line 247
    .line 248
    move-result p1

    .line 249
    if-ne p1, v8, :cond_f

    .line 250
    .line 251
    iput v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 252
    .line 253
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 254
    .line 255
    add-int/2addr p1, v6

    .line 256
    add-int/2addr p1, v4

    .line 257
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 258
    .line 259
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 260
    .line 261
    if-lt p1, v0, :cond_e

    .line 262
    .line 263
    goto :goto_6

    .line 264
    :cond_e
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 265
    .line 266
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 267
    .line 268
    .line 269
    move-result v7

    .line 270
    :goto_6
    iput-char v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 271
    .line 272
    goto :goto_9

    .line 273
    :cond_f
    const/16 v3, 0x5d

    .line 274
    .line 275
    if-ne p1, v3, :cond_11

    .line 276
    .line 277
    const/16 p1, 0xf

    .line 278
    .line 279
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 280
    .line 281
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 282
    .line 283
    add-int/2addr p1, v6

    .line 284
    add-int/2addr p1, v4

    .line 285
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 286
    .line 287
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 288
    .line 289
    if-lt p1, v0, :cond_10

    .line 290
    .line 291
    goto :goto_7

    .line 292
    :cond_10
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 293
    .line 294
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 295
    .line 296
    .line 297
    move-result v7

    .line 298
    :goto_7
    iput-char v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 299
    .line 300
    goto :goto_9

    .line 301
    :cond_11
    if-ne p1, v10, :cond_13

    .line 302
    .line 303
    iput v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 304
    .line 305
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 306
    .line 307
    add-int/2addr p1, v6

    .line 308
    add-int/2addr p1, v4

    .line 309
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 310
    .line 311
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 312
    .line 313
    if-lt p1, v0, :cond_12

    .line 314
    .line 315
    goto :goto_8

    .line 316
    :cond_12
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 317
    .line 318
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 319
    .line 320
    .line 321
    move-result v7

    .line 322
    :goto_8
    iput-char v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 323
    .line 324
    goto :goto_9

    .line 325
    :cond_13
    if-ne p1, v7, :cond_14

    .line 326
    .line 327
    const/16 p1, 0x14

    .line 328
    .line 329
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 330
    .line 331
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 332
    .line 333
    add-int/2addr p1, v6

    .line 334
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 335
    .line 336
    iput-char v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 337
    .line 338
    :goto_9
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 339
    .line 340
    return p2

    .line 341
    :cond_14
    iput v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 342
    .line 343
    return v0

    .line 344
    :cond_15
    iput v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 345
    .line 346
    return v0

    .line 347
    :cond_16
    iput v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 348
    .line 349
    return v0
.end method

.method public scanFieldDate(J)Ljava/util/Date;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/4 p2, 0x0

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-object p2

    .line 12
    :cond_0
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 13
    .line 14
    iget-char v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 15
    .line 16
    add-int/lit8 v3, p1, 0x1

    .line 17
    .line 18
    add-int v4, v1, p1

    .line 19
    .line 20
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 21
    .line 22
    const/16 v6, 0x1a

    .line 23
    .line 24
    if-lt v4, v5, :cond_1

    .line 25
    .line 26
    const/16 v4, 0x1a

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    :goto_0
    const/16 v5, 0x22

    .line 36
    .line 37
    const/4 v7, -0x1

    .line 38
    if-ne v4, v5, :cond_5

    .line 39
    .line 40
    iget v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 41
    .line 42
    add-int v8, v4, v3

    .line 43
    .line 44
    add-int/lit8 p1, p1, 0x2

    .line 45
    .line 46
    add-int/2addr v4, v3

    .line 47
    iget v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 48
    .line 49
    if-lt v4, v3, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    :goto_1
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 58
    .line 59
    iget v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 60
    .line 61
    add-int/2addr v4, p1

    .line 62
    invoke-virtual {v3, v5, v4}, Ljava/lang/String;->indexOf(II)I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eq v3, v7, :cond_4

    .line 67
    .line 68
    sub-int/2addr v3, v8

    .line 69
    iput v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 70
    .line 71
    invoke-virtual {p0, v0, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanISO8601DateIfMatch(ZI)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    add-int/2addr p1, v3

    .line 84
    add-int/lit8 v3, p1, 0x1

    .line 85
    .line 86
    add-int/2addr p1, v1

    .line 87
    invoke-virtual {p0, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_3
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 95
    .line 96
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 97
    .line 98
    return-object p2

    .line 99
    :cond_4
    new-instance p1, Lcom/alibaba/fastjson/JSONException;

    .line 100
    .line 101
    const-string p2, "unclosed str"

    .line 102
    .line 103
    invoke-direct {p1, p2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw p1

    .line 107
    :cond_5
    const/16 p1, 0x30

    .line 108
    .line 109
    if-lt v4, p1, :cond_16

    .line 110
    .line 111
    const/16 v0, 0x39

    .line 112
    .line 113
    if-gt v4, v0, :cond_16

    .line 114
    .line 115
    sub-int/2addr v4, p1

    .line 116
    int-to-long v8, v4

    .line 117
    :goto_2
    iget v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 118
    .line 119
    add-int/lit8 v10, v3, 0x1

    .line 120
    .line 121
    add-int/2addr v4, v3

    .line 122
    iget v11, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 123
    .line 124
    if-lt v4, v11, :cond_6

    .line 125
    .line 126
    const/16 v4, 0x1a

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    iget-object v11, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v11, v4}, Ljava/lang/String;->charAt(I)C

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    :goto_3
    if-lt v4, p1, :cond_7

    .line 136
    .line 137
    if-gt v4, v0, :cond_7

    .line 138
    .line 139
    const-wide/16 v11, 0xa

    .line 140
    .line 141
    mul-long v8, v8, v11

    .line 142
    .line 143
    add-int/lit8 v4, v4, -0x30

    .line 144
    .line 145
    int-to-long v3, v4

    .line 146
    add-long/2addr v8, v3

    .line 147
    move v3, v10

    .line 148
    goto :goto_2

    .line 149
    :cond_7
    const/16 p1, 0x2e

    .line 150
    .line 151
    if-ne v4, p1, :cond_8

    .line 152
    .line 153
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 154
    .line 155
    return-object p2

    .line 156
    :cond_8
    if-ne v4, v5, :cond_a

    .line 157
    .line 158
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 159
    .line 160
    add-int/lit8 v3, v3, 0x2

    .line 161
    .line 162
    add-int/2addr p1, v10

    .line 163
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 164
    .line 165
    if-lt p1, v0, :cond_9

    .line 166
    .line 167
    const/16 p1, 0x1a

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_9
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    goto :goto_4

    .line 177
    :cond_a
    move p1, v4

    .line 178
    move v3, v10

    .line 179
    :goto_4
    const-wide/16 v4, 0x0

    .line 180
    .line 181
    cmp-long v0, v8, v4

    .line 182
    .line 183
    if-gez v0, :cond_b

    .line 184
    .line 185
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 186
    .line 187
    return-object p2

    .line 188
    :cond_b
    new-instance v0, Ljava/util/Date;

    .line 189
    .line 190
    invoke-direct {v0, v8, v9}, Ljava/util/Date;-><init>(J)V

    .line 191
    .line 192
    .line 193
    :goto_5
    const/16 v4, 0x10

    .line 194
    .line 195
    const/16 v5, 0x2c

    .line 196
    .line 197
    if-ne p1, v5, :cond_d

    .line 198
    .line 199
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 200
    .line 201
    add-int/lit8 v3, v3, -0x1

    .line 202
    .line 203
    add-int/2addr p1, v3

    .line 204
    add-int/lit8 p1, p1, 0x1

    .line 205
    .line 206
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 207
    .line 208
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 209
    .line 210
    if-lt p1, p2, :cond_c

    .line 211
    .line 212
    goto :goto_6

    .line 213
    :cond_c
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 216
    .line 217
    .line 218
    move-result v6

    .line 219
    :goto_6
    iput-char v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 220
    .line 221
    const/4 p1, 0x3

    .line 222
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 223
    .line 224
    iput v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 225
    .line 226
    return-object v0

    .line 227
    :cond_d
    const/16 v8, 0x7d

    .line 228
    .line 229
    if-ne p1, v8, :cond_15

    .line 230
    .line 231
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 232
    .line 233
    add-int/2addr p1, v3

    .line 234
    invoke-virtual {p0, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    if-ne p1, v5, :cond_f

    .line 239
    .line 240
    iput v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 241
    .line 242
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 243
    .line 244
    add-int/2addr p1, v3

    .line 245
    add-int/lit8 p1, p1, 0x1

    .line 246
    .line 247
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 248
    .line 249
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 250
    .line 251
    if-lt p1, p2, :cond_e

    .line 252
    .line 253
    goto :goto_7

    .line 254
    :cond_e
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 257
    .line 258
    .line 259
    move-result v6

    .line 260
    :goto_7
    iput-char v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 261
    .line 262
    goto :goto_a

    .line 263
    :cond_f
    const/16 v4, 0x5d

    .line 264
    .line 265
    if-ne p1, v4, :cond_11

    .line 266
    .line 267
    const/16 p1, 0xf

    .line 268
    .line 269
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 270
    .line 271
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 272
    .line 273
    add-int/2addr p1, v3

    .line 274
    add-int/lit8 p1, p1, 0x1

    .line 275
    .line 276
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 277
    .line 278
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 279
    .line 280
    if-lt p1, p2, :cond_10

    .line 281
    .line 282
    goto :goto_8

    .line 283
    :cond_10
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 286
    .line 287
    .line 288
    move-result v6

    .line 289
    :goto_8
    iput-char v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 290
    .line 291
    goto :goto_a

    .line 292
    :cond_11
    if-ne p1, v8, :cond_13

    .line 293
    .line 294
    const/16 p1, 0xd

    .line 295
    .line 296
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 297
    .line 298
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 299
    .line 300
    add-int/2addr p1, v3

    .line 301
    add-int/lit8 p1, p1, 0x1

    .line 302
    .line 303
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 304
    .line 305
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 306
    .line 307
    if-lt p1, p2, :cond_12

    .line 308
    .line 309
    goto :goto_9

    .line 310
    :cond_12
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 311
    .line 312
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 313
    .line 314
    .line 315
    move-result v6

    .line 316
    :goto_9
    iput-char v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 317
    .line 318
    goto :goto_a

    .line 319
    :cond_13
    if-ne p1, v6, :cond_14

    .line 320
    .line 321
    const/16 p1, 0x14

    .line 322
    .line 323
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 324
    .line 325
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 326
    .line 327
    add-int/2addr p1, v3

    .line 328
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 329
    .line 330
    iput-char v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 331
    .line 332
    :goto_a
    const/4 p1, 0x4

    .line 333
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 334
    .line 335
    return-object v0

    .line 336
    :cond_14
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 337
    .line 338
    iput-char v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 339
    .line 340
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 341
    .line 342
    return-object p2

    .line 343
    :cond_15
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 344
    .line 345
    iput-char v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 346
    .line 347
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 348
    .line 349
    return-object p2

    .line 350
    :cond_16
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 351
    .line 352
    return-object p2
.end method

.method public final scanFieldDouble(J)D
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 5
    .line 6
    invoke-direct/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    return-wide v3

    .line 15
    :cond_0
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 16
    .line 17
    add-int/lit8 v6, v2, 0x1

    .line 18
    .line 19
    add-int/2addr v5, v2

    .line 20
    invoke-virtual {v0, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    iget v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 25
    .line 26
    add-int v8, v7, v6

    .line 27
    .line 28
    const/4 v9, 0x1

    .line 29
    sub-int/2addr v8, v9

    .line 30
    const/16 v10, 0x2d

    .line 31
    .line 32
    if-ne v5, v10, :cond_1

    .line 33
    .line 34
    const/4 v11, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v11, 0x0

    .line 37
    :goto_0
    if-eqz v11, :cond_2

    .line 38
    .line 39
    add-int/lit8 v2, v2, 0x2

    .line 40
    .line 41
    add-int/2addr v7, v6

    .line 42
    invoke-virtual {v0, v7}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    move v6, v2

    .line 47
    :cond_2
    const/4 v2, -0x1

    .line 48
    const/16 v7, 0x30

    .line 49
    .line 50
    if-lt v5, v7, :cond_14

    .line 51
    .line 52
    const/16 v12, 0x39

    .line 53
    .line 54
    if-gt v5, v12, :cond_14

    .line 55
    .line 56
    sub-int/2addr v5, v7

    .line 57
    :goto_1
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 58
    .line 59
    add-int/lit8 v14, v6, 0x1

    .line 60
    .line 61
    add-int/2addr v13, v6

    .line 62
    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v13

    .line 66
    if-lt v13, v7, :cond_3

    .line 67
    .line 68
    if-gt v13, v12, :cond_3

    .line 69
    .line 70
    mul-int/lit8 v5, v5, 0xa

    .line 71
    .line 72
    add-int/lit8 v13, v13, -0x30

    .line 73
    .line 74
    add-int/2addr v5, v13

    .line 75
    move v6, v14

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    const/16 v15, 0x2e

    .line 78
    .line 79
    const/16 v1, 0xa

    .line 80
    .line 81
    if-ne v13, v15, :cond_6

    .line 82
    .line 83
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 84
    .line 85
    add-int/lit8 v6, v6, 0x2

    .line 86
    .line 87
    add-int/2addr v13, v14

    .line 88
    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 89
    .line 90
    .line 91
    move-result v13

    .line 92
    if-lt v13, v7, :cond_5

    .line 93
    .line 94
    if-gt v13, v12, :cond_5

    .line 95
    .line 96
    mul-int/lit8 v5, v5, 0xa

    .line 97
    .line 98
    sub-int/2addr v13, v7

    .line 99
    add-int/2addr v5, v13

    .line 100
    const/16 v13, 0xa

    .line 101
    .line 102
    :goto_2
    iget v14, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 103
    .line 104
    add-int/lit8 v15, v6, 0x1

    .line 105
    .line 106
    add-int/2addr v14, v6

    .line 107
    invoke-virtual {v0, v14}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    if-lt v6, v7, :cond_4

    .line 112
    .line 113
    if-gt v6, v12, :cond_4

    .line 114
    .line 115
    mul-int/lit8 v5, v5, 0xa

    .line 116
    .line 117
    add-int/lit8 v6, v6, -0x30

    .line 118
    .line 119
    add-int/2addr v5, v6

    .line 120
    mul-int/lit8 v13, v13, 0xa

    .line 121
    .line 122
    move v6, v15

    .line 123
    goto :goto_2

    .line 124
    :cond_4
    move v14, v15

    .line 125
    move/from16 v17, v13

    .line 126
    .line 127
    move v13, v6

    .line 128
    move/from16 v6, v17

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_5
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 132
    .line 133
    return-wide v3

    .line 134
    :cond_6
    const/4 v6, 0x1

    .line 135
    :goto_3
    const/16 v15, 0x65

    .line 136
    .line 137
    if-eq v13, v15, :cond_8

    .line 138
    .line 139
    const/16 v15, 0x45

    .line 140
    .line 141
    if-ne v13, v15, :cond_7

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_7
    const/16 v16, 0x0

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_8
    :goto_4
    const/16 v16, 0x1

    .line 148
    .line 149
    :goto_5
    if-eqz v16, :cond_b

    .line 150
    .line 151
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 152
    .line 153
    add-int/lit8 v15, v14, 0x1

    .line 154
    .line 155
    add-int/2addr v13, v14

    .line 156
    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 157
    .line 158
    .line 159
    move-result v13

    .line 160
    const/16 v3, 0x2b

    .line 161
    .line 162
    if-eq v13, v3, :cond_a

    .line 163
    .line 164
    if-ne v13, v10, :cond_9

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_9
    move v14, v15

    .line 168
    goto :goto_7

    .line 169
    :cond_a
    :goto_6
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 170
    .line 171
    add-int/lit8 v14, v14, 0x2

    .line 172
    .line 173
    add-int/2addr v3, v15

    .line 174
    invoke-virtual {v0, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    move v13, v3

    .line 179
    :goto_7
    if-lt v13, v7, :cond_b

    .line 180
    .line 181
    if-gt v13, v12, :cond_b

    .line 182
    .line 183
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 184
    .line 185
    add-int/lit8 v4, v14, 0x1

    .line 186
    .line 187
    add-int/2addr v3, v14

    .line 188
    invoke-virtual {v0, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 189
    .line 190
    .line 191
    move-result v13

    .line 192
    move v14, v4

    .line 193
    goto :goto_7

    .line 194
    :cond_b
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 195
    .line 196
    add-int/2addr v3, v14

    .line 197
    sub-int/2addr v3, v8

    .line 198
    sub-int/2addr v3, v9

    .line 199
    if-nez v16, :cond_c

    .line 200
    .line 201
    if-ge v3, v1, :cond_c

    .line 202
    .line 203
    int-to-double v3, v5

    .line 204
    int-to-double v5, v6

    .line 205
    div-double/2addr v3, v5

    .line 206
    if-eqz v11, :cond_d

    .line 207
    .line 208
    neg-double v3, v3

    .line 209
    goto :goto_8

    .line 210
    :cond_c
    invoke-direct {v0, v8, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 215
    .line 216
    .line 217
    move-result-wide v3

    .line 218
    :cond_d
    :goto_8
    const/16 v1, 0x10

    .line 219
    .line 220
    const/16 v5, 0x2c

    .line 221
    .line 222
    if-ne v13, v5, :cond_e

    .line 223
    .line 224
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 225
    .line 226
    sub-int/2addr v14, v9

    .line 227
    add-int/2addr v2, v14

    .line 228
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 229
    .line 230
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 231
    .line 232
    .line 233
    const/4 v2, 0x3

    .line 234
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 235
    .line 236
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 237
    .line 238
    return-wide v3

    .line 239
    :cond_e
    const/16 v6, 0x7d

    .line 240
    .line 241
    if-ne v13, v6, :cond_13

    .line 242
    .line 243
    iget v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 244
    .line 245
    add-int/2addr v7, v14

    .line 246
    invoke-virtual {v0, v7}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 247
    .line 248
    .line 249
    move-result v7

    .line 250
    if-ne v7, v5, :cond_f

    .line 251
    .line 252
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 253
    .line 254
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 255
    .line 256
    add-int/2addr v1, v14

    .line 257
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 258
    .line 259
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 260
    .line 261
    .line 262
    goto :goto_9

    .line 263
    :cond_f
    const/16 v1, 0x5d

    .line 264
    .line 265
    if-ne v7, v1, :cond_10

    .line 266
    .line 267
    const/16 v1, 0xf

    .line 268
    .line 269
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 270
    .line 271
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 272
    .line 273
    add-int/2addr v1, v14

    .line 274
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 275
    .line 276
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 277
    .line 278
    .line 279
    goto :goto_9

    .line 280
    :cond_10
    if-ne v7, v6, :cond_11

    .line 281
    .line 282
    const/16 v1, 0xd

    .line 283
    .line 284
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 285
    .line 286
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 287
    .line 288
    add-int/2addr v1, v14

    .line 289
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 290
    .line 291
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 292
    .line 293
    .line 294
    goto :goto_9

    .line 295
    :cond_11
    const/16 v1, 0x1a

    .line 296
    .line 297
    if-ne v7, v1, :cond_12

    .line 298
    .line 299
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 300
    .line 301
    add-int/2addr v2, v14

    .line 302
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 303
    .line 304
    const/16 v2, 0x14

    .line 305
    .line 306
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 307
    .line 308
    iput-char v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 309
    .line 310
    :goto_9
    const/4 v1, 0x4

    .line 311
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 312
    .line 313
    return-wide v3

    .line 314
    :cond_12
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 315
    .line 316
    const-wide/16 v3, 0x0

    .line 317
    .line 318
    return-wide v3

    .line 319
    :cond_13
    const-wide/16 v3, 0x0

    .line 320
    .line 321
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 322
    .line 323
    return-wide v3

    .line 324
    :cond_14
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 325
    .line 326
    return-wide v3
.end method

.method public final scanFieldDoubleArray(J)[D
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 5
    .line 6
    invoke-direct/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-object v3

    .line 14
    :cond_0
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 15
    .line 16
    add-int/lit8 v5, v2, 0x1

    .line 17
    .line 18
    add-int/2addr v4, v2

    .line 19
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 20
    .line 21
    const/4 v7, -0x1

    .line 22
    if-lt v4, v6, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/16 v6, 0x5b

    .line 32
    .line 33
    if-eq v4, v6, :cond_2

    .line 34
    .line 35
    :goto_0
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 36
    .line 37
    return-object v3

    .line 38
    :cond_2
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 39
    .line 40
    add-int/lit8 v2, v2, 0x2

    .line 41
    .line 42
    add-int/2addr v4, v5

    .line 43
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 44
    .line 45
    if-lt v4, v5, :cond_3

    .line 46
    .line 47
    const/16 v4, 0x1a

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    :goto_1
    const/16 v5, 0x10

    .line 57
    .line 58
    new-array v8, v5, [D

    .line 59
    .line 60
    const/4 v9, 0x0

    .line 61
    :goto_2
    iget v10, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 62
    .line 63
    add-int v11, v10, v2

    .line 64
    .line 65
    const/4 v12, 0x1

    .line 66
    sub-int/2addr v11, v12

    .line 67
    const/16 v13, 0x2d

    .line 68
    .line 69
    if-ne v4, v13, :cond_4

    .line 70
    .line 71
    const/4 v14, 0x1

    .line 72
    goto :goto_3

    .line 73
    :cond_4
    const/4 v14, 0x0

    .line 74
    :goto_3
    if-eqz v14, :cond_6

    .line 75
    .line 76
    add-int/lit8 v4, v2, 0x1

    .line 77
    .line 78
    add-int/2addr v10, v2

    .line 79
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 80
    .line 81
    if-lt v10, v2, :cond_5

    .line 82
    .line 83
    const/16 v2, 0x1a

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_5
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    :goto_4
    move/from16 v18, v4

    .line 93
    .line 94
    move v4, v2

    .line 95
    move/from16 v2, v18

    .line 96
    .line 97
    :cond_6
    const/16 v10, 0x30

    .line 98
    .line 99
    if-lt v4, v10, :cond_25

    .line 100
    .line 101
    const/16 v15, 0x39

    .line 102
    .line 103
    if-gt v4, v15, :cond_25

    .line 104
    .line 105
    add-int/lit8 v4, v4, -0x30

    .line 106
    .line 107
    :goto_5
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 108
    .line 109
    add-int/lit8 v16, v2, 0x1

    .line 110
    .line 111
    add-int/2addr v6, v2

    .line 112
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 113
    .line 114
    if-lt v6, v5, :cond_7

    .line 115
    .line 116
    const/16 v5, 0x1a

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_7
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    :goto_6
    if-lt v5, v10, :cond_8

    .line 126
    .line 127
    if-gt v5, v15, :cond_8

    .line 128
    .line 129
    mul-int/lit8 v4, v4, 0xa

    .line 130
    .line 131
    add-int/lit8 v5, v5, -0x30

    .line 132
    .line 133
    add-int/2addr v4, v5

    .line 134
    move/from16 v2, v16

    .line 135
    .line 136
    const/16 v5, 0x10

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_8
    const/16 v6, 0x2e

    .line 140
    .line 141
    const/16 v1, 0xa

    .line 142
    .line 143
    if-ne v5, v6, :cond_d

    .line 144
    .line 145
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 146
    .line 147
    add-int/lit8 v2, v2, 0x2

    .line 148
    .line 149
    add-int v5, v5, v16

    .line 150
    .line 151
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 152
    .line 153
    if-lt v5, v6, :cond_9

    .line 154
    .line 155
    const/16 v5, 0x1a

    .line 156
    .line 157
    goto :goto_7

    .line 158
    :cond_9
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v6, v5}, Ljava/lang/String;->charAt(I)C

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    :goto_7
    if-lt v5, v10, :cond_c

    .line 165
    .line 166
    if-gt v5, v15, :cond_c

    .line 167
    .line 168
    mul-int/lit8 v4, v4, 0xa

    .line 169
    .line 170
    add-int/lit8 v5, v5, -0x30

    .line 171
    .line 172
    add-int/2addr v4, v5

    .line 173
    const/16 v5, 0xa

    .line 174
    .line 175
    :goto_8
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 176
    .line 177
    add-int/lit8 v16, v2, 0x1

    .line 178
    .line 179
    add-int/2addr v6, v2

    .line 180
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 181
    .line 182
    if-lt v6, v2, :cond_a

    .line 183
    .line 184
    const/16 v2, 0x1a

    .line 185
    .line 186
    goto :goto_9

    .line 187
    :cond_a
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    :goto_9
    if-lt v2, v10, :cond_b

    .line 194
    .line 195
    if-gt v2, v15, :cond_b

    .line 196
    .line 197
    mul-int/lit8 v4, v4, 0xa

    .line 198
    .line 199
    add-int/lit8 v2, v2, -0x30

    .line 200
    .line 201
    add-int/2addr v4, v2

    .line 202
    mul-int/lit8 v5, v5, 0xa

    .line 203
    .line 204
    move/from16 v2, v16

    .line 205
    .line 206
    goto :goto_8

    .line 207
    :cond_b
    move/from16 v18, v5

    .line 208
    .line 209
    move v5, v2

    .line 210
    move/from16 v2, v18

    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_c
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 214
    .line 215
    return-object v3

    .line 216
    :cond_d
    const/4 v2, 0x1

    .line 217
    :goto_a
    const/16 v6, 0x65

    .line 218
    .line 219
    if-eq v5, v6, :cond_f

    .line 220
    .line 221
    const/16 v6, 0x45

    .line 222
    .line 223
    if-ne v5, v6, :cond_e

    .line 224
    .line 225
    goto :goto_b

    .line 226
    :cond_e
    const/4 v6, 0x0

    .line 227
    goto :goto_c

    .line 228
    :cond_f
    :goto_b
    const/4 v6, 0x1

    .line 229
    :goto_c
    if-eqz v6, :cond_15

    .line 230
    .line 231
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 232
    .line 233
    add-int/lit8 v17, v16, 0x1

    .line 234
    .line 235
    add-int v5, v5, v16

    .line 236
    .line 237
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 238
    .line 239
    if-lt v5, v3, :cond_10

    .line 240
    .line 241
    const/16 v3, 0x1a

    .line 242
    .line 243
    goto :goto_d

    .line 244
    :cond_10
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {v3, v5}, Ljava/lang/String;->charAt(I)C

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    :goto_d
    const/16 v5, 0x2b

    .line 251
    .line 252
    if-eq v3, v5, :cond_12

    .line 253
    .line 254
    if-ne v3, v13, :cond_11

    .line 255
    .line 256
    goto :goto_e

    .line 257
    :cond_11
    move v5, v3

    .line 258
    move/from16 v16, v17

    .line 259
    .line 260
    goto :goto_10

    .line 261
    :cond_12
    :goto_e
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 262
    .line 263
    add-int/lit8 v16, v16, 0x2

    .line 264
    .line 265
    add-int v3, v3, v17

    .line 266
    .line 267
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 268
    .line 269
    if-lt v3, v5, :cond_13

    .line 270
    .line 271
    const/16 v3, 0x1a

    .line 272
    .line 273
    goto :goto_f

    .line 274
    :cond_13
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual {v5, v3}, Ljava/lang/String;->charAt(I)C

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    :goto_f
    move v5, v3

    .line 281
    :goto_10
    if-lt v5, v10, :cond_15

    .line 282
    .line 283
    if-gt v5, v15, :cond_15

    .line 284
    .line 285
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 286
    .line 287
    add-int/lit8 v5, v16, 0x1

    .line 288
    .line 289
    add-int v3, v3, v16

    .line 290
    .line 291
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 292
    .line 293
    if-lt v3, v13, :cond_14

    .line 294
    .line 295
    const/16 v3, 0x1a

    .line 296
    .line 297
    goto :goto_11

    .line 298
    :cond_14
    iget-object v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 299
    .line 300
    invoke-virtual {v13, v3}, Ljava/lang/String;->charAt(I)C

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    :goto_11
    move/from16 v16, v5

    .line 305
    .line 306
    goto :goto_f

    .line 307
    :cond_15
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 308
    .line 309
    add-int v3, v3, v16

    .line 310
    .line 311
    sub-int/2addr v3, v11

    .line 312
    sub-int/2addr v3, v12

    .line 313
    if-nez v6, :cond_16

    .line 314
    .line 315
    if-ge v3, v1, :cond_16

    .line 316
    .line 317
    int-to-double v3, v4

    .line 318
    int-to-double v1, v2

    .line 319
    div-double/2addr v3, v1

    .line 320
    if-eqz v14, :cond_17

    .line 321
    .line 322
    neg-double v3, v3

    .line 323
    goto :goto_12

    .line 324
    :cond_16
    invoke-direct {v0, v11, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 329
    .line 330
    .line 331
    move-result-wide v3

    .line 332
    :cond_17
    :goto_12
    array-length v1, v8

    .line 333
    const/4 v2, 0x3

    .line 334
    if-lt v9, v1, :cond_18

    .line 335
    .line 336
    array-length v1, v8

    .line 337
    mul-int/lit8 v1, v1, 0x3

    .line 338
    .line 339
    div-int/lit8 v1, v1, 0x2

    .line 340
    .line 341
    new-array v1, v1, [D

    .line 342
    .line 343
    const/4 v6, 0x0

    .line 344
    invoke-static {v8, v6, v1, v6, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 345
    .line 346
    .line 347
    move-object v8, v1

    .line 348
    :cond_18
    add-int/lit8 v6, v9, 0x1

    .line 349
    .line 350
    aput-wide v3, v8, v9

    .line 351
    .line 352
    const/16 v1, 0x2c

    .line 353
    .line 354
    if-ne v5, v1, :cond_1a

    .line 355
    .line 356
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 357
    .line 358
    add-int/lit8 v2, v16, 0x1

    .line 359
    .line 360
    add-int v1, v1, v16

    .line 361
    .line 362
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 363
    .line 364
    if-lt v1, v3, :cond_19

    .line 365
    .line 366
    const/16 v1, 0x1a

    .line 367
    .line 368
    goto :goto_13

    .line 369
    :cond_19
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 370
    .line 371
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    :goto_13
    move v4, v1

    .line 376
    move/from16 v16, v2

    .line 377
    .line 378
    const/16 v1, 0x10

    .line 379
    .line 380
    const/16 v2, 0x1a

    .line 381
    .line 382
    const/4 v3, 0x0

    .line 383
    const/4 v10, 0x0

    .line 384
    goto/16 :goto_17

    .line 385
    .line 386
    :cond_1a
    const/16 v3, 0x5d

    .line 387
    .line 388
    if-ne v5, v3, :cond_24

    .line 389
    .line 390
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 391
    .line 392
    add-int/lit8 v5, v16, 0x1

    .line 393
    .line 394
    add-int v4, v4, v16

    .line 395
    .line 396
    iget v9, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 397
    .line 398
    if-lt v4, v9, :cond_1b

    .line 399
    .line 400
    const/16 v4, 0x1a

    .line 401
    .line 402
    goto :goto_14

    .line 403
    :cond_1b
    iget-object v9, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 404
    .line 405
    invoke-virtual {v9, v4}, Ljava/lang/String;->charAt(I)C

    .line 406
    .line 407
    .line 408
    move-result v4

    .line 409
    :goto_14
    array-length v9, v8

    .line 410
    if-eq v6, v9, :cond_1c

    .line 411
    .line 412
    new-array v9, v6, [D

    .line 413
    .line 414
    const/4 v10, 0x0

    .line 415
    invoke-static {v8, v10, v9, v10, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 416
    .line 417
    .line 418
    move-object v8, v9

    .line 419
    :cond_1c
    if-ne v4, v1, :cond_1d

    .line 420
    .line 421
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 422
    .line 423
    add-int v1, v1, v16

    .line 424
    .line 425
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 426
    .line 427
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 428
    .line 429
    .line 430
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 431
    .line 432
    const/16 v1, 0x10

    .line 433
    .line 434
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 435
    .line 436
    return-object v8

    .line 437
    :cond_1d
    const/16 v2, 0x7d

    .line 438
    .line 439
    if-ne v4, v2, :cond_23

    .line 440
    .line 441
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 442
    .line 443
    add-int/2addr v4, v5

    .line 444
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 445
    .line 446
    if-lt v4, v5, :cond_1e

    .line 447
    .line 448
    const/16 v4, 0x1a

    .line 449
    .line 450
    goto :goto_15

    .line 451
    :cond_1e
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 452
    .line 453
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 454
    .line 455
    .line 456
    move-result v4

    .line 457
    :goto_15
    if-ne v4, v1, :cond_1f

    .line 458
    .line 459
    const/16 v1, 0x10

    .line 460
    .line 461
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 462
    .line 463
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 464
    .line 465
    add-int/lit8 v16, v16, 0x1

    .line 466
    .line 467
    add-int v1, v1, v16

    .line 468
    .line 469
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 470
    .line 471
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 472
    .line 473
    .line 474
    goto :goto_16

    .line 475
    :cond_1f
    if-ne v4, v3, :cond_20

    .line 476
    .line 477
    const/16 v1, 0xf

    .line 478
    .line 479
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 480
    .line 481
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 482
    .line 483
    add-int/lit8 v16, v16, 0x1

    .line 484
    .line 485
    add-int v1, v1, v16

    .line 486
    .line 487
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 488
    .line 489
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 490
    .line 491
    .line 492
    goto :goto_16

    .line 493
    :cond_20
    if-ne v4, v2, :cond_21

    .line 494
    .line 495
    const/16 v1, 0xd

    .line 496
    .line 497
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 498
    .line 499
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 500
    .line 501
    add-int/lit8 v16, v16, 0x1

    .line 502
    .line 503
    add-int v1, v1, v16

    .line 504
    .line 505
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 506
    .line 507
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 508
    .line 509
    .line 510
    goto :goto_16

    .line 511
    :cond_21
    const/16 v2, 0x1a

    .line 512
    .line 513
    if-ne v4, v2, :cond_22

    .line 514
    .line 515
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 516
    .line 517
    add-int/lit8 v16, v16, 0x1

    .line 518
    .line 519
    add-int v1, v1, v16

    .line 520
    .line 521
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 522
    .line 523
    const/16 v1, 0x14

    .line 524
    .line 525
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 526
    .line 527
    iput-char v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 528
    .line 529
    :goto_16
    const/4 v1, 0x4

    .line 530
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 531
    .line 532
    return-object v8

    .line 533
    :cond_22
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 534
    .line 535
    const/4 v3, 0x0

    .line 536
    return-object v3

    .line 537
    :cond_23
    const/4 v3, 0x0

    .line 538
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 539
    .line 540
    return-object v3

    .line 541
    :cond_24
    const/16 v1, 0x10

    .line 542
    .line 543
    const/16 v2, 0x1a

    .line 544
    .line 545
    const/4 v3, 0x0

    .line 546
    const/4 v10, 0x0

    .line 547
    move v4, v5

    .line 548
    :goto_17
    move v9, v6

    .line 549
    move/from16 v2, v16

    .line 550
    .line 551
    const/4 v1, 0x0

    .line 552
    const/16 v5, 0x10

    .line 553
    .line 554
    goto/16 :goto_2

    .line 555
    .line 556
    :cond_25
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 557
    .line 558
    return-object v3
.end method

.method public final scanFieldDoubleArray2(J)[[D
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 5
    .line 6
    invoke-direct/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-object v3

    .line 14
    :cond_0
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 15
    .line 16
    add-int/lit8 v5, v2, 0x1

    .line 17
    .line 18
    add-int/2addr v4, v2

    .line 19
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 20
    .line 21
    const/4 v7, -0x1

    .line 22
    if-lt v4, v6, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/16 v6, 0x5b

    .line 32
    .line 33
    if-eq v4, v6, :cond_2

    .line 34
    .line 35
    :goto_0
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 36
    .line 37
    return-object v3

    .line 38
    :cond_2
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 39
    .line 40
    add-int/lit8 v2, v2, 0x2

    .line 41
    .line 42
    add-int/2addr v4, v5

    .line 43
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 44
    .line 45
    if-lt v4, v5, :cond_3

    .line 46
    .line 47
    const/16 v4, 0x1a

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    :goto_1
    const/16 v5, 0x10

    .line 57
    .line 58
    new-array v9, v5, [[D

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    :goto_2
    if-ne v4, v6, :cond_2c

    .line 62
    .line 63
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 64
    .line 65
    add-int/lit8 v11, v2, 0x1

    .line 66
    .line 67
    add-int/2addr v4, v2

    .line 68
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 69
    .line 70
    if-lt v4, v2, :cond_4

    .line 71
    .line 72
    const/16 v2, 0x1a

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    :goto_3
    new-array v4, v5, [D

    .line 82
    .line 83
    const/4 v12, 0x0

    .line 84
    :goto_4
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 85
    .line 86
    add-int v14, v13, v11

    .line 87
    .line 88
    const/4 v15, 0x1

    .line 89
    sub-int/2addr v14, v15

    .line 90
    const/16 v6, 0x2d

    .line 91
    .line 92
    if-ne v2, v6, :cond_5

    .line 93
    .line 94
    const/16 v16, 0x1

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_5
    const/16 v16, 0x0

    .line 98
    .line 99
    :goto_5
    if-eqz v16, :cond_7

    .line 100
    .line 101
    add-int/lit8 v2, v11, 0x1

    .line 102
    .line 103
    add-int/2addr v13, v11

    .line 104
    iget v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 105
    .line 106
    if-lt v13, v11, :cond_6

    .line 107
    .line 108
    const/16 v11, 0x1a

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_6
    iget-object v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v11, v13}, Ljava/lang/String;->charAt(I)C

    .line 114
    .line 115
    .line 116
    move-result v11

    .line 117
    :goto_6
    move/from16 v19, v11

    .line 118
    .line 119
    move v11, v2

    .line 120
    move/from16 v2, v19

    .line 121
    .line 122
    :cond_7
    const/16 v13, 0x30

    .line 123
    .line 124
    if-lt v2, v13, :cond_2b

    .line 125
    .line 126
    const/16 v8, 0x39

    .line 127
    .line 128
    if-gt v2, v8, :cond_2b

    .line 129
    .line 130
    add-int/lit8 v2, v2, -0x30

    .line 131
    .line 132
    :goto_7
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 133
    .line 134
    add-int/lit8 v17, v11, 0x1

    .line 135
    .line 136
    add-int/2addr v5, v11

    .line 137
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 138
    .line 139
    if-lt v5, v1, :cond_8

    .line 140
    .line 141
    const/16 v1, 0x1a

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_8
    iget-object v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    :goto_8
    if-lt v1, v13, :cond_9

    .line 151
    .line 152
    if-gt v1, v8, :cond_9

    .line 153
    .line 154
    mul-int/lit8 v2, v2, 0xa

    .line 155
    .line 156
    add-int/lit8 v1, v1, -0x30

    .line 157
    .line 158
    add-int/2addr v2, v1

    .line 159
    move/from16 v11, v17

    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    goto :goto_7

    .line 163
    :cond_9
    const/16 v5, 0x2e

    .line 164
    .line 165
    const/16 v15, 0xa

    .line 166
    .line 167
    if-ne v1, v5, :cond_e

    .line 168
    .line 169
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 170
    .line 171
    add-int/lit8 v11, v11, 0x2

    .line 172
    .line 173
    add-int v1, v1, v17

    .line 174
    .line 175
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 176
    .line 177
    if-lt v1, v5, :cond_a

    .line 178
    .line 179
    const/16 v1, 0x1a

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_a
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    :goto_9
    if-lt v1, v13, :cond_d

    .line 189
    .line 190
    if-gt v1, v8, :cond_d

    .line 191
    .line 192
    mul-int/lit8 v2, v2, 0xa

    .line 193
    .line 194
    add-int/lit8 v1, v1, -0x30

    .line 195
    .line 196
    add-int/2addr v2, v1

    .line 197
    const/16 v1, 0xa

    .line 198
    .line 199
    :goto_a
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 200
    .line 201
    add-int/lit8 v17, v11, 0x1

    .line 202
    .line 203
    add-int/2addr v5, v11

    .line 204
    iget v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 205
    .line 206
    if-lt v5, v11, :cond_b

    .line 207
    .line 208
    const/16 v5, 0x1a

    .line 209
    .line 210
    goto :goto_b

    .line 211
    :cond_b
    iget-object v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {v11, v5}, Ljava/lang/String;->charAt(I)C

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    :goto_b
    if-lt v5, v13, :cond_c

    .line 218
    .line 219
    if-gt v5, v8, :cond_c

    .line 220
    .line 221
    mul-int/lit8 v2, v2, 0xa

    .line 222
    .line 223
    add-int/lit8 v5, v5, -0x30

    .line 224
    .line 225
    add-int/2addr v2, v5

    .line 226
    mul-int/lit8 v1, v1, 0xa

    .line 227
    .line 228
    move/from16 v11, v17

    .line 229
    .line 230
    goto :goto_a

    .line 231
    :cond_c
    move/from16 v19, v2

    .line 232
    .line 233
    move v2, v1

    .line 234
    move v1, v5

    .line 235
    move/from16 v5, v19

    .line 236
    .line 237
    goto :goto_c

    .line 238
    :cond_d
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 239
    .line 240
    return-object v3

    .line 241
    :cond_e
    move v5, v2

    .line 242
    const/4 v2, 0x1

    .line 243
    :goto_c
    const/16 v11, 0x65

    .line 244
    .line 245
    if-eq v1, v11, :cond_10

    .line 246
    .line 247
    const/16 v11, 0x45

    .line 248
    .line 249
    if-ne v1, v11, :cond_f

    .line 250
    .line 251
    goto :goto_d

    .line 252
    :cond_f
    const/4 v11, 0x0

    .line 253
    goto :goto_e

    .line 254
    :cond_10
    :goto_d
    const/4 v11, 0x1

    .line 255
    :goto_e
    if-eqz v11, :cond_16

    .line 256
    .line 257
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 258
    .line 259
    add-int/lit8 v18, v17, 0x1

    .line 260
    .line 261
    add-int v1, v1, v17

    .line 262
    .line 263
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 264
    .line 265
    if-lt v1, v3, :cond_11

    .line 266
    .line 267
    const/16 v1, 0x1a

    .line 268
    .line 269
    goto :goto_f

    .line 270
    :cond_11
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 271
    .line 272
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    :goto_f
    const/16 v3, 0x2b

    .line 277
    .line 278
    if-eq v1, v3, :cond_13

    .line 279
    .line 280
    if-ne v1, v6, :cond_12

    .line 281
    .line 282
    goto :goto_10

    .line 283
    :cond_12
    move/from16 v17, v18

    .line 284
    .line 285
    goto :goto_11

    .line 286
    :cond_13
    :goto_10
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 287
    .line 288
    add-int/lit8 v17, v17, 0x2

    .line 289
    .line 290
    add-int v1, v1, v18

    .line 291
    .line 292
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 293
    .line 294
    if-lt v1, v3, :cond_14

    .line 295
    .line 296
    const/16 v1, 0x1a

    .line 297
    .line 298
    goto :goto_11

    .line 299
    :cond_14
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    :goto_11
    if-lt v1, v13, :cond_16

    .line 306
    .line 307
    if-gt v1, v8, :cond_16

    .line 308
    .line 309
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 310
    .line 311
    add-int/lit8 v3, v17, 0x1

    .line 312
    .line 313
    add-int v1, v1, v17

    .line 314
    .line 315
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 316
    .line 317
    if-lt v1, v6, :cond_15

    .line 318
    .line 319
    const/16 v1, 0x1a

    .line 320
    .line 321
    goto :goto_12

    .line 322
    :cond_15
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 323
    .line 324
    invoke-virtual {v6, v1}, Ljava/lang/String;->charAt(I)C

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    :goto_12
    move/from16 v17, v3

    .line 329
    .line 330
    goto :goto_11

    .line 331
    :cond_16
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 332
    .line 333
    add-int v3, v3, v17

    .line 334
    .line 335
    sub-int/2addr v3, v14

    .line 336
    const/4 v6, 0x1

    .line 337
    sub-int/2addr v3, v6

    .line 338
    if-nez v11, :cond_17

    .line 339
    .line 340
    if-ge v3, v15, :cond_17

    .line 341
    .line 342
    int-to-double v5, v5

    .line 343
    int-to-double v2, v2

    .line 344
    div-double/2addr v5, v2

    .line 345
    if-eqz v16, :cond_18

    .line 346
    .line 347
    neg-double v5, v5

    .line 348
    goto :goto_13

    .line 349
    :cond_17
    invoke-direct {v0, v14, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 354
    .line 355
    .line 356
    move-result-wide v5

    .line 357
    :cond_18
    :goto_13
    array-length v2, v4

    .line 358
    const/4 v3, 0x3

    .line 359
    if-lt v12, v2, :cond_19

    .line 360
    .line 361
    array-length v2, v4

    .line 362
    mul-int/lit8 v2, v2, 0x3

    .line 363
    .line 364
    div-int/lit8 v2, v2, 0x2

    .line 365
    .line 366
    new-array v2, v2, [D

    .line 367
    .line 368
    const/4 v8, 0x0

    .line 369
    invoke-static {v4, v8, v2, v8, v12}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 370
    .line 371
    .line 372
    move-object v4, v2

    .line 373
    :cond_19
    add-int/lit8 v2, v12, 0x1

    .line 374
    .line 375
    aput-wide v5, v4, v12

    .line 376
    .line 377
    const/16 v5, 0x2c

    .line 378
    .line 379
    if-ne v1, v5, :cond_1c

    .line 380
    .line 381
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 382
    .line 383
    add-int/lit8 v3, v17, 0x1

    .line 384
    .line 385
    add-int v1, v1, v17

    .line 386
    .line 387
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 388
    .line 389
    if-lt v1, v5, :cond_1a

    .line 390
    .line 391
    const/16 v1, 0x1a

    .line 392
    .line 393
    goto :goto_14

    .line 394
    :cond_1a
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 395
    .line 396
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    :goto_14
    move/from16 v17, v3

    .line 401
    .line 402
    :cond_1b
    const/16 v3, 0x10

    .line 403
    .line 404
    const/16 v5, 0x1a

    .line 405
    .line 406
    const/4 v6, 0x0

    .line 407
    const/4 v11, 0x0

    .line 408
    goto/16 :goto_1c

    .line 409
    .line 410
    :cond_1c
    const/16 v6, 0x5d

    .line 411
    .line 412
    if-ne v1, v6, :cond_1b

    .line 413
    .line 414
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 415
    .line 416
    add-int/lit8 v8, v17, 0x1

    .line 417
    .line 418
    add-int v1, v1, v17

    .line 419
    .line 420
    iget v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 421
    .line 422
    if-lt v1, v11, :cond_1d

    .line 423
    .line 424
    const/16 v1, 0x1a

    .line 425
    .line 426
    goto :goto_15

    .line 427
    :cond_1d
    iget-object v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 428
    .line 429
    invoke-virtual {v11, v1}, Ljava/lang/String;->charAt(I)C

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    :goto_15
    array-length v11, v4

    .line 434
    if-eq v2, v11, :cond_1e

    .line 435
    .line 436
    new-array v11, v2, [D

    .line 437
    .line 438
    const/4 v12, 0x0

    .line 439
    invoke-static {v4, v12, v11, v12, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 440
    .line 441
    .line 442
    move-object v4, v11

    .line 443
    goto :goto_16

    .line 444
    :cond_1e
    const/4 v12, 0x0

    .line 445
    :goto_16
    array-length v11, v9

    .line 446
    if-lt v10, v11, :cond_1f

    .line 447
    .line 448
    array-length v9, v9

    .line 449
    mul-int/lit8 v9, v9, 0x3

    .line 450
    .line 451
    div-int/lit8 v9, v9, 0x2

    .line 452
    .line 453
    new-array v9, v9, [[D

    .line 454
    .line 455
    invoke-static {v4, v12, v9, v12, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 456
    .line 457
    .line 458
    :cond_1f
    add-int/lit8 v2, v10, 0x1

    .line 459
    .line 460
    aput-object v4, v9, v10

    .line 461
    .line 462
    if-ne v1, v5, :cond_21

    .line 463
    .line 464
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 465
    .line 466
    add-int/lit8 v17, v17, 0x2

    .line 467
    .line 468
    add-int/2addr v1, v8

    .line 469
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 470
    .line 471
    if-lt v1, v3, :cond_20

    .line 472
    .line 473
    const/16 v1, 0x1a

    .line 474
    .line 475
    goto :goto_17

    .line 476
    :cond_20
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 477
    .line 478
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    :goto_17
    move v4, v1

    .line 483
    const/16 v3, 0x10

    .line 484
    .line 485
    const/16 v5, 0x1a

    .line 486
    .line 487
    const/4 v6, 0x0

    .line 488
    const/4 v11, 0x0

    .line 489
    goto/16 :goto_1a

    .line 490
    .line 491
    :cond_21
    if-ne v1, v6, :cond_2a

    .line 492
    .line 493
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 494
    .line 495
    add-int/lit8 v4, v17, 0x2

    .line 496
    .line 497
    add-int/2addr v1, v8

    .line 498
    iget v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 499
    .line 500
    if-lt v1, v8, :cond_22

    .line 501
    .line 502
    const/16 v1, 0x1a

    .line 503
    .line 504
    goto :goto_18

    .line 505
    :cond_22
    iget-object v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 506
    .line 507
    invoke-virtual {v8, v1}, Ljava/lang/String;->charAt(I)C

    .line 508
    .line 509
    .line 510
    move-result v1

    .line 511
    :goto_18
    array-length v8, v9

    .line 512
    if-eq v2, v8, :cond_23

    .line 513
    .line 514
    new-array v8, v2, [[D

    .line 515
    .line 516
    const/4 v11, 0x0

    .line 517
    invoke-static {v9, v11, v8, v11, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 518
    .line 519
    .line 520
    move-object v9, v8

    .line 521
    :cond_23
    if-ne v1, v5, :cond_24

    .line 522
    .line 523
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 524
    .line 525
    const/4 v2, 0x1

    .line 526
    add-int/lit8 v17, v17, 0x1

    .line 527
    .line 528
    add-int v1, v1, v17

    .line 529
    .line 530
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 531
    .line 532
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 533
    .line 534
    .line 535
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 536
    .line 537
    const/16 v3, 0x10

    .line 538
    .line 539
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 540
    .line 541
    return-object v9

    .line 542
    :cond_24
    const/16 v3, 0x10

    .line 543
    .line 544
    const/16 v2, 0x7d

    .line 545
    .line 546
    if-ne v1, v2, :cond_29

    .line 547
    .line 548
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 549
    .line 550
    add-int/2addr v1, v4

    .line 551
    invoke-virtual {v0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 552
    .line 553
    .line 554
    move-result v1

    .line 555
    if-ne v1, v5, :cond_25

    .line 556
    .line 557
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 558
    .line 559
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 560
    .line 561
    add-int/lit8 v17, v17, 0x2

    .line 562
    .line 563
    add-int v1, v1, v17

    .line 564
    .line 565
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 566
    .line 567
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 568
    .line 569
    .line 570
    goto :goto_19

    .line 571
    :cond_25
    if-ne v1, v6, :cond_26

    .line 572
    .line 573
    const/16 v1, 0xf

    .line 574
    .line 575
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 576
    .line 577
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 578
    .line 579
    add-int/lit8 v17, v17, 0x2

    .line 580
    .line 581
    add-int v1, v1, v17

    .line 582
    .line 583
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 584
    .line 585
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 586
    .line 587
    .line 588
    goto :goto_19

    .line 589
    :cond_26
    if-ne v1, v2, :cond_27

    .line 590
    .line 591
    const/16 v1, 0xd

    .line 592
    .line 593
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 594
    .line 595
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 596
    .line 597
    add-int/lit8 v17, v17, 0x2

    .line 598
    .line 599
    add-int v1, v1, v17

    .line 600
    .line 601
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 602
    .line 603
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 604
    .line 605
    .line 606
    goto :goto_19

    .line 607
    :cond_27
    const/16 v5, 0x1a

    .line 608
    .line 609
    if-ne v1, v5, :cond_28

    .line 610
    .line 611
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 612
    .line 613
    add-int/lit8 v17, v17, 0x2

    .line 614
    .line 615
    add-int v1, v1, v17

    .line 616
    .line 617
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 618
    .line 619
    const/16 v1, 0x14

    .line 620
    .line 621
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 622
    .line 623
    iput-char v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 624
    .line 625
    :goto_19
    const/4 v1, 0x4

    .line 626
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 627
    .line 628
    return-object v9

    .line 629
    :cond_28
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 630
    .line 631
    const/4 v6, 0x0

    .line 632
    return-object v6

    .line 633
    :cond_29
    const/4 v6, 0x0

    .line 634
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 635
    .line 636
    return-object v6

    .line 637
    :cond_2a
    const/16 v3, 0x10

    .line 638
    .line 639
    const/16 v5, 0x1a

    .line 640
    .line 641
    const/4 v6, 0x0

    .line 642
    const/4 v11, 0x0

    .line 643
    move v4, v1

    .line 644
    move/from16 v17, v8

    .line 645
    .line 646
    :goto_1a
    move v10, v2

    .line 647
    move-object v3, v6

    .line 648
    move/from16 v2, v17

    .line 649
    .line 650
    const/4 v1, 0x0

    .line 651
    const/16 v5, 0x10

    .line 652
    .line 653
    :goto_1b
    const/16 v6, 0x5b

    .line 654
    .line 655
    goto/16 :goto_2

    .line 656
    .line 657
    :goto_1c
    move v12, v2

    .line 658
    move-object v3, v6

    .line 659
    move/from16 v11, v17

    .line 660
    .line 661
    const/16 v5, 0x10

    .line 662
    .line 663
    const/16 v6, 0x5b

    .line 664
    .line 665
    move v2, v1

    .line 666
    const/4 v1, 0x0

    .line 667
    goto/16 :goto_4

    .line 668
    .line 669
    :cond_2b
    move-object v6, v3

    .line 670
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 671
    .line 672
    return-object v6

    .line 673
    :cond_2c
    move-object v6, v3

    .line 674
    goto :goto_1b
.end method

.method public final scanFieldFloat(J)F
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 5
    .line 6
    invoke-direct/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return v3

    .line 14
    :cond_0
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 15
    .line 16
    add-int/lit8 v5, v2, 0x1

    .line 17
    .line 18
    add-int/2addr v4, v2

    .line 19
    invoke-virtual {v0, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 24
    .line 25
    add-int v7, v6, v5

    .line 26
    .line 27
    const/4 v8, 0x1

    .line 28
    sub-int/2addr v7, v8

    .line 29
    const/16 v9, 0x2d

    .line 30
    .line 31
    if-ne v4, v9, :cond_1

    .line 32
    .line 33
    const/4 v10, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v10, 0x0

    .line 36
    :goto_0
    if-eqz v10, :cond_2

    .line 37
    .line 38
    add-int/lit8 v2, v2, 0x2

    .line 39
    .line 40
    add-int/2addr v6, v5

    .line 41
    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    move v5, v2

    .line 46
    :cond_2
    const/4 v2, -0x1

    .line 47
    const/16 v6, 0x30

    .line 48
    .line 49
    if-lt v4, v6, :cond_14

    .line 50
    .line 51
    const/16 v11, 0x39

    .line 52
    .line 53
    if-gt v4, v11, :cond_14

    .line 54
    .line 55
    sub-int/2addr v4, v6

    .line 56
    :goto_1
    iget v12, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 57
    .line 58
    add-int/lit8 v13, v5, 0x1

    .line 59
    .line 60
    add-int/2addr v12, v5

    .line 61
    invoke-virtual {v0, v12}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 62
    .line 63
    .line 64
    move-result v12

    .line 65
    if-lt v12, v6, :cond_3

    .line 66
    .line 67
    if-gt v12, v11, :cond_3

    .line 68
    .line 69
    mul-int/lit8 v4, v4, 0xa

    .line 70
    .line 71
    add-int/lit8 v12, v12, -0x30

    .line 72
    .line 73
    add-int/2addr v4, v12

    .line 74
    move v5, v13

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    const/16 v14, 0x2e

    .line 77
    .line 78
    const/16 v15, 0xa

    .line 79
    .line 80
    if-ne v12, v14, :cond_6

    .line 81
    .line 82
    iget v12, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 83
    .line 84
    add-int/lit8 v5, v5, 0x2

    .line 85
    .line 86
    add-int/2addr v12, v13

    .line 87
    invoke-virtual {v0, v12}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 88
    .line 89
    .line 90
    move-result v12

    .line 91
    if-lt v12, v6, :cond_5

    .line 92
    .line 93
    if-gt v12, v11, :cond_5

    .line 94
    .line 95
    mul-int/lit8 v4, v4, 0xa

    .line 96
    .line 97
    sub-int/2addr v12, v6

    .line 98
    add-int/2addr v4, v12

    .line 99
    const/16 v12, 0xa

    .line 100
    .line 101
    :goto_2
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 102
    .line 103
    add-int/lit8 v14, v5, 0x1

    .line 104
    .line 105
    add-int/2addr v13, v5

    .line 106
    invoke-virtual {v0, v13}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-lt v5, v6, :cond_4

    .line 111
    .line 112
    if-gt v5, v11, :cond_4

    .line 113
    .line 114
    mul-int/lit8 v4, v4, 0xa

    .line 115
    .line 116
    add-int/lit8 v5, v5, -0x30

    .line 117
    .line 118
    add-int/2addr v4, v5

    .line 119
    mul-int/lit8 v12, v12, 0xa

    .line 120
    .line 121
    move v5, v14

    .line 122
    goto :goto_2

    .line 123
    :cond_4
    move v13, v14

    .line 124
    move/from16 v16, v12

    .line 125
    .line 126
    move v12, v5

    .line 127
    move/from16 v5, v16

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_5
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 131
    .line 132
    return v3

    .line 133
    :cond_6
    const/4 v5, 0x1

    .line 134
    :goto_3
    const/16 v14, 0x65

    .line 135
    .line 136
    if-eq v12, v14, :cond_7

    .line 137
    .line 138
    const/16 v14, 0x45

    .line 139
    .line 140
    if-ne v12, v14, :cond_8

    .line 141
    .line 142
    :cond_7
    const/4 v1, 0x1

    .line 143
    :cond_8
    if-eqz v1, :cond_b

    .line 144
    .line 145
    iget v12, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 146
    .line 147
    add-int/lit8 v14, v13, 0x1

    .line 148
    .line 149
    add-int/2addr v12, v13

    .line 150
    invoke-virtual {v0, v12}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 151
    .line 152
    .line 153
    move-result v12

    .line 154
    const/16 v3, 0x2b

    .line 155
    .line 156
    if-eq v12, v3, :cond_a

    .line 157
    .line 158
    if-ne v12, v9, :cond_9

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_9
    move v13, v14

    .line 162
    goto :goto_5

    .line 163
    :cond_a
    :goto_4
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 164
    .line 165
    add-int/lit8 v13, v13, 0x2

    .line 166
    .line 167
    add-int/2addr v3, v14

    .line 168
    invoke-virtual {v0, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    move v12, v3

    .line 173
    :goto_5
    if-lt v12, v6, :cond_b

    .line 174
    .line 175
    if-gt v12, v11, :cond_b

    .line 176
    .line 177
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 178
    .line 179
    add-int/lit8 v9, v13, 0x1

    .line 180
    .line 181
    add-int/2addr v3, v13

    .line 182
    invoke-virtual {v0, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    move v13, v9

    .line 187
    goto :goto_5

    .line 188
    :cond_b
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 189
    .line 190
    add-int/2addr v3, v13

    .line 191
    sub-int/2addr v3, v7

    .line 192
    sub-int/2addr v3, v8

    .line 193
    if-nez v1, :cond_c

    .line 194
    .line 195
    if-ge v3, v15, :cond_c

    .line 196
    .line 197
    int-to-float v1, v4

    .line 198
    int-to-float v3, v5

    .line 199
    div-float/2addr v1, v3

    .line 200
    if-eqz v10, :cond_d

    .line 201
    .line 202
    neg-float v1, v1

    .line 203
    goto :goto_6

    .line 204
    :cond_c
    invoke-direct {v0, v7, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    :cond_d
    :goto_6
    const/16 v3, 0x10

    .line 213
    .line 214
    const/16 v4, 0x2c

    .line 215
    .line 216
    if-ne v12, v4, :cond_e

    .line 217
    .line 218
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 219
    .line 220
    sub-int/2addr v13, v8

    .line 221
    add-int/2addr v2, v13

    .line 222
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 223
    .line 224
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 225
    .line 226
    .line 227
    const/4 v2, 0x3

    .line 228
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 229
    .line 230
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 231
    .line 232
    return v1

    .line 233
    :cond_e
    const/16 v5, 0x7d

    .line 234
    .line 235
    if-ne v12, v5, :cond_13

    .line 236
    .line 237
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 238
    .line 239
    add-int/2addr v6, v13

    .line 240
    invoke-virtual {v0, v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 241
    .line 242
    .line 243
    move-result v6

    .line 244
    if-ne v6, v4, :cond_f

    .line 245
    .line 246
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 247
    .line 248
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 249
    .line 250
    add-int/2addr v2, v13

    .line 251
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 252
    .line 253
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 254
    .line 255
    .line 256
    goto :goto_7

    .line 257
    :cond_f
    const/16 v3, 0x5d

    .line 258
    .line 259
    if-ne v6, v3, :cond_10

    .line 260
    .line 261
    const/16 v2, 0xf

    .line 262
    .line 263
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 264
    .line 265
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 266
    .line 267
    add-int/2addr v2, v13

    .line 268
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 269
    .line 270
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 271
    .line 272
    .line 273
    goto :goto_7

    .line 274
    :cond_10
    if-ne v6, v5, :cond_11

    .line 275
    .line 276
    const/16 v2, 0xd

    .line 277
    .line 278
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 279
    .line 280
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 281
    .line 282
    add-int/2addr v2, v13

    .line 283
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 284
    .line 285
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 286
    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_11
    const/16 v3, 0x1a

    .line 290
    .line 291
    if-ne v6, v3, :cond_12

    .line 292
    .line 293
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 294
    .line 295
    add-int/2addr v2, v13

    .line 296
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 297
    .line 298
    const/16 v2, 0x14

    .line 299
    .line 300
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 301
    .line 302
    iput-char v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 303
    .line 304
    :goto_7
    const/4 v2, 0x4

    .line 305
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 306
    .line 307
    return v1

    .line 308
    :cond_12
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 309
    .line 310
    const/4 v1, 0x0

    .line 311
    return v1

    .line 312
    :cond_13
    const/4 v1, 0x0

    .line 313
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 314
    .line 315
    return v1

    .line 316
    :cond_14
    const/4 v1, 0x0

    .line 317
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 318
    .line 319
    return v1
.end method

.method public final scanFieldFloatArray(J)[F
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 5
    .line 6
    invoke-direct/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-object v3

    .line 14
    :cond_0
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 15
    .line 16
    add-int/lit8 v5, v2, 0x1

    .line 17
    .line 18
    add-int/2addr v4, v2

    .line 19
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 20
    .line 21
    const/4 v7, -0x1

    .line 22
    if-lt v4, v6, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/16 v6, 0x5b

    .line 32
    .line 33
    if-eq v4, v6, :cond_2

    .line 34
    .line 35
    :goto_0
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 36
    .line 37
    return-object v3

    .line 38
    :cond_2
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 39
    .line 40
    add-int/lit8 v2, v2, 0x2

    .line 41
    .line 42
    add-int/2addr v4, v5

    .line 43
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 44
    .line 45
    if-lt v4, v5, :cond_3

    .line 46
    .line 47
    const/16 v4, 0x1a

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    :goto_1
    const/16 v5, 0x10

    .line 57
    .line 58
    new-array v8, v5, [F

    .line 59
    .line 60
    const/4 v9, 0x0

    .line 61
    :goto_2
    iget v10, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 62
    .line 63
    add-int v11, v10, v2

    .line 64
    .line 65
    const/4 v12, 0x1

    .line 66
    sub-int/2addr v11, v12

    .line 67
    const/16 v13, 0x2d

    .line 68
    .line 69
    if-ne v4, v13, :cond_4

    .line 70
    .line 71
    const/4 v14, 0x1

    .line 72
    goto :goto_3

    .line 73
    :cond_4
    const/4 v14, 0x0

    .line 74
    :goto_3
    if-eqz v14, :cond_6

    .line 75
    .line 76
    add-int/lit8 v4, v2, 0x1

    .line 77
    .line 78
    add-int/2addr v10, v2

    .line 79
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 80
    .line 81
    if-lt v10, v2, :cond_5

    .line 82
    .line 83
    const/16 v2, 0x1a

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_5
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v2, v10}, Ljava/lang/String;->charAt(I)C

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    :goto_4
    move/from16 v18, v4

    .line 93
    .line 94
    move v4, v2

    .line 95
    move/from16 v2, v18

    .line 96
    .line 97
    :cond_6
    const/16 v10, 0x30

    .line 98
    .line 99
    if-lt v4, v10, :cond_25

    .line 100
    .line 101
    const/16 v15, 0x39

    .line 102
    .line 103
    if-gt v4, v15, :cond_25

    .line 104
    .line 105
    add-int/lit8 v4, v4, -0x30

    .line 106
    .line 107
    :goto_5
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 108
    .line 109
    add-int/lit8 v16, v2, 0x1

    .line 110
    .line 111
    add-int/2addr v6, v2

    .line 112
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 113
    .line 114
    if-lt v6, v5, :cond_7

    .line 115
    .line 116
    const/16 v5, 0x1a

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_7
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    :goto_6
    if-lt v5, v10, :cond_8

    .line 126
    .line 127
    if-gt v5, v15, :cond_8

    .line 128
    .line 129
    mul-int/lit8 v4, v4, 0xa

    .line 130
    .line 131
    add-int/lit8 v5, v5, -0x30

    .line 132
    .line 133
    add-int/2addr v4, v5

    .line 134
    move/from16 v2, v16

    .line 135
    .line 136
    const/16 v5, 0x10

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_8
    const/16 v6, 0x2e

    .line 140
    .line 141
    const/16 v1, 0xa

    .line 142
    .line 143
    if-ne v5, v6, :cond_d

    .line 144
    .line 145
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 146
    .line 147
    add-int/lit8 v2, v2, 0x2

    .line 148
    .line 149
    add-int v5, v5, v16

    .line 150
    .line 151
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 152
    .line 153
    if-lt v5, v6, :cond_9

    .line 154
    .line 155
    const/16 v5, 0x1a

    .line 156
    .line 157
    goto :goto_7

    .line 158
    :cond_9
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v6, v5}, Ljava/lang/String;->charAt(I)C

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    :goto_7
    if-lt v5, v10, :cond_c

    .line 165
    .line 166
    if-gt v5, v15, :cond_c

    .line 167
    .line 168
    mul-int/lit8 v4, v4, 0xa

    .line 169
    .line 170
    add-int/lit8 v5, v5, -0x30

    .line 171
    .line 172
    add-int/2addr v4, v5

    .line 173
    const/16 v5, 0xa

    .line 174
    .line 175
    :goto_8
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 176
    .line 177
    add-int/lit8 v16, v2, 0x1

    .line 178
    .line 179
    add-int/2addr v6, v2

    .line 180
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 181
    .line 182
    if-lt v6, v2, :cond_a

    .line 183
    .line 184
    const/16 v2, 0x1a

    .line 185
    .line 186
    goto :goto_9

    .line 187
    :cond_a
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    :goto_9
    if-lt v2, v10, :cond_b

    .line 194
    .line 195
    if-gt v2, v15, :cond_b

    .line 196
    .line 197
    mul-int/lit8 v4, v4, 0xa

    .line 198
    .line 199
    add-int/lit8 v2, v2, -0x30

    .line 200
    .line 201
    add-int/2addr v4, v2

    .line 202
    mul-int/lit8 v5, v5, 0xa

    .line 203
    .line 204
    move/from16 v2, v16

    .line 205
    .line 206
    goto :goto_8

    .line 207
    :cond_b
    move/from16 v18, v5

    .line 208
    .line 209
    move v5, v2

    .line 210
    move/from16 v2, v18

    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_c
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 214
    .line 215
    return-object v3

    .line 216
    :cond_d
    const/4 v2, 0x1

    .line 217
    :goto_a
    const/16 v6, 0x65

    .line 218
    .line 219
    if-eq v5, v6, :cond_f

    .line 220
    .line 221
    const/16 v6, 0x45

    .line 222
    .line 223
    if-ne v5, v6, :cond_e

    .line 224
    .line 225
    goto :goto_b

    .line 226
    :cond_e
    const/4 v6, 0x0

    .line 227
    goto :goto_c

    .line 228
    :cond_f
    :goto_b
    const/4 v6, 0x1

    .line 229
    :goto_c
    if-eqz v6, :cond_15

    .line 230
    .line 231
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 232
    .line 233
    add-int/lit8 v17, v16, 0x1

    .line 234
    .line 235
    add-int v5, v5, v16

    .line 236
    .line 237
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 238
    .line 239
    if-lt v5, v3, :cond_10

    .line 240
    .line 241
    const/16 v3, 0x1a

    .line 242
    .line 243
    goto :goto_d

    .line 244
    :cond_10
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {v3, v5}, Ljava/lang/String;->charAt(I)C

    .line 247
    .line 248
    .line 249
    move-result v3

    .line 250
    :goto_d
    const/16 v5, 0x2b

    .line 251
    .line 252
    if-eq v3, v5, :cond_12

    .line 253
    .line 254
    if-ne v3, v13, :cond_11

    .line 255
    .line 256
    goto :goto_e

    .line 257
    :cond_11
    move v5, v3

    .line 258
    move/from16 v16, v17

    .line 259
    .line 260
    goto :goto_10

    .line 261
    :cond_12
    :goto_e
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 262
    .line 263
    add-int/lit8 v16, v16, 0x2

    .line 264
    .line 265
    add-int v3, v3, v17

    .line 266
    .line 267
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 268
    .line 269
    if-lt v3, v5, :cond_13

    .line 270
    .line 271
    const/16 v3, 0x1a

    .line 272
    .line 273
    goto :goto_f

    .line 274
    :cond_13
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual {v5, v3}, Ljava/lang/String;->charAt(I)C

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    :goto_f
    move v5, v3

    .line 281
    :goto_10
    if-lt v5, v10, :cond_15

    .line 282
    .line 283
    if-gt v5, v15, :cond_15

    .line 284
    .line 285
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 286
    .line 287
    add-int/lit8 v5, v16, 0x1

    .line 288
    .line 289
    add-int v3, v3, v16

    .line 290
    .line 291
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 292
    .line 293
    if-lt v3, v13, :cond_14

    .line 294
    .line 295
    const/16 v3, 0x1a

    .line 296
    .line 297
    goto :goto_11

    .line 298
    :cond_14
    iget-object v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 299
    .line 300
    invoke-virtual {v13, v3}, Ljava/lang/String;->charAt(I)C

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    :goto_11
    move/from16 v16, v5

    .line 305
    .line 306
    goto :goto_f

    .line 307
    :cond_15
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 308
    .line 309
    add-int v3, v3, v16

    .line 310
    .line 311
    sub-int/2addr v3, v11

    .line 312
    sub-int/2addr v3, v12

    .line 313
    if-nez v6, :cond_16

    .line 314
    .line 315
    if-ge v3, v1, :cond_16

    .line 316
    .line 317
    int-to-float v1, v4

    .line 318
    int-to-float v2, v2

    .line 319
    div-float/2addr v1, v2

    .line 320
    if-eqz v14, :cond_17

    .line 321
    .line 322
    neg-float v1, v1

    .line 323
    goto :goto_12

    .line 324
    :cond_16
    invoke-direct {v0, v11, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    :cond_17
    :goto_12
    array-length v2, v8

    .line 333
    const/4 v3, 0x3

    .line 334
    if-lt v9, v2, :cond_18

    .line 335
    .line 336
    array-length v2, v8

    .line 337
    mul-int/lit8 v2, v2, 0x3

    .line 338
    .line 339
    div-int/lit8 v2, v2, 0x2

    .line 340
    .line 341
    new-array v2, v2, [F

    .line 342
    .line 343
    const/4 v4, 0x0

    .line 344
    invoke-static {v8, v4, v2, v4, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 345
    .line 346
    .line 347
    move-object v8, v2

    .line 348
    :cond_18
    add-int/lit8 v4, v9, 0x1

    .line 349
    .line 350
    aput v1, v8, v9

    .line 351
    .line 352
    const/16 v1, 0x2c

    .line 353
    .line 354
    if-ne v5, v1, :cond_1b

    .line 355
    .line 356
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 357
    .line 358
    add-int/lit8 v2, v16, 0x1

    .line 359
    .line 360
    add-int v1, v1, v16

    .line 361
    .line 362
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 363
    .line 364
    if-lt v1, v3, :cond_19

    .line 365
    .line 366
    const/16 v1, 0x1a

    .line 367
    .line 368
    goto :goto_13

    .line 369
    :cond_19
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 370
    .line 371
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    :goto_13
    move v5, v1

    .line 376
    move/from16 v16, v2

    .line 377
    .line 378
    :cond_1a
    const/16 v1, 0x10

    .line 379
    .line 380
    const/16 v2, 0x1a

    .line 381
    .line 382
    const/4 v3, 0x0

    .line 383
    const/4 v10, 0x0

    .line 384
    goto/16 :goto_17

    .line 385
    .line 386
    :cond_1b
    const/16 v2, 0x5d

    .line 387
    .line 388
    if-ne v5, v2, :cond_1a

    .line 389
    .line 390
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 391
    .line 392
    add-int/lit8 v6, v16, 0x1

    .line 393
    .line 394
    add-int v5, v5, v16

    .line 395
    .line 396
    iget v9, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 397
    .line 398
    if-lt v5, v9, :cond_1c

    .line 399
    .line 400
    const/16 v5, 0x1a

    .line 401
    .line 402
    goto :goto_14

    .line 403
    :cond_1c
    iget-object v9, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 404
    .line 405
    invoke-virtual {v9, v5}, Ljava/lang/String;->charAt(I)C

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    :goto_14
    array-length v9, v8

    .line 410
    if-eq v4, v9, :cond_1d

    .line 411
    .line 412
    new-array v9, v4, [F

    .line 413
    .line 414
    const/4 v10, 0x0

    .line 415
    invoke-static {v8, v10, v9, v10, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 416
    .line 417
    .line 418
    move-object v8, v9

    .line 419
    :cond_1d
    if-ne v5, v1, :cond_1e

    .line 420
    .line 421
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 422
    .line 423
    add-int v1, v1, v16

    .line 424
    .line 425
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 426
    .line 427
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 428
    .line 429
    .line 430
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 431
    .line 432
    const/16 v1, 0x10

    .line 433
    .line 434
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 435
    .line 436
    return-object v8

    .line 437
    :cond_1e
    const/16 v3, 0x7d

    .line 438
    .line 439
    if-ne v5, v3, :cond_24

    .line 440
    .line 441
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 442
    .line 443
    add-int/2addr v4, v6

    .line 444
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 445
    .line 446
    if-lt v4, v5, :cond_1f

    .line 447
    .line 448
    const/16 v4, 0x1a

    .line 449
    .line 450
    goto :goto_15

    .line 451
    :cond_1f
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 452
    .line 453
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 454
    .line 455
    .line 456
    move-result v4

    .line 457
    :goto_15
    if-ne v4, v1, :cond_20

    .line 458
    .line 459
    const/16 v1, 0x10

    .line 460
    .line 461
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 462
    .line 463
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 464
    .line 465
    add-int/lit8 v16, v16, 0x1

    .line 466
    .line 467
    add-int v1, v1, v16

    .line 468
    .line 469
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 470
    .line 471
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 472
    .line 473
    .line 474
    goto :goto_16

    .line 475
    :cond_20
    if-ne v4, v2, :cond_21

    .line 476
    .line 477
    const/16 v1, 0xf

    .line 478
    .line 479
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 480
    .line 481
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 482
    .line 483
    add-int/lit8 v16, v16, 0x1

    .line 484
    .line 485
    add-int v1, v1, v16

    .line 486
    .line 487
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 488
    .line 489
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 490
    .line 491
    .line 492
    goto :goto_16

    .line 493
    :cond_21
    if-ne v4, v3, :cond_22

    .line 494
    .line 495
    const/16 v1, 0xd

    .line 496
    .line 497
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 498
    .line 499
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 500
    .line 501
    add-int/lit8 v16, v16, 0x1

    .line 502
    .line 503
    add-int v1, v1, v16

    .line 504
    .line 505
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 506
    .line 507
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 508
    .line 509
    .line 510
    goto :goto_16

    .line 511
    :cond_22
    const/16 v2, 0x1a

    .line 512
    .line 513
    if-ne v4, v2, :cond_23

    .line 514
    .line 515
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 516
    .line 517
    add-int/lit8 v16, v16, 0x1

    .line 518
    .line 519
    add-int v1, v1, v16

    .line 520
    .line 521
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 522
    .line 523
    const/16 v1, 0x14

    .line 524
    .line 525
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 526
    .line 527
    iput-char v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 528
    .line 529
    :goto_16
    const/4 v1, 0x4

    .line 530
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 531
    .line 532
    return-object v8

    .line 533
    :cond_23
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 534
    .line 535
    const/4 v3, 0x0

    .line 536
    return-object v3

    .line 537
    :cond_24
    const/4 v3, 0x0

    .line 538
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 539
    .line 540
    return-object v3

    .line 541
    :goto_17
    move v9, v4

    .line 542
    move v4, v5

    .line 543
    move/from16 v2, v16

    .line 544
    .line 545
    const/4 v1, 0x0

    .line 546
    const/16 v5, 0x10

    .line 547
    .line 548
    goto/16 :goto_2

    .line 549
    .line 550
    :cond_25
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 551
    .line 552
    return-object v3
.end method

.method public final scanFieldFloatArray2(J)[[F
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 5
    .line 6
    invoke-direct/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-object v3

    .line 14
    :cond_0
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 15
    .line 16
    add-int/lit8 v5, v2, 0x1

    .line 17
    .line 18
    add-int/2addr v4, v2

    .line 19
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 20
    .line 21
    const/4 v7, -0x1

    .line 22
    if-lt v4, v6, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/16 v6, 0x5b

    .line 32
    .line 33
    if-eq v4, v6, :cond_2

    .line 34
    .line 35
    :goto_0
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 36
    .line 37
    return-object v3

    .line 38
    :cond_2
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 39
    .line 40
    add-int/lit8 v2, v2, 0x2

    .line 41
    .line 42
    add-int/2addr v4, v5

    .line 43
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 44
    .line 45
    if-lt v4, v5, :cond_3

    .line 46
    .line 47
    const/16 v4, 0x1a

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    :goto_1
    const/16 v5, 0x10

    .line 57
    .line 58
    new-array v9, v5, [[F

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    :goto_2
    if-ne v4, v6, :cond_2c

    .line 62
    .line 63
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 64
    .line 65
    add-int/lit8 v11, v2, 0x1

    .line 66
    .line 67
    add-int/2addr v4, v2

    .line 68
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 69
    .line 70
    if-lt v4, v2, :cond_4

    .line 71
    .line 72
    const/16 v2, 0x1a

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    :goto_3
    new-array v4, v5, [F

    .line 82
    .line 83
    const/4 v12, 0x0

    .line 84
    :goto_4
    iget v13, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 85
    .line 86
    add-int v14, v13, v11

    .line 87
    .line 88
    const/4 v15, 0x1

    .line 89
    sub-int/2addr v14, v15

    .line 90
    const/16 v6, 0x2d

    .line 91
    .line 92
    if-ne v2, v6, :cond_5

    .line 93
    .line 94
    const/16 v16, 0x1

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_5
    const/16 v16, 0x0

    .line 98
    .line 99
    :goto_5
    if-eqz v16, :cond_7

    .line 100
    .line 101
    add-int/lit8 v2, v11, 0x1

    .line 102
    .line 103
    add-int/2addr v13, v11

    .line 104
    iget v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 105
    .line 106
    if-lt v13, v11, :cond_6

    .line 107
    .line 108
    const/16 v11, 0x1a

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_6
    iget-object v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v11, v13}, Ljava/lang/String;->charAt(I)C

    .line 114
    .line 115
    .line 116
    move-result v11

    .line 117
    :goto_6
    move/from16 v19, v11

    .line 118
    .line 119
    move v11, v2

    .line 120
    move/from16 v2, v19

    .line 121
    .line 122
    :cond_7
    const/16 v13, 0x30

    .line 123
    .line 124
    if-lt v2, v13, :cond_2b

    .line 125
    .line 126
    const/16 v8, 0x39

    .line 127
    .line 128
    if-gt v2, v8, :cond_2b

    .line 129
    .line 130
    add-int/lit8 v2, v2, -0x30

    .line 131
    .line 132
    :goto_7
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 133
    .line 134
    add-int/lit8 v17, v11, 0x1

    .line 135
    .line 136
    add-int/2addr v5, v11

    .line 137
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 138
    .line 139
    if-lt v5, v1, :cond_8

    .line 140
    .line 141
    const/16 v1, 0x1a

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_8
    iget-object v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    :goto_8
    if-lt v1, v13, :cond_9

    .line 151
    .line 152
    if-gt v1, v8, :cond_9

    .line 153
    .line 154
    mul-int/lit8 v2, v2, 0xa

    .line 155
    .line 156
    add-int/lit8 v1, v1, -0x30

    .line 157
    .line 158
    add-int/2addr v2, v1

    .line 159
    move/from16 v11, v17

    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    goto :goto_7

    .line 163
    :cond_9
    const/16 v5, 0x2e

    .line 164
    .line 165
    const/16 v15, 0xa

    .line 166
    .line 167
    if-ne v1, v5, :cond_e

    .line 168
    .line 169
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 170
    .line 171
    add-int/lit8 v11, v11, 0x2

    .line 172
    .line 173
    add-int v1, v1, v17

    .line 174
    .line 175
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 176
    .line 177
    if-lt v1, v5, :cond_a

    .line 178
    .line 179
    const/16 v1, 0x1a

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_a
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    :goto_9
    if-lt v1, v13, :cond_d

    .line 189
    .line 190
    if-gt v1, v8, :cond_d

    .line 191
    .line 192
    mul-int/lit8 v2, v2, 0xa

    .line 193
    .line 194
    add-int/lit8 v1, v1, -0x30

    .line 195
    .line 196
    add-int/2addr v2, v1

    .line 197
    const/16 v1, 0xa

    .line 198
    .line 199
    :goto_a
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 200
    .line 201
    add-int/lit8 v17, v11, 0x1

    .line 202
    .line 203
    add-int/2addr v5, v11

    .line 204
    iget v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 205
    .line 206
    if-lt v5, v11, :cond_b

    .line 207
    .line 208
    const/16 v5, 0x1a

    .line 209
    .line 210
    goto :goto_b

    .line 211
    :cond_b
    iget-object v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {v11, v5}, Ljava/lang/String;->charAt(I)C

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    :goto_b
    if-lt v5, v13, :cond_c

    .line 218
    .line 219
    if-gt v5, v8, :cond_c

    .line 220
    .line 221
    mul-int/lit8 v2, v2, 0xa

    .line 222
    .line 223
    add-int/lit8 v5, v5, -0x30

    .line 224
    .line 225
    add-int/2addr v2, v5

    .line 226
    mul-int/lit8 v1, v1, 0xa

    .line 227
    .line 228
    move/from16 v11, v17

    .line 229
    .line 230
    goto :goto_a

    .line 231
    :cond_c
    move/from16 v19, v2

    .line 232
    .line 233
    move v2, v1

    .line 234
    move v1, v5

    .line 235
    move/from16 v5, v19

    .line 236
    .line 237
    goto :goto_c

    .line 238
    :cond_d
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 239
    .line 240
    return-object v3

    .line 241
    :cond_e
    move v5, v2

    .line 242
    const/4 v2, 0x1

    .line 243
    :goto_c
    const/16 v11, 0x65

    .line 244
    .line 245
    if-eq v1, v11, :cond_10

    .line 246
    .line 247
    const/16 v11, 0x45

    .line 248
    .line 249
    if-ne v1, v11, :cond_f

    .line 250
    .line 251
    goto :goto_d

    .line 252
    :cond_f
    const/4 v11, 0x0

    .line 253
    goto :goto_e

    .line 254
    :cond_10
    :goto_d
    const/4 v11, 0x1

    .line 255
    :goto_e
    if-eqz v11, :cond_16

    .line 256
    .line 257
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 258
    .line 259
    add-int/lit8 v18, v17, 0x1

    .line 260
    .line 261
    add-int v1, v1, v17

    .line 262
    .line 263
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 264
    .line 265
    if-lt v1, v3, :cond_11

    .line 266
    .line 267
    const/16 v1, 0x1a

    .line 268
    .line 269
    goto :goto_f

    .line 270
    :cond_11
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 271
    .line 272
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    :goto_f
    const/16 v3, 0x2b

    .line 277
    .line 278
    if-eq v1, v3, :cond_13

    .line 279
    .line 280
    if-ne v1, v6, :cond_12

    .line 281
    .line 282
    goto :goto_10

    .line 283
    :cond_12
    move/from16 v17, v18

    .line 284
    .line 285
    goto :goto_11

    .line 286
    :cond_13
    :goto_10
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 287
    .line 288
    add-int/lit8 v17, v17, 0x2

    .line 289
    .line 290
    add-int v1, v1, v18

    .line 291
    .line 292
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 293
    .line 294
    if-lt v1, v3, :cond_14

    .line 295
    .line 296
    const/16 v1, 0x1a

    .line 297
    .line 298
    goto :goto_11

    .line 299
    :cond_14
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    :goto_11
    if-lt v1, v13, :cond_16

    .line 306
    .line 307
    if-gt v1, v8, :cond_16

    .line 308
    .line 309
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 310
    .line 311
    add-int/lit8 v3, v17, 0x1

    .line 312
    .line 313
    add-int v1, v1, v17

    .line 314
    .line 315
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 316
    .line 317
    if-lt v1, v6, :cond_15

    .line 318
    .line 319
    const/16 v1, 0x1a

    .line 320
    .line 321
    goto :goto_12

    .line 322
    :cond_15
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 323
    .line 324
    invoke-virtual {v6, v1}, Ljava/lang/String;->charAt(I)C

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    :goto_12
    move/from16 v17, v3

    .line 329
    .line 330
    goto :goto_11

    .line 331
    :cond_16
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 332
    .line 333
    add-int v3, v3, v17

    .line 334
    .line 335
    sub-int/2addr v3, v14

    .line 336
    const/4 v6, 0x1

    .line 337
    sub-int/2addr v3, v6

    .line 338
    if-nez v11, :cond_17

    .line 339
    .line 340
    if-ge v3, v15, :cond_17

    .line 341
    .line 342
    int-to-float v3, v5

    .line 343
    int-to-float v2, v2

    .line 344
    div-float/2addr v3, v2

    .line 345
    if-eqz v16, :cond_18

    .line 346
    .line 347
    neg-float v3, v3

    .line 348
    goto :goto_13

    .line 349
    :cond_17
    invoke-direct {v0, v14, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    invoke-static {v2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 354
    .line 355
    .line 356
    move-result v3

    .line 357
    :cond_18
    :goto_13
    array-length v2, v4

    .line 358
    const/4 v5, 0x3

    .line 359
    if-lt v12, v2, :cond_19

    .line 360
    .line 361
    array-length v2, v4

    .line 362
    mul-int/lit8 v2, v2, 0x3

    .line 363
    .line 364
    div-int/lit8 v2, v2, 0x2

    .line 365
    .line 366
    new-array v2, v2, [F

    .line 367
    .line 368
    const/4 v6, 0x0

    .line 369
    invoke-static {v4, v6, v2, v6, v12}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 370
    .line 371
    .line 372
    move-object v4, v2

    .line 373
    :cond_19
    add-int/lit8 v2, v12, 0x1

    .line 374
    .line 375
    aput v3, v4, v12

    .line 376
    .line 377
    const/16 v3, 0x2c

    .line 378
    .line 379
    if-ne v1, v3, :cond_1c

    .line 380
    .line 381
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 382
    .line 383
    add-int/lit8 v3, v17, 0x1

    .line 384
    .line 385
    add-int v1, v1, v17

    .line 386
    .line 387
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 388
    .line 389
    if-lt v1, v5, :cond_1a

    .line 390
    .line 391
    const/16 v1, 0x1a

    .line 392
    .line 393
    goto :goto_14

    .line 394
    :cond_1a
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 395
    .line 396
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    .line 397
    .line 398
    .line 399
    move-result v1

    .line 400
    :goto_14
    move/from16 v17, v3

    .line 401
    .line 402
    :cond_1b
    const/16 v3, 0x1a

    .line 403
    .line 404
    const/16 v5, 0x10

    .line 405
    .line 406
    const/4 v6, 0x0

    .line 407
    const/4 v11, 0x0

    .line 408
    goto/16 :goto_1c

    .line 409
    .line 410
    :cond_1c
    const/16 v6, 0x5d

    .line 411
    .line 412
    if-ne v1, v6, :cond_1b

    .line 413
    .line 414
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 415
    .line 416
    add-int/lit8 v8, v17, 0x1

    .line 417
    .line 418
    add-int v1, v1, v17

    .line 419
    .line 420
    iget v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 421
    .line 422
    if-lt v1, v11, :cond_1d

    .line 423
    .line 424
    const/16 v1, 0x1a

    .line 425
    .line 426
    goto :goto_15

    .line 427
    :cond_1d
    iget-object v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 428
    .line 429
    invoke-virtual {v11, v1}, Ljava/lang/String;->charAt(I)C

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    :goto_15
    array-length v11, v4

    .line 434
    if-eq v2, v11, :cond_1e

    .line 435
    .line 436
    new-array v11, v2, [F

    .line 437
    .line 438
    const/4 v12, 0x0

    .line 439
    invoke-static {v4, v12, v11, v12, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 440
    .line 441
    .line 442
    move-object v4, v11

    .line 443
    goto :goto_16

    .line 444
    :cond_1e
    const/4 v12, 0x0

    .line 445
    :goto_16
    array-length v11, v9

    .line 446
    if-lt v10, v11, :cond_1f

    .line 447
    .line 448
    array-length v9, v9

    .line 449
    mul-int/lit8 v9, v9, 0x3

    .line 450
    .line 451
    div-int/lit8 v9, v9, 0x2

    .line 452
    .line 453
    new-array v9, v9, [[F

    .line 454
    .line 455
    invoke-static {v4, v12, v9, v12, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 456
    .line 457
    .line 458
    :cond_1f
    add-int/lit8 v2, v10, 0x1

    .line 459
    .line 460
    aput-object v4, v9, v10

    .line 461
    .line 462
    if-ne v1, v3, :cond_21

    .line 463
    .line 464
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 465
    .line 466
    add-int/lit8 v17, v17, 0x2

    .line 467
    .line 468
    add-int/2addr v1, v8

    .line 469
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 470
    .line 471
    if-lt v1, v3, :cond_20

    .line 472
    .line 473
    const/16 v1, 0x1a

    .line 474
    .line 475
    goto :goto_17

    .line 476
    :cond_20
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 477
    .line 478
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    :goto_17
    move v4, v1

    .line 483
    const/16 v3, 0x1a

    .line 484
    .line 485
    const/16 v5, 0x10

    .line 486
    .line 487
    const/4 v6, 0x0

    .line 488
    const/4 v11, 0x0

    .line 489
    goto/16 :goto_1a

    .line 490
    .line 491
    :cond_21
    if-ne v1, v6, :cond_2a

    .line 492
    .line 493
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 494
    .line 495
    add-int/lit8 v4, v17, 0x2

    .line 496
    .line 497
    add-int/2addr v1, v8

    .line 498
    iget v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 499
    .line 500
    if-lt v1, v8, :cond_22

    .line 501
    .line 502
    const/16 v1, 0x1a

    .line 503
    .line 504
    goto :goto_18

    .line 505
    :cond_22
    iget-object v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 506
    .line 507
    invoke-virtual {v8, v1}, Ljava/lang/String;->charAt(I)C

    .line 508
    .line 509
    .line 510
    move-result v1

    .line 511
    :goto_18
    array-length v8, v9

    .line 512
    if-eq v2, v8, :cond_23

    .line 513
    .line 514
    new-array v8, v2, [[F

    .line 515
    .line 516
    const/4 v11, 0x0

    .line 517
    invoke-static {v9, v11, v8, v11, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 518
    .line 519
    .line 520
    move-object v9, v8

    .line 521
    :cond_23
    if-ne v1, v3, :cond_24

    .line 522
    .line 523
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 524
    .line 525
    const/4 v2, 0x1

    .line 526
    add-int/lit8 v17, v17, 0x1

    .line 527
    .line 528
    add-int v1, v1, v17

    .line 529
    .line 530
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 531
    .line 532
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 533
    .line 534
    .line 535
    iput v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 536
    .line 537
    const/16 v5, 0x10

    .line 538
    .line 539
    iput v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 540
    .line 541
    return-object v9

    .line 542
    :cond_24
    const/16 v5, 0x10

    .line 543
    .line 544
    const/16 v2, 0x7d

    .line 545
    .line 546
    if-ne v1, v2, :cond_29

    .line 547
    .line 548
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 549
    .line 550
    add-int/2addr v1, v4

    .line 551
    invoke-virtual {v0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 552
    .line 553
    .line 554
    move-result v1

    .line 555
    if-ne v1, v3, :cond_25

    .line 556
    .line 557
    iput v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 558
    .line 559
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 560
    .line 561
    add-int/lit8 v17, v17, 0x2

    .line 562
    .line 563
    add-int v1, v1, v17

    .line 564
    .line 565
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 566
    .line 567
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 568
    .line 569
    .line 570
    goto :goto_19

    .line 571
    :cond_25
    if-ne v1, v6, :cond_26

    .line 572
    .line 573
    const/16 v1, 0xf

    .line 574
    .line 575
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 576
    .line 577
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 578
    .line 579
    add-int/lit8 v17, v17, 0x2

    .line 580
    .line 581
    add-int v1, v1, v17

    .line 582
    .line 583
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 584
    .line 585
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 586
    .line 587
    .line 588
    goto :goto_19

    .line 589
    :cond_26
    if-ne v1, v2, :cond_27

    .line 590
    .line 591
    const/16 v1, 0xd

    .line 592
    .line 593
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 594
    .line 595
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 596
    .line 597
    add-int/lit8 v17, v17, 0x2

    .line 598
    .line 599
    add-int v1, v1, v17

    .line 600
    .line 601
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 602
    .line 603
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 604
    .line 605
    .line 606
    goto :goto_19

    .line 607
    :cond_27
    const/16 v3, 0x1a

    .line 608
    .line 609
    if-ne v1, v3, :cond_28

    .line 610
    .line 611
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 612
    .line 613
    add-int/lit8 v17, v17, 0x2

    .line 614
    .line 615
    add-int v1, v1, v17

    .line 616
    .line 617
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 618
    .line 619
    const/16 v1, 0x14

    .line 620
    .line 621
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 622
    .line 623
    iput-char v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 624
    .line 625
    :goto_19
    const/4 v1, 0x4

    .line 626
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 627
    .line 628
    return-object v9

    .line 629
    :cond_28
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 630
    .line 631
    const/4 v6, 0x0

    .line 632
    return-object v6

    .line 633
    :cond_29
    const/4 v6, 0x0

    .line 634
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 635
    .line 636
    return-object v6

    .line 637
    :cond_2a
    const/16 v3, 0x1a

    .line 638
    .line 639
    const/16 v5, 0x10

    .line 640
    .line 641
    const/4 v6, 0x0

    .line 642
    const/4 v11, 0x0

    .line 643
    move v4, v1

    .line 644
    move/from16 v17, v8

    .line 645
    .line 646
    :goto_1a
    move v10, v2

    .line 647
    move-object v3, v6

    .line 648
    move/from16 v2, v17

    .line 649
    .line 650
    const/4 v1, 0x0

    .line 651
    :goto_1b
    const/16 v6, 0x5b

    .line 652
    .line 653
    goto/16 :goto_2

    .line 654
    .line 655
    :goto_1c
    move v12, v2

    .line 656
    move-object v3, v6

    .line 657
    move/from16 v11, v17

    .line 658
    .line 659
    const/16 v6, 0x5b

    .line 660
    .line 661
    move v2, v1

    .line 662
    const/4 v1, 0x0

    .line 663
    goto/16 :goto_4

    .line 664
    .line 665
    :cond_2b
    move-object v6, v3

    .line 666
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 667
    .line 668
    return-object v6

    .line 669
    :cond_2c
    move-object v6, v3

    .line 670
    goto :goto_1b
.end method

.method public scanFieldInt(J)I
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 12
    .line 13
    add-int/lit8 v1, p1, 0x1

    .line 14
    .line 15
    add-int/2addr p2, p1

    .line 16
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 17
    .line 18
    const/16 v3, 0x1a

    .line 19
    .line 20
    if-lt p2, v2, :cond_1

    .line 21
    .line 22
    const/16 p2, 0x1a

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v2, p2}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    :goto_0
    const/16 v2, 0x22

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-ne p2, v2, :cond_2

    .line 35
    .line 36
    const/4 v5, 0x1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/4 v5, 0x0

    .line 39
    :goto_1
    if-eqz v5, :cond_4

    .line 40
    .line 41
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 42
    .line 43
    add-int/lit8 p1, p1, 0x2

    .line 44
    .line 45
    add-int/2addr p2, v1

    .line 46
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 47
    .line 48
    if-lt p2, v1, :cond_3

    .line 49
    .line 50
    const/16 p2, 0x1a

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v1, p2}, Ljava/lang/String;->charAt(I)C

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    :goto_2
    move v1, p1

    .line 60
    const/4 v5, 0x1

    .line 61
    :cond_4
    const/16 p1, 0x2d

    .line 62
    .line 63
    if-ne p2, p1, :cond_5

    .line 64
    .line 65
    const/4 p1, 0x1

    .line 66
    goto :goto_3

    .line 67
    :cond_5
    const/4 p1, 0x0

    .line 68
    :goto_3
    if-eqz p1, :cond_7

    .line 69
    .line 70
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 71
    .line 72
    add-int/lit8 v6, v1, 0x1

    .line 73
    .line 74
    add-int/2addr p2, v1

    .line 75
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 76
    .line 77
    if-lt p2, v1, :cond_6

    .line 78
    .line 79
    const/16 p2, 0x1a

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_6
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v1, p2}, Ljava/lang/String;->charAt(I)C

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    :goto_4
    move v1, v6

    .line 89
    :cond_7
    const/16 v6, 0x30

    .line 90
    .line 91
    const/4 v7, -0x1

    .line 92
    if-lt p2, v6, :cond_1e

    .line 93
    .line 94
    const/16 v8, 0x39

    .line 95
    .line 96
    if-gt p2, v8, :cond_1e

    .line 97
    .line 98
    sub-int/2addr p2, v6

    .line 99
    :goto_5
    iget v9, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 100
    .line 101
    add-int/lit8 v10, v1, 0x1

    .line 102
    .line 103
    add-int/2addr v9, v1

    .line 104
    iget v11, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 105
    .line 106
    if-lt v9, v11, :cond_8

    .line 107
    .line 108
    const/16 v9, 0x1a

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_8
    iget-object v11, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v11, v9}, Ljava/lang/String;->charAt(I)C

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    :goto_6
    if-lt v9, v6, :cond_9

    .line 118
    .line 119
    if-gt v9, v8, :cond_9

    .line 120
    .line 121
    mul-int/lit8 p2, p2, 0xa

    .line 122
    .line 123
    add-int/lit8 v9, v9, -0x30

    .line 124
    .line 125
    add-int/2addr p2, v9

    .line 126
    move v1, v10

    .line 127
    goto :goto_5

    .line 128
    :cond_9
    const/16 v6, 0x2e

    .line 129
    .line 130
    if-ne v9, v6, :cond_a

    .line 131
    .line 132
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 133
    .line 134
    return v0

    .line 135
    :cond_a
    if-ne v9, v2, :cond_d

    .line 136
    .line 137
    if-nez v5, :cond_b

    .line 138
    .line 139
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 140
    .line 141
    return v0

    .line 142
    :cond_b
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 143
    .line 144
    add-int/lit8 v1, v1, 0x2

    .line 145
    .line 146
    add-int/2addr v2, v10

    .line 147
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 148
    .line 149
    if-lt v2, v5, :cond_c

    .line 150
    .line 151
    const/16 v9, 0x1a

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_c
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v5, v2}, Ljava/lang/String;->charAt(I)C

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    move v9, v2

    .line 161
    :goto_7
    move v10, v1

    .line 162
    :cond_d
    if-gez p2, :cond_e

    .line 163
    .line 164
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 165
    .line 166
    return v0

    .line 167
    :cond_e
    :goto_8
    const/16 v1, 0x10

    .line 168
    .line 169
    const/16 v2, 0x2c

    .line 170
    .line 171
    if-ne v9, v2, :cond_11

    .line 172
    .line 173
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 174
    .line 175
    sub-int/2addr v10, v4

    .line 176
    add-int/2addr v0, v10

    .line 177
    add-int/2addr v0, v4

    .line 178
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 179
    .line 180
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 181
    .line 182
    if-lt v0, v2, :cond_f

    .line 183
    .line 184
    goto :goto_9

    .line 185
    :cond_f
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 186
    .line 187
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    :goto_9
    iput-char v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 192
    .line 193
    const/4 v0, 0x3

    .line 194
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 195
    .line 196
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 197
    .line 198
    if-eqz p1, :cond_10

    .line 199
    .line 200
    neg-int p2, p2

    .line 201
    :cond_10
    return p2

    .line 202
    :cond_11
    const/16 v5, 0xd

    .line 203
    .line 204
    const/16 v6, 0x20

    .line 205
    .line 206
    if-gt v9, v6, :cond_14

    .line 207
    .line 208
    if-eq v9, v6, :cond_12

    .line 209
    .line 210
    const/16 v6, 0xa

    .line 211
    .line 212
    if-eq v9, v6, :cond_12

    .line 213
    .line 214
    if-eq v9, v5, :cond_12

    .line 215
    .line 216
    const/16 v6, 0x9

    .line 217
    .line 218
    if-eq v9, v6, :cond_12

    .line 219
    .line 220
    const/16 v6, 0xc

    .line 221
    .line 222
    if-eq v9, v6, :cond_12

    .line 223
    .line 224
    const/16 v6, 0x8

    .line 225
    .line 226
    if-ne v9, v6, :cond_14

    .line 227
    .line 228
    :cond_12
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 229
    .line 230
    add-int/lit8 v2, v10, 0x1

    .line 231
    .line 232
    add-int/2addr v1, v10

    .line 233
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 234
    .line 235
    if-lt v1, v5, :cond_13

    .line 236
    .line 237
    const/16 v9, 0x1a

    .line 238
    .line 239
    goto :goto_a

    .line 240
    :cond_13
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 241
    .line 242
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    move v9, v1

    .line 247
    :goto_a
    move v10, v2

    .line 248
    goto :goto_8

    .line 249
    :cond_14
    const/16 v6, 0x7d

    .line 250
    .line 251
    if-ne v9, v6, :cond_1d

    .line 252
    .line 253
    iget v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 254
    .line 255
    add-int/2addr v8, v10

    .line 256
    invoke-virtual {p0, v8}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 257
    .line 258
    .line 259
    move-result v8

    .line 260
    if-ne v8, v2, :cond_16

    .line 261
    .line 262
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 263
    .line 264
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 265
    .line 266
    add-int/2addr v0, v10

    .line 267
    add-int/2addr v0, v4

    .line 268
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 269
    .line 270
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 271
    .line 272
    if-lt v0, v1, :cond_15

    .line 273
    .line 274
    goto :goto_b

    .line 275
    :cond_15
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 276
    .line 277
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    :goto_b
    iput-char v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 282
    .line 283
    goto :goto_e

    .line 284
    :cond_16
    const/16 v1, 0x5d

    .line 285
    .line 286
    if-ne v8, v1, :cond_18

    .line 287
    .line 288
    const/16 v0, 0xf

    .line 289
    .line 290
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 291
    .line 292
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 293
    .line 294
    add-int/2addr v0, v10

    .line 295
    add-int/2addr v0, v4

    .line 296
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 297
    .line 298
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 299
    .line 300
    if-lt v0, v1, :cond_17

    .line 301
    .line 302
    goto :goto_c

    .line 303
    :cond_17
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 304
    .line 305
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    :goto_c
    iput-char v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 310
    .line 311
    goto :goto_e

    .line 312
    :cond_18
    if-ne v8, v6, :cond_1a

    .line 313
    .line 314
    iput v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 315
    .line 316
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 317
    .line 318
    add-int/2addr v0, v10

    .line 319
    add-int/2addr v0, v4

    .line 320
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 321
    .line 322
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 323
    .line 324
    if-lt v0, v1, :cond_19

    .line 325
    .line 326
    goto :goto_d

    .line 327
    :cond_19
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 328
    .line 329
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 330
    .line 331
    .line 332
    move-result v3

    .line 333
    :goto_d
    iput-char v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 334
    .line 335
    goto :goto_e

    .line 336
    :cond_1a
    if-ne v8, v3, :cond_1c

    .line 337
    .line 338
    const/16 v0, 0x14

    .line 339
    .line 340
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 341
    .line 342
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 343
    .line 344
    add-int/2addr v0, v10

    .line 345
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 346
    .line 347
    iput-char v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 348
    .line 349
    :goto_e
    const/4 v0, 0x4

    .line 350
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 351
    .line 352
    if-eqz p1, :cond_1b

    .line 353
    .line 354
    neg-int p2, p2

    .line 355
    :cond_1b
    return p2

    .line 356
    :cond_1c
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 357
    .line 358
    return v0

    .line 359
    :cond_1d
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 360
    .line 361
    return v0

    .line 362
    :cond_1e
    iput v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 363
    .line 364
    return v0
.end method

.method public final scanFieldIntArray(J)[I
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 5
    .line 6
    invoke-direct/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    return-object v3

    .line 14
    :cond_0
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 15
    .line 16
    add-int/lit8 v5, v2, 0x1

    .line 17
    .line 18
    add-int/2addr v4, v2

    .line 19
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 20
    .line 21
    const/4 v7, -0x1

    .line 22
    if-lt v4, v6, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/16 v6, 0x5b

    .line 32
    .line 33
    if-eq v4, v6, :cond_2

    .line 34
    .line 35
    :goto_0
    iput v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 36
    .line 37
    return-object v3

    .line 38
    :cond_2
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 39
    .line 40
    add-int/lit8 v6, v2, 0x2

    .line 41
    .line 42
    add-int/2addr v4, v5

    .line 43
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 44
    .line 45
    if-lt v4, v5, :cond_3

    .line 46
    .line 47
    const/16 v4, 0x1a

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    :goto_1
    const/16 v5, 0x10

    .line 57
    .line 58
    new-array v9, v5, [I

    .line 59
    .line 60
    const/16 v10, 0x2c

    .line 61
    .line 62
    const/4 v11, 0x3

    .line 63
    const/16 v12, 0x5d

    .line 64
    .line 65
    const/4 v13, 0x1

    .line 66
    if-ne v4, v12, :cond_5

    .line 67
    .line 68
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 69
    .line 70
    add-int/2addr v2, v11

    .line 71
    add-int/2addr v4, v6

    .line 72
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 73
    .line 74
    if-lt v4, v6, :cond_4

    .line 75
    .line 76
    const/16 v4, 0x1a

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_4
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    :goto_2
    const/4 v3, 0x0

    .line 86
    goto/16 :goto_a

    .line 87
    .line 88
    :cond_5
    const/4 v2, 0x0

    .line 89
    :goto_3
    const/16 v14, 0x2d

    .line 90
    .line 91
    if-ne v4, v14, :cond_7

    .line 92
    .line 93
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 94
    .line 95
    add-int/lit8 v14, v6, 0x1

    .line 96
    .line 97
    add-int/2addr v4, v6

    .line 98
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 99
    .line 100
    if-lt v4, v6, :cond_6

    .line 101
    .line 102
    const/16 v4, 0x1a

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_6
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    :goto_4
    move v6, v14

    .line 112
    const/4 v14, 0x1

    .line 113
    goto :goto_5

    .line 114
    :cond_7
    const/4 v14, 0x0

    .line 115
    :goto_5
    const/16 v15, 0x30

    .line 116
    .line 117
    if-lt v4, v15, :cond_18

    .line 118
    .line 119
    const/16 v3, 0x39

    .line 120
    .line 121
    if-gt v4, v3, :cond_17

    .line 122
    .line 123
    add-int/lit8 v4, v4, -0x30

    .line 124
    .line 125
    :goto_6
    iget v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 126
    .line 127
    add-int/lit8 v16, v6, 0x1

    .line 128
    .line 129
    add-int/2addr v7, v6

    .line 130
    iget v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 131
    .line 132
    if-lt v7, v8, :cond_8

    .line 133
    .line 134
    const/16 v7, 0x1a

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_8
    iget-object v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    :goto_7
    if-lt v7, v15, :cond_9

    .line 144
    .line 145
    if-gt v7, v3, :cond_9

    .line 146
    .line 147
    mul-int/lit8 v4, v4, 0xa

    .line 148
    .line 149
    add-int/lit8 v7, v7, -0x30

    .line 150
    .line 151
    add-int/2addr v4, v7

    .line 152
    move/from16 v6, v16

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_9
    array-length v3, v9

    .line 156
    if-lt v2, v3, :cond_a

    .line 157
    .line 158
    array-length v3, v9

    .line 159
    mul-int/lit8 v3, v3, 0x3

    .line 160
    .line 161
    div-int/lit8 v3, v3, 0x2

    .line 162
    .line 163
    new-array v3, v3, [I

    .line 164
    .line 165
    invoke-static {v9, v1, v3, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 166
    .line 167
    .line 168
    move-object v9, v3

    .line 169
    :cond_a
    add-int/lit8 v3, v2, 0x1

    .line 170
    .line 171
    if-eqz v14, :cond_b

    .line 172
    .line 173
    neg-int v4, v4

    .line 174
    :cond_b
    aput v4, v9, v2

    .line 175
    .line 176
    if-ne v7, v10, :cond_e

    .line 177
    .line 178
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 179
    .line 180
    add-int/lit8 v6, v6, 0x2

    .line 181
    .line 182
    add-int v2, v2, v16

    .line 183
    .line 184
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 185
    .line 186
    if-lt v2, v4, :cond_c

    .line 187
    .line 188
    const/16 v2, 0x1a

    .line 189
    .line 190
    goto :goto_8

    .line 191
    :cond_c
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {v4, v2}, Ljava/lang/String;->charAt(I)C

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    :goto_8
    move v7, v2

    .line 198
    move/from16 v16, v6

    .line 199
    .line 200
    :cond_d
    const/4 v2, -0x1

    .line 201
    const/16 v4, 0x1a

    .line 202
    .line 203
    const/4 v6, 0x0

    .line 204
    goto/16 :goto_c

    .line 205
    .line 206
    :cond_e
    if-ne v7, v12, :cond_d

    .line 207
    .line 208
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 209
    .line 210
    add-int/lit8 v4, v6, 0x2

    .line 211
    .line 212
    add-int v2, v2, v16

    .line 213
    .line 214
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 215
    .line 216
    if-lt v2, v6, :cond_f

    .line 217
    .line 218
    const/16 v2, 0x1a

    .line 219
    .line 220
    goto :goto_9

    .line 221
    :cond_f
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v6, v2}, Ljava/lang/String;->charAt(I)C

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    :goto_9
    move/from16 v17, v4

    .line 228
    .line 229
    move v4, v2

    .line 230
    move/from16 v2, v17

    .line 231
    .line 232
    :goto_a
    array-length v6, v9

    .line 233
    if-eq v3, v6, :cond_10

    .line 234
    .line 235
    new-array v6, v3, [I

    .line 236
    .line 237
    invoke-static {v9, v1, v6, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 238
    .line 239
    .line 240
    move-object v9, v6

    .line 241
    :cond_10
    if-ne v4, v10, :cond_11

    .line 242
    .line 243
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 244
    .line 245
    sub-int/2addr v2, v13

    .line 246
    add-int/2addr v1, v2

    .line 247
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 248
    .line 249
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 250
    .line 251
    .line 252
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 253
    .line 254
    iput v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 255
    .line 256
    return-object v9

    .line 257
    :cond_11
    const/16 v1, 0x7d

    .line 258
    .line 259
    if-ne v4, v1, :cond_16

    .line 260
    .line 261
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 262
    .line 263
    add-int/2addr v3, v2

    .line 264
    invoke-virtual {v0, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    if-ne v3, v10, :cond_12

    .line 269
    .line 270
    iput v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 271
    .line 272
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 273
    .line 274
    add-int/2addr v1, v2

    .line 275
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 276
    .line 277
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 278
    .line 279
    .line 280
    goto :goto_b

    .line 281
    :cond_12
    if-ne v3, v12, :cond_13

    .line 282
    .line 283
    const/16 v1, 0xf

    .line 284
    .line 285
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 286
    .line 287
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 288
    .line 289
    add-int/2addr v1, v2

    .line 290
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 291
    .line 292
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 293
    .line 294
    .line 295
    goto :goto_b

    .line 296
    :cond_13
    if-ne v3, v1, :cond_14

    .line 297
    .line 298
    const/16 v1, 0xd

    .line 299
    .line 300
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 301
    .line 302
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 303
    .line 304
    add-int/2addr v1, v2

    .line 305
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 306
    .line 307
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 308
    .line 309
    .line 310
    goto :goto_b

    .line 311
    :cond_14
    const/16 v4, 0x1a

    .line 312
    .line 313
    if-ne v3, v4, :cond_15

    .line 314
    .line 315
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 316
    .line 317
    add-int/2addr v1, v2

    .line 318
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 319
    .line 320
    const/16 v1, 0x14

    .line 321
    .line 322
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 323
    .line 324
    iput-char v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 325
    .line 326
    :goto_b
    const/4 v1, 0x4

    .line 327
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 328
    .line 329
    return-object v9

    .line 330
    :cond_15
    const/4 v2, -0x1

    .line 331
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 332
    .line 333
    const/4 v6, 0x0

    .line 334
    return-object v6

    .line 335
    :cond_16
    const/4 v2, -0x1

    .line 336
    const/4 v6, 0x0

    .line 337
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 338
    .line 339
    return-object v6

    .line 340
    :goto_c
    move v2, v3

    .line 341
    move-object v3, v6

    .line 342
    move v4, v7

    .line 343
    move/from16 v6, v16

    .line 344
    .line 345
    const/4 v7, -0x1

    .line 346
    goto/16 :goto_3

    .line 347
    .line 348
    :cond_17
    const/4 v2, -0x1

    .line 349
    const/4 v6, 0x0

    .line 350
    goto :goto_d

    .line 351
    :cond_18
    move-object v6, v3

    .line 352
    const/4 v2, -0x1

    .line 353
    :goto_d
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 354
    .line 355
    return-object v6
.end method

.method public scanFieldLong(J)J
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 5
    .line 6
    invoke-direct/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    return-wide v3

    .line 15
    :cond_0
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 16
    .line 17
    add-int/lit8 v6, v2, 0x1

    .line 18
    .line 19
    add-int/2addr v5, v2

    .line 20
    iget v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 21
    .line 22
    if-lt v5, v7, :cond_1

    .line 23
    .line 24
    const/16 v5, 0x1a

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v7, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v7, v5}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    :goto_0
    const/16 v7, 0x22

    .line 34
    .line 35
    const/4 v9, 0x1

    .line 36
    if-ne v5, v7, :cond_2

    .line 37
    .line 38
    const/4 v10, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/4 v10, 0x0

    .line 41
    :goto_1
    if-eqz v10, :cond_4

    .line 42
    .line 43
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 44
    .line 45
    add-int/lit8 v2, v2, 0x2

    .line 46
    .line 47
    add-int/2addr v5, v6

    .line 48
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 49
    .line 50
    if-lt v5, v6, :cond_3

    .line 51
    .line 52
    const/16 v5, 0x1a

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v6, v5}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    :goto_2
    move v6, v2

    .line 62
    :cond_4
    const/16 v2, 0x2d

    .line 63
    .line 64
    if-ne v5, v2, :cond_5

    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    :cond_5
    if-eqz v1, :cond_7

    .line 68
    .line 69
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 70
    .line 71
    add-int/lit8 v5, v6, 0x1

    .line 72
    .line 73
    add-int/2addr v2, v6

    .line 74
    iget v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 75
    .line 76
    if-lt v2, v6, :cond_6

    .line 77
    .line 78
    const/16 v2, 0x1a

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_6
    iget-object v6, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v6, v2}, Ljava/lang/String;->charAt(I)C

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    :goto_3
    move v6, v5

    .line 88
    move v5, v2

    .line 89
    :cond_7
    const/16 v2, 0x30

    .line 90
    .line 91
    const/4 v11, -0x1

    .line 92
    if-lt v5, v2, :cond_1b

    .line 93
    .line 94
    const/16 v12, 0x39

    .line 95
    .line 96
    if-gt v5, v12, :cond_1b

    .line 97
    .line 98
    sub-int/2addr v5, v2

    .line 99
    int-to-long v13, v5

    .line 100
    :goto_4
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 101
    .line 102
    add-int/lit8 v15, v6, 0x1

    .line 103
    .line 104
    add-int/2addr v5, v6

    .line 105
    iget v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 106
    .line 107
    if-lt v5, v8, :cond_8

    .line 108
    .line 109
    const/16 v5, 0x1a

    .line 110
    .line 111
    goto :goto_5

    .line 112
    :cond_8
    iget-object v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v8, v5}, Ljava/lang/String;->charAt(I)C

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    :goto_5
    if-lt v5, v2, :cond_9

    .line 119
    .line 120
    if-gt v5, v12, :cond_9

    .line 121
    .line 122
    const-wide/16 v16, 0xa

    .line 123
    .line 124
    mul-long v13, v13, v16

    .line 125
    .line 126
    add-int/lit8 v5, v5, -0x30

    .line 127
    .line 128
    int-to-long v5, v5

    .line 129
    add-long/2addr v13, v5

    .line 130
    move v6, v15

    .line 131
    goto :goto_4

    .line 132
    :cond_9
    const/16 v2, 0x2e

    .line 133
    .line 134
    if-ne v5, v2, :cond_a

    .line 135
    .line 136
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 137
    .line 138
    return-wide v3

    .line 139
    :cond_a
    if-ne v5, v7, :cond_d

    .line 140
    .line 141
    if-nez v10, :cond_b

    .line 142
    .line 143
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 144
    .line 145
    return-wide v3

    .line 146
    :cond_b
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 147
    .line 148
    add-int/lit8 v6, v6, 0x2

    .line 149
    .line 150
    add-int/2addr v2, v15

    .line 151
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 152
    .line 153
    if-lt v2, v5, :cond_c

    .line 154
    .line 155
    const/16 v5, 0x1a

    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_c
    iget-object v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v5, v2}, Ljava/lang/String;->charAt(I)C

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    move v5, v2

    .line 165
    :goto_6
    move v15, v6

    .line 166
    :cond_d
    cmp-long v2, v13, v3

    .line 167
    .line 168
    if-gez v2, :cond_e

    .line 169
    .line 170
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 171
    .line 172
    return-wide v3

    .line 173
    :cond_e
    const/16 v2, 0x10

    .line 174
    .line 175
    const/16 v6, 0x2c

    .line 176
    .line 177
    if-ne v5, v6, :cond_11

    .line 178
    .line 179
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 180
    .line 181
    sub-int/2addr v15, v9

    .line 182
    add-int/2addr v3, v15

    .line 183
    add-int/2addr v3, v9

    .line 184
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 185
    .line 186
    iget v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 187
    .line 188
    if-lt v3, v4, :cond_f

    .line 189
    .line 190
    const/16 v8, 0x1a

    .line 191
    .line 192
    goto :goto_7

    .line 193
    :cond_f
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 194
    .line 195
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 196
    .line 197
    .line 198
    move-result v8

    .line 199
    :goto_7
    iput-char v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 200
    .line 201
    const/4 v3, 0x3

    .line 202
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 203
    .line 204
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 205
    .line 206
    if-eqz v1, :cond_10

    .line 207
    .line 208
    neg-long v13, v13

    .line 209
    :cond_10
    return-wide v13

    .line 210
    :cond_11
    const/16 v7, 0x7d

    .line 211
    .line 212
    if-ne v5, v7, :cond_1a

    .line 213
    .line 214
    iget v5, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 215
    .line 216
    add-int/2addr v5, v15

    .line 217
    invoke-virtual {v0, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-ne v5, v6, :cond_13

    .line 222
    .line 223
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 224
    .line 225
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 226
    .line 227
    add-int/2addr v2, v15

    .line 228
    add-int/2addr v2, v9

    .line 229
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 230
    .line 231
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 232
    .line 233
    if-lt v2, v3, :cond_12

    .line 234
    .line 235
    const/16 v8, 0x1a

    .line 236
    .line 237
    goto :goto_8

    .line 238
    :cond_12
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 239
    .line 240
    invoke-virtual {v3, v2}, Ljava/lang/String;->charAt(I)C

    .line 241
    .line 242
    .line 243
    move-result v8

    .line 244
    :goto_8
    iput-char v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 245
    .line 246
    goto :goto_b

    .line 247
    :cond_13
    const/16 v2, 0x5d

    .line 248
    .line 249
    if-ne v5, v2, :cond_15

    .line 250
    .line 251
    const/16 v2, 0xf

    .line 252
    .line 253
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 254
    .line 255
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 256
    .line 257
    add-int/2addr v2, v15

    .line 258
    add-int/2addr v2, v9

    .line 259
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 260
    .line 261
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 262
    .line 263
    if-lt v2, v3, :cond_14

    .line 264
    .line 265
    const/16 v8, 0x1a

    .line 266
    .line 267
    goto :goto_9

    .line 268
    :cond_14
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 269
    .line 270
    invoke-virtual {v3, v2}, Ljava/lang/String;->charAt(I)C

    .line 271
    .line 272
    .line 273
    move-result v8

    .line 274
    :goto_9
    iput-char v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 275
    .line 276
    goto :goto_b

    .line 277
    :cond_15
    if-ne v5, v7, :cond_17

    .line 278
    .line 279
    const/16 v2, 0xd

    .line 280
    .line 281
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 282
    .line 283
    iget v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 284
    .line 285
    add-int/2addr v2, v15

    .line 286
    add-int/2addr v2, v9

    .line 287
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 288
    .line 289
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 290
    .line 291
    if-lt v2, v3, :cond_16

    .line 292
    .line 293
    const/16 v8, 0x1a

    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_16
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {v3, v2}, Ljava/lang/String;->charAt(I)C

    .line 299
    .line 300
    .line 301
    move-result v8

    .line 302
    :goto_a
    iput-char v8, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 303
    .line 304
    goto :goto_b

    .line 305
    :cond_17
    const/16 v2, 0x1a

    .line 306
    .line 307
    if-ne v5, v2, :cond_19

    .line 308
    .line 309
    const/16 v3, 0x14

    .line 310
    .line 311
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 312
    .line 313
    iget v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 314
    .line 315
    add-int/2addr v3, v15

    .line 316
    iput v3, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 317
    .line 318
    iput-char v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 319
    .line 320
    :goto_b
    const/4 v2, 0x4

    .line 321
    iput v2, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 322
    .line 323
    if-eqz v1, :cond_18

    .line 324
    .line 325
    neg-long v13, v13

    .line 326
    :cond_18
    return-wide v13

    .line 327
    :cond_19
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 328
    .line 329
    return-wide v3

    .line 330
    :cond_1a
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 331
    .line 332
    return-wide v3

    .line 333
    :cond_1b
    iput v11, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 334
    .line 335
    return-wide v3
.end method

.method public scanFieldString(J)Ljava/lang/String;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return-object p1

    .line 12
    :cond_0
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 13
    .line 14
    add-int/lit8 v1, p1, 0x1

    .line 15
    .line 16
    add-int/2addr p2, p1

    .line 17
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 18
    .line 19
    const-string v2, "unclosed str, "

    .line 20
    .line 21
    if-ge p2, p1, :cond_11

    .line 22
    .line 23
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/16 p2, 0x22

    .line 30
    .line 31
    const/4 v3, -0x1

    .line 32
    if-eq p1, p2, :cond_1

    .line 33
    .line 34
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 35
    .line 36
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->stringDefaultValue:Ljava/lang/String;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_1
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 40
    .line 41
    add-int/2addr p1, v1

    .line 42
    iget-object v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v4, p2, p1}, Ljava/lang/String;->indexOf(II)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eq v4, v3, :cond_10

    .line 49
    .line 50
    sget-boolean v2, Lcom/alibaba/fastjson/parser/JSONLexer;->V6:Z

    .line 51
    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v2, p1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    sub-int v2, v4, p1

    .line 62
    .line 63
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 64
    .line 65
    add-int/2addr v5, v1

    .line 66
    invoke-virtual {p0, v5, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->sub_chars(II)[C

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    new-instance v6, Ljava/lang/String;

    .line 71
    .line 72
    invoke-direct {v6, v5, v0, v2}, Ljava/lang/String;-><init>([CII)V

    .line 73
    .line 74
    .line 75
    move-object v2, v6

    .line 76
    :goto_0
    const/16 v5, 0x5c

    .line 77
    .line 78
    invoke-virtual {v2, v5}, Ljava/lang/String;->indexOf(I)I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-eq v6, v3, :cond_6

    .line 83
    .line 84
    const/4 v2, 0x0

    .line 85
    :goto_1
    add-int/lit8 v6, v4, -0x1

    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    :goto_2
    if-ltz v6, :cond_3

    .line 89
    .line 90
    iget-object v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v8, v6}, Ljava/lang/String;->charAt(I)C

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-ne v8, v5, :cond_3

    .line 97
    .line 98
    add-int/lit8 v7, v7, 0x1

    .line 99
    .line 100
    add-int/lit8 v6, v6, -0x1

    .line 101
    .line 102
    const/4 v2, 0x1

    .line 103
    goto :goto_2

    .line 104
    :cond_3
    rem-int/lit8 v7, v7, 0x2

    .line 105
    .line 106
    if-nez v7, :cond_5

    .line 107
    .line 108
    sub-int p1, v4, p1

    .line 109
    .line 110
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 111
    .line 112
    add-int/2addr p2, v1

    .line 113
    invoke-virtual {p0, p2, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->sub_chars(II)[C

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    if-eqz v2, :cond_4

    .line 118
    .line 119
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->readString([CI)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    goto :goto_3

    .line 124
    :cond_4
    new-instance v2, Ljava/lang/String;

    .line 125
    .line 126
    invoke-direct {v2, p2, v0, p1}, Ljava/lang/String;-><init>([CII)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, v5}, Ljava/lang/String;->indexOf(I)I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eq v0, v3, :cond_6

    .line 134
    .line 135
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->readString([CI)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    goto :goto_3

    .line 140
    :cond_5
    iget-object v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 141
    .line 142
    add-int/lit8 v4, v4, 0x1

    .line 143
    .line 144
    invoke-virtual {v6, p2, v4}, Ljava/lang/String;->indexOf(II)I

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    goto :goto_1

    .line 149
    :cond_6
    :goto_3
    add-int/lit8 p1, v4, 0x1

    .line 150
    .line 151
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 152
    .line 153
    const/16 v0, 0x1a

    .line 154
    .line 155
    if-lt p1, p2, :cond_7

    .line 156
    .line 157
    const/16 p1, 0x1a

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_7
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    :goto_4
    const/16 p2, 0x10

    .line 167
    .line 168
    const/16 v1, 0x2c

    .line 169
    .line 170
    if-ne p1, v1, :cond_9

    .line 171
    .line 172
    add-int/lit8 v4, v4, 0x2

    .line 173
    .line 174
    iput v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 175
    .line 176
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 177
    .line 178
    if-lt v4, p1, :cond_8

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_8
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    :goto_5
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 188
    .line 189
    const/4 p1, 0x3

    .line 190
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 191
    .line 192
    iput p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 193
    .line 194
    return-object v2

    .line 195
    :cond_9
    const/16 v5, 0x7d

    .line 196
    .line 197
    if-ne p1, v5, :cond_f

    .line 198
    .line 199
    add-int/lit8 v4, v4, 0x2

    .line 200
    .line 201
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 202
    .line 203
    if-lt v4, p1, :cond_a

    .line 204
    .line 205
    const/16 p1, 0x1a

    .line 206
    .line 207
    goto :goto_6

    .line 208
    :cond_a
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 209
    .line 210
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    :goto_6
    if-ne p1, v1, :cond_b

    .line 215
    .line 216
    iput p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 217
    .line 218
    iput v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 219
    .line 220
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 221
    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_b
    const/16 p2, 0x5d

    .line 225
    .line 226
    if-ne p1, p2, :cond_c

    .line 227
    .line 228
    const/16 p1, 0xf

    .line 229
    .line 230
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 231
    .line 232
    iput v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 233
    .line 234
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 235
    .line 236
    .line 237
    goto :goto_7

    .line 238
    :cond_c
    if-ne p1, v5, :cond_d

    .line 239
    .line 240
    const/16 p1, 0xd

    .line 241
    .line 242
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 243
    .line 244
    iput v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 245
    .line 246
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 247
    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_d
    if-ne p1, v0, :cond_e

    .line 251
    .line 252
    const/16 p1, 0x14

    .line 253
    .line 254
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 255
    .line 256
    iput v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 257
    .line 258
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 259
    .line 260
    :goto_7
    const/4 p1, 0x4

    .line 261
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 262
    .line 263
    return-object v2

    .line 264
    :cond_e
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 265
    .line 266
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->stringDefaultValue:Ljava/lang/String;

    .line 267
    .line 268
    return-object p1

    .line 269
    :cond_f
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 270
    .line 271
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->stringDefaultValue:Ljava/lang/String;

    .line 272
    .line 273
    return-object p1

    .line 274
    :cond_10
    new-instance p1, Lcom/alibaba/fastjson/JSONException;

    .line 275
    .line 276
    new-instance p2, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p2

    .line 295
    invoke-direct {p1, p2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw p1

    .line 299
    :cond_11
    new-instance p1, Lcom/alibaba/fastjson/JSONException;

    .line 300
    .line 301
    new-instance p2, Ljava/lang/StringBuilder;

    .line 302
    .line 303
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p2

    .line 320
    invoke-direct {p1, p2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    throw p1
.end method

.method public scanFieldSymbol(J)J
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 3
    .line 4
    invoke-direct {p0, p1, p2}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchFieldHash(J)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return-wide v0

    .line 13
    :cond_0
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 14
    .line 15
    add-int/lit8 v2, p1, 0x1

    .line 16
    .line 17
    add-int/2addr p2, p1

    .line 18
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 19
    .line 20
    const/4 v3, -0x1

    .line 21
    if-lt p2, p1, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/16 p2, 0x22

    .line 31
    .line 32
    if-eq p1, p2, :cond_2

    .line 33
    .line 34
    :goto_0
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 35
    .line 36
    return-wide v0

    .line 37
    :cond_2
    const-wide v4, -0x340d631b7bdddcdbL    # -7.302176725335867E57

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    :goto_1
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 43
    .line 44
    add-int/lit8 v6, v2, 0x1

    .line 45
    .line 46
    add-int/2addr p1, v2

    .line 47
    iget v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 48
    .line 49
    const/16 v8, 0x1a

    .line 50
    .line 51
    if-lt p1, v7, :cond_3

    .line 52
    .line 53
    const/16 p1, 0x1a

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    iget-object v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v7, p1}, Ljava/lang/String;->charAt(I)C

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    :goto_2
    if-ne p1, p2, :cond_d

    .line 63
    .line 64
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 65
    .line 66
    add-int/lit8 p2, v2, 0x2

    .line 67
    .line 68
    add-int/2addr p1, v6

    .line 69
    iget v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 70
    .line 71
    if-lt p1, v6, :cond_4

    .line 72
    .line 73
    const/16 p1, 0x1a

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    iget-object v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v6, p1}, Ljava/lang/String;->charAt(I)C

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    :goto_3
    const/16 v6, 0x2c

    .line 83
    .line 84
    if-ne p1, v6, :cond_6

    .line 85
    .line 86
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 87
    .line 88
    add-int/lit8 v2, v2, 0x1

    .line 89
    .line 90
    add-int/2addr p1, v2

    .line 91
    add-int/lit8 p1, p1, 0x1

    .line 92
    .line 93
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 94
    .line 95
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 96
    .line 97
    if-lt p1, p2, :cond_5

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_5
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    :goto_4
    iput-char v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 107
    .line 108
    const/4 p1, 0x3

    .line 109
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 110
    .line 111
    return-wide v4

    .line 112
    :cond_6
    const/16 v7, 0x7d

    .line 113
    .line 114
    if-ne p1, v7, :cond_c

    .line 115
    .line 116
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 117
    .line 118
    add-int/2addr p1, p2

    .line 119
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 120
    .line 121
    if-lt p1, p2, :cond_7

    .line 122
    .line 123
    const/16 p1, 0x1a

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_7
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    :goto_5
    if-ne p1, v6, :cond_8

    .line 133
    .line 134
    const/16 p1, 0x10

    .line 135
    .line 136
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 137
    .line 138
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 139
    .line 140
    add-int/lit8 v2, v2, 0x2

    .line 141
    .line 142
    add-int/2addr p1, v2

    .line 143
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 144
    .line 145
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 146
    .line 147
    .line 148
    goto :goto_6

    .line 149
    :cond_8
    const/16 p2, 0x5d

    .line 150
    .line 151
    if-ne p1, p2, :cond_9

    .line 152
    .line 153
    const/16 p1, 0xf

    .line 154
    .line 155
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 156
    .line 157
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 158
    .line 159
    add-int/lit8 v2, v2, 0x2

    .line 160
    .line 161
    add-int/2addr p1, v2

    .line 162
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 165
    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_9
    if-ne p1, v7, :cond_a

    .line 169
    .line 170
    const/16 p1, 0xd

    .line 171
    .line 172
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 173
    .line 174
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 175
    .line 176
    add-int/lit8 v2, v2, 0x2

    .line 177
    .line 178
    add-int/2addr p1, v2

    .line 179
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 180
    .line 181
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 182
    .line 183
    .line 184
    goto :goto_6

    .line 185
    :cond_a
    if-ne p1, v8, :cond_b

    .line 186
    .line 187
    const/16 p1, 0x14

    .line 188
    .line 189
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 190
    .line 191
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 192
    .line 193
    add-int/lit8 v2, v2, 0x2

    .line 194
    .line 195
    add-int/2addr p1, v2

    .line 196
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 197
    .line 198
    iput-char v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 199
    .line 200
    :goto_6
    const/4 p1, 0x4

    .line 201
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 202
    .line 203
    return-wide v4

    .line 204
    :cond_b
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 205
    .line 206
    return-wide v0

    .line 207
    :cond_c
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 208
    .line 209
    return-wide v0

    .line 210
    :cond_d
    int-to-long v7, p1

    .line 211
    xor-long/2addr v4, v7

    .line 212
    const-wide v7, 0x100000001b3L

    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    mul-long v4, v4, v7

    .line 218
    .line 219
    const/16 v2, 0x5c

    .line 220
    .line 221
    if-ne p1, v2, :cond_e

    .line 222
    .line 223
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    .line 224
    .line 225
    return-wide v0

    .line 226
    :cond_e
    move v2, v6

    .line 227
    goto/16 :goto_1
.end method

.method public scanISO8601DateIfMatch(Z)Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    sub-int/2addr v0, v1

    invoke-virtual {p0, p1, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanISO8601DateIfMatch(ZI)Z

    move-result p1

    return p1
.end method

.method public scanISO8601DateIfMatch(ZI)Z
    .locals 36

    move-object/from16 v9, p0

    move/from16 v10, p2

    const/16 v0, 0x2f

    const/16 v11, 0xd

    const/16 v12, 0x39

    const/4 v13, 0x6

    const/4 v14, 0x3

    const/4 v15, 0x2

    const/4 v8, 0x5

    const/16 v16, 0x1

    const/16 v7, 0x30

    const/4 v6, 0x0

    if-nez p1, :cond_4

    if-le v10, v11, :cond_4

    .line 2
    iget v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    invoke-virtual {v9, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v1

    .line 3
    iget v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v9, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    .line 4
    iget v3, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v3, v15

    invoke-virtual {v9, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v3

    .line 5
    iget v4, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v4, v14

    invoke-virtual {v9, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v4

    .line 6
    iget v5, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v5, v5, 0x4

    invoke-virtual {v9, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v5

    .line 7
    iget v11, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v11, v8

    invoke-virtual {v9, v11}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v11

    .line 8
    iget v14, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v14, v10

    add-int/lit8 v14, v14, -0x1

    invoke-virtual {v9, v14}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v14

    .line 9
    iget v8, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v8, v10

    sub-int/2addr v8, v15

    invoke-virtual {v9, v8}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v8

    if-ne v1, v0, :cond_4

    const/16 v1, 0x44

    if-ne v2, v1, :cond_4

    const/16 v1, 0x61

    if-ne v3, v1, :cond_4

    const/16 v1, 0x74

    if-ne v4, v1, :cond_4

    const/16 v1, 0x65

    if-ne v5, v1, :cond_4

    const/16 v1, 0x28

    if-ne v11, v1, :cond_4

    if-ne v14, v0, :cond_4

    const/16 v1, 0x29

    if-ne v8, v1, :cond_4

    const/4 v0, -0x1

    const/4 v1, 0x6

    :goto_0
    if-ge v1, v10, :cond_2

    .line 10
    iget v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v2, v1

    invoke-virtual {v9, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    const/16 v3, 0x2b

    if-ne v2, v3, :cond_0

    move v0, v1

    goto :goto_1

    :cond_0
    if-lt v2, v7, :cond_2

    if-le v2, v12, :cond_1

    goto :goto_2

    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    :goto_2
    const/4 v1, -0x1

    if-ne v0, v1, :cond_3

    return v6

    .line 11
    :cond_3
    iget v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v1, v13

    sub-int/2addr v0, v1

    .line 12
    invoke-direct {v9, v1, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    .line 14
    iget-object v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->timeZone:Ljava/util/TimeZone;

    iget-object v3, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->locale:Ljava/util/Locale;

    invoke-static {v2, v3}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;Ljava/util/Locale;)Ljava/util/Calendar;

    move-result-object v2

    iput-object v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 15
    invoke-virtual {v2, v0, v1}, Ljava/util/Calendar;->setTimeInMillis(J)V

    const/4 v0, 0x5

    .line 16
    iput v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return v16

    :cond_4
    const/16 v11, 0x54

    const/16 v14, 0x10

    const/16 v4, 0x8

    const/16 v3, 0x9

    const/16 v2, 0xe

    const/16 v1, 0x2d

    const/16 v20, 0xa

    if-eq v10, v4, :cond_5

    if-eq v10, v2, :cond_5

    if-ne v10, v14, :cond_6

    .line 17
    iget v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v2, v2, 0xa

    .line 18
    invoke-virtual {v9, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    if-eq v2, v11, :cond_5

    const/16 v5, 0x20

    if-eq v2, v5, :cond_5

    goto :goto_4

    :cond_5
    :goto_3
    const/16 v8, 0x2d

    const/4 v11, 0x5

    const/4 v12, 0x0

    const/16 v13, 0x10

    const/16 v14, 0xe

    const/16 v15, 0x8

    const/16 v21, 0x9

    goto/16 :goto_1a

    :cond_6
    :goto_4
    const/16 v2, 0x11

    if-ne v10, v2, :cond_7

    iget v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v2, v13

    .line 19
    invoke-virtual {v9, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    if-eq v2, v1, :cond_7

    goto :goto_3

    :cond_7
    if-ge v10, v3, :cond_8

    return v6

    .line 20
    :cond_8
    iget v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    invoke-virtual {v9, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    .line 21
    iget v5, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v5, v5, 0x1

    invoke-virtual {v9, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v5

    .line 22
    iget v14, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v14, v15

    invoke-virtual {v9, v14}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v14

    .line 23
    iget v7, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/16 v18, 0x3

    add-int/lit8 v7, v7, 0x3

    invoke-virtual {v9, v7}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v7

    .line 24
    iget v8, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v8, v8, 0x4

    invoke-virtual {v9, v8}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v8

    .line 25
    iget v12, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/16 v19, 0x5

    add-int/lit8 v12, v12, 0x5

    invoke-virtual {v9, v12}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v12

    .line 26
    iget v15, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v15, v13

    invoke-virtual {v9, v15}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v15

    .line 27
    iget v13, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v13, v13, 0x7

    invoke-virtual {v9, v13}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v13

    .line 28
    iget v11, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v11, v4

    invoke-virtual {v9, v11}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v11

    .line 29
    iget v4, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v4, v3

    invoke-virtual {v9, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v4

    const/16 v6, 0x65e5

    if-ne v8, v1, :cond_9

    if-eq v13, v1, :cond_a

    :cond_9
    if-ne v8, v0, :cond_b

    if-ne v13, v0, :cond_b

    :cond_a
    const v8, 0xc77c

    const/16 v13, 0xa

    :goto_5
    move/from16 v35, v11

    move v11, v4

    move v4, v7

    move/from16 v7, v35

    goto/16 :goto_f

    :cond_b
    if-ne v8, v1, :cond_d

    if-ne v15, v1, :cond_d

    const/16 v0, 0x20

    if-ne v11, v0, :cond_c

    move v4, v7

    move v15, v12

    move v11, v13

    const/16 v7, 0x30

    const v8, 0xc77c

    const/16 v12, 0x30

    const/16 v13, 0x8

    goto/16 :goto_f

    :cond_c
    move v4, v7

    move v15, v12

    move v7, v13

    const v8, 0xc77c

    const/16 v12, 0x30

    const/16 v13, 0x9

    goto/16 :goto_f

    :cond_d
    const/16 v0, 0x2e

    if-ne v14, v0, :cond_e

    const/16 v0, 0x2e

    if-eq v12, v0, :cond_f

    :cond_e
    if-ne v14, v1, :cond_10

    if-ne v12, v1, :cond_10

    :cond_f
    move v12, v7

    move v14, v11

    move v7, v2

    move v11, v5

    move v5, v13

    move v2, v15

    const/16 v13, 0xa

    move v15, v8

    const v8, 0xc77c

    goto/16 :goto_f

    :cond_10
    const/16 v0, 0x5e74

    if-eq v8, v0, :cond_12

    const v0, 0xb144

    if-ne v8, v0, :cond_11

    goto :goto_6

    :cond_11
    const/4 v0, 0x0

    return v0

    :cond_12
    :goto_6
    const/16 v0, 0x6708

    if-eq v13, v0, :cond_13

    const v0, 0xc6d4

    if-ne v13, v0, :cond_14

    :cond_13
    const v8, 0xc77c

    goto :goto_c

    :cond_14
    const/16 v0, 0x6708

    if-eq v15, v0, :cond_15

    const v0, 0xc6d4

    if-ne v15, v0, :cond_16

    :cond_15
    const/4 v0, 0x0

    goto :goto_7

    :cond_16
    const/4 v0, 0x0

    return v0

    :goto_7
    const v8, 0xc77c

    if-eq v11, v6, :cond_1a

    if-ne v11, v8, :cond_17

    goto :goto_b

    :cond_17
    if-eq v4, v6, :cond_19

    if-ne v4, v8, :cond_18

    goto :goto_8

    :cond_18
    return v0

    :cond_19
    :goto_8
    move v4, v7

    move v15, v12

    move v7, v13

    :goto_9
    const/16 v12, 0x30

    :goto_a
    const/16 v13, 0xa

    goto :goto_f

    :cond_1a
    :goto_b
    move v4, v7

    move v15, v12

    move v11, v13

    const/16 v7, 0x30

    goto :goto_9

    :goto_c
    if-eq v4, v6, :cond_1e

    if-ne v4, v8, :cond_1b

    goto :goto_e

    .line 30
    :cond_1b
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v0, v0, 0xa

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    if-eq v0, v6, :cond_1d

    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v0, v0, 0xa

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    if-ne v0, v8, :cond_1c

    goto :goto_d

    :cond_1c
    const/4 v0, 0x0

    return v0

    :cond_1d
    :goto_d
    const/16 v13, 0xb

    goto/16 :goto_5

    :cond_1e
    :goto_e
    move v4, v7

    const/16 v7, 0x30

    goto :goto_a

    :goto_f
    move/from16 v27, v2

    move/from16 v28, v5

    move/from16 v29, v14

    move/from16 v30, v4

    move/from16 v31, v12

    move/from16 v32, v15

    move/from16 v33, v7

    move/from16 v34, v11

    .line 31
    invoke-static/range {v27 .. v34}, Lcom/alibaba/fastjson/parser/JSONLexer;->checkDate(CCCCCCII)Z

    move-result v0

    if-nez v0, :cond_1f

    const/16 v26, 0x0

    return v26

    :cond_1f
    const/16 v26, 0x0

    move-object/from16 v0, p0

    const/16 v10, 0x2d

    move v1, v2

    move v2, v5

    const/16 v21, 0x9

    move v3, v14

    const/16 v14, 0x8

    const/16 v14, 0xb

    move v5, v12

    const/4 v12, 0x0

    const/16 v14, 0x65e5

    move v6, v15

    const/16 v15, 0x30

    const v15, 0xc77c

    move v8, v11

    .line 32
    invoke-direct/range {v0 .. v8}, Lcom/alibaba/fastjson/parser/JSONLexer;->setCalendar(CCCCCCCC)V

    .line 33
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v7

    const/16 v0, 0x54

    if-eq v7, v0, :cond_20

    const/16 v0, 0x20

    if-ne v7, v0, :cond_21

    if-nez p1, :cond_21

    :cond_20
    const/4 v11, 0x5

    const/16 v14, 0xe

    goto/16 :goto_13

    :cond_21
    const/16 v0, 0x22

    if-eq v7, v0, :cond_22

    const/16 v0, 0x1a

    if-eq v7, v0, :cond_22

    if-eq v7, v14, :cond_22

    if-ne v7, v15, :cond_23

    :cond_22
    const/4 v11, 0x5

    const/16 v14, 0xe

    goto :goto_12

    :cond_23
    const/16 v0, 0x2b

    if-eq v7, v0, :cond_25

    if-ne v7, v10, :cond_24

    goto :goto_10

    :cond_24
    return v12

    .line 34
    :cond_25
    :goto_10
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    add-int/lit8 v1, v13, 0x6

    if-ne v0, v1, :cond_27

    .line 35
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    const/4 v1, 0x3

    add-int/2addr v0, v1

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    const/16 v1, 0x3a

    if-ne v0, v1, :cond_27

    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    add-int/lit8 v0, v0, 0x4

    .line 36
    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    const/16 v1, 0x30

    if-ne v0, v1, :cond_27

    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    const/4 v11, 0x5

    add-int/2addr v0, v11

    .line 37
    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    if-eq v0, v1, :cond_26

    goto :goto_11

    :cond_26
    const/16 v5, 0x30

    const/16 v6, 0x30

    const/16 v1, 0x30

    const/16 v2, 0x30

    const/16 v3, 0x30

    const/16 v4, 0x30

    move-object/from16 v0, p0

    .line 38
    invoke-virtual/range {v0 .. v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->setTime(CCCCCC)V

    .line 39
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    const/16 v14, 0xe

    invoke-virtual {v0, v14, v12}, Ljava/util/Calendar;->set(II)V

    .line 40
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    iget v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v1, v13

    const/4 v2, 0x2

    add-int/2addr v1, v2

    invoke-virtual {v9, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v1

    invoke-virtual {v9, v7, v0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->setTimeZone(CCC)V

    return v16

    :cond_27
    :goto_11
    return v12

    .line 41
    :goto_12
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    const/16 v1, 0xb

    invoke-virtual {v0, v1, v12}, Ljava/util/Calendar;->set(II)V

    .line 42
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    const/16 v1, 0xc

    invoke-virtual {v0, v1, v12}, Ljava/util/Calendar;->set(II)V

    .line 43
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    const/16 v1, 0xd

    invoke-virtual {v0, v1, v12}, Ljava/util/Calendar;->set(II)V

    .line 44
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    invoke-virtual {v0, v14, v12}, Ljava/util/Calendar;->set(II)V

    .line 45
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    iput v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    iput-char v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 46
    iput v11, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return v16

    :goto_13
    add-int/lit8 v7, v13, 0x9

    move/from16 v10, p2

    const/16 v8, 0x2d

    if-ge v10, v7, :cond_28

    return v12

    .line 47
    :cond_28
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    const/4 v1, 0x3

    add-int/2addr v0, v1

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    const/16 v1, 0x3a

    if-eq v0, v1, :cond_29

    return v12

    .line 48
    :cond_29
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    const/4 v2, 0x6

    add-int/2addr v0, v2

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    if-eq v0, v1, :cond_2a

    return v12

    .line 49
    :cond_2a
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v15

    .line 50
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    const/4 v1, 0x2

    add-int/2addr v0, v1

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v17

    .line 51
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    add-int/lit8 v0, v0, 0x4

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v19

    .line 52
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    add-int/2addr v0, v11

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v24

    .line 53
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    add-int/lit8 v0, v0, 0x7

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v26

    .line 54
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    const/16 v1, 0x8

    add-int/2addr v0, v1

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v25

    move v1, v15

    move/from16 v2, v17

    move/from16 v3, v19

    move/from16 v4, v24

    move/from16 v5, v26

    move/from16 v6, v25

    .line 55
    invoke-static/range {v1 .. v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->checkTime(CCCCCC)Z

    move-result v0

    if-nez v0, :cond_2b

    return v12

    :cond_2b
    move-object/from16 v0, p0

    move v1, v15

    move/from16 v2, v17

    move/from16 v3, v19

    move/from16 v4, v24

    move/from16 v5, v26

    move/from16 v6, v25

    .line 56
    invoke-virtual/range {v0 .. v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->setTime(CCCCCC)V

    .line 57
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    add-int/lit8 v0, v0, 0x9

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    const/16 v1, 0x2e

    if-ne v0, v1, :cond_3d

    add-int/lit8 v0, v13, 0xb

    if-ge v10, v0, :cond_2c

    return v12

    .line 58
    :cond_2c
    iget v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v1, v13

    add-int/lit8 v1, v1, 0xa

    invoke-virtual {v9, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v1

    const/16 v2, 0x30

    if-lt v1, v2, :cond_3c

    const/16 v3, 0x39

    if-le v1, v3, :cond_2d

    goto/16 :goto_19

    :cond_2d
    sub-int/2addr v1, v2

    if-le v10, v0, :cond_2e

    .line 59
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    const/16 v4, 0xb

    add-int/2addr v0, v4

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    if-lt v0, v2, :cond_2e

    if-gt v0, v3, :cond_2e

    mul-int/lit8 v1, v1, 0xa

    sub-int/2addr v0, v2

    add-int/2addr v1, v0

    const/4 v0, 0x2

    :goto_14
    const/4 v2, 0x2

    goto :goto_15

    :cond_2e
    const/4 v0, 0x1

    goto :goto_14

    :goto_15
    if-ne v0, v2, :cond_2f

    .line 60
    iget v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v2, v13

    add-int/lit8 v2, v2, 0xc

    invoke-virtual {v9, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    const/16 v3, 0x30

    if-lt v2, v3, :cond_2f

    const/16 v4, 0x39

    if-gt v2, v4, :cond_2f

    mul-int/lit8 v1, v1, 0xa

    sub-int/2addr v2, v3

    add-int/2addr v1, v2

    const/4 v0, 0x3

    .line 61
    :cond_2f
    iget-object v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    invoke-virtual {v2, v14, v1}, Ljava/util/Calendar;->set(II)V

    .line 62
    iget v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v1, v13

    add-int/lit8 v1, v1, 0xa

    add-int/2addr v1, v0

    invoke-virtual {v9, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v1

    const/16 v2, 0x2b

    if-eq v1, v2, :cond_33

    if-ne v1, v8, :cond_30

    goto :goto_16

    :cond_30
    const/16 v2, 0x5a

    if-ne v1, v2, :cond_32

    .line 63
    iget-object v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    invoke-virtual {v1}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/TimeZone;->getRawOffset()I

    move-result v1

    if-eqz v1, :cond_31

    .line 64
    invoke-static {v12}, Ljava/util/TimeZone;->getAvailableIDs(I)[Ljava/lang/String;

    move-result-object v1

    .line 65
    array-length v2, v1

    if-lez v2, :cond_31

    .line 66
    aget-object v1, v1, v12

    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v1

    .line 67
    iget-object v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    invoke-virtual {v2, v1}, Ljava/util/Calendar;->setTimeZone(Ljava/util/TimeZone;)V

    :cond_31
    const/4 v6, 0x1

    goto/16 :goto_18

    :cond_32
    const/4 v6, 0x0

    goto/16 :goto_18

    .line 68
    :cond_33
    :goto_16
    iget v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v2, v13

    add-int/lit8 v2, v2, 0xa

    add-int/2addr v2, v0

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v9, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    const/16 v3, 0x30

    if-lt v2, v3, :cond_3c

    const/16 v4, 0x31

    if-le v2, v4, :cond_34

    goto/16 :goto_19

    .line 69
    :cond_34
    iget v4, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v4, v13

    add-int/lit8 v4, v4, 0xa

    add-int/2addr v4, v0

    const/4 v5, 0x2

    add-int/2addr v4, v5

    invoke-virtual {v9, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v4

    if-lt v4, v3, :cond_3c

    const/16 v3, 0x39

    if-le v4, v3, :cond_35

    goto/16 :goto_19

    .line 70
    :cond_35
    iget v3, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v3, v13

    add-int/lit8 v3, v3, 0xa

    add-int/2addr v3, v0

    const/4 v5, 0x3

    add-int/2addr v3, v5

    invoke-virtual {v9, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v3

    const/16 v5, 0x3a

    if-ne v3, v5, :cond_38

    .line 71
    iget v3, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v3, v13

    add-int/lit8 v3, v3, 0xa

    add-int/2addr v3, v0

    add-int/lit8 v3, v3, 0x4

    invoke-virtual {v9, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v3

    const/16 v5, 0x30

    if-eq v3, v5, :cond_36

    return v12

    .line 72
    :cond_36
    iget v3, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v3, v13

    add-int/lit8 v3, v3, 0xa

    add-int/2addr v3, v0

    add-int/2addr v3, v11

    invoke-virtual {v9, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v3

    if-eq v3, v5, :cond_37

    return v12

    :cond_37
    const/16 v18, 0x6

    goto :goto_17

    :cond_38
    const/16 v5, 0x30

    if-ne v3, v5, :cond_3a

    .line 73
    iget v3, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v3, v13

    add-int/lit8 v3, v3, 0xa

    add-int/2addr v3, v0

    add-int/lit8 v3, v3, 0x4

    invoke-virtual {v9, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v3

    if-eq v3, v5, :cond_39

    return v12

    :cond_39
    const/16 v18, 0x5

    goto :goto_17

    :cond_3a
    const/16 v18, 0x3

    .line 74
    :goto_17
    invoke-virtual {v9, v1, v2, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->setTimeZone(CCC)V

    move/from16 v6, v18

    .line 75
    :goto_18
    iget v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v13, v13, 0xa

    add-int/2addr v13, v0

    add-int/2addr v13, v6

    add-int/2addr v1, v13

    invoke-virtual {v9, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    const/16 v1, 0x1a

    if-eq v0, v1, :cond_3b

    const/16 v1, 0x22

    if-eq v0, v1, :cond_3b

    return v12

    .line 76
    :cond_3b
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v13

    iput v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    iput-char v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 77
    iput v11, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return v16

    :cond_3c
    :goto_19
    return v12

    .line 78
    :cond_3d
    iget-object v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    invoke-virtual {v1, v14, v12}, Ljava/util/Calendar;->set(II)V

    .line 79
    iget v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v1, v7

    iput v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    invoke-virtual {v9, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v1

    iput-char v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 80
    iput v11, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/16 v1, 0x5a

    if-ne v0, v1, :cond_3e

    .line 81
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/TimeZone;->getRawOffset()I

    move-result v0

    if-eqz v0, :cond_3e

    .line 82
    invoke-static {v12}, Ljava/util/TimeZone;->getAvailableIDs(I)[Ljava/lang/String;

    move-result-object v0

    .line 83
    array-length v1, v0

    if-lez v1, :cond_3e

    .line 84
    aget-object v0, v0, v12

    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v0

    .line 85
    iget-object v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    invoke-virtual {v1, v0}, Ljava/util/Calendar;->setTimeZone(Ljava/util/TimeZone;)V

    :cond_3e
    return v16

    :goto_1a
    if-eqz p1, :cond_3f

    return v12

    .line 86
    :cond_3f
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v1

    .line 87
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    .line 88
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/4 v3, 0x2

    add-int/2addr v0, v3

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v3

    .line 89
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/4 v4, 0x3

    add-int/2addr v0, v4

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v4

    .line 90
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v0, v0, 0x4

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    .line 91
    iget v5, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v5, v11

    invoke-virtual {v9, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v5

    .line 92
    iget v6, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/4 v7, 0x6

    add-int/2addr v6, v7

    invoke-virtual {v9, v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v6

    .line 93
    iget v7, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v7, v7, 0x7

    invoke-virtual {v9, v7}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v7

    .line 94
    iget v11, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v11, v15

    invoke-virtual {v9, v11}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v11

    if-ne v0, v8, :cond_40

    if-ne v7, v8, :cond_40

    const/4 v8, 0x1

    goto :goto_1b

    :cond_40
    const/4 v8, 0x0

    :goto_1b
    if-eqz v8, :cond_41

    if-ne v10, v13, :cond_41

    const/16 v18, 0x1

    goto :goto_1c

    :cond_41
    const/16 v18, 0x0

    :goto_1c
    if-eqz v8, :cond_42

    const/16 v8, 0x11

    if-ne v10, v8, :cond_42

    const/16 v19, 0x1

    goto :goto_1d

    :cond_42
    const/16 v19, 0x0

    :goto_1d
    if-nez v19, :cond_44

    if-eqz v18, :cond_43

    goto :goto_1e

    :cond_43
    move v8, v7

    move v7, v6

    move v6, v5

    move v5, v0

    goto :goto_1f

    .line 95
    :cond_44
    :goto_1e
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v0, v0, 0x9

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    move v8, v0

    move v7, v11

    :goto_1f
    move/from16 v25, v1

    move/from16 v26, v2

    move/from16 v27, v3

    move/from16 v28, v4

    move/from16 v29, v5

    move/from16 v30, v6

    move/from16 v31, v7

    move/from16 v32, v8

    .line 96
    invoke-static/range {v25 .. v32}, Lcom/alibaba/fastjson/parser/JSONLexer;->checkDate(CCCCCCII)Z

    move-result v0

    if-nez v0, :cond_45

    return v12

    :cond_45
    move-object/from16 v0, p0

    .line 97
    invoke-direct/range {v0 .. v8}, Lcom/alibaba/fastjson/parser/JSONLexer;->setCalendar(CCCCCCCC)V

    if-eq v10, v15, :cond_50

    .line 98
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v0, v0, 0x9

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    .line 99
    iget v1, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v1, v1, 0xa

    invoke-virtual {v9, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v1

    .line 100
    iget v2, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/16 v3, 0xb

    add-int/2addr v2, v3

    invoke-virtual {v9, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v2

    .line 101
    iget v3, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v3, v3, 0xc

    invoke-virtual {v9, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v7

    .line 102
    iget v3, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/16 v4, 0xd

    add-int/2addr v3, v4

    invoke-virtual {v9, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v3

    if-eqz v19, :cond_46

    const/16 v4, 0x54

    if-ne v1, v4, :cond_46

    const/16 v4, 0x3a

    if-ne v3, v4, :cond_46

    .line 103
    iget v4, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v4, v13

    invoke-virtual {v9, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v4

    const/16 v5, 0x5a

    if-eq v4, v5, :cond_48

    :cond_46
    if-eqz v18, :cond_49

    const/16 v4, 0x20

    if-eq v1, v4, :cond_47

    const/16 v4, 0x54

    if-ne v1, v4, :cond_49

    :cond_47
    const/16 v4, 0x3a

    if-ne v3, v4, :cond_49

    .line 104
    :cond_48
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v0, v14

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v1

    .line 105
    iget v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v0, v0, 0xf

    invoke-virtual {v9, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v0

    move v11, v2

    const/16 v3, 0x30

    move v2, v0

    move v0, v7

    const/16 v7, 0x30

    :cond_49
    move/from16 v22, v11

    move/from16 v23, v0

    move/from16 v24, v1

    move/from16 v25, v2

    move/from16 v26, v7

    move/from16 v27, v3

    .line 106
    invoke-static/range {v22 .. v27}, Lcom/alibaba/fastjson/parser/JSONLexer;->checkTime(CCCCCC)Z

    move-result v4

    if-nez v4, :cond_4a

    return v12

    :cond_4a
    const/16 v4, 0x11

    if-ne v10, v4, :cond_4f

    if-nez v19, :cond_4f

    .line 107
    iget v4, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v4, v14

    invoke-virtual {v9, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v4

    .line 108
    iget v5, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/lit8 v5, v5, 0xf

    invoke-virtual {v9, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v5

    .line 109
    iget v6, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v6, v13

    invoke-virtual {v9, v6}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    move-result v6

    const/16 v8, 0x30

    if-lt v4, v8, :cond_4e

    const/16 v10, 0x39

    if-le v4, v10, :cond_4b

    goto :goto_20

    :cond_4b
    if-lt v5, v8, :cond_4e

    if-le v5, v10, :cond_4c

    goto :goto_20

    :cond_4c
    if-lt v6, v8, :cond_4e

    if-le v6, v10, :cond_4d

    goto :goto_20

    :cond_4d
    sub-int/2addr v4, v8

    mul-int/lit8 v4, v4, 0x64

    sub-int/2addr v5, v8

    mul-int/lit8 v5, v5, 0xa

    add-int/2addr v4, v5

    sub-int/2addr v6, v8

    add-int/2addr v6, v4

    const/16 v4, 0x30

    goto :goto_21

    :cond_4e
    :goto_20
    return v12

    :cond_4f
    const/16 v4, 0x30

    const/4 v6, 0x0

    :goto_21
    sub-int/2addr v11, v4

    mul-int/lit8 v11, v11, 0xa

    sub-int/2addr v0, v4

    add-int/2addr v0, v11

    sub-int/2addr v1, v4

    mul-int/lit8 v1, v1, 0xa

    sub-int/2addr v2, v4

    add-int/2addr v1, v2

    sub-int/2addr v7, v4

    mul-int/lit8 v7, v7, 0xa

    sub-int/2addr v3, v4

    add-int v2, v7, v3

    move v12, v6

    move v6, v0

    goto :goto_22

    :cond_50
    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v6, 0x0

    .line 110
    :goto_22
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    const/16 v3, 0xb

    invoke-virtual {v0, v3, v6}, Ljava/util/Calendar;->set(II)V

    .line 111
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    const/16 v3, 0xc

    invoke-virtual {v0, v3, v1}, Ljava/util/Calendar;->set(II)V

    .line 112
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    const/16 v1, 0xd

    invoke-virtual {v0, v1, v2}, Ljava/util/Calendar;->set(II)V

    .line 113
    iget-object v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    invoke-virtual {v0, v14, v12}, Ljava/util/Calendar;->set(II)V

    const/4 v0, 0x5

    .line 114
    iput v0, v9, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return v16
.end method

.method public final scanLongValue()J
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 3
    .line 4
    iget-char v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 5
    .line 6
    const/16 v2, 0x2d

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v1, v2, :cond_1

    .line 10
    .line 11
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 12
    .line 13
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 14
    .line 15
    add-int/2addr v0, v3

    .line 16
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 17
    .line 18
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 19
    .line 20
    if-ge v0, v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 29
    .line 30
    const-wide/high16 v0, -0x8000000000000000L

    .line 31
    .line 32
    move-wide v1, v0

    .line 33
    const/4 v0, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v2, "syntax error, "

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_1
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    :goto_0
    const-wide/16 v4, 0x0

    .line 68
    .line 69
    :goto_1
    iget-char v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 70
    .line 71
    const/16 v7, 0x30

    .line 72
    .line 73
    if-lt v6, v7, :cond_5

    .line 74
    .line 75
    const/16 v7, 0x39

    .line 76
    .line 77
    if-gt v6, v7, :cond_5

    .line 78
    .line 79
    add-int/lit8 v6, v6, -0x30

    .line 80
    .line 81
    const-wide v7, -0xcccccccccccccccL

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    const-string v9, ", "

    .line 87
    .line 88
    const-string v10, "error long value, "

    .line 89
    .line 90
    cmp-long v11, v4, v7

    .line 91
    .line 92
    if-ltz v11, :cond_4

    .line 93
    .line 94
    const-wide/16 v7, 0xa

    .line 95
    .line 96
    mul-long v4, v4, v7

    .line 97
    .line 98
    int-to-long v6, v6

    .line 99
    add-long v11, v1, v6

    .line 100
    .line 101
    cmp-long v8, v4, v11

    .line 102
    .line 103
    if-ltz v8, :cond_3

    .line 104
    .line 105
    sub-long/2addr v4, v6

    .line 106
    iget v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 107
    .line 108
    add-int/2addr v6, v3

    .line 109
    iput v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 110
    .line 111
    iget v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 112
    .line 113
    add-int/2addr v6, v3

    .line 114
    iput v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 115
    .line 116
    iget v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 117
    .line 118
    if-lt v6, v7, :cond_2

    .line 119
    .line 120
    const/16 v6, 0x1a

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_2
    iget-object v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    :goto_2
    iput-char v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_3
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 133
    .line 134
    new-instance v1, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw v0

    .line 163
    :cond_4
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 164
    .line 165
    new-instance v1, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw v0

    .line 194
    :cond_5
    if-nez v0, :cond_6

    .line 195
    .line 196
    neg-long v4, v4

    .line 197
    :cond_6
    return-wide v4
.end method

.method public final scanNumber()V
    .locals 9

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 2
    .line 3
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->exp:Z

    .line 7
    .line 8
    iget-char v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 9
    .line 10
    const/16 v3, 0x1a

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    const/16 v5, 0x2d

    .line 14
    .line 15
    if-ne v2, v5, :cond_1

    .line 16
    .line 17
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 18
    .line 19
    add-int/2addr v2, v4

    .line 20
    iput v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 21
    .line 22
    add-int/2addr v0, v4

    .line 23
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 24
    .line 25
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 26
    .line 27
    if-lt v0, v2, :cond_0

    .line 28
    .line 29
    const/16 v0, 0x1a

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    :goto_0
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 39
    .line 40
    :cond_1
    :goto_1
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 41
    .line 42
    const/16 v2, 0x39

    .line 43
    .line 44
    const/16 v6, 0x30

    .line 45
    .line 46
    if-lt v0, v6, :cond_3

    .line 47
    .line 48
    if-gt v0, v2, :cond_3

    .line 49
    .line 50
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 51
    .line 52
    add-int/2addr v0, v4

    .line 53
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 54
    .line 55
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 56
    .line 57
    add-int/2addr v0, v4

    .line 58
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 59
    .line 60
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 61
    .line 62
    if-lt v0, v2, :cond_2

    .line 63
    .line 64
    const/16 v0, 0x1a

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    :goto_2
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    iput-boolean v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->isDouble:Z

    .line 77
    .line 78
    const/16 v1, 0x2e

    .line 79
    .line 80
    if-ne v0, v1, :cond_6

    .line 81
    .line 82
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 83
    .line 84
    add-int/2addr v0, v4

    .line 85
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 86
    .line 87
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 88
    .line 89
    add-int/2addr v0, v4

    .line 90
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 91
    .line 92
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 93
    .line 94
    if-lt v0, v1, :cond_4

    .line 95
    .line 96
    const/16 v0, 0x1a

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    :goto_3
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 106
    .line 107
    iput-boolean v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->isDouble:Z

    .line 108
    .line 109
    :goto_4
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 110
    .line 111
    if-lt v0, v6, :cond_6

    .line 112
    .line 113
    if-gt v0, v2, :cond_6

    .line 114
    .line 115
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 116
    .line 117
    add-int/2addr v0, v4

    .line 118
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 119
    .line 120
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 121
    .line 122
    add-int/2addr v0, v4

    .line 123
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 124
    .line 125
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 126
    .line 127
    if-lt v0, v1, :cond_5

    .line 128
    .line 129
    const/16 v0, 0x1a

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_5
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    :goto_5
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_6
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 142
    .line 143
    const/16 v1, 0x4c

    .line 144
    .line 145
    if-ne v0, v1, :cond_7

    .line 146
    .line 147
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 148
    .line 149
    add-int/2addr v0, v4

    .line 150
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 153
    .line 154
    .line 155
    goto/16 :goto_a

    .line 156
    .line 157
    :cond_7
    const/16 v1, 0x53

    .line 158
    .line 159
    if-ne v0, v1, :cond_8

    .line 160
    .line 161
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 162
    .line 163
    add-int/2addr v0, v4

    .line 164
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 167
    .line 168
    .line 169
    goto/16 :goto_a

    .line 170
    .line 171
    :cond_8
    const/16 v1, 0x42

    .line 172
    .line 173
    if-ne v0, v1, :cond_9

    .line 174
    .line 175
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 176
    .line 177
    add-int/2addr v0, v4

    .line 178
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 181
    .line 182
    .line 183
    goto/16 :goto_a

    .line 184
    .line 185
    :cond_9
    const/16 v1, 0x46

    .line 186
    .line 187
    if-ne v0, v1, :cond_a

    .line 188
    .line 189
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 190
    .line 191
    add-int/2addr v0, v4

    .line 192
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 195
    .line 196
    .line 197
    iput-boolean v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->isDouble:Z

    .line 198
    .line 199
    goto/16 :goto_a

    .line 200
    .line 201
    :cond_a
    const/16 v7, 0x44

    .line 202
    .line 203
    if-ne v0, v7, :cond_b

    .line 204
    .line 205
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 206
    .line 207
    add-int/2addr v0, v4

    .line 208
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 211
    .line 212
    .line 213
    iput-boolean v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->isDouble:Z

    .line 214
    .line 215
    goto/16 :goto_a

    .line 216
    .line 217
    :cond_b
    const/16 v8, 0x65

    .line 218
    .line 219
    if-eq v0, v8, :cond_c

    .line 220
    .line 221
    const/16 v8, 0x45

    .line 222
    .line 223
    if-ne v0, v8, :cond_15

    .line 224
    .line 225
    :cond_c
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 226
    .line 227
    add-int/2addr v0, v4

    .line 228
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 229
    .line 230
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 231
    .line 232
    add-int/2addr v0, v4

    .line 233
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 234
    .line 235
    iget v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 236
    .line 237
    if-lt v0, v8, :cond_d

    .line 238
    .line 239
    const/16 v0, 0x1a

    .line 240
    .line 241
    goto :goto_6

    .line 242
    :cond_d
    iget-object v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {v8, v0}, Ljava/lang/String;->charAt(I)C

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    :goto_6
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 249
    .line 250
    const/16 v8, 0x2b

    .line 251
    .line 252
    if-eq v0, v8, :cond_e

    .line 253
    .line 254
    if-ne v0, v5, :cond_10

    .line 255
    .line 256
    :cond_e
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 257
    .line 258
    add-int/2addr v0, v4

    .line 259
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 260
    .line 261
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 262
    .line 263
    add-int/2addr v0, v4

    .line 264
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 265
    .line 266
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 267
    .line 268
    if-lt v0, v5, :cond_f

    .line 269
    .line 270
    const/16 v0, 0x1a

    .line 271
    .line 272
    goto :goto_7

    .line 273
    :cond_f
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 274
    .line 275
    invoke-virtual {v5, v0}, Ljava/lang/String;->charAt(I)C

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    :goto_7
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 280
    .line 281
    :cond_10
    :goto_8
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 282
    .line 283
    if-lt v0, v6, :cond_12

    .line 284
    .line 285
    if-gt v0, v2, :cond_12

    .line 286
    .line 287
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 288
    .line 289
    add-int/2addr v0, v4

    .line 290
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 291
    .line 292
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 293
    .line 294
    add-int/2addr v0, v4

    .line 295
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 296
    .line 297
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 298
    .line 299
    if-lt v0, v5, :cond_11

    .line 300
    .line 301
    const/16 v0, 0x1a

    .line 302
    .line 303
    goto :goto_9

    .line 304
    :cond_11
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 305
    .line 306
    invoke-virtual {v5, v0}, Ljava/lang/String;->charAt(I)C

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    :goto_9
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 311
    .line 312
    goto :goto_8

    .line 313
    :cond_12
    if-eq v0, v7, :cond_13

    .line 314
    .line 315
    if-ne v0, v1, :cond_14

    .line 316
    .line 317
    :cond_13
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 318
    .line 319
    add-int/2addr v0, v4

    .line 320
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 321
    .line 322
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 323
    .line 324
    .line 325
    :cond_14
    iput-boolean v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->exp:Z

    .line 326
    .line 327
    iput-boolean v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->isDouble:Z

    .line 328
    .line 329
    :cond_15
    :goto_a
    iget-boolean v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->isDouble:Z

    .line 330
    .line 331
    if-eqz v0, :cond_16

    .line 332
    .line 333
    const/4 v0, 0x3

    .line 334
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 335
    .line 336
    goto :goto_b

    .line 337
    :cond_16
    const/4 v0, 0x2

    .line 338
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 339
    .line 340
    :goto_b
    return-void
.end method

.method public final scanNumberValue()Ljava/lang/Number;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 7
    .line 8
    iget-char v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    const/16 v6, 0x2d

    .line 12
    .line 13
    if-ne v3, v6, :cond_1

    .line 14
    .line 15
    iput v5, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 16
    .line 17
    add-int/lit8 v3, v0, 0x1

    .line 18
    .line 19
    iput v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 20
    .line 21
    iget v7, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 22
    .line 23
    if-lt v3, v7, :cond_0

    .line 24
    .line 25
    const/16 v3, 0x1a

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v7, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v7, v3}, Ljava/lang/String;->charAt(I)C

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    :goto_0
    iput-char v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 35
    .line 36
    const-wide/high16 v7, -0x8000000000000000L

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    :goto_1
    const-wide/16 v9, 0x0

    .line 47
    .line 48
    const/4 v11, 0x1

    .line 49
    const/4 v12, 0x0

    .line 50
    :goto_2
    iget-char v13, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 51
    .line 52
    const-wide v14, -0xcccccccccccccccL

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    const/16 v4, 0x12

    .line 58
    .line 59
    const/16 v2, 0x39

    .line 60
    .line 61
    const-wide/16 v16, 0xa

    .line 62
    .line 63
    const/16 v6, 0x30

    .line 64
    .line 65
    if-lt v13, v6, :cond_6

    .line 66
    .line 67
    if-gt v13, v2, :cond_6

    .line 68
    .line 69
    add-int/lit8 v13, v13, -0x30

    .line 70
    .line 71
    if-ge v11, v4, :cond_3

    .line 72
    .line 73
    mul-long v9, v9, v16

    .line 74
    .line 75
    int-to-long v13, v13

    .line 76
    :cond_2
    :goto_3
    sub-long/2addr v9, v13

    .line 77
    goto :goto_4

    .line 78
    :cond_3
    cmp-long v2, v9, v14

    .line 79
    .line 80
    if-gez v2, :cond_4

    .line 81
    .line 82
    const/4 v12, 0x1

    .line 83
    :cond_4
    mul-long v9, v9, v16

    .line 84
    .line 85
    int-to-long v13, v13

    .line 86
    add-long v16, v7, v13

    .line 87
    .line 88
    cmp-long v2, v9, v16

    .line 89
    .line 90
    if-gez v2, :cond_2

    .line 91
    .line 92
    const/4 v12, 0x1

    .line 93
    goto :goto_3

    .line 94
    :goto_4
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 95
    .line 96
    add-int/2addr v2, v5

    .line 97
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 98
    .line 99
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 100
    .line 101
    add-int/2addr v2, v5

    .line 102
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 103
    .line 104
    iget v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 105
    .line 106
    if-lt v2, v4, :cond_5

    .line 107
    .line 108
    const/16 v2, 0x1a

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_5
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v4, v2}, Ljava/lang/String;->charAt(I)C

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    :goto_5
    iput-char v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 118
    .line 119
    add-int/lit8 v11, v11, 0x1

    .line 120
    .line 121
    const/4 v2, 0x0

    .line 122
    const/16 v6, 0x2d

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_6
    const/16 v14, 0x2e

    .line 126
    .line 127
    const/16 v15, 0x46

    .line 128
    .line 129
    const/16 v19, 0x0

    .line 130
    .line 131
    if-ne v13, v14, :cond_10

    .line 132
    .line 133
    iget v13, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 134
    .line 135
    add-int/2addr v13, v5

    .line 136
    iput v13, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 137
    .line 138
    iget v13, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 139
    .line 140
    add-int/2addr v13, v5

    .line 141
    iput v13, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 142
    .line 143
    iget v14, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 144
    .line 145
    if-lt v13, v14, :cond_7

    .line 146
    .line 147
    const/16 v13, 0x1a

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_7
    iget-object v14, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v14, v13}, Ljava/lang/String;->charAt(I)C

    .line 153
    .line 154
    .line 155
    move-result v13

    .line 156
    :goto_6
    iput-char v13, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 157
    .line 158
    const/4 v13, 0x0

    .line 159
    :goto_7
    iget-char v14, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 160
    .line 161
    if-lt v14, v6, :cond_c

    .line 162
    .line 163
    if-gt v14, v2, :cond_c

    .line 164
    .line 165
    add-int/lit8 v13, v13, 0x1

    .line 166
    .line 167
    add-int/lit8 v14, v14, -0x30

    .line 168
    .line 169
    if-ge v11, v4, :cond_9

    .line 170
    .line 171
    mul-long v9, v9, v16

    .line 172
    .line 173
    move/from16 v20, v3

    .line 174
    .line 175
    int-to-long v2, v14

    .line 176
    :cond_8
    :goto_8
    sub-long/2addr v9, v2

    .line 177
    goto :goto_9

    .line 178
    :cond_9
    move/from16 v20, v3

    .line 179
    .line 180
    const-wide v2, -0xcccccccccccccccL

    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    cmp-long v18, v9, v2

    .line 186
    .line 187
    if-gez v18, :cond_a

    .line 188
    .line 189
    const/4 v12, 0x1

    .line 190
    :cond_a
    mul-long v9, v9, v16

    .line 191
    .line 192
    int-to-long v2, v14

    .line 193
    add-long v21, v7, v2

    .line 194
    .line 195
    cmp-long v14, v9, v21

    .line 196
    .line 197
    if-gez v14, :cond_8

    .line 198
    .line 199
    const/4 v12, 0x1

    .line 200
    goto :goto_8

    .line 201
    :goto_9
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 202
    .line 203
    add-int/2addr v2, v5

    .line 204
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 205
    .line 206
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 207
    .line 208
    add-int/2addr v2, v5

    .line 209
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 210
    .line 211
    iget v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 212
    .line 213
    if-lt v2, v3, :cond_b

    .line 214
    .line 215
    const/16 v2, 0x1a

    .line 216
    .line 217
    goto :goto_a

    .line 218
    :cond_b
    iget-object v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 219
    .line 220
    invoke-virtual {v3, v2}, Ljava/lang/String;->charAt(I)C

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    :goto_a
    iput-char v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 225
    .line 226
    add-int/lit8 v11, v11, 0x1

    .line 227
    .line 228
    move/from16 v3, v20

    .line 229
    .line 230
    const/16 v2, 0x39

    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_c
    move/from16 v20, v3

    .line 234
    .line 235
    if-nez v20, :cond_d

    .line 236
    .line 237
    neg-long v9, v9

    .line 238
    :cond_d
    if-eq v14, v15, :cond_e

    .line 239
    .line 240
    const/16 v2, 0x44

    .line 241
    .line 242
    if-ne v14, v2, :cond_f

    .line 243
    .line 244
    :cond_e
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 245
    .line 246
    add-int/2addr v2, v5

    .line 247
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 248
    .line 249
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 250
    .line 251
    .line 252
    :cond_f
    const/4 v2, 0x1

    .line 253
    goto :goto_c

    .line 254
    :cond_10
    move/from16 v20, v3

    .line 255
    .line 256
    if-nez v20, :cond_11

    .line 257
    .line 258
    neg-long v9, v9

    .line 259
    :cond_11
    const/16 v2, 0x4c

    .line 260
    .line 261
    if-ne v13, v2, :cond_13

    .line 262
    .line 263
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 264
    .line 265
    add-int/2addr v2, v5

    .line 266
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 267
    .line 268
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 269
    .line 270
    .line 271
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 272
    .line 273
    .line 274
    move-result-object v19

    .line 275
    :cond_12
    :goto_b
    const/4 v2, 0x0

    .line 276
    const/4 v13, 0x0

    .line 277
    goto :goto_c

    .line 278
    :cond_13
    const/16 v2, 0x53

    .line 279
    .line 280
    if-ne v13, v2, :cond_14

    .line 281
    .line 282
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 283
    .line 284
    add-int/2addr v2, v5

    .line 285
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 286
    .line 287
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 288
    .line 289
    .line 290
    long-to-int v2, v9

    .line 291
    int-to-short v2, v2

    .line 292
    invoke-static {v2}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 293
    .line 294
    .line 295
    move-result-object v19

    .line 296
    goto :goto_b

    .line 297
    :cond_14
    const/16 v2, 0x42

    .line 298
    .line 299
    if-ne v13, v2, :cond_15

    .line 300
    .line 301
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 302
    .line 303
    add-int/2addr v2, v5

    .line 304
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 305
    .line 306
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 307
    .line 308
    .line 309
    long-to-int v2, v9

    .line 310
    int-to-byte v2, v2

    .line 311
    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 312
    .line 313
    .line 314
    move-result-object v19

    .line 315
    goto :goto_b

    .line 316
    :cond_15
    if-ne v13, v15, :cond_16

    .line 317
    .line 318
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 319
    .line 320
    add-int/2addr v2, v5

    .line 321
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 322
    .line 323
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 324
    .line 325
    .line 326
    long-to-float v2, v9

    .line 327
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 328
    .line 329
    .line 330
    move-result-object v19

    .line 331
    goto :goto_b

    .line 332
    :cond_16
    const/16 v2, 0x44

    .line 333
    .line 334
    if-ne v13, v2, :cond_12

    .line 335
    .line 336
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 337
    .line 338
    add-int/2addr v2, v5

    .line 339
    iput v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 340
    .line 341
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 342
    .line 343
    .line 344
    long-to-double v2, v9

    .line 345
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 346
    .line 347
    .line 348
    move-result-object v19

    .line 349
    goto :goto_b

    .line 350
    :goto_c
    iget-char v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 351
    .line 352
    const/16 v4, 0x65

    .line 353
    .line 354
    const/16 v7, 0x2b

    .line 355
    .line 356
    if-eq v3, v4, :cond_18

    .line 357
    .line 358
    const/16 v4, 0x45

    .line 359
    .line 360
    if-ne v3, v4, :cond_17

    .line 361
    .line 362
    goto :goto_d

    .line 363
    :cond_17
    const/4 v3, 0x0

    .line 364
    const/4 v4, 0x0

    .line 365
    goto/16 :goto_14

    .line 366
    .line 367
    :cond_18
    :goto_d
    iget v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 368
    .line 369
    add-int/2addr v3, v5

    .line 370
    iput v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 371
    .line 372
    iget v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 373
    .line 374
    add-int/2addr v3, v5

    .line 375
    iput v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 376
    .line 377
    iget v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 378
    .line 379
    if-lt v3, v4, :cond_19

    .line 380
    .line 381
    const/16 v3, 0x1a

    .line 382
    .line 383
    goto :goto_e

    .line 384
    :cond_19
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 385
    .line 386
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 387
    .line 388
    .line 389
    move-result v3

    .line 390
    :goto_e
    iput-char v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 391
    .line 392
    if-eq v3, v7, :cond_1a

    .line 393
    .line 394
    const/16 v4, 0x2d

    .line 395
    .line 396
    if-ne v3, v4, :cond_1c

    .line 397
    .line 398
    :cond_1a
    iget v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 399
    .line 400
    add-int/2addr v3, v5

    .line 401
    iput v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 402
    .line 403
    iget v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 404
    .line 405
    add-int/2addr v3, v5

    .line 406
    iput v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 407
    .line 408
    iget v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 409
    .line 410
    if-lt v3, v4, :cond_1b

    .line 411
    .line 412
    const/16 v3, 0x1a

    .line 413
    .line 414
    goto :goto_f

    .line 415
    :cond_1b
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 416
    .line 417
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 418
    .line 419
    .line 420
    move-result v3

    .line 421
    :goto_f
    iput-char v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 422
    .line 423
    :cond_1c
    :goto_10
    iget-char v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 424
    .line 425
    if-lt v3, v6, :cond_1e

    .line 426
    .line 427
    const/16 v4, 0x39

    .line 428
    .line 429
    if-gt v3, v4, :cond_1e

    .line 430
    .line 431
    iget v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 432
    .line 433
    add-int/2addr v3, v5

    .line 434
    iput v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 435
    .line 436
    iget v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 437
    .line 438
    add-int/2addr v3, v5

    .line 439
    iput v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 440
    .line 441
    iget v8, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 442
    .line 443
    if-lt v3, v8, :cond_1d

    .line 444
    .line 445
    const/16 v3, 0x1a

    .line 446
    .line 447
    goto :goto_11

    .line 448
    :cond_1d
    iget-object v8, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 449
    .line 450
    invoke-virtual {v8, v3}, Ljava/lang/String;->charAt(I)C

    .line 451
    .line 452
    .line 453
    move-result v3

    .line 454
    :goto_11
    iput-char v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 455
    .line 456
    goto :goto_10

    .line 457
    :cond_1e
    const/16 v4, 0x44

    .line 458
    .line 459
    if-eq v3, v4, :cond_20

    .line 460
    .line 461
    if-ne v3, v15, :cond_1f

    .line 462
    .line 463
    goto :goto_12

    .line 464
    :cond_1f
    const/4 v3, 0x0

    .line 465
    goto :goto_13

    .line 466
    :cond_20
    :goto_12
    iget v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 467
    .line 468
    add-int/2addr v4, v5

    .line 469
    iput v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 470
    .line 471
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 472
    .line 473
    .line 474
    :goto_13
    const/4 v4, 0x1

    .line 475
    :goto_14
    if-nez v2, :cond_24

    .line 476
    .line 477
    if-nez v4, :cond_24

    .line 478
    .line 479
    if-eqz v12, :cond_21

    .line 480
    .line 481
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 482
    .line 483
    sub-int v3, v2, v0

    .line 484
    .line 485
    new-array v3, v3, [C

    .line 486
    .line 487
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 488
    .line 489
    const/4 v5, 0x0

    .line 490
    invoke-virtual {v4, v0, v2, v3, v5}, Ljava/lang/String;->getChars(II[CI)V

    .line 491
    .line 492
    .line 493
    new-instance v0, Ljava/lang/String;

    .line 494
    .line 495
    invoke-direct {v0, v3}, Ljava/lang/String;-><init>([C)V

    .line 496
    .line 497
    .line 498
    new-instance v2, Ljava/math/BigInteger;

    .line 499
    .line 500
    invoke-direct {v2, v0}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    move-object/from16 v19, v2

    .line 504
    .line 505
    :cond_21
    if-nez v19, :cond_23

    .line 506
    .line 507
    const-wide/32 v2, -0x80000000

    .line 508
    .line 509
    .line 510
    cmp-long v0, v9, v2

    .line 511
    .line 512
    if-lez v0, :cond_22

    .line 513
    .line 514
    const-wide/32 v2, 0x7fffffff

    .line 515
    .line 516
    .line 517
    cmp-long v0, v9, v2

    .line 518
    .line 519
    if-gez v0, :cond_22

    .line 520
    .line 521
    long-to-int v0, v9

    .line 522
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 523
    .line 524
    .line 525
    move-result-object v19

    .line 526
    goto :goto_15

    .line 527
    :cond_22
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 528
    .line 529
    .line 530
    move-result-object v19

    .line 531
    :cond_23
    :goto_15
    return-object v19

    .line 532
    :cond_24
    iget v2, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 533
    .line 534
    sub-int/2addr v2, v0

    .line 535
    if-eqz v3, :cond_25

    .line 536
    .line 537
    add-int/lit8 v2, v2, -0x1

    .line 538
    .line 539
    :cond_25
    if-nez v4, :cond_28

    .line 540
    .line 541
    iget v8, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 542
    .line 543
    sget-object v11, Lcom/alibaba/fastjson/parser/Feature;->UseBigDecimal:Lcom/alibaba/fastjson/parser/Feature;

    .line 544
    .line 545
    iget v11, v11, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    .line 546
    .line 547
    and-int/2addr v8, v11

    .line 548
    if-eqz v8, :cond_28

    .line 549
    .line 550
    if-nez v12, :cond_26

    .line 551
    .line 552
    invoke-static {v9, v10, v13}, Ljava/math/BigDecimal;->valueOf(JI)Ljava/math/BigDecimal;

    .line 553
    .line 554
    .line 555
    move-result-object v0

    .line 556
    goto/16 :goto_1c

    .line 557
    .line 558
    :cond_26
    iget-object v3, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 559
    .line 560
    array-length v4, v3

    .line 561
    if-ge v2, v4, :cond_27

    .line 562
    .line 563
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 564
    .line 565
    add-int v5, v0, v2

    .line 566
    .line 567
    const/4 v8, 0x0

    .line 568
    invoke-virtual {v4, v0, v5, v3, v8}, Ljava/lang/String;->getChars(II[CI)V

    .line 569
    .line 570
    .line 571
    iget-object v0, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 572
    .line 573
    goto :goto_16

    .line 574
    :cond_27
    const/4 v8, 0x0

    .line 575
    new-array v3, v2, [C

    .line 576
    .line 577
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 578
    .line 579
    add-int v5, v0, v2

    .line 580
    .line 581
    invoke-virtual {v4, v0, v5, v3, v8}, Ljava/lang/String;->getChars(II[CI)V

    .line 582
    .line 583
    .line 584
    move-object v0, v3

    .line 585
    :goto_16
    new-instance v3, Ljava/math/BigDecimal;

    .line 586
    .line 587
    invoke-direct {v3, v0, v8, v2}, Ljava/math/BigDecimal;-><init>([CII)V

    .line 588
    .line 589
    .line 590
    move-object v0, v3

    .line 591
    goto/16 :goto_1c

    .line 592
    .line 593
    :cond_28
    const/4 v8, 0x0

    .line 594
    iget-object v9, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 595
    .line 596
    array-length v10, v9

    .line 597
    if-ge v2, v10, :cond_29

    .line 598
    .line 599
    iget-object v10, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 600
    .line 601
    add-int v11, v0, v2

    .line 602
    .line 603
    invoke-virtual {v10, v0, v11, v9, v8}, Ljava/lang/String;->getChars(II[CI)V

    .line 604
    .line 605
    .line 606
    iget-object v0, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 607
    .line 608
    goto :goto_17

    .line 609
    :cond_29
    new-array v9, v2, [C

    .line 610
    .line 611
    iget-object v10, v1, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 612
    .line 613
    add-int v11, v0, v2

    .line 614
    .line 615
    invoke-virtual {v10, v0, v11, v9, v8}, Ljava/lang/String;->getChars(II[CI)V

    .line 616
    .line 617
    .line 618
    move-object v0, v9

    .line 619
    :goto_17
    const/16 v9, 0x9

    .line 620
    .line 621
    if-gt v2, v9, :cond_32

    .line 622
    .line 623
    if-nez v4, :cond_32

    .line 624
    .line 625
    :try_start_0
    aget-char v4, v0, v8

    .line 626
    .line 627
    const/16 v8, 0x2d

    .line 628
    .line 629
    if-eq v4, v8, :cond_2b

    .line 630
    .line 631
    if-ne v4, v7, :cond_2a

    .line 632
    .line 633
    goto :goto_18

    .line 634
    :cond_2a
    const/4 v7, 0x1

    .line 635
    goto :goto_19

    .line 636
    :cond_2b
    :goto_18
    aget-char v4, v0, v5

    .line 637
    .line 638
    const/4 v7, 0x2

    .line 639
    :goto_19
    sub-int/2addr v4, v6

    .line 640
    move v6, v4

    .line 641
    const/4 v4, 0x0

    .line 642
    :goto_1a
    if-ge v7, v2, :cond_2e

    .line 643
    .line 644
    aget-char v8, v0, v7

    .line 645
    .line 646
    const/16 v9, 0x2e

    .line 647
    .line 648
    if-ne v8, v9, :cond_2c

    .line 649
    .line 650
    const/4 v4, 0x1

    .line 651
    goto :goto_1b

    .line 652
    :cond_2c
    add-int/lit8 v8, v8, -0x30

    .line 653
    .line 654
    mul-int/lit8 v6, v6, 0xa

    .line 655
    .line 656
    add-int/2addr v6, v8

    .line 657
    if-eqz v4, :cond_2d

    .line 658
    .line 659
    mul-int/lit8 v4, v4, 0xa

    .line 660
    .line 661
    :cond_2d
    :goto_1b
    add-int/lit8 v7, v7, 0x1

    .line 662
    .line 663
    goto :goto_1a

    .line 664
    :catch_0
    move-exception v0

    .line 665
    goto :goto_1d

    .line 666
    :cond_2e
    if-ne v3, v15, :cond_30

    .line 667
    .line 668
    int-to-float v0, v6

    .line 669
    int-to-float v2, v4

    .line 670
    div-float/2addr v0, v2

    .line 671
    if-eqz v20, :cond_2f

    .line 672
    .line 673
    neg-float v0, v0

    .line 674
    :cond_2f
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 675
    .line 676
    .line 677
    move-result-object v0

    .line 678
    return-object v0

    .line 679
    :cond_30
    int-to-double v2, v6

    .line 680
    int-to-double v4, v4

    .line 681
    div-double/2addr v2, v4

    .line 682
    if-eqz v20, :cond_31

    .line 683
    .line 684
    neg-double v2, v2

    .line 685
    :cond_31
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 686
    .line 687
    .line 688
    move-result-object v0

    .line 689
    return-object v0

    .line 690
    :cond_32
    new-instance v4, Ljava/lang/String;

    .line 691
    .line 692
    const/4 v5, 0x0

    .line 693
    invoke-direct {v4, v0, v5, v2}, Ljava/lang/String;-><init>([CII)V

    .line 694
    .line 695
    .line 696
    if-ne v3, v15, :cond_33

    .line 697
    .line 698
    invoke-static {v4}, Ljava/lang/Float;->valueOf(Ljava/lang/String;)Ljava/lang/Float;

    .line 699
    .line 700
    .line 701
    move-result-object v0

    .line 702
    goto :goto_1c

    .line 703
    :cond_33
    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 704
    .line 705
    .line 706
    move-result-wide v2

    .line 707
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 708
    .line 709
    .line 710
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 711
    :goto_1c
    return-object v0

    .line 712
    :goto_1d
    new-instance v2, Lcom/alibaba/fastjson/JSONException;

    .line 713
    .line 714
    new-instance v3, Ljava/lang/StringBuilder;

    .line 715
    .line 716
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 717
    .line 718
    .line 719
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v4

    .line 723
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 724
    .line 725
    .line 726
    const-string v4, ", "

    .line 727
    .line 728
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 729
    .line 730
    .line 731
    invoke-virtual/range {p0 .. p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 732
    .line 733
    .line 734
    move-result-object v4

    .line 735
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 736
    .line 737
    .line 738
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 739
    .line 740
    .line 741
    move-result-object v3

    .line 742
    invoke-direct {v2, v3, v0}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 743
    .line 744
    .line 745
    throw v2
.end method

.method public final scanString()V
    .locals 11

    .line 1
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 2
    .line 3
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    add-int/2addr v1, v2

    .line 7
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v3, v0, v1}, Ljava/lang/String;->indexOf(II)I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v4, -0x1

    .line 14
    if-eq v3, v4, :cond_8

    .line 15
    .line 16
    sub-int v1, v3, v1

    .line 17
    .line 18
    iget v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 19
    .line 20
    add-int/2addr v4, v2

    .line 21
    invoke-virtual {p0, v4, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->sub_chars(II)[C

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    :goto_0
    const/16 v7, 0x5c

    .line 28
    .line 29
    if-lez v1, :cond_4

    .line 30
    .line 31
    add-int/lit8 v8, v1, -0x1

    .line 32
    .line 33
    aget-char v8, v4, v8

    .line 34
    .line 35
    if-ne v8, v7, :cond_4

    .line 36
    .line 37
    add-int/lit8 v8, v1, -0x2

    .line 38
    .line 39
    const/4 v9, 0x1

    .line 40
    :goto_1
    if-ltz v8, :cond_0

    .line 41
    .line 42
    aget-char v10, v4, v8

    .line 43
    .line 44
    if-ne v10, v7, :cond_0

    .line 45
    .line 46
    add-int/lit8 v9, v9, 0x1

    .line 47
    .line 48
    add-int/lit8 v8, v8, -0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    rem-int/lit8 v9, v9, 0x2

    .line 52
    .line 53
    if-nez v9, :cond_1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    iget-object v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 57
    .line 58
    add-int/lit8 v7, v3, 0x1

    .line 59
    .line 60
    invoke-virtual {v6, v0, v7}, Ljava/lang/String;->indexOf(II)I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    sub-int v7, v6, v3

    .line 65
    .line 66
    add-int/2addr v7, v1

    .line 67
    array-length v8, v4

    .line 68
    if-lt v7, v8, :cond_3

    .line 69
    .line 70
    array-length v8, v4

    .line 71
    mul-int/lit8 v8, v8, 0x3

    .line 72
    .line 73
    div-int/lit8 v8, v8, 0x2

    .line 74
    .line 75
    if-ge v8, v7, :cond_2

    .line 76
    .line 77
    move v8, v7

    .line 78
    :cond_2
    new-array v8, v8, [C

    .line 79
    .line 80
    array-length v9, v4

    .line 81
    invoke-static {v4, v5, v8, v5, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 82
    .line 83
    .line 84
    move-object v4, v8

    .line 85
    :cond_3
    iget-object v8, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v8, v3, v6, v4, v1}, Ljava/lang/String;->getChars(II[CI)V

    .line 88
    .line 89
    .line 90
    move v3, v6

    .line 91
    move v1, v7

    .line 92
    const/4 v6, 0x1

    .line 93
    goto :goto_0

    .line 94
    :cond_4
    :goto_2
    if-nez v6, :cond_6

    .line 95
    .line 96
    :goto_3
    if-ge v5, v1, :cond_6

    .line 97
    .line 98
    aget-char v0, v4, v5

    .line 99
    .line 100
    if-ne v0, v7, :cond_5

    .line 101
    .line 102
    const/4 v6, 0x1

    .line 103
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_6
    iput-object v4, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 107
    .line 108
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 109
    .line 110
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 111
    .line 112
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 113
    .line 114
    iput-boolean v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->hasSpecial:Z

    .line 115
    .line 116
    add-int/2addr v3, v2

    .line 117
    iput v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 118
    .line 119
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 120
    .line 121
    if-lt v3, v0, :cond_7

    .line 122
    .line 123
    const/16 v0, 0x1a

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_7
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    :goto_4
    iput-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 133
    .line 134
    const/4 v0, 0x4

    .line 135
    iput v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 136
    .line 137
    return-void

    .line 138
    :cond_8
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 139
    .line 140
    new-instance v1, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 143
    .line 144
    .line 145
    const-string v2, "unclosed str, "

    .line 146
    .line 147
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw v0
.end method

.method public scanStringValue(C)Ljava/lang/String;
    .locals 7

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1, p1, v0}, Ljava/lang/String;->indexOf(II)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-eq v1, v2, :cond_5

    .line 13
    .line 14
    sget-boolean v3, Lcom/alibaba/fastjson/parser/JSONLexer;->V6:Z

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v3, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sub-int v3, v1, v0

    .line 27
    .line 28
    iget v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 29
    .line 30
    add-int/lit8 v5, v5, 0x1

    .line 31
    .line 32
    invoke-virtual {p0, v5, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->sub_chars(II)[C

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    new-instance v6, Ljava/lang/String;

    .line 37
    .line 38
    invoke-direct {v6, v5, v4, v3}, Ljava/lang/String;-><init>([CII)V

    .line 39
    .line 40
    .line 41
    move-object v3, v6

    .line 42
    :goto_0
    const/16 v5, 0x5c

    .line 43
    .line 44
    invoke-virtual {v3, v5}, Ljava/lang/String;->indexOf(I)I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eq v6, v2, :cond_3

    .line 49
    .line 50
    :goto_1
    add-int/lit8 v2, v1, -0x1

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    :goto_2
    if-ltz v2, :cond_1

    .line 54
    .line 55
    iget-object v6, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v6, v2}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-ne v6, v5, :cond_1

    .line 62
    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 64
    .line 65
    add-int/lit8 v2, v2, -0x1

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_1
    rem-int/lit8 v3, v3, 0x2

    .line 69
    .line 70
    if-nez v3, :cond_2

    .line 71
    .line 72
    sub-int p1, v1, v0

    .line 73
    .line 74
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 75
    .line 76
    add-int/lit8 v0, v0, 0x1

    .line 77
    .line 78
    invoke-virtual {p0, v0, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->sub_chars(II)[C

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->readString([CI)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    goto :goto_3

    .line 87
    :cond_2
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 88
    .line 89
    add-int/lit8 v1, v1, 0x1

    .line 90
    .line 91
    invoke-virtual {v2, p1, v1}, Ljava/lang/String;->indexOf(II)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 97
    .line 98
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 99
    .line 100
    iget p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 101
    .line 102
    if-lt v1, p1, :cond_4

    .line 103
    .line 104
    const/16 p1, 0x1a

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_4
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    :goto_4
    iput-char p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 114
    .line 115
    return-object v3

    .line 116
    :cond_5
    new-instance p1, Lcom/alibaba/fastjson/JSONException;

    .line 117
    .line 118
    new-instance v0, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v1, "unclosed str, "

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-direct {p1, v0}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p1
.end method

.method public final scanSymbol(Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;
    .locals 4

    .line 1
    :goto_0
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    const/16 v1, 0x20

    if-eq v0, v1, :cond_6

    const/16 v1, 0xa

    if-eq v0, v1, :cond_6

    const/16 v1, 0xd

    if-eq v0, v1, :cond_6

    const/16 v2, 0x9

    if-eq v0, v2, :cond_6

    const/16 v2, 0xc

    if-eq v0, v2, :cond_6

    const/16 v2, 0x8

    if-ne v0, v2, :cond_0

    goto :goto_1

    :cond_0
    const/16 v2, 0x22

    if-ne v0, v2, :cond_1

    .line 2
    invoke-virtual {p0, p1, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanSymbol(Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    const/16 v2, 0x27

    if-ne v0, v2, :cond_2

    .line 3
    invoke-virtual {p0, p1, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanSymbol(Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    const/16 v2, 0x7d

    const/4 v3, 0x0

    if-ne v0, v2, :cond_3

    .line 4
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 5
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-object v3

    :cond_3
    const/16 v1, 0x2c

    if-ne v0, v1, :cond_4

    .line 6
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    const/16 p1, 0x10

    .line 7
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-object v3

    :cond_4
    const/16 v1, 0x1a

    if-ne v0, v1, :cond_5

    const/16 p1, 0x14

    .line 8
    iput p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    return-object v3

    .line 9
    :cond_5
    invoke-virtual {p0, p1}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanSymbolUnQuoted(Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 10
    :cond_6
    :goto_1
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    goto :goto_0
.end method

.method public scanSymbol(Lcom/alibaba/fastjson/parser/SymbolTable;C)Ljava/lang/String;
    .locals 10

    .line 11
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    .line 12
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    invoke-virtual {v2, p2, v0}, Ljava/lang/String;->indexOf(II)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_b

    sub-int v0, v2, v0

    .line 13
    iget v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    add-int/2addr v3, v1

    invoke-virtual {p0, v3, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->sub_chars(II)[C

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_0
    const/16 v6, 0x5c

    if-lez v0, :cond_4

    add-int/lit8 v7, v0, -0x1

    .line 14
    aget-char v7, v3, v7

    if-ne v7, v6, :cond_4

    add-int/lit8 v7, v0, -0x2

    const/4 v8, 0x1

    :goto_1
    if-ltz v7, :cond_0

    .line 15
    aget-char v9, v3, v7

    if-ne v9, v6, :cond_0

    add-int/lit8 v8, v8, 0x1

    add-int/lit8 v7, v7, -0x1

    goto :goto_1

    .line 16
    :cond_0
    rem-int/lit8 v8, v8, 0x2

    if-nez v8, :cond_1

    goto :goto_2

    .line 17
    :cond_1
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    add-int/lit8 v6, v2, 0x1

    invoke-virtual {v5, p2, v6}, Ljava/lang/String;->indexOf(II)I

    move-result v5

    sub-int v6, v5, v2

    add-int/2addr v6, v0

    .line 18
    array-length v7, v3

    if-lt v6, v7, :cond_3

    .line 19
    array-length v7, v3

    mul-int/lit8 v7, v7, 0x3

    div-int/lit8 v7, v7, 0x2

    if-ge v7, v6, :cond_2

    move v7, v6

    .line 20
    :cond_2
    new-array v7, v7, [C

    .line 21
    array-length v8, v3

    invoke-static {v3, v4, v7, v4, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object v3, v7

    .line 22
    :cond_3
    iget-object v7, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    invoke-virtual {v7, v2, v5, v3, v0}, Ljava/lang/String;->getChars(II[CI)V

    move v2, v5

    move v0, v6

    const/4 v5, 0x1

    goto :goto_0

    :cond_4
    :goto_2
    if-nez v5, :cond_9

    const/4 p2, 0x0

    const/4 v7, 0x0

    :goto_3
    if-ge p2, v0, :cond_6

    .line 23
    aget-char v8, v3, p2

    mul-int/lit8 v7, v7, 0x1f

    add-int/2addr v7, v8

    if-ne v8, v6, :cond_5

    const/4 v5, 0x1

    :cond_5
    add-int/lit8 p2, p2, 0x1

    goto :goto_3

    :cond_6
    if-eqz v5, :cond_7

    .line 24
    invoke-static {v3, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->readString([CI)Ljava/lang/String;

    move-result-object p1

    goto :goto_4

    :cond_7
    const/16 p2, 0x14

    if-ge v0, p2, :cond_8

    .line 25
    invoke-virtual {p1, v3, v4, v0, v7}, Lcom/alibaba/fastjson/parser/SymbolTable;->addSymbol([CIII)Ljava/lang/String;

    move-result-object p1

    goto :goto_4

    :cond_8
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v3, v4, v0}, Ljava/lang/String;-><init>([CII)V

    goto :goto_4

    .line 26
    :cond_9
    invoke-static {v3, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->readString([CI)Ljava/lang/String;

    move-result-object p1

    :goto_4
    add-int/2addr v2, v1

    .line 27
    iput v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 28
    iget p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    if-lt v2, p2, :cond_a

    const/16 p2, 0x1a

    goto :goto_5

    :cond_a
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 29
    invoke-virtual {p2, v2}, Ljava/lang/String;->charAt(I)C

    move-result p2

    :goto_5
    iput-char p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    return-object p1

    .line 30
    :cond_b
    new-instance p1, Lcom/alibaba/fastjson/JSONException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "unclosed str, "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final scanSymbolUnQuoted(Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;
    .locals 5

    .line 1
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 2
    .line 3
    sget-object v1, Lcom/alibaba/fastjson/parser/JSONLexer;->firstIdentifierFlags:[Z

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-ge v0, v2, :cond_1

    .line 7
    .line 8
    aget-boolean v1, v1, v0

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, Lcom/alibaba/fastjson/JSONException;

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v1, "illegal identifier : "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-char v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ", "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {p1, v0}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_1
    :goto_0
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 51
    .line 52
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 56
    .line 57
    :goto_1
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    sget-object v3, Lcom/alibaba/fastjson/parser/JSONLexer;->identifierFlags:[Z

    .line 62
    .line 63
    array-length v4, v3

    .line 64
    if-ge v2, v4, :cond_3

    .line 65
    .line 66
    aget-boolean v3, v3, v2

    .line 67
    .line 68
    if-nez v3, :cond_3

    .line 69
    .line 70
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->charAt(I)C

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    iput-char v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 77
    .line 78
    const/16 v1, 0x12

    .line 79
    .line 80
    iput v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 81
    .line 82
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 83
    .line 84
    const/4 v2, 0x4

    .line 85
    if-ne v1, v2, :cond_2

    .line 86
    .line 87
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 88
    .line 89
    const-string v2, "null"

    .line 90
    .line 91
    iget v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 92
    .line 93
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_2

    .line 98
    .line 99
    const/4 p1, 0x0

    .line 100
    return-object p1

    .line 101
    :cond_2
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 102
    .line 103
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 104
    .line 105
    iget v3, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 106
    .line 107
    invoke-virtual {p1, v1, v2, v3, v0}, Lcom/alibaba/fastjson/parser/SymbolTable;->addSymbol(Ljava/lang/String;III)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    return-object p1

    .line 112
    :cond_3
    mul-int/lit8 v0, v0, 0x1f

    .line 113
    .line 114
    add-int/2addr v0, v2

    .line 115
    iget v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 116
    .line 117
    add-int/2addr v2, v1

    .line 118
    iput v2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 119
    .line 120
    goto :goto_1
.end method

.method public setTime(CCCCCC)V
    .locals 0

    .line 1
    add-int/lit8 p1, p1, -0x30

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0xa

    .line 4
    .line 5
    add-int/lit8 p2, p2, -0x30

    .line 6
    .line 7
    add-int/2addr p1, p2

    .line 8
    add-int/lit8 p3, p3, -0x30

    .line 9
    .line 10
    mul-int/lit8 p3, p3, 0xa

    .line 11
    .line 12
    add-int/lit8 p4, p4, -0x30

    .line 13
    .line 14
    add-int/2addr p3, p4

    .line 15
    add-int/lit8 p5, p5, -0x30

    .line 16
    .line 17
    mul-int/lit8 p5, p5, 0xa

    .line 18
    .line 19
    add-int/lit8 p6, p6, -0x30

    .line 20
    .line 21
    add-int/2addr p5, p6

    .line 22
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 23
    .line 24
    const/16 p4, 0xb

    .line 25
    .line 26
    invoke-virtual {p2, p4, p1}, Ljava/util/Calendar;->set(II)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 30
    .line 31
    const/16 p2, 0xc

    .line 32
    .line 33
    invoke-virtual {p1, p2, p3}, Ljava/util/Calendar;->set(II)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 37
    .line 38
    const/16 p2, 0xd

    .line 39
    .line 40
    invoke-virtual {p1, p2, p5}, Ljava/util/Calendar;->set(II)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public setTimeZone(CCC)V
    .locals 0

    .line 1
    add-int/lit8 p2, p2, -0x30

    .line 2
    .line 3
    mul-int/lit8 p2, p2, 0xa

    .line 4
    .line 5
    add-int/lit8 p3, p3, -0x30

    .line 6
    .line 7
    add-int/2addr p2, p3

    .line 8
    const p3, 0x36ee80

    .line 9
    .line 10
    .line 11
    mul-int p2, p2, p3

    .line 12
    .line 13
    const/16 p3, 0x2d

    .line 14
    .line 15
    if-ne p1, p3, :cond_0

    .line 16
    .line 17
    neg-int p2, p2

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ljava/util/TimeZone;->getRawOffset()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eq p1, p2, :cond_1

    .line 29
    .line 30
    invoke-static {p2}, Ljava/util/TimeZone;->getAvailableIDs(I)[Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    array-length p2, p1

    .line 35
    if-lez p2, :cond_1

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    aget-object p1, p1, p2

    .line 39
    .line 40
    invoke-static {p1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->calendar:Ljava/util/Calendar;

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Ljava/util/Calendar;->setTimeZone(Ljava/util/TimeZone;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method public skipComment()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 2
    .line 3
    .line 4
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 5
    .line 6
    const/16 v1, 0x2f

    .line 7
    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 11
    .line 12
    .line 13
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 14
    .line 15
    const/16 v1, 0xa

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    const/16 v2, 0x2a

    .line 24
    .line 25
    if-ne v0, v2, :cond_5

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 28
    .line 29
    .line 30
    :cond_2
    :goto_0
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 31
    .line 32
    const/16 v3, 0x1a

    .line 33
    .line 34
    if-eq v0, v3, :cond_4

    .line 35
    .line 36
    if-ne v0, v2, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 39
    .line 40
    .line 41
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 42
    .line 43
    if-ne v0, v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    :goto_1
    return-void

    .line 54
    :cond_5
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 55
    .line 56
    const-string v1, "invalid comment"

    .line 57
    .line 58
    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0
.end method

.method public final skipWhitespace()V
    .locals 3

    .line 1
    :goto_0
    iget-char v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 2
    .line 3
    const/16 v1, 0x2f

    .line 4
    .line 5
    if-gt v0, v1, :cond_2

    .line 6
    .line 7
    const/16 v2, 0x20

    .line 8
    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    const/16 v2, 0xd

    .line 12
    .line 13
    if-eq v0, v2, :cond_1

    .line 14
    .line 15
    const/16 v2, 0xa

    .line 16
    .line 17
    if-eq v0, v2, :cond_1

    .line 18
    .line 19
    const/16 v2, 0x9

    .line 20
    .line 21
    if-eq v0, v2, :cond_1

    .line 22
    .line 23
    const/16 v2, 0xc

    .line 24
    .line 25
    if-eq v0, v2, :cond_1

    .line 26
    .line 27
    const/16 v2, 0x8

    .line 28
    .line 29
    if-ne v0, v2, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    if-ne v0, v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->skipComment()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    :goto_1
    invoke-virtual {p0}, Lcom/alibaba/fastjson/parser/JSONLexer;->next()C

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-void
.end method

.method public final stringVal()Ljava/lang/String;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->hasSpecial:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 6
    .line 7
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->readString([CI)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->np:I

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    iget v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sp:I

    .line 19
    .line 20
    invoke-direct {p0, v0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->subString(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    return-object v0
.end method

.method public final sub_chars(II)[C
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ge p2, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 8
    .line 9
    add-int/2addr p2, p1

    .line 10
    invoke-virtual {v1, p1, p2, v0, v2}, Ljava/lang/String;->getChars(II[CI)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    new-array v0, p2, [C

    .line 17
    .line 18
    iput-object v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->sbuf:[C

    .line 19
    .line 20
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 21
    .line 22
    add-int/2addr p2, p1

    .line 23
    invoke-virtual {v1, p1, p2, v0, v2}, Ljava/lang/String;->getChars(II[CI)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final token()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 2
    .line 3
    return v0
.end method
