.class public final Lׅ/sn0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final K:Ljava/util/regex/Pattern;

.field public static final Н:[C


# instance fields
.field public final A:[Ljava/lang/String;

.field public final B:I

.field public X:Ljava/lang/String;

.field public x:I

.field public y:I

.field public final А:[I

.field public final В:I

.field public К:Ljava/util/regex/Matcher;

.field public Х:Ljava/lang/String;

.field public final у:Lׅ/ka1;

.field public х:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "\\[\\d+:\\d\\d\\.\\d\\d\\d?\\]|\\<\\d+:\\d\\d\\.\\d\\d\\d?\\>"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/sn0;->K:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    new-array v0, v0, [C

    .line 11
    .line 12
    fill-array-data v0, :array_0

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/sn0;->Н:[C

    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :array_0
    .array-data 2
        0x3cs
        0x5bs
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x9c4

    .line 5
    .line 6
    iput v0, p0, Lׅ/sn0;->В:I

    .line 7
    .line 8
    const/16 v0, 0x7d0

    .line 9
    .line 10
    iput v0, p0, Lׅ/sn0;->B:I

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    new-array v0, v0, [I

    .line 14
    .line 15
    iput-object v0, p0, Lׅ/sn0;->А:[I

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    new-array v0, v0, [Ljava/lang/String;

    .line 19
    .line 20
    iput-object v0, p0, Lׅ/sn0;->A:[Ljava/lang/String;

    .line 21
    .line 22
    new-instance v0, Lׅ/b0;

    .line 23
    .line 24
    const/16 v1, 0xc

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lׅ/b0;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Lׅ/t52;->В(Lkotlin/jvm/functions/Function0;)Lׅ/ka1;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lׅ/sn0;->у:Lׅ/ka1;

    .line 34
    .line 35
    return-void
.end method

.method public static В(Lׅ/xf0;ILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/ko0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lׅ/ko0;

    .line 10
    .line 11
    invoke-direct {v0, p1, p2}, Lׅ/ko0;-><init>(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p0, v0, Lׅ/ko0;->B:Ljava/lang/String;

    .line 19
    .line 20
    const-string p1, "\n"

    .line 21
    .line 22
    invoke-static {p0, p1, p2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iput-object p0, v0, Lׅ/ko0;->B:Ljava/lang/String;

    .line 27
    .line 28
    return-void
.end method

.method public static Х(Ljava/lang/String;I[II)I
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x1

    .line 3
    aput v1, p2, v0

    .line 4
    .line 5
    const/16 v5, 0xa

    .line 6
    .line 7
    const/high16 v6, -0x80000000

    .line 8
    .line 9
    const/4 v4, -0x1

    .line 10
    move-object v2, p0

    .line 11
    move v3, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/ParseUtils;->A(Ljava/lang/String;IIII[I)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    aget p1, v7, v0

    .line 18
    .line 19
    const/high16 p2, -0x80000000

    .line 20
    .line 21
    if-eq p0, p2, :cond_a

    .line 22
    .line 23
    if-le p1, v3, :cond_a

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-lt p1, p2, :cond_0

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_0
    invoke-virtual {v2, p1}, Ljava/lang/String;->charAt(I)C

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    const/16 v3, 0x3a

    .line 38
    .line 39
    if-eq p2, v3, :cond_1

    .line 40
    .line 41
    aput v1, v7, v0

    .line 42
    .line 43
    return p3

    .line 44
    :cond_1
    aput v1, v7, v0

    .line 45
    .line 46
    add-int/lit8 v3, p1, 0x1

    .line 47
    .line 48
    const/16 v5, 0xa

    .line 49
    .line 50
    const/high16 v6, -0x80000000

    .line 51
    .line 52
    const/4 v4, -0x1

    .line 53
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/ParseUtils;->A(Ljava/lang/String;IIII[I)I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    aget v8, v7, v0

    .line 58
    .line 59
    if-ltz p2, :cond_9

    .line 60
    .line 61
    if-le v8, v3, :cond_9

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-gt v8, v3, :cond_9

    .line 68
    .line 69
    sub-int p1, v8, p1

    .line 70
    .line 71
    const/4 v9, 0x1

    .line 72
    sub-int/2addr p1, v9

    .line 73
    const/4 v10, 0x2

    .line 74
    if-eq p1, v10, :cond_2

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    add-int/lit8 v3, v8, 0x1

    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-ge v3, p1, :cond_8

    .line 84
    .line 85
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    const/16 v4, 0x2e

    .line 90
    .line 91
    if-ne p1, v4, :cond_8

    .line 92
    .line 93
    aput v1, v7, v0

    .line 94
    .line 95
    const/16 v5, 0xa

    .line 96
    .line 97
    const/high16 v6, -0x80000000

    .line 98
    .line 99
    const/4 v4, -0x1

    .line 100
    invoke-static/range {v2 .. v7}, Lcom/maxmpz/utils/ParseUtils;->A(Ljava/lang/String;IIII[I)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    aget v2, v7, v0

    .line 105
    .line 106
    if-gez p1, :cond_3

    .line 107
    .line 108
    aput v1, v7, v0

    .line 109
    .line 110
    return p3

    .line 111
    :cond_3
    if-gt v2, v3, :cond_4

    .line 112
    .line 113
    aput v1, v7, v0

    .line 114
    .line 115
    return p3

    .line 116
    :cond_4
    sub-int v3, v2, v8

    .line 117
    .line 118
    sub-int/2addr v3, v9

    .line 119
    if-eq v3, v9, :cond_6

    .line 120
    .line 121
    if-eq v3, v10, :cond_5

    .line 122
    .line 123
    const/4 v4, 0x3

    .line 124
    if-eq v3, v4, :cond_7

    .line 125
    .line 126
    aput v1, v7, v0

    .line 127
    .line 128
    return p3

    .line 129
    :cond_5
    mul-int/lit8 p1, p1, 0xa

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_6
    mul-int/lit8 p1, p1, 0x64

    .line 133
    .line 134
    :cond_7
    :goto_0
    move v8, v2

    .line 135
    goto :goto_1

    .line 136
    :cond_8
    const/4 p1, 0x0

    .line 137
    :goto_1
    const p3, 0xea60

    .line 138
    .line 139
    .line 140
    mul-int p0, p0, p3

    .line 141
    .line 142
    mul-int/lit16 p2, p2, 0x3e8

    .line 143
    .line 144
    add-int/2addr p2, p0

    .line 145
    add-int/2addr p2, p1

    .line 146
    aput v8, v7, v0

    .line 147
    .line 148
    return p2

    .line 149
    :cond_9
    :goto_2
    aput v1, v7, v0

    .line 150
    .line 151
    return p3

    .line 152
    :cond_a
    :goto_3
    aput v1, v7, v0

    .line 153
    .line 154
    return p3
.end method

.method public static х(ILjava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    add-int/2addr p0, v0

    .line 3
    const/4 v1, 0x4

    .line 4
    const/16 v2, 0x3a

    .line 5
    .line 6
    invoke-static {p1, v2, p0, v1}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, -0x1

    .line 11
    if-eq v1, v2, :cond_3

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    sub-int/2addr v3, v0

    .line 18
    if-ge v1, v3, :cond_3

    .line 19
    .line 20
    if-gt v1, p0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v3, 0x5d

    .line 24
    .line 25
    const/4 v4, 0x6

    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-static {p1, v3, v5, v4}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eq v3, v2, :cond_3

    .line 32
    .line 33
    if-gt v3, v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p1, p0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    add-int/2addr v1, v0

    .line 49
    invoke-virtual {p1, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    aput-object p0, p2, v5

    .line 69
    .line 70
    aput-object p1, p2, v0

    .line 71
    .line 72
    return-object p2

    .line 73
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 74
    return-object p0
.end method


# virtual methods
.method public final A(Ljava/io/BufferedReader;ZLׅ/yo0;Z)Lׅ/rn0;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/sn0;->х:Ljava/lang/String;

    .line 3
    .line 4
    iput-object v0, p0, Lׅ/sn0;->Х:Ljava/lang/String;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/sn0;->X:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput v1, p0, Lׅ/sn0;->x:I

    .line 10
    .line 11
    iput v1, p0, Lׅ/sn0;->y:I

    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    const-string v3, "LrcParser"

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    :try_start_0
    new-instance v0, Lׅ/xf0;

    .line 21
    .line 22
    invoke-direct {v0}, Lׅ/xf0;-><init>()V

    .line 23
    .line 24
    .line 25
    :goto_0
    const/4 p2, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    :cond_1
    :goto_1
    invoke-virtual {p1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    const/4 v6, 0x1

    .line 32
    if-nez v5, :cond_2

    .line 33
    .line 34
    goto :goto_3

    .line 35
    :cond_2
    add-int/2addr p2, v6

    .line 36
    iget v7, p0, Lׅ/sn0;->В:I

    .line 37
    .line 38
    if-lt p2, v7, :cond_3

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    const/4 v8, 0x5

    .line 46
    if-ge v7, v8, :cond_4

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_4
    const/16 v7, 0x5b

    .line 50
    .line 51
    const/4 v9, 0x6

    .line 52
    invoke-static {v5, v7, v1, v9}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    const/4 v9, -0x1

    .line 57
    if-eq v7, v9, :cond_1

    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    sub-int/2addr v9, v8

    .line 64
    if-le v7, v9, :cond_5

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_5
    add-int/lit8 v8, v7, 0x1

    .line 68
    .line 69
    invoke-virtual {v5, v8}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    invoke-static {v8}, Ljava/lang/Character;->isDigit(C)Z

    .line 74
    .line 75
    .line 76
    move-result v9

    .line 77
    if-eqz v9, :cond_c

    .line 78
    .line 79
    iget v8, p0, Lׅ/sn0;->y:I

    .line 80
    .line 81
    invoke-virtual {p0, v5, v7, v8, v0}, Lׅ/sn0;->B(Ljava/lang/String;IILׅ/xf0;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_1

    .line 86
    .line 87
    if-nez v0, :cond_6

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_6
    iget v4, v0, Lׅ/xf0;->B:I

    .line 91
    .line 92
    iget v5, p0, Lׅ/sn0;->B:I

    .line 93
    .line 94
    if-le v4, v5, :cond_b

    .line 95
    .line 96
    :goto_2
    const/4 v4, 0x1

    .line 97
    :goto_3
    if-eqz v4, :cond_a

    .line 98
    .line 99
    if-eqz v0, :cond_7

    .line 100
    .line 101
    iget p1, v0, Lׅ/xf0;->B:I

    .line 102
    .line 103
    if-nez p1, :cond_7

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :catch_0
    move-exception v0

    .line 107
    move-object p1, v0

    .line 108
    goto/16 :goto_6

    .line 109
    .line 110
    :catch_1
    move-exception v0

    .line 111
    move-object p1, v0

    .line 112
    goto/16 :goto_7

    .line 113
    .line 114
    :cond_7
    new-instance p1, Ljava/util/ArrayList;

    .line 115
    .line 116
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 117
    .line 118
    .line 119
    if-eqz v0, :cond_9

    .line 120
    .line 121
    invoke-virtual {v0}, Lׅ/xf0;->х()Lׅ/wf0;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    new-instance p2, Lׅ/bx;

    .line 126
    .line 127
    iget-object v0, p1, Lׅ/vf0;->K:Ljava/lang/Iterable;

    .line 128
    .line 129
    check-cast v0, Lׅ/xf0;

    .line 130
    .line 131
    iget v0, v0, Lׅ/xf0;->B:I

    .line 132
    .line 133
    invoke-direct {p2, v0, v6}, Lׅ/bx;-><init>(IZ)V

    .line 134
    .line 135
    .line 136
    :goto_4
    iget-boolean v0, p1, Lׅ/vf0;->A:Z

    .line 137
    .line 138
    if-eqz v0, :cond_8

    .line 139
    .line 140
    invoke-virtual {p1}, Lׅ/wf0;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {p2, v0}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_8
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->f(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    if-le p2, v6, :cond_9

    .line 157
    .line 158
    new-instance p2, Lׅ/lw;

    .line 159
    .line 160
    const/4 v0, 0x7

    .line 161
    invoke-direct {p2, v0}, Lׅ/lw;-><init>(I)V

    .line 162
    .line 163
    .line 164
    invoke-static {p1, p2}, Lkotlin/collections/CollectionsKt;->с(Ljava/util/ArrayList;Ljava/util/Comparator;)V

    .line 165
    .line 166
    .line 167
    :cond_9
    move-object v5, p1

    .line 168
    const/4 v9, 0x1

    .line 169
    iget-object v6, p0, Lׅ/sn0;->х:Ljava/lang/String;

    .line 170
    .line 171
    iget-object v7, p0, Lׅ/sn0;->Х:Ljava/lang/String;

    .line 172
    .line 173
    iget-object v8, p0, Lׅ/sn0;->X:Ljava/lang/String;

    .line 174
    .line 175
    xor-int/lit8 v11, p4, 0x1

    .line 176
    .line 177
    iget v9, p0, Lׅ/sn0;->x:I

    .line 178
    .line 179
    iget v10, p0, Lׅ/sn0;->y:I

    .line 180
    .line 181
    new-instance v4, Lׅ/yn0;

    .line 182
    .line 183
    move-object/from16 v12, p3

    .line 184
    .line 185
    invoke-direct/range {v4 .. v12}, Lׅ/yn0;-><init>(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLׅ/yo0;)V

    .line 186
    .line 187
    .line 188
    new-instance p1, Lׅ/pn0;

    .line 189
    .line 190
    invoke-direct {p1, v4}, Lׅ/pn0;-><init>(Lׅ/yn0;)V

    .line 191
    .line 192
    .line 193
    return-object p1

    .line 194
    :cond_a
    :goto_5
    sget-object p1, Lׅ/ya0;->В:Lׅ/ya0;

    .line 195
    .line 196
    return-object p1

    .line 197
    :cond_b
    const/4 v9, 0x1

    .line 198
    const/4 v4, 0x1

    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :cond_c
    const/4 v9, 0x1

    .line 202
    invoke-static {v8}, Ljava/lang/Character;->isLetter(C)Z

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    if-eqz v6, :cond_1

    .line 207
    .line 208
    if-nez v4, :cond_1

    .line 209
    .line 210
    iget-object v6, p0, Lׅ/sn0;->A:[Ljava/lang/String;

    .line 211
    .line 212
    invoke-static {v7, v5, v6}, Lׅ/sn0;->х(ILjava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    if-eqz v5, :cond_1

    .line 217
    .line 218
    aget-object v6, v5, v1

    .line 219
    .line 220
    aget-object v5, v5, v9

    .line 221
    .line 222
    invoke-virtual {p0, v6, v5}, Lׅ/sn0;->X(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 223
    .line 224
    .line 225
    goto/16 :goto_1

    .line 226
    .line 227
    :goto_6
    invoke-static {v3, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 228
    .line 229
    .line 230
    new-instance p2, Lׅ/qn0;

    .line 231
    .line 232
    invoke-direct {p2, p1}, Lׅ/qn0;-><init>(Ljava/lang/Exception;)V

    .line 233
    .line 234
    .line 235
    return-object p2

    .line 236
    :goto_7
    invoke-static {v3, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 237
    .line 238
    .line 239
    new-instance p1, Lׅ/on0;

    .line 240
    .line 241
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 242
    .line 243
    .line 244
    return-object p1
.end method

.method public final B(Ljava/lang/String;IILׅ/xf0;)Z
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    add-int/2addr p2, v0

    .line 3
    iget-object v1, p0, Lׅ/sn0;->А:[I

    .line 4
    .line 5
    const/high16 v2, -0x80000000

    .line 6
    .line 7
    invoke-static {p1, p2, v1, v2}, Lׅ/sn0;->Х(Ljava/lang/String;I[II)I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-ne p2, v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_8

    .line 15
    .line 16
    :cond_0
    aget v4, v1, v3

    .line 17
    .line 18
    if-ltz v4, :cond_d

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-ge v4, v5, :cond_d

    .line 25
    .line 26
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    const/16 v6, 0x5d

    .line 31
    .line 32
    if-eq v5, v6, :cond_1

    .line 33
    .line 34
    goto/16 :goto_8

    .line 35
    .line 36
    :cond_1
    if-nez p4, :cond_2

    .line 37
    .line 38
    goto/16 :goto_7

    .line 39
    .line 40
    :cond_2
    add-int/2addr p2, p3

    .line 41
    add-int/2addr v4, v0

    .line 42
    const/4 v5, 0x0

    .line 43
    :goto_0
    add-int/lit8 v7, v4, 0x1

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    if-ge v7, v8, :cond_5

    .line 50
    .line 51
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    const/16 v9, 0x5b

    .line 56
    .line 57
    if-ne v8, v9, :cond_5

    .line 58
    .line 59
    invoke-static {p1, v7, v1, v2}, Lׅ/sn0;->Х(Ljava/lang/String;I[II)I

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    aget v8, v1, v3

    .line 64
    .line 65
    if-eq v7, v2, :cond_5

    .line 66
    .line 67
    if-ltz v8, :cond_5

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    if-ge v8, v9, :cond_5

    .line 74
    .line 75
    invoke-virtual {p1, v8}, Ljava/lang/String;->charAt(I)C

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    if-eq v9, v6, :cond_3

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    add-int/lit8 v4, v8, 0x1

    .line 83
    .line 84
    add-int/2addr v7, p3

    .line 85
    if-nez v5, :cond_4

    .line 86
    .line 87
    iget-object v5, p0, Lׅ/sn0;->у:Lׅ/ka1;

    .line 88
    .line 89
    invoke-virtual {v5}, Lׅ/ka1;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    check-cast v5, Lׅ/cx;

    .line 94
    .line 95
    iput v3, v5, Lׅ/cx;->B:I

    .line 96
    .line 97
    :cond_4
    invoke-virtual {v5, v7}, Lׅ/cx;->В(I)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_5
    :goto_1
    invoke-virtual {p1, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 106
    .line 107
    .line 108
    move-result p3

    .line 109
    const/4 v1, -0x1

    .line 110
    if-gtz p3, :cond_7

    .line 111
    .line 112
    :cond_6
    const/4 v2, -0x1

    .line 113
    goto :goto_4

    .line 114
    :cond_7
    const/4 v2, 0x0

    .line 115
    :goto_2
    if-ge v2, p3, :cond_6

    .line 116
    .line 117
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    sget-object v6, Lׅ/sn0;->Н:[C

    .line 122
    .line 123
    array-length v7, v6

    .line 124
    const/4 v8, 0x0

    .line 125
    :goto_3
    if-ge v8, v7, :cond_9

    .line 126
    .line 127
    aget-char v9, v6, v8

    .line 128
    .line 129
    if-ne v4, v9, :cond_8

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_8
    add-int/lit8 v8, v8, 0x1

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_9
    add-int/lit8 v2, v2, 0x1

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :goto_4
    if-ne v2, v1, :cond_a

    .line 139
    .line 140
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    goto :goto_5

    .line 149
    :cond_a
    iget-object p3, p0, Lׅ/sn0;->К:Ljava/util/regex/Matcher;

    .line 150
    .line 151
    const-string v1, ""

    .line 152
    .line 153
    if-nez p3, :cond_b

    .line 154
    .line 155
    sget-object p3, Lׅ/sn0;->K:Ljava/util/regex/Pattern;

    .line 156
    .line 157
    invoke-virtual {p3, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    iput-object p3, p0, Lׅ/sn0;->К:Ljava/util/regex/Matcher;

    .line 162
    .line 163
    :cond_b
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p3, p1}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p1, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    :goto_5
    invoke-static {p4, p2, p1}, Lׅ/sn0;->В(Lׅ/xf0;ILjava/lang/String;)V

    .line 183
    .line 184
    .line 185
    if-eqz v5, :cond_c

    .line 186
    .line 187
    iget p2, v5, Lׅ/cx;->B:I

    .line 188
    .line 189
    :goto_6
    if-ge v3, p2, :cond_c

    .line 190
    .line 191
    invoke-virtual {v5, v3}, Lׅ/cx;->B(I)I

    .line 192
    .line 193
    .line 194
    move-result p3

    .line 195
    invoke-static {p4, p3, p1}, Lׅ/sn0;->В(Lׅ/xf0;ILjava/lang/String;)V

    .line 196
    .line 197
    .line 198
    add-int/lit8 v3, v3, 0x1

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_c
    :goto_7
    return v0

    .line 202
    :cond_d
    :goto_8
    return v3
.end method

.method public final X(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_c

    .line 2
    .line 3
    invoke-static {p1}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    if-eqz p2, :cond_c

    .line 12
    .line 13
    invoke-static {p2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const v1, -0x41f1c51a

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    if-eq v0, v1, :cond_a

    .line 29
    .line 30
    const v1, -0x3cc89b6d

    .line 31
    .line 32
    .line 33
    if-eq v0, v1, :cond_8

    .line 34
    .line 35
    const/16 v1, 0xc2b

    .line 36
    .line 37
    if-eq v0, v1, :cond_6

    .line 38
    .line 39
    const/16 v1, 0xc31

    .line 40
    .line 41
    if-eq v0, v1, :cond_4

    .line 42
    .line 43
    const/16 v1, 0xe75

    .line 44
    .line 45
    if-eq v0, v1, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const-string v0, "ti"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    iput-object p2, p0, Lׅ/sn0;->X:Ljava/lang/String;

    .line 58
    .line 59
    return-void

    .line 60
    :cond_4
    const-string v0, "ar"

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_5

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_5
    iput-object p2, p0, Lׅ/sn0;->Х:Ljava/lang/String;

    .line 70
    .line 71
    return-void

    .line 72
    :cond_6
    const-string v0, "al"

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_7

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_7
    iput-object p2, p0, Lׅ/sn0;->х:Ljava/lang/String;

    .line 82
    .line 83
    return-void

    .line 84
    :cond_8
    const-string v0, "offset"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_9

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_9
    const/4 p1, -0x1

    .line 94
    const/16 v0, 0xa

    .line 95
    .line 96
    invoke-static {p2, v2, p1, v0, v2}, Lcom/maxmpz/utils/ParseUtils;->parseInt(Ljava/lang/String;IIII)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    neg-int p1, p1

    .line 101
    iput p1, p0, Lׅ/sn0;->y:I

    .line 102
    .line 103
    return-void

    .line 104
    :cond_a
    const-string v0, "length"

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    if-nez p1, :cond_b

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_b
    iget-object p1, p0, Lׅ/sn0;->А:[I

    .line 114
    .line 115
    invoke-static {p2, v2, p1, v2}, Lׅ/sn0;->Х(Ljava/lang/String;I[II)I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    iput p1, p0, Lׅ/sn0;->x:I

    .line 120
    .line 121
    :cond_c
    :goto_0
    return-void
.end method

.method public final А(Landroid/content/Context;Lׅ/gk1;Ljava/lang/String;ZZZ)Lׅ/rn0;
    .locals 3

    .line 1
    const-string v0, "LrcParser"

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    sget-object p4, Lׅ/sk;->B:Ljava/nio/charset/Charset;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p4, Lׅ/sk;->В:Ljava/nio/charset/Charset;

    .line 9
    .line 10
    :goto_0
    const/4 v1, 0x0

    .line 11
    :try_start_0
    invoke-virtual {p2, p1, p3}, Lׅ/gk1;->О(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    new-instance p1, Ljava/io/FileNotFoundException;

    .line 18
    .line 19
    invoke-direct {p1, p3}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    new-instance p1, Lׅ/on0;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    return-object p1

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_2

    .line 37
    :catch_1
    move-exception p1

    .line 38
    goto :goto_3

    .line 39
    :catch_2
    move-exception p1

    .line 40
    goto :goto_4

    .line 41
    :cond_1
    :try_start_1
    new-instance p2, Ljava/io/BufferedReader;

    .line 42
    .line 43
    new-instance v2, Lׅ/o42;

    .line 44
    .line 45
    invoke-direct {v2, p1, p4}, Lׅ/o42;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 46
    .line 47
    .line 48
    const/16 p4, 0x4000

    .line 49
    .line 50
    invoke-direct {p2, v2, p4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    .line 53
    :try_start_2
    new-instance p4, Lׅ/uo0;

    .line 54
    .line 55
    invoke-direct {p4, p3}, Lׅ/uo0;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p2, p5, p4, p6}, Lׅ/sn0;->A(Ljava/io/BufferedReader;ZLׅ/yo0;Z)Lׅ/rn0;

    .line 59
    .line 60
    .line 61
    move-result-object p4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 62
    :try_start_3
    invoke-virtual {p2}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 63
    .line 64
    .line 65
    :try_start_4
    invoke-interface {p1}, Ljava/io/Closeable;->close()V
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 66
    .line 67
    .line 68
    return-object p4

    .line 69
    :catchall_0
    move-exception p2

    .line 70
    goto :goto_1

    .line 71
    :catchall_1
    move-exception p4

    .line 72
    :try_start_5
    throw p4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 73
    :catchall_2
    move-exception p5

    .line 74
    :try_start_6
    invoke-static {p2, p4}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw p5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 78
    :goto_1
    :try_start_7
    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 79
    :catchall_3
    move-exception p4

    .line 80
    :try_start_8
    invoke-static {p1, p2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    throw p4
    :try_end_8
    .catch Ljava/lang/SecurityException; {:try_start_8 .. :try_end_8} :catch_2
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_1
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    .line 84
    :goto_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string p4, "Failed to open or read LRC path="

    .line 87
    .line 88
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-static {v0, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 99
    .line 100
    .line 101
    new-instance p2, Lׅ/qn0;

    .line 102
    .line 103
    invoke-direct {p2, p1}, Lׅ/qn0;-><init>(Ljava/lang/Exception;)V

    .line 104
    .line 105
    .line 106
    return-object p2

    .line 107
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 112
    .line 113
    .line 114
    new-instance p1, Lׅ/on0;

    .line 115
    .line 116
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 117
    .line 118
    .line 119
    return-object p1

    .line 120
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 125
    .line 126
    .line 127
    new-instance p1, Lׅ/on0;

    .line 128
    .line 129
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 130
    .line 131
    .line 132
    return-object p1
.end method
