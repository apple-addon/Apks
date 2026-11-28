.class public final LBd/r;
.super Ljava/text/DateFormat;
.source "MusicApp"


# static fields
.field public static final f:Ljava/util/regex/Pattern;

.field public static final g:Ljava/util/regex/Pattern;

.field public static final h:[Ljava/lang/String;

.field public static final j:Ljava/util/TimeZone;

.field public static final k:Ljava/util/Locale;

.field public static final l:Ljava/text/SimpleDateFormat;

.field public static final x:LBd/r;

.field public static final y:Ljava/util/GregorianCalendar;


# instance fields
.field public transient a:Ljava/util/TimeZone;

.field public final b:Ljava/util/Locale;

.field public c:Ljava/lang/Boolean;

.field public transient d:Ljava/util/Calendar;

.field public transient e:Ljava/text/DateFormat;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-string v0, "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LBd/r;->f:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    :try_start_0
    const-string v0, "\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    sput-object v0, LBd/r;->g:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    const-string v0, "yyyy-MM-dd\'T\'HH:mm:ss.SSSZ"

    .line 18
    .line 19
    const-string v1, "yyyy-MM-dd\'T\'HH:mm:ss.SSS"

    .line 20
    .line 21
    const-string v2, "EEE, dd MMM yyyy HH:mm:ss zzz"

    .line 22
    .line 23
    const-string v3, "yyyy-MM-dd"

    .line 24
    .line 25
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sput-object v1, LBd/r;->h:[Ljava/lang/String;

    .line 30
    .line 31
    const-string v1, "UTC"

    .line 32
    .line 33
    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sput-object v1, LBd/r;->j:Ljava/util/TimeZone;

    .line 38
    .line 39
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 40
    .line 41
    sput-object v3, LBd/r;->k:Ljava/util/Locale;

    .line 42
    .line 43
    new-instance v4, Ljava/text/SimpleDateFormat;

    .line 44
    .line 45
    invoke-direct {v4, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 46
    .line 47
    .line 48
    sput-object v4, LBd/r;->l:Ljava/text/SimpleDateFormat;

    .line 49
    .line 50
    invoke-virtual {v4, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 51
    .line 52
    .line 53
    new-instance v2, Ljava/text/SimpleDateFormat;

    .line 54
    .line 55
    invoke-direct {v2, v0, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, LBd/r;

    .line 62
    .line 63
    invoke-direct {v0}, LBd/r;-><init>()V

    .line 64
    .line 65
    .line 66
    sput-object v0, LBd/r;->x:LBd/r;

    .line 67
    .line 68
    new-instance v0, Ljava/util/GregorianCalendar;

    .line 69
    .line 70
    invoke-direct {v0, v1, v3}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;Ljava/util/Locale;)V

    .line 71
    .line 72
    .line 73
    sput-object v0, LBd/r;->y:Ljava/util/GregorianCalendar;

    .line 74
    .line 75
    return-void

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    new-instance v1, Ljava/lang/RuntimeException;

    .line 78
    .line 79
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    throw v1
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/text/DateFormat;-><init>()V

    .line 2
    sget-object v0, LBd/r;->k:Ljava/util/Locale;

    iput-object v0, p0, LBd/r;->b:Ljava/util/Locale;

    return-void
.end method

.method public constructor <init>(Ljava/util/TimeZone;Ljava/util/Locale;Ljava/lang/Boolean;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/text/DateFormat;-><init>()V

    .line 4
    iput-object p1, p0, LBd/r;->a:Ljava/util/TimeZone;

    .line 5
    iput-object p2, p0, LBd/r;->b:Ljava/util/Locale;

    .line 6
    iput-object p3, p0, LBd/r;->c:Ljava/lang/Boolean;

    return-void
.end method

.method public static b(ILjava/lang/String;)I
    .locals 1

    .line 1
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x30

    .line 6
    .line 7
    mul-int/lit8 v0, v0, 0xa

    .line 8
    .line 9
    add-int/lit8 p0, p0, 0x1

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/lit8 p0, p0, -0x30

    .line 16
    .line 17
    add-int/2addr p0, v0

    .line 18
    return p0
.end method

.method public static c(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    add-int/lit8 v0, v0, -0x30

    .line 7
    .line 8
    mul-int/lit16 v0, v0, 0x3e8

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x30

    .line 16
    .line 17
    mul-int/lit8 v1, v1, 0x64

    .line 18
    .line 19
    add-int/2addr v1, v0

    .line 20
    const/4 v0, 0x2

    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    add-int/lit8 v0, v0, -0x30

    .line 26
    .line 27
    mul-int/lit8 v0, v0, 0xa

    .line 28
    .line 29
    add-int/2addr v0, v1

    .line 30
    const/4 v1, 0x3

    .line 31
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    add-int/lit8 p0, p0, -0x30

    .line 36
    .line 37
    add-int/2addr p0, v0

    .line 38
    return p0
.end method

.method public static g(Ljava/lang/StringBuffer;I)V
    .locals 3

    .line 1
    div-int/lit8 v0, p1, 0xa

    .line 2
    .line 3
    const/16 v1, 0x30

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    add-int/lit8 v2, v0, 0x30

    .line 12
    .line 13
    int-to-char v2, v2

    .line 14
    invoke-virtual {p0, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    mul-int/lit8 v0, v0, 0xa

    .line 18
    .line 19
    sub-int/2addr p1, v0

    .line 20
    :goto_0
    add-int/2addr p1, v1

    .line 21
    int-to-char p1, p1

    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static h(Ljava/lang/StringBuffer;I)V
    .locals 2

    .line 1
    div-int/lit8 v0, p1, 0x64

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x30

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/16 v1, 0x63

    .line 15
    .line 16
    if-le v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-static {p0, v0}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 23
    .line 24
    .line 25
    :goto_0
    mul-int/lit8 v0, v0, 0x64

    .line 26
    .line 27
    sub-int/2addr p1, v0

    .line 28
    :goto_1
    invoke-static {p0, p1}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/TimeZone;)Ljava/util/Calendar;
    .locals 2

    .line 1
    iget-object v0, p0, LBd/r;->d:Ljava/util/Calendar;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LBd/r;->y:Ljava/util/GregorianCalendar;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/Calendar;->clone()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/Calendar;

    .line 12
    .line 13
    iput-object v0, p0, LBd/r;->d:Ljava/util/Calendar;

    .line 14
    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/util/Calendar;->setTimeZone(Ljava/util/TimeZone;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, LBd/r;->isLenient()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    invoke-virtual {v0, p0}, Ljava/util/Calendar;->setLenient(Z)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LBd/r;

    .line 2
    .line 3
    iget-object v1, p0, LBd/r;->a:Ljava/util/TimeZone;

    .line 4
    .line 5
    iget-object v2, p0, LBd/r;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    iget-object p0, p0, LBd/r;->b:Ljava/util/Locale;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0, v2}, LBd/r;-><init>(Ljava/util/TimeZone;Ljava/util/Locale;Ljava/lang/Boolean;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final e(Ljava/lang/String;)Ljava/util/Date;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;,
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    iget-object v3, v0, LBd/r;->a:Ljava/util/TimeZone;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    add-int/lit8 v3, v2, -0x1

    .line 14
    .line 15
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/16 v4, 0x5a

    .line 20
    .line 21
    if-eq v4, v3, :cond_0

    .line 22
    .line 23
    iget-object v3, v0, LBd/r;->a:Ljava/util/TimeZone;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, LBd/r;->j:Ljava/util/TimeZone;

    .line 27
    .line 28
    :goto_0
    invoke-virtual {v0, v3}, LBd/r;->a(Ljava/util/TimeZone;)Ljava/util/Calendar;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v4}, Ljava/util/Calendar;->clear()V

    .line 33
    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    const-string v11, "Cannot parse date \""

    .line 37
    .line 38
    const/16 v5, 0x8

    .line 39
    .line 40
    const/16 v12, 0xa

    .line 41
    .line 42
    const/4 v6, 0x5

    .line 43
    const/16 v13, 0xe

    .line 44
    .line 45
    const/4 v14, 0x0

    .line 46
    if-gt v2, v12, :cond_2

    .line 47
    .line 48
    sget-object v2, LBd/r;->f:Ljava/util/regex/Pattern;

    .line 49
    .line 50
    invoke-virtual {v2, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    invoke-static {v1}, LBd/r;->c(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-static {v6, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    add-int/lit8 v6, v2, -0x1

    .line 69
    .line 70
    invoke-static {v5, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    const/4 v10, 0x0

    .line 75
    const/4 v8, 0x0

    .line 76
    const/4 v9, 0x0

    .line 77
    move v5, v0

    .line 78
    invoke-virtual/range {v4 .. v10}, Ljava/util/Calendar;->set(IIIIII)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4, v13, v14}, Ljava/util/Calendar;->set(II)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0

    .line 89
    :cond_1
    const-string v2, "yyyy-MM-dd"

    .line 90
    .line 91
    goto/16 :goto_6

    .line 92
    .line 93
    :cond_2
    sget-object v7, LBd/r;->g:Ljava/util/regex/Pattern;

    .line 94
    .line 95
    invoke-virtual {v7, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 96
    .line 97
    .line 98
    move-result-object v15

    .line 99
    invoke-virtual {v15}, Ljava/util/regex/Matcher;->matches()Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_d

    .line 104
    .line 105
    const/4 v0, 0x2

    .line 106
    invoke-virtual {v15, v0}, Ljava/util/regex/Matcher;->start(I)I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    invoke-virtual {v15, v0}, Ljava/util/regex/Matcher;->end(I)I

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    sub-int v9, v8, v7

    .line 115
    .line 116
    const/16 v10, 0x10

    .line 117
    .line 118
    if-le v9, v3, :cond_5

    .line 119
    .line 120
    move/from16 v16, v12

    .line 121
    .line 122
    add-int/lit8 v12, v7, 0x1

    .line 123
    .line 124
    invoke-static {v12, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 125
    .line 126
    .line 127
    move-result v12

    .line 128
    mul-int/lit16 v12, v12, 0xe10

    .line 129
    .line 130
    if-lt v9, v6, :cond_3

    .line 131
    .line 132
    sub-int/2addr v8, v0

    .line 133
    invoke-static {v8, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    mul-int/lit8 v8, v8, 0x3c

    .line 138
    .line 139
    add-int/2addr v12, v8

    .line 140
    :cond_3
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    const/16 v8, 0x2d

    .line 145
    .line 146
    if-ne v7, v8, :cond_4

    .line 147
    .line 148
    mul-int/lit16 v12, v12, -0x3e8

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_4
    mul-int/lit16 v12, v12, 0x3e8

    .line 152
    .line 153
    :goto_1
    const/16 v7, 0xf

    .line 154
    .line 155
    invoke-virtual {v4, v7, v12}, Ljava/util/Calendar;->set(II)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4, v10, v14}, Ljava/util/Calendar;->set(II)V

    .line 159
    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_5
    move/from16 v16, v12

    .line 163
    .line 164
    :goto_2
    invoke-static {v1}, LBd/r;->c(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    invoke-static {v6, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    sub-int/2addr v6, v3

    .line 173
    invoke-static {v5, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    const/16 v8, 0xb

    .line 178
    .line 179
    invoke-static {v8, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    invoke-static {v13, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 184
    .line 185
    .line 186
    move-result v9

    .line 187
    if-le v2, v10, :cond_6

    .line 188
    .line 189
    invoke-virtual {v1, v10}, Ljava/lang/String;->charAt(I)C

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    const/16 v10, 0x3a

    .line 194
    .line 195
    if-ne v2, v10, :cond_6

    .line 196
    .line 197
    const/16 v2, 0x11

    .line 198
    .line 199
    invoke-static {v2, v1}, LBd/r;->b(ILjava/lang/String;)I

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    move v10, v7

    .line 204
    move v7, v5

    .line 205
    move v5, v10

    .line 206
    move v10, v2

    .line 207
    goto :goto_3

    .line 208
    :cond_6
    move v10, v7

    .line 209
    move v7, v5

    .line 210
    move v5, v10

    .line 211
    move v10, v14

    .line 212
    :goto_3
    invoke-virtual/range {v4 .. v10}, Ljava/util/Calendar;->set(IIIIII)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v15, v3}, Ljava/util/regex/Matcher;->start(I)I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    add-int/lit8 v5, v2, 0x1

    .line 220
    .line 221
    invoke-virtual {v15, v3}, Ljava/util/regex/Matcher;->end(I)I

    .line 222
    .line 223
    .line 224
    move-result v6

    .line 225
    if-lt v5, v6, :cond_7

    .line 226
    .line 227
    invoke-virtual {v4, v13, v14}, Ljava/util/Calendar;->set(II)V

    .line 228
    .line 229
    .line 230
    goto :goto_5

    .line 231
    :cond_7
    sub-int/2addr v6, v5

    .line 232
    if-eqz v6, :cond_c

    .line 233
    .line 234
    if-eq v6, v3, :cond_b

    .line 235
    .line 236
    if-eq v6, v0, :cond_a

    .line 237
    .line 238
    const/4 v7, 0x3

    .line 239
    if-eq v6, v7, :cond_9

    .line 240
    .line 241
    const/16 v7, 0x9

    .line 242
    .line 243
    if-gt v6, v7, :cond_8

    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_8
    new-instance v0, Ljava/text/ParseException;

    .line 247
    .line 248
    invoke-virtual {v15, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    const-string v3, "\": invalid fractional seconds \'"

    .line 257
    .line 258
    const-string v4, "\'; can use at most 9 digits"

    .line 259
    .line 260
    invoke-static {v11, v1, v3, v2, v4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-direct {v0, v1, v5}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 265
    .line 266
    .line 267
    throw v0

    .line 268
    :cond_9
    :goto_4
    add-int/lit8 v3, v2, 0x3

    .line 269
    .line 270
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 271
    .line 272
    .line 273
    move-result v3

    .line 274
    add-int/lit8 v14, v3, -0x30

    .line 275
    .line 276
    :cond_a
    add-int/2addr v2, v0

    .line 277
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    add-int/lit8 v0, v0, -0x30

    .line 282
    .line 283
    mul-int/lit8 v0, v0, 0xa

    .line 284
    .line 285
    add-int/2addr v14, v0

    .line 286
    :cond_b
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    add-int/lit8 v0, v0, -0x30

    .line 291
    .line 292
    mul-int/lit8 v0, v0, 0x64

    .line 293
    .line 294
    add-int/2addr v14, v0

    .line 295
    :cond_c
    invoke-virtual {v4, v13, v14}, Ljava/util/Calendar;->set(II)V

    .line 296
    .line 297
    .line 298
    :goto_5
    invoke-virtual {v4}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    return-object v0

    .line 303
    :cond_d
    const-string v2, "yyyy-MM-dd\'T\'HH:mm:ss.SSSZ"

    .line 304
    .line 305
    :goto_6
    new-instance v3, Ljava/text/ParseException;

    .line 306
    .line 307
    iget-object v0, v0, LBd/r;->c:Ljava/lang/Boolean;

    .line 308
    .line 309
    const-string v4, "\": while it seems to fit format \'"

    .line 310
    .line 311
    const-string v5, "\', parsing fails (leniency? "

    .line 312
    .line 313
    invoke-static {v11, v1, v4, v2, v5}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    const-string v0, ")"

    .line 321
    .line 322
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-direct {v3, v0, v14}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 330
    .line 331
    .line 332
    throw v3
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public final f(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    const/16 v2, 0x2d

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Character;->isDigit(C)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Ljava/lang/Character;->isDigit(C)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-ne v0, v2, :cond_0

    .line 38
    .line 39
    const/4 v0, 0x5

    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-static {v0}, Ljava/lang/Character;->isDigit(C)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    :try_start_0
    invoke-virtual {p0, p1}, LBd/r;->e(Ljava/lang/String;)Ljava/util/Date;

    .line 51
    .line 52
    .line 53
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    return-object p0

    .line 55
    :catch_0
    move-exception p0

    .line 56
    new-instance v0, Ljava/text/ParseException;

    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const-string v1, "Cannot parse date \""

    .line 63
    .line 64
    const-string v2, "\", problem: "

    .line 65
    .line 66
    invoke-static {v1, p1, v2, p0}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p2}, Ljava/text/ParsePosition;->getErrorIndex()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    invoke-direct {v0, p0, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 83
    .line 84
    if-ltz v0, :cond_3

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    const/16 v4, 0x30

    .line 91
    .line 92
    if-lt v1, v4, :cond_2

    .line 93
    .line 94
    const/16 v4, 0x39

    .line 95
    .line 96
    if-le v1, v4, :cond_1

    .line 97
    .line 98
    :cond_2
    if-gtz v0, :cond_3

    .line 99
    .line 100
    if-eq v1, v2, :cond_1

    .line 101
    .line 102
    :cond_3
    if-gez v0, :cond_8

    .line 103
    .line 104
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eq v0, v2, :cond_7

    .line 109
    .line 110
    sget-object v0, Ljd/c;->a:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-ge v2, v1, :cond_4

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    if-le v2, v1, :cond_5

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_5
    :goto_0
    if-ge v3, v1, :cond_7

    .line 127
    .line 128
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    sub-int/2addr v2, v4

    .line 137
    if-eqz v2, :cond_6

    .line 138
    .line 139
    if-gez v2, :cond_8

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_7
    :goto_1
    :try_start_1
    invoke-static {p1}, Ljd/c;->a(Ljava/lang/String;)J

    .line 146
    .line 147
    .line 148
    move-result-wide p0
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 149
    new-instance p2, Ljava/util/Date;

    .line 150
    .line 151
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 152
    .line 153
    .line 154
    return-object p2

    .line 155
    :catch_1
    new-instance p0, Ljava/text/ParseException;

    .line 156
    .line 157
    const-string v0, "Timestamp value "

    .line 158
    .line 159
    const-string v1, " out of 64-bit value range"

    .line 160
    .line 161
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {p2}, Ljava/text/ParsePosition;->getErrorIndex()I

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    invoke-direct {p0, p1, p2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 170
    .line 171
    .line 172
    throw p0

    .line 173
    :cond_8
    :goto_2
    iget-object v0, p0, LBd/r;->e:Ljava/text/DateFormat;

    .line 174
    .line 175
    if-nez v0, :cond_d

    .line 176
    .line 177
    sget-object v0, LBd/r;->l:Ljava/text/SimpleDateFormat;

    .line 178
    .line 179
    iget-object v1, p0, LBd/r;->a:Ljava/util/TimeZone;

    .line 180
    .line 181
    iget-object v2, p0, LBd/r;->c:Ljava/lang/Boolean;

    .line 182
    .line 183
    sget-object v3, LBd/r;->k:Ljava/util/Locale;

    .line 184
    .line 185
    iget-object v4, p0, LBd/r;->b:Ljava/util/Locale;

    .line 186
    .line 187
    invoke-virtual {v4, v3}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-nez v3, :cond_a

    .line 192
    .line 193
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 194
    .line 195
    const-string v3, "EEE, dd MMM yyyy HH:mm:ss zzz"

    .line 196
    .line 197
    invoke-direct {v0, v3, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 198
    .line 199
    .line 200
    if-nez v1, :cond_9

    .line 201
    .line 202
    sget-object v1, LBd/r;->j:Ljava/util/TimeZone;

    .line 203
    .line 204
    :cond_9
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 205
    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_a
    invoke-virtual {v0}, Ljava/text/DateFormat;->clone()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    check-cast v0, Ljava/text/DateFormat;

    .line 213
    .line 214
    if-eqz v1, :cond_b

    .line 215
    .line 216
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 217
    .line 218
    .line 219
    :cond_b
    :goto_3
    if-eqz v2, :cond_c

    .line 220
    .line 221
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setLenient(Z)V

    .line 226
    .line 227
    .line 228
    :cond_c
    iput-object v0, p0, LBd/r;->e:Ljava/text/DateFormat;

    .line 229
    .line 230
    :cond_d
    iget-object p0, p0, LBd/r;->e:Ljava/text/DateFormat;

    .line 231
    .line 232
    invoke-virtual {p0, p1, p2}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    return-object p0
.end method

.method public final format(Ljava/util/Date;Ljava/lang/StringBuffer;Ljava/text/FieldPosition;)Ljava/lang/StringBuffer;
    .locals 5

    .line 1
    iget-object p3, p0, LBd/r;->a:Ljava/util/TimeZone;

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    sget-object p3, LBd/r;->j:Ljava/util/TimeZone;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p3}, LBd/r;->a(Ljava/util/TimeZone;)Ljava/util/Calendar;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, p1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-virtual {p0, p1}, Ljava/util/Calendar;->get(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p0, v1}, Ljava/util/Calendar;->get(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/16 v2, 0x2b

    .line 25
    .line 26
    const-string v3, "+0000"

    .line 27
    .line 28
    const/16 v4, 0x2d

    .line 29
    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    if-ne v0, p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    sub-int/2addr v0, p1

    .line 39
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    invoke-static {p2, v0}, LBd/r;->h(Ljava/lang/StringBuffer;I)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/16 v1, 0x270f

    .line 47
    .line 48
    if-le v0, v1, :cond_3

    .line 49
    .line 50
    invoke-virtual {p2, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    :cond_3
    invoke-static {p2, v0}, LBd/r;->h(Ljava/lang/StringBuffer;I)V

    .line 54
    .line 55
    .line 56
    :goto_0
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    const/4 v0, 0x2

    .line 60
    invoke-virtual {p0, v0}, Ljava/util/Calendar;->get(I)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    add-int/2addr v0, p1

    .line 65
    invoke-static {p2, v0}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    const/4 p1, 0x5

    .line 72
    invoke-virtual {p0, p1}, Ljava/util/Calendar;->get(I)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-static {p2, p1}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 77
    .line 78
    .line 79
    const/16 p1, 0x54

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 82
    .line 83
    .line 84
    const/16 p1, 0xb

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Ljava/util/Calendar;->get(I)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    invoke-static {p2, p1}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 91
    .line 92
    .line 93
    const/16 p1, 0x3a

    .line 94
    .line 95
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    const/16 v0, 0xc

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Ljava/util/Calendar;->get(I)I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    invoke-static {p2, v0}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 108
    .line 109
    .line 110
    const/16 p1, 0xd

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Ljava/util/Calendar;->get(I)I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p2, p1}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 117
    .line 118
    .line 119
    const/16 p1, 0x2e

    .line 120
    .line 121
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 122
    .line 123
    .line 124
    const/16 p1, 0xe

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Ljava/util/Calendar;->get(I)I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    div-int/lit8 v0, p1, 0x64

    .line 131
    .line 132
    if-nez v0, :cond_4

    .line 133
    .line 134
    const/16 v0, 0x30

    .line 135
    .line 136
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    add-int/lit8 v1, v0, 0x30

    .line 141
    .line 142
    int-to-char v1, v1

    .line 143
    invoke-virtual {p2, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 144
    .line 145
    .line 146
    mul-int/lit8 v0, v0, 0x64

    .line 147
    .line 148
    sub-int/2addr p1, v0

    .line 149
    :goto_1
    invoke-static {p2, p1}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 153
    .line 154
    .line 155
    move-result-wide p0

    .line 156
    invoke-virtual {p3, p0, p1}, Ljava/util/TimeZone;->getOffset(J)I

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    if-eqz p0, :cond_6

    .line 161
    .line 162
    const p1, 0xea60

    .line 163
    .line 164
    .line 165
    div-int p1, p0, p1

    .line 166
    .line 167
    div-int/lit8 p3, p1, 0x3c

    .line 168
    .line 169
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 170
    .line 171
    .line 172
    move-result p3

    .line 173
    rem-int/lit8 p1, p1, 0x3c

    .line 174
    .line 175
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    if-gez p0, :cond_5

    .line 180
    .line 181
    move v2, v4

    .line 182
    :cond_5
    invoke-virtual {p2, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 183
    .line 184
    .line 185
    invoke-static {p2, p3}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 186
    .line 187
    .line 188
    invoke-static {p2, p1}, LBd/r;->g(Ljava/lang/StringBuffer;I)V

    .line 189
    .line 190
    .line 191
    return-object p2

    .line 192
    :cond_6
    invoke-virtual {p2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 193
    .line 194
    .line 195
    return-object p2
.end method

.method public final getTimeZone()Ljava/util/TimeZone;
    .locals 0

    .line 1
    iget-object p0, p0, LBd/r;->a:Ljava/util/TimeZone;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final isLenient()Z
    .locals 0

    .line 1
    iget-object p0, p0, LBd/r;->c:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public final parse(Ljava/lang/String;)Ljava/util/Date;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    .line 2
    new-instance v0, Ljava/text/ParsePosition;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/text/ParsePosition;-><init>(I)V

    .line 3
    invoke-virtual {p0, p1, v0}, LBd/r;->f(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object p0

    if-eqz p0, :cond_0

    return-object p0

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 5
    sget-object v2, LBd/r;->h:[Ljava/lang/String;

    array-length v3, v2

    :goto_0
    const/16 v4, 0x22

    if-ge v1, v3, :cond_2

    aget-object v5, v2, v1

    .line 6
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->length()I

    move-result v6

    if-lez v6, :cond_1

    .line 7
    const-string v4, "\", \""

    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    .line 8
    :cond_1
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    :goto_1
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 10
    :cond_2
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 11
    new-instance v1, Ljava/text/ParseException;

    .line 12
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 13
    const-string v2, "Cannot parse date \""

    .line 14
    const-string v3, "\": not compatible with any of standard forms ("

    const-string v4, ")"

    .line 15
    invoke-static {v2, p1, v3, p0, v4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 16
    invoke-virtual {v0}, Ljava/text/ParsePosition;->getErrorIndex()I

    move-result p1

    invoke-direct {v1, p0, p1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw v1
.end method

.method public final parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;
    .locals 0

    .line 24
    :try_start_0
    invoke-virtual {p0, p1, p2}, LBd/r;->f(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object p0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public final setLenient(Z)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LBd/r;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    :goto_0
    return-void

    .line 17
    :cond_1
    iput-object p1, p0, LBd/r;->c:Ljava/lang/Boolean;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    iput-object p1, p0, LBd/r;->e:Ljava/text/DateFormat;

    .line 21
    .line 22
    return-void
.end method

.method public final setTimeZone(Ljava/util/TimeZone;)V
    .locals 1

    .line 1
    iget-object v0, p0, LBd/r;->a:Ljava/util/TimeZone;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, LBd/r;->e:Ljava/text/DateFormat;

    .line 11
    .line 12
    iput-object p1, p0, LBd/r;->a:Ljava/util/TimeZone;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    const-class v0, LBd/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LBd/r;->a:Ljava/util/TimeZone;

    .line 8
    .line 9
    iget-object v2, p0, LBd/r;->b:Ljava/util/Locale;

    .line 10
    .line 11
    iget-object p0, p0, LBd/r;->c:Ljava/lang/Boolean;

    .line 12
    .line 13
    filled-new-array {v0, v1, v2, p0}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "DateFormat %s: (timezone: %s, locale: %s, lenient: %s)"

    .line 18
    .line 19
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
