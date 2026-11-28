.class public LPb/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPb/b$a;,
        LPb/b$b;
    }
.end annotation


# static fields
.field public static final c:I = 0x0

.field public static final d:I = 0x1

.field public static final e:I = 0x2

.field public static final f:I = 0x3

.field public static g:[I

.field public static h:Ljava/net/InetAddress;

.field public static i:LYb/f;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LPb/b;->i:LYb/f;

    .line 6
    .line 7
    const-string v0, "jcifs.resolveOrder"

    .line 8
    .line 9
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :try_start_0
    const-string v2, "jcifs.netbios.baddr"

    .line 18
    .line 19
    const-string v3, "255.255.255.255"

    .line 20
    .line 21
    invoke-static {v3}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v2, v3}, LPb/a;->c(Ljava/lang/String;Ljava/net/InetAddress;)Ljava/net/InetAddress;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sput-object v2, LPb/b;->h:Ljava/net/InetAddress;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catch_0
    nop

    .line 33
    :goto_0
    const/4 v2, 0x4

    .line 34
    const/4 v3, 0x2

    .line 35
    const/4 v4, 0x3

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x1

    .line 38
    if-eqz v0, :cond_8

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-nez v7, :cond_0

    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_0
    new-array v2, v2, [I

    .line 49
    .line 50
    new-instance v7, Ljava/util/StringTokenizer;

    .line 51
    .line 52
    const-string v8, ","

    .line 53
    .line 54
    invoke-direct {v7, v0, v8}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    :cond_1
    :goto_1
    invoke-virtual {v7}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_7

    .line 63
    .line 64
    invoke-virtual {v7}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    const-string v9, "LMHOSTS"

    .line 73
    .line 74
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_2

    .line 79
    .line 80
    add-int/lit8 v8, v0, 0x1

    .line 81
    .line 82
    aput v4, v2, v0

    .line 83
    .line 84
    :goto_2
    move v0, v8

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    const-string v9, "WINS"

    .line 87
    .line 88
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    if-eqz v9, :cond_4

    .line 93
    .line 94
    if-nez v1, :cond_3

    .line 95
    .line 96
    sget v8, LYb/f;->b:I

    .line 97
    .line 98
    if-le v8, v6, :cond_1

    .line 99
    .line 100
    sget-object v8, LPb/b;->i:LYb/f;

    .line 101
    .line 102
    const-string v9, "UniAddress resolveOrder specifies WINS however the jcifs.netbios.wins property has not been set"

    .line 103
    .line 104
    invoke-virtual {v8, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_3
    add-int/lit8 v8, v0, 0x1

    .line 109
    .line 110
    aput v5, v2, v0

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    const-string v9, "BCAST"

    .line 114
    .line 115
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    if-eqz v9, :cond_5

    .line 120
    .line 121
    add-int/lit8 v8, v0, 0x1

    .line 122
    .line 123
    aput v6, v2, v0

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_5
    const-string v9, "DNS"

    .line 127
    .line 128
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 129
    .line 130
    .line 131
    move-result v9

    .line 132
    if-eqz v9, :cond_6

    .line 133
    .line 134
    add-int/lit8 v8, v0, 0x1

    .line 135
    .line 136
    aput v3, v2, v0

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_6
    sget v9, LYb/f;->b:I

    .line 140
    .line 141
    if-le v9, v6, :cond_1

    .line 142
    .line 143
    sget-object v9, LPb/b;->i:LYb/f;

    .line 144
    .line 145
    new-instance v10, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v11, "unknown resolver method: "

    .line 151
    .line 152
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    invoke-virtual {v9, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_7
    new-array v1, v0, [I

    .line 167
    .line 168
    sput-object v1, LPb/b;->g:[I

    .line 169
    .line 170
    invoke-static {v2, v5, v1, v5, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 171
    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_8
    :goto_3
    if-nez v1, :cond_9

    .line 175
    .line 176
    new-array v0, v4, [I

    .line 177
    .line 178
    sput-object v0, LPb/b;->g:[I

    .line 179
    .line 180
    aput v4, v0, v5

    .line 181
    .line 182
    aput v3, v0, v6

    .line 183
    .line 184
    aput v6, v0, v3

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_9
    new-array v0, v2, [I

    .line 188
    .line 189
    sput-object v0, LPb/b;->g:[I

    .line 190
    .line 191
    aput v4, v0, v5

    .line 192
    .line 193
    aput v5, v0, v6

    .line 194
    .line 195
    aput v3, v0, v3

    .line 196
    .line 197
    aput v6, v0, v4

    .line 198
    .line 199
    :goto_4
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, LPb/b;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 12
    .line 13
    .line 14
    throw p1
.end method

.method public static c(Ljava/lang/String;Z)[LPb/b;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p0, :cond_e

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_e

    .line 10
    .line 11
    invoke-static {p0}, LPb/b;->i(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    new-instance p1, LPb/b;

    .line 18
    .line 19
    invoke-static {p0}, LVb/g;->n(Ljava/lang/String;)LVb/g;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-direct {p1, p0}, LPb/b;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-array p0, v1, [LPb/b;

    .line 27
    .line 28
    aput-object p1, p0, v0

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_0
    const/4 v2, 0x0

    .line 32
    :goto_0
    sget-object v3, LPb/b;->g:[I

    .line 33
    .line 34
    array-length v4, v3

    .line 35
    if-ge v2, v4, :cond_d

    .line 36
    .line 37
    :try_start_0
    aget v3, v3, v2

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    const/16 v5, 0x20

    .line 41
    .line 42
    const/16 v6, 0xf

    .line 43
    .line 44
    if-eqz v3, :cond_8

    .line 45
    .line 46
    if-eq v3, v1, :cond_5

    .line 47
    .line 48
    const/4 v4, 0x2

    .line 49
    if-eq v3, v4, :cond_2

    .line 50
    .line 51
    const/4 v4, 0x3

    .line 52
    if-ne v3, v4, :cond_1

    .line 53
    .line 54
    invoke-static {p0}, LVb/a;->b(Ljava/lang/String;)LVb/g;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-nez v3, :cond_b

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_1
    new-instance v3, Ljava/net/UnknownHostException;

    .line 62
    .line 63
    invoke-direct {v3, p0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v3

    .line 67
    :cond_2
    invoke-static {p0}, LPb/b;->h(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_4

    .line 72
    .line 73
    invoke-static {p0}, Ljava/net/InetAddress;->getAllByName(Ljava/lang/String;)[Ljava/net/InetAddress;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    array-length v4, v3

    .line 78
    new-array v4, v4, [LPb/b;

    .line 79
    .line 80
    const/4 v5, 0x0

    .line 81
    :goto_1
    array-length v6, v3

    .line 82
    if-ge v5, v6, :cond_3

    .line 83
    .line 84
    new-instance v6, LPb/b;

    .line 85
    .line 86
    aget-object v7, v3, v5

    .line 87
    .line 88
    invoke-direct {v6, v7}, LPb/b;-><init>(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    aput-object v6, v4, v5

    .line 92
    .line 93
    add-int/2addr v5, v1

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    return-object v4

    .line 96
    :cond_4
    new-instance v3, Ljava/net/UnknownHostException;

    .line 97
    .line 98
    invoke-direct {v3, p0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw v3

    .line 102
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-le v3, v6, :cond_6

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_6
    if-eqz p1, :cond_7

    .line 110
    .line 111
    sget-object v3, LPb/b;->h:Ljava/net/InetAddress;

    .line 112
    .line 113
    invoke-static {p0, v3}, LPb/b;->j(Ljava/lang/String;Ljava/net/InetAddress;)LVb/g;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    goto :goto_2

    .line 118
    :cond_7
    sget-object v3, LPb/b;->h:Ljava/net/InetAddress;

    .line 119
    .line 120
    invoke-static {p0, v5, v4, v3}, LVb/g;->p(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)LVb/g;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    goto :goto_2

    .line 125
    :cond_8
    const-string v3, "\u0001\u0002__MSBROWSE__\u0002"

    .line 126
    .line 127
    if-eq p0, v3, :cond_c

    .line 128
    .line 129
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-le v3, v6, :cond_9

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_9
    if-eqz p1, :cond_a

    .line 137
    .line 138
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-static {p0, v3}, LPb/b;->j(Ljava/lang/String;Ljava/net/InetAddress;)LVb/g;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    goto :goto_2

    .line 147
    :cond_a
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    invoke-static {p0, v5, v4, v3}, LVb/g;->p(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)LVb/g;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    :cond_b
    :goto_2
    new-array v4, v1, [LPb/b;

    .line 156
    .line 157
    new-instance v5, LPb/b;

    .line 158
    .line 159
    invoke-direct {v5, v3}, LPb/b;-><init>(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    aput-object v5, v4, v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 163
    .line 164
    return-object v4

    .line 165
    :catch_0
    :cond_c
    :goto_3
    add-int/2addr v2, v1

    .line 166
    goto/16 :goto_0

    .line 167
    .line 168
    :cond_d
    new-instance p1, Ljava/net/UnknownHostException;

    .line 169
    .line 170
    invoke-direct {p1, p0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p1

    .line 174
    :cond_e
    new-instance p0, Ljava/net/UnknownHostException;

    .line 175
    .line 176
    invoke-direct {p0}, Ljava/net/UnknownHostException;-><init>()V

    .line 177
    .line 178
    .line 179
    throw p0
.end method

.method public static d(Ljava/lang/String;)LPb/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, LPb/b;->e(Ljava/lang/String;Z)LPb/b;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static e(Ljava/lang/String;Z)LPb/b;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LPb/b;->c(Ljava/lang/String;Z)[LPb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    aget-object p0, p0, p1

    .line 7
    .line 8
    return-object p0
.end method

.method public static h(Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Character;->isDigit(C)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method public static i(Ljava/lang/String;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-static {v1}, Ljava/lang/Character;->isDigit(C)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v2, v1, :cond_2

    .line 23
    .line 24
    add-int/lit8 v4, v2, 0x1

    .line 25
    .line 26
    aget-char v5, p0, v2

    .line 27
    .line 28
    invoke-static {v5}, Ljava/lang/Character;->isDigit(C)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_2

    .line 33
    .line 34
    if-ne v4, v1, :cond_0

    .line 35
    .line 36
    const/4 v5, 0x3

    .line 37
    if-ne v3, v5, :cond_0

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_0
    if-ge v4, v1, :cond_1

    .line 42
    .line 43
    aget-char v5, p0, v4

    .line 44
    .line 45
    const/16 v6, 0x2e

    .line 46
    .line 47
    if-ne v5, v6, :cond_1

    .line 48
    .line 49
    add-int/lit8 v3, v3, 0x1

    .line 50
    .line 51
    add-int/lit8 v2, v2, 0x2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    move v2, v4

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    return v0
.end method

.method public static j(Ljava/lang/String;Ljava/net/InetAddress;)LVb/g;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v6, LPb/b$b;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {v6, v0}, LPb/b$b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, LVb/g;->F(Ljava/net/InetAddress;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x1b

    .line 14
    .line 15
    const/16 v3, 0x1b

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v0, 0x1d

    .line 19
    .line 20
    const/16 v3, 0x1d

    .line 21
    .line 22
    :goto_0
    new-instance v7, LPb/b$a;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    move-object v0, v7

    .line 26
    move-object v1, v6

    .line 27
    move-object v2, p0

    .line 28
    move-object v5, p1

    .line 29
    invoke-direct/range {v0 .. v5}, LPb/b$a;-><init>(LPb/b$b;Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)V

    .line 30
    .line 31
    .line 32
    new-instance v8, LPb/b$a;

    .line 33
    .line 34
    const/16 v3, 0x20

    .line 35
    .line 36
    move-object v0, v8

    .line 37
    invoke-direct/range {v0 .. v5}, LPb/b$a;-><init>(LPb/b$b;Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    invoke-virtual {v7, p1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v8, p1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 45
    .line 46
    .line 47
    :try_start_0
    monitor-enter v6
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    :try_start_1
    invoke-virtual {v7}, Ljava/lang/Thread;->start()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    .line 52
    .line 53
    .line 54
    :goto_1
    iget p1, v6, LPb/b$b;->a:I

    .line 55
    .line 56
    if-lez p1, :cond_1

    .line 57
    .line 58
    iget-object p1, v7, LPb/b$a;->e:LVb/g;

    .line 59
    .line 60
    if-nez p1, :cond_1

    .line 61
    .line 62
    iget-object p1, v8, LPb/b$a;->e:LVb/g;

    .line 63
    .line 64
    if-nez p1, :cond_1

    .line 65
    .line 66
    invoke-virtual {v6}, Ljava/lang/Object;->wait()V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    iget-object p0, v7, LPb/b$a;->e:LVb/g;

    .line 74
    .line 75
    if-eqz p0, :cond_2

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_2
    iget-object p0, v8, LPb/b$a;->e:LVb/g;

    .line 79
    .line 80
    if-eqz p0, :cond_3

    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_3
    iget-object p0, v7, LPb/b$a;->g:Ljava/net/UnknownHostException;

    .line 84
    .line 85
    throw p0

    .line 86
    :goto_2
    :try_start_2
    monitor-exit v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    :try_start_3
    throw p1
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0

    .line 88
    :catch_0
    new-instance p1, Ljava/net/UnknownHostException;

    .line 89
    .line 90
    invoke-direct {p1, p0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, LPb/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, LVb/g;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LVb/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LVb/g;->h()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    check-cast v0, Ljava/net/InetAddress;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, LPb/b;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {v0}, LPb/b;->i(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const-string v1, "*SMBSERVER     "

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iput-object v1, p0, LPb/b;->b:Ljava/lang/String;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, LPb/b;->b:Ljava/lang/String;

    .line 34
    .line 35
    const/16 v2, 0x2e

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v2, 0x1

    .line 42
    const/16 v3, 0xf

    .line 43
    .line 44
    if-le v0, v2, :cond_2

    .line 45
    .line 46
    if-ge v0, v3, :cond_2

    .line 47
    .line 48
    iget-object v1, p0, LPb/b;->b:Ljava/lang/String;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-virtual {v1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, LPb/b;->b:Ljava/lang/String;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    iget-object v0, p0, LPb/b;->b:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-le v0, v3, :cond_3

    .line 69
    .line 70
    iput-object v1, p0, LPb/b;->b:Ljava/lang/String;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    iget-object v0, p0, LPb/b;->b:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, LPb/b;->b:Ljava/lang/String;

    .line 80
    .line 81
    :goto_0
    iget-object v0, p0, LPb/b;->b:Ljava/lang/String;

    .line 82
    .line 83
    return-object v0
.end method

.method public b()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LPb/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LPb/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LPb/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, LPb/b;

    .line 8
    .line 9
    iget-object p1, p1, LPb/b;->a:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return p1
.end method

.method public f()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LPb/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, LVb/g;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LVb/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LVb/g;->r()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    check-cast v0, Ljava/net/InetAddress;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LPb/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, LVb/g;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LVb/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LVb/g;->s()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    check-cast v0, Ljava/net/InetAddress;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LPb/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LPb/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, LVb/g;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LVb/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LVb/g;->G()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, LPb/b;->b:Ljava/lang/String;

    .line 15
    .line 16
    const-string v1, "*SMBSERVER     "

    .line 17
    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    iput-object v1, p0, LPb/b;->b:Ljava/lang/String;

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LPb/b;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
