.class public Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/sort/ISortUtil;


# static fields
.field static PATPUNC:Ljava/util/regex/Pattern;


# instance fields
.field mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

.field protected mSectionsString:Ljava/lang/String;

.field protected sections:[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "[`~!@#$^&*()=|{}\':;\',\\[\\].<>/?~\uff01@#\uffe5\u2026\u2026&*\uff08\uff09\u2014\u2014|{}\u3010\u3011\u2018\uff1b\uff1a\u201d\u201c\'\u3002\uff0c\u3001\uff1f]$"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->PATPUNC:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 9
    .line 10
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZ#"

    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mSectionsString:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method

.method public static checkIsSymbol(C)Z
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->isSymbol(C)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->isPunctuation(C)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->PATPUNC:Ljava/util/regex/Pattern;

    .line 17
    .line 18
    invoke-static {p0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    return v1

    .line 33
    :cond_2
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public static isCjkPunc(C)Z
    .locals 2

    const/16 v0, 0x3001

    const/4 v1, 0x1

    if-gt v0, p0, :cond_0

    const/16 v0, 0x3003

    if-gt p0, v0, :cond_0

    return v1

    :cond_0
    const/16 v0, 0x301d

    if-gt v0, p0, :cond_1

    const/16 v0, 0x301f

    if-gt p0, v0, :cond_1

    return v1

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static isCnSymbol(C)Z
    .locals 2

    const/16 v0, 0x3004

    const/4 v1, 0x1

    if-gt v0, p0, :cond_0

    const/16 v0, 0x301c

    if-gt p0, v0, :cond_0

    return v1

    :cond_0
    const/16 v0, 0x3020

    if-gt v0, p0, :cond_1

    const/16 v0, 0x303f

    if-gt p0, v0, :cond_1

    return v1

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method public static isEnPunc(C)Z
    .locals 2

    const/16 v0, 0x21

    const/4 v1, 0x1

    if-gt v0, p0, :cond_0

    const/16 v0, 0x22

    if-gt p0, v0, :cond_0

    return v1

    :cond_0
    const/16 v0, 0x27

    if-eq p0, v0, :cond_4

    const/16 v0, 0x2c

    if-ne p0, v0, :cond_1

    goto :goto_0

    :cond_1
    const/16 v0, 0x2e

    if-eq p0, v0, :cond_4

    const/16 v0, 0x3a

    if-ne p0, v0, :cond_2

    goto :goto_0

    :cond_2
    const/16 v0, 0x3b

    if-eq p0, v0, :cond_4

    const/16 v0, 0x3f

    if-ne p0, v0, :cond_3

    goto :goto_0

    :cond_3
    const/4 p0, 0x0

    return p0

    :cond_4
    :goto_0
    return v1
.end method

.method public static isEnSymbol(C)Z
    .locals 2

    const/16 v0, 0x40

    const/4 v1, 0x1

    if-ne p0, v0, :cond_0

    return v1

    :cond_0
    const/16 v0, 0x2d

    if-eq p0, v0, :cond_7

    const/16 v0, 0x2f

    if-ne p0, v0, :cond_1

    goto :goto_0

    :cond_1
    const/16 v0, 0x23

    if-gt v0, p0, :cond_2

    const/16 v0, 0x26

    if-gt p0, v0, :cond_2

    return v1

    :cond_2
    const/16 v0, 0x28

    if-gt v0, p0, :cond_3

    const/16 v0, 0x2b

    if-gt p0, v0, :cond_3

    return v1

    :cond_3
    const/16 v0, 0x3c

    if-gt v0, p0, :cond_4

    const/16 v0, 0x3e

    if-gt p0, v0, :cond_4

    return v1

    :cond_4
    const/16 v0, 0x5b

    if-gt v0, p0, :cond_5

    const/16 v0, 0x60

    if-gt p0, v0, :cond_5

    return v1

    :cond_5
    const/16 v0, 0x7b

    if-gt v0, p0, :cond_6

    const/16 v0, 0x7e

    if-gt p0, v0, :cond_6

    return v1

    :cond_6
    const/4 p0, 0x0

    return p0

    :cond_7
    :goto_0
    return v1
.end method

.method public static isPunctuation(C)Z
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->isCjkPunc(C)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->isEnPunc(C)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    const/16 v0, 0x2018

    .line 17
    .line 18
    if-gt v0, p0, :cond_2

    .line 19
    .line 20
    const/16 v0, 0x201f

    .line 21
    .line 22
    if-gt p0, v0, :cond_2

    .line 23
    .line 24
    return v1

    .line 25
    :cond_2
    const v0, 0xff01

    .line 26
    .line 27
    .line 28
    if-eq p0, v0, :cond_9

    .line 29
    .line 30
    const v0, 0xff02

    .line 31
    .line 32
    .line 33
    if-ne p0, v0, :cond_3

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const v0, 0xff07

    .line 37
    .line 38
    .line 39
    if-eq p0, v0, :cond_9

    .line 40
    .line 41
    const v0, 0xff0c

    .line 42
    .line 43
    .line 44
    if-ne p0, v0, :cond_4

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    const v0, 0xff1a

    .line 48
    .line 49
    .line 50
    if-eq p0, v0, :cond_9

    .line 51
    .line 52
    const v0, 0xff1b

    .line 53
    .line 54
    .line 55
    if-ne p0, v0, :cond_5

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_5
    const v0, 0xff1f

    .line 59
    .line 60
    .line 61
    if-eq p0, v0, :cond_9

    .line 62
    .line 63
    const v0, 0xff61

    .line 64
    .line 65
    .line 66
    if-ne p0, v0, :cond_6

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_6
    const v0, 0xff0e

    .line 70
    .line 71
    .line 72
    if-ne p0, v0, :cond_7

    .line 73
    .line 74
    return v1

    .line 75
    :cond_7
    const v0, 0xff65

    .line 76
    .line 77
    .line 78
    if-ne p0, v0, :cond_8

    .line 79
    .line 80
    return v1

    .line 81
    :cond_8
    const/4 p0, 0x0

    .line 82
    return p0

    .line 83
    :cond_9
    :goto_0
    return v1
.end method

.method public static isSymbol(C)Z
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->isCnSymbol(C)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->isEnSymbol(C)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    const/16 v0, 0x2010

    .line 17
    .line 18
    if-gt v0, p0, :cond_2

    .line 19
    .line 20
    const/16 v0, 0x2017

    .line 21
    .line 22
    if-gt p0, v0, :cond_2

    .line 23
    .line 24
    return v1

    .line 25
    :cond_2
    const/16 v0, 0x2020

    .line 26
    .line 27
    if-gt v0, p0, :cond_3

    .line 28
    .line 29
    const/16 v0, 0x2027

    .line 30
    .line 31
    if-gt p0, v0, :cond_3

    .line 32
    .line 33
    return v1

    .line 34
    :cond_3
    const/16 v0, 0x2b00

    .line 35
    .line 36
    if-gt v0, p0, :cond_4

    .line 37
    .line 38
    const/16 v0, 0x2bff

    .line 39
    .line 40
    if-gt p0, v0, :cond_4

    .line 41
    .line 42
    return v1

    .line 43
    :cond_4
    const v0, 0xff03

    .line 44
    .line 45
    .line 46
    if-gt v0, p0, :cond_5

    .line 47
    .line 48
    const v0, 0xff06

    .line 49
    .line 50
    .line 51
    if-gt p0, v0, :cond_5

    .line 52
    .line 53
    return v1

    .line 54
    :cond_5
    const v0, 0xff08

    .line 55
    .line 56
    .line 57
    if-gt v0, p0, :cond_6

    .line 58
    .line 59
    const v0, 0xff0b

    .line 60
    .line 61
    .line 62
    if-gt p0, v0, :cond_6

    .line 63
    .line 64
    return v1

    .line 65
    :cond_6
    const v0, 0xff0d

    .line 66
    .line 67
    .line 68
    if-eq p0, v0, :cond_e

    .line 69
    .line 70
    const v0, 0xff0f

    .line 71
    .line 72
    .line 73
    if-ne p0, v0, :cond_7

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_7
    const v0, 0xff1c

    .line 77
    .line 78
    .line 79
    if-gt v0, p0, :cond_8

    .line 80
    .line 81
    const v0, 0xff1e

    .line 82
    .line 83
    .line 84
    if-gt p0, v0, :cond_8

    .line 85
    .line 86
    return v1

    .line 87
    :cond_8
    const v0, 0xff20

    .line 88
    .line 89
    .line 90
    if-eq p0, v0, :cond_e

    .line 91
    .line 92
    const v0, 0xff65

    .line 93
    .line 94
    .line 95
    if-ne p0, v0, :cond_9

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_9
    const v0, 0xff3b

    .line 99
    .line 100
    .line 101
    if-gt v0, p0, :cond_a

    .line 102
    .line 103
    const v0, 0xff40

    .line 104
    .line 105
    .line 106
    if-gt p0, v0, :cond_a

    .line 107
    .line 108
    return v1

    .line 109
    :cond_a
    const v0, 0xff5b

    .line 110
    .line 111
    .line 112
    if-gt v0, p0, :cond_b

    .line 113
    .line 114
    const v0, 0xff60

    .line 115
    .line 116
    .line 117
    if-gt p0, v0, :cond_b

    .line 118
    .line 119
    return v1

    .line 120
    :cond_b
    const v0, 0xff62

    .line 121
    .line 122
    .line 123
    if-eq p0, v0, :cond_e

    .line 124
    .line 125
    const v0, 0xff63

    .line 126
    .line 127
    .line 128
    if-ne p0, v0, :cond_c

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_c
    const/16 v0, 0x20

    .line 132
    .line 133
    if-eq p0, v0, :cond_e

    .line 134
    .line 135
    const/16 v0, 0x3000

    .line 136
    .line 137
    if-ne p0, v0, :cond_d

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_d
    const/4 p0, 0x0

    .line 141
    return p0

    .line 142
    :cond_e
    :goto_0
    return v1
.end method

.method private testCheckIsSymbol()V
    .locals 11

    .line 1
    const-string v8, "^"

    .line 2
    .line 3
    const-string v9, "&"

    .line 4
    .line 5
    const-string v0, ","

    .line 6
    .line 7
    const-string v1, "."

    .line 8
    .line 9
    const-string v2, "/"

    .line 10
    .line 11
    const-string v3, "!"

    .line 12
    .line 13
    const-string v4, "@"

    .line 14
    .line 15
    const-string v5, "#"

    .line 16
    .line 17
    const-string v6, "$"

    .line 18
    .line 19
    const-string v7, "%"

    .line 20
    .line 21
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v9, "\u2026\u2026"

    .line 26
    .line 27
    const-string v10, "&"

    .line 28
    .line 29
    const-string v1, "\uff0c"

    .line 30
    .line 31
    const-string v2, "\u3002"

    .line 32
    .line 33
    const-string v3, "\u3001"

    .line 34
    .line 35
    const-string v4, "\uff01"

    .line 36
    .line 37
    const-string v5, "@"

    .line 38
    .line 39
    const-string v6, "#"

    .line 40
    .line 41
    const-string v7, "\uffe5"

    .line 42
    .line 43
    const-string v8, "%"

    .line 44
    .line 45
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 50
    .line 51
    const-string v3, "####################################################"

    .line 52
    .line 53
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    const/4 v4, 0x0

    .line 58
    :goto_0
    const-string v5, " "

    .line 59
    .line 60
    const-string v6, "tag-n debug 4-24 isSymbol checkIsSymbol  "

    .line 61
    .line 62
    const/16 v7, 0xa

    .line 63
    .line 64
    if-ge v4, v7, :cond_0

    .line 65
    .line 66
    aget-object v7, v0, v4

    .line 67
    .line 68
    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 69
    .line 70
    new-instance v9, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7, v2}, Ljava/lang/String;->charAt(I)C

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    invoke-static {v5}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->checkIsSymbol(C)Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v8, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    add-int/lit8 v4, v4, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    const/4 v0, 0x0

    .line 106
    :goto_1
    if-ge v0, v7, :cond_1

    .line 107
    .line 108
    aget-object v4, v1, v0

    .line 109
    .line 110
    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 111
    .line 112
    new-instance v9, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4, v2}, Ljava/lang/String;->charAt(I)C

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->checkIsSymbol(C)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-virtual {v8, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    add-int/lit8 v0, v0, 0x1

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 148
    .line 149
    invoke-virtual {v0, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-void
.end method


# virtual methods
.method public StringToAscII3(Ljava/lang/String;)J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/PinyinUtil;->StringToAscII3(Ljava/lang/String;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public compare(Ljava/lang/String;Ljava/lang/String;)I
    .locals 1

    .line 2
    const-string v0, ""

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    move-object p2, v0

    .line 3
    :goto_1
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 p1, 0x0

    return p1

    .line 4
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/util/PinyinUtil;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public convertToOrgKey(J)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/util/PinyinUtil;->convertToOrgKey(J)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getFileNameSortKey(Ljava/io/File;)J
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->StringToAscII2(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/PinyinUtil;->getPinyinRealFirstchar(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public getMediaInfoName(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 17
    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 32
    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 43
    .line 44
    if-eqz p2, :cond_3

    .line 45
    .line 46
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->name()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 54
    .line 55
    if-eqz p2, :cond_4

    .line 56
    .line 57
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    goto :goto_0

    .line 64
    :cond_4
    instance-of p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 65
    .line 66
    if-eqz p2, :cond_5

    .line 67
    .line 68
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->name()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    goto :goto_0

    .line 75
    :cond_5
    const-string p1, ""

    .line 76
    .line 77
    :goto_0
    return-object p1
.end method

.method public getPositionForSectionInNormal(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 6

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x32

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    add-int/lit8 p1, p1, 0xa

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    const/16 v2, -0x3e8

    .line 19
    .line 20
    const/16 v3, -0x3e8

    .line 21
    .line 22
    :goto_1
    if-eq v3, p1, :cond_4

    .line 23
    .line 24
    add-int/lit8 v4, v0, -0x1

    .line 25
    .line 26
    if-eq v1, v4, :cond_4

    .line 27
    .line 28
    if-eq v3, v2, :cond_3

    .line 29
    .line 30
    if-le v3, p1, :cond_2

    .line 31
    .line 32
    add-int/2addr v0, v1

    .line 33
    div-int/lit8 v0, v0, 0x2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    add-int/2addr v1, v0

    .line 37
    div-int/lit8 v1, v1, 0x2

    .line 38
    .line 39
    :cond_3
    :goto_2
    add-int v3, v1, v0

    .line 40
    .line 41
    div-int/lit8 v3, v3, 0x2

    .line 42
    .line 43
    invoke-virtual {p0, p2, v3}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getMediaInfoName(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4, v3}, Lcom/hiby/music/sdk/util/PinyinUtil;->getPinyinRealFirstchar(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    goto :goto_1

    .line 56
    :cond_4
    add-int/2addr v1, v0

    .line 57
    div-int/lit8 v1, v1, 0x2

    .line 58
    .line 59
    const/4 p1, -0x1

    .line 60
    if-nez v1, :cond_5

    .line 61
    .line 62
    goto :goto_5

    .line 63
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    add-int/lit8 v2, v1, -0x1

    .line 68
    .line 69
    invoke-virtual {p0, p2, v2}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getMediaInfoName(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/util/PinyinUtil;->getPinyinRealFirstchar(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    :goto_3
    if-ne v3, v0, :cond_8

    .line 78
    .line 79
    if-eqz v1, :cond_8

    .line 80
    .line 81
    add-int/lit8 v0, v1, -0x1

    .line 82
    .line 83
    const-string v2, "!@#$%null"

    .line 84
    .line 85
    if-nez v0, :cond_6

    .line 86
    .line 87
    move-object v1, v2

    .line 88
    goto :goto_4

    .line 89
    :cond_6
    add-int/lit8 v1, v1, -0x2

    .line 90
    .line 91
    invoke-virtual {p0, p2, v1}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getMediaInfoName(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    :goto_4
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_7

    .line 100
    .line 101
    move v1, v0

    .line 102
    :goto_5
    const/4 v0, -0x1

    .line 103
    goto :goto_3

    .line 104
    :cond_7
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v2, v1}, Lcom/hiby/music/sdk/util/PinyinUtil;->getPinyinRealFirstchar(Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    move v5, v1

    .line 113
    move v1, v0

    .line 114
    move v0, v5

    .line 115
    goto :goto_3

    .line 116
    :cond_8
    return v1
.end method

.method public getPositionForSectionInSpecialSort(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getPositionForSectionInNormal(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public getSections()[Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->sections:[Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mSectionsString:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    new-array v0, v0, [Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->sections:[Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mSectionsString:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ge v0, v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->sections:[Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mSectionsString:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    aput-object v2, v1, v0

    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->sections:[Ljava/lang/Object;

    .line 42
    .line 43
    return-object v0
.end method

.method public getSectionsInSpecialSort()[Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getSections()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getSortValue(II)J
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 2
    .line 3
    int-to-long v1, p1

    .line 4
    int-to-long p1, p2

    .line 5
    invoke-virtual {v0, v1, v2, p1, p2}, Lcom/hiby/music/sdk/util/PinyinUtil;->convertToSortedLong2(JJ)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public getUnicode(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v3, 0x1b

    .line 19
    .line 20
    if-lt v2, v3, :cond_1

    .line 21
    .line 22
    const-string v2, "UnicodeLittleUnmarked"

    .line 23
    .line 24
    invoke-virtual {p1, v2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p1

    .line 30
    goto :goto_4

    .line 31
    :cond_1
    const-string v2, "unicode"

    .line 32
    .line 33
    invoke-virtual {p1, v2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_0
    const/4 v2, 0x0

    .line 38
    :goto_1
    array-length v4, p1

    .line 39
    add-int/lit8 v4, v4, -0x1

    .line 40
    .line 41
    if-ge v2, v4, :cond_4

    .line 42
    .line 43
    const-string v4, "\\u"

    .line 44
    .line 45
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    add-int/lit8 v4, v2, 0x1

    .line 49
    .line 50
    aget-byte v4, p1, v4

    .line 51
    .line 52
    and-int/lit16 v4, v4, 0xff

    .line 53
    .line 54
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    aget-byte v5, p1, v2

    .line 59
    .line 60
    and-int/lit16 v5, v5, 0xff

    .line 61
    .line 62
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v6
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    :goto_2
    const-string v7, "0"

    .line 71
    .line 72
    const/4 v8, 0x2

    .line 73
    if-ge v6, v8, :cond_2

    .line 74
    .line 75
    :try_start_1
    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    add-int/lit8 v6, v6, 0x1

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    :goto_3
    if-ge v4, v8, :cond_3

    .line 89
    .line 90
    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 91
    .line 92
    .line 93
    add-int/lit8 v4, v4, 0x1

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_3
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 97
    .line 98
    .line 99
    add-int/lit8 v2, v2, 0x2

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    const/4 v2, 0x6

    .line 111
    if-gt p1, v2, :cond_5

    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1

    .line 118
    :cond_5
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 119
    .line 120
    if-lt p1, v3, :cond_6

    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    return-object p1

    .line 127
    :cond_6
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_0

    .line 135
    return-object p1

    .line 136
    :goto_4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    return-object v1
.end method

.method public stringToAscII3ForUnlimitedLength(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/PinyinUtil;->StringToAscII3ForUnlimitedLength(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
