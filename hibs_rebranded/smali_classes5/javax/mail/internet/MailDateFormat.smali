.class public Ljavax/mail/internet/MailDateFormat;
.super Ljava/text/SimpleDateFormat;
.source "SourceFile"


# static fields
.field private static cal:Ljava/util/Calendar; = null

.field static debug:Z = false

.field private static final serialVersionUID:J = -0x711451d5f59c82abL

.field private static tz:Ljava/util/TimeZone;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "GMT"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljavax/mail/internet/MailDateFormat;->tz:Ljava/util/TimeZone;

    .line 8
    .line 9
    new-instance v0, Ljava/util/GregorianCalendar;

    .line 10
    .line 11
    sget-object v1, Ljavax/mail/internet/MailDateFormat;->tz:Ljava/util/TimeZone;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "EEE, d MMM yyyy HH:mm:ss \'XXXXX\' (z)"

    .line 2
    .line 3
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 4
    .line 5
    invoke-direct {p0, v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static declared-synchronized ourUTC(IIIIIIIZ)Ljava/util/Date;
    .locals 2

    .line 1
    const-class v0, Ljavax/mail/internet/MailDateFormat;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/Calendar;->clear()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 10
    .line 11
    invoke-virtual {v1, p7}, Ljava/util/Calendar;->setLenient(Z)V

    .line 12
    .line 13
    .line 14
    sget-object p7, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {p7, v1, p0}, Ljava/util/Calendar;->set(II)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 21
    .line 22
    const/4 p7, 0x2

    .line 23
    invoke-virtual {p0, p7, p1}, Ljava/util/Calendar;->set(II)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 27
    .line 28
    const/4 p1, 0x5

    .line 29
    invoke-virtual {p0, p1, p2}, Ljava/util/Calendar;->set(II)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 33
    .line 34
    const/16 p1, 0xb

    .line 35
    .line 36
    invoke-virtual {p0, p1, p3}, Ljava/util/Calendar;->set(II)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 40
    .line 41
    const/16 p1, 0xc

    .line 42
    .line 43
    add-int/2addr p4, p6

    .line 44
    invoke-virtual {p0, p1, p4}, Ljava/util/Calendar;->set(II)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 48
    .line 49
    const/16 p1, 0xd

    .line 50
    .line 51
    invoke-virtual {p0, p1, p5}, Ljava/util/Calendar;->set(II)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Ljavax/mail/internet/MailDateFormat;->cal:Ljava/util/Calendar;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    monitor-exit v0

    .line 61
    return-object p0

    .line 62
    :catchall_0
    move-exception p0

    .line 63
    monitor-exit v0

    .line 64
    throw p0
.end method

.method private static parseDate([CLjava/text/ParsePosition;Z)Ljava/util/Date;
    .locals 12

    .line 1
    const-string v0, "\'"

    .line 2
    .line 3
    :try_start_0
    new-instance v1, Ljavax/mail/internet/MailDateParser;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Ljavax/mail/internet/MailDateParser;-><init>([C)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->skipUntilNumber()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->parseNumber()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/16 v2, 0x2d

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljavax/mail/internet/MailDateParser;->skipIfChar(C)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->skipWhiteSpace()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception p2

    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :cond_0
    :goto_0
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->parseMonth()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    invoke-virtual {v1, v2}, Ljavax/mail/internet/MailDateParser;->skipIfChar(C)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->skipWhiteSpace()V

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->parseNumber()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/16 v5, 0x32

    .line 48
    .line 49
    if-ge v2, v5, :cond_2

    .line 50
    .line 51
    add-int/lit16 v2, v2, 0x7d0

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/16 v5, 0x64

    .line 55
    .line 56
    if-ge v2, v5, :cond_3

    .line 57
    .line 58
    add-int/lit16 v2, v2, 0x76c

    .line 59
    .line 60
    :cond_3
    :goto_1
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->skipWhiteSpace()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->parseNumber()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const/16 v6, 0x3a

    .line 68
    .line 69
    invoke-virtual {v1, v6}, Ljavax/mail/internet/MailDateParser;->skipChar(C)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->parseNumber()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    invoke-virtual {v1, v6}, Ljavax/mail/internet/MailDateParser;->skipIfChar(C)Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    const/4 v8, 0x0

    .line 81
    if-eqz v6, :cond_4

    .line 82
    .line 83
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->parseNumber()I

    .line 84
    .line 85
    .line 86
    move-result v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    move v9, v6

    .line 88
    goto :goto_2

    .line 89
    :cond_4
    const/4 v9, 0x0

    .line 90
    :goto_2
    :try_start_1
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->skipWhiteSpace()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->parseTimeZone()I

    .line 94
    .line 95
    .line 96
    move-result v6
    :try_end_1
    .catch Ljava/text/ParseException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 97
    move v8, v6

    .line 98
    goto :goto_3

    .line 99
    :catch_1
    :try_start_2
    sget-boolean v6, Ljavax/mail/internet/MailDateFormat;->debug:Z

    .line 100
    .line 101
    if-eqz v6, :cond_5

    .line 102
    .line 103
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 104
    .line 105
    new-instance v10, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    const-string v11, "No timezone? : \'"

    .line 108
    .line 109
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance v11, Ljava/lang/String;

    .line 113
    .line 114
    invoke-direct {v11, p0}, Ljava/lang/String;-><init>([C)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    invoke-virtual {v6, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    :cond_5
    :goto_3
    invoke-virtual {v1}, Ljavax/mail/internet/MailDateParser;->getIndex()I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    invoke-virtual {p1, v1}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 135
    .line 136
    .line 137
    move v6, v7

    .line 138
    move v7, v9

    .line 139
    move v9, p2

    .line 140
    invoke-static/range {v2 .. v9}, Ljavax/mail/internet/MailDateFormat;->ourUTC(IIIIIIIZ)Ljava/util/Date;

    .line 141
    .line 142
    .line 143
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 144
    return-object p0

    .line 145
    :goto_4
    sget-boolean v1, Ljavax/mail/internet/MailDateFormat;->debug:Z

    .line 146
    .line 147
    if-eqz v1, :cond_6

    .line 148
    .line 149
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 150
    .line 151
    new-instance v2, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    const-string v3, "Bad date: \'"

    .line 154
    .line 155
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    new-instance v3, Ljava/lang/String;

    .line 159
    .line 160
    invoke-direct {v3, p0}, Ljava/lang/String;-><init>([C)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {v1, p0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 177
    .line 178
    .line 179
    :cond_6
    const/4 p0, 0x1

    .line 180
    invoke-virtual {p1, p0}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 181
    .line 182
    .line 183
    const/4 p0, 0x0

    .line 184
    return-object p0
.end method


# virtual methods
.method public format(Ljava/util/Date;Ljava/lang/StringBuffer;Ljava/text/FieldPosition;)Ljava/lang/StringBuffer;
    .locals 4

    .line 1
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-super {p0, p1, p2, p3}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;Ljava/lang/StringBuffer;Ljava/text/FieldPosition;)Ljava/lang/StringBuffer;

    .line 6
    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x19

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    const/16 v1, 0x58

    .line 15
    .line 16
    if-ne p3, v1, :cond_1

    .line 17
    .line 18
    iget-object p3, p0, Ljava/text/SimpleDateFormat;->calendar:Ljava/util/Calendar;

    .line 19
    .line 20
    invoke-virtual {p3}, Ljava/util/Calendar;->clear()V

    .line 21
    .line 22
    .line 23
    iget-object p3, p0, Ljava/text/SimpleDateFormat;->calendar:Ljava/util/Calendar;

    .line 24
    .line 25
    invoke-virtual {p3, p1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Ljava/text/SimpleDateFormat;->calendar:Ljava/util/Calendar;

    .line 29
    .line 30
    const/16 p3, 0xf

    .line 31
    .line 32
    invoke-virtual {p1, p3}, Ljava/util/Calendar;->get(I)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iget-object p3, p0, Ljava/text/SimpleDateFormat;->calendar:Ljava/util/Calendar;

    .line 37
    .line 38
    const/16 v1, 0x10

    .line 39
    .line 40
    invoke-virtual {p3, v1}, Ljava/util/Calendar;->get(I)I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    add-int/2addr p1, p3

    .line 45
    if-gez p1, :cond_0

    .line 46
    .line 47
    add-int/lit8 p3, v0, 0x1

    .line 48
    .line 49
    const/16 v1, 0x2d

    .line 50
    .line 51
    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuffer;->setCharAt(IC)V

    .line 52
    .line 53
    .line 54
    neg-int p1, p1

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    add-int/lit8 p3, v0, 0x1

    .line 57
    .line 58
    const/16 v1, 0x2b

    .line 59
    .line 60
    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuffer;->setCharAt(IC)V

    .line 61
    .line 62
    .line 63
    :goto_1
    div-int/lit8 p1, p1, 0x3c

    .line 64
    .line 65
    div-int/lit16 p1, p1, 0x3e8

    .line 66
    .line 67
    div-int/lit8 v0, p1, 0x3c

    .line 68
    .line 69
    rem-int/lit8 p1, p1, 0x3c

    .line 70
    .line 71
    add-int/lit8 v1, p3, 0x1

    .line 72
    .line 73
    div-int/lit8 v2, v0, 0xa

    .line 74
    .line 75
    const/16 v3, 0xa

    .line 76
    .line 77
    invoke-static {v2, v3}, Ljava/lang/Character;->forDigit(II)C

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {p2, p3, v2}, Ljava/lang/StringBuffer;->setCharAt(IC)V

    .line 82
    .line 83
    .line 84
    add-int/lit8 v2, p3, 0x2

    .line 85
    .line 86
    rem-int/2addr v0, v3

    .line 87
    invoke-static {v0, v3}, Ljava/lang/Character;->forDigit(II)C

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    invoke-virtual {p2, v1, v0}, Ljava/lang/StringBuffer;->setCharAt(IC)V

    .line 92
    .line 93
    .line 94
    add-int/lit8 p3, p3, 0x3

    .line 95
    .line 96
    div-int/lit8 v0, p1, 0xa

    .line 97
    .line 98
    invoke-static {v0, v3}, Ljava/lang/Character;->forDigit(II)C

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-virtual {p2, v2, v0}, Ljava/lang/StringBuffer;->setCharAt(IC)V

    .line 103
    .line 104
    .line 105
    rem-int/2addr p1, v3

    .line 106
    invoke-static {p1, v3}, Ljava/lang/Character;->forDigit(II)C

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    invoke-virtual {p2, p3, p1}, Ljava/lang/StringBuffer;->setCharAt(IC)V

    .line 111
    .line 112
    .line 113
    return-object p2

    .line 114
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 115
    .line 116
    goto :goto_0
.end method

.method public parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Ljava/text/DateFormat;->isLenient()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {p1, p2, v0}, Ljavax/mail/internet/MailDateFormat;->parseDate([CLjava/text/ParsePosition;Z)Ljava/util/Date;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public setCalendar(Ljava/util/Calendar;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string v0, "Method setCalendar() shouldn\'t be called"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setNumberFormat(Ljava/text/NumberFormat;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string v0, "Method setNumberFormat() shouldn\'t be called"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
