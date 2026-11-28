.class public Lv7/E;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv7/E$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lv7/B;)J
    .locals 2

    .line 1
    const-string v0, "Content-Length"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-wide/16 v0, -0x1

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    :try_start_0
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    :catch_0
    return-wide v0
.end method

.method public static b(Lr7/I;Ls7/a;Lv7/B;)Lw7/a;
    .locals 3

    .line 1
    const-string p0, "Content-Type"

    .line 2
    .line 3
    invoke-virtual {p2, p0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_5

    .line 8
    .line 9
    const-string p1, ";"

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 p2, 0x0

    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    array-length v1, p1

    .line 18
    if-ge v0, v1, :cond_0

    .line 19
    .line 20
    aget-object v1, p1, v0

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    aput-object v1, p1, v0

    .line 27
    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    array-length v0, p1

    .line 32
    :goto_1
    if-ge p2, v0, :cond_5

    .line 33
    .line 34
    aget-object v1, p1, p2

    .line 35
    .line 36
    const-string v2, "application/x-www-form-urlencoded"

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    new-instance p0, Lw7/o;

    .line 45
    .line 46
    invoke-direct {p0}, Lw7/o;-><init>()V

    .line 47
    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_1
    const-string v2, "application/json"

    .line 51
    .line 52
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    new-instance p0, Lw7/h;

    .line 59
    .line 60
    invoke-direct {p0}, Lw7/h;-><init>()V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_2
    const-string v2, "text/plain"

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_3

    .line 71
    .line 72
    new-instance p0, Lw7/m;

    .line 73
    .line 74
    invoke-direct {p0}, Lw7/m;-><init>()V

    .line 75
    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_3
    if-eqz v1, :cond_4

    .line 79
    .line 80
    const-string v2, "multipart/"

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_4

    .line 87
    .line 88
    new-instance p1, Lw7/i;

    .line 89
    .line 90
    invoke-direct {p1, p0}, Lw7/i;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    return-object p1

    .line 94
    :cond_4
    add-int/lit8 p2, p2, 0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    const/4 p0, 0x0

    .line 98
    return-object p0
.end method

.method public static c(Lr7/I;Lv7/I;Lv7/B;Z)Lr7/I;
    .locals 5

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    :try_start_0
    const-string p1, "Content-Length"

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v2
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    nop

    .line 17
    :cond_0
    move-wide v2, v0

    .line 18
    :goto_0
    const/4 p1, 0x0

    .line 19
    cmp-long v4, v0, v2

    .line 20
    .line 21
    if-eqz v4, :cond_3

    .line 22
    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    cmp-long p3, v2, v0

    .line 26
    .line 27
    if-gez p3, :cond_1

    .line 28
    .line 29
    invoke-interface {p0}, Lr7/I;->getServer()Lr7/y;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance p2, Lv7/y;

    .line 34
    .line 35
    const-string p3, "not using chunked encoding, and no content-length found."

    .line 36
    .line 37
    invoke-direct {p2, p3}, Lv7/y;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p1, p2}, Lv7/E$a;->P(Lr7/y;Ljava/lang/Exception;)Lv7/E$a;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1, p0}, Lr7/P;->j(Lr7/I;)V

    .line 45
    .line 46
    .line 47
    return-object p1

    .line 48
    :cond_1
    if-nez p3, :cond_2

    .line 49
    .line 50
    invoke-interface {p0}, Lr7/I;->getServer()Lr7/y;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-static {p2, p1}, Lv7/E$a;->P(Lr7/y;Ljava/lang/Exception;)Lv7/E$a;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1, p0}, Lr7/P;->j(Lr7/I;)V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_2
    new-instance p1, Lz7/d;

    .line 63
    .line 64
    invoke-direct {p1, v2, v3}, Lz7/d;-><init>(J)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p0}, Lr7/P;->j(Lr7/I;)V

    .line 68
    .line 69
    .line 70
    :goto_1
    move-object p0, p1

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    const-string v0, "Transfer-Encoding"

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const-string v1, "chunked"

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    new-instance p1, Lz7/b;

    .line 87
    .line 88
    invoke-direct {p1}, Lz7/b;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p0}, Lr7/P;->j(Lr7/I;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    if-eqz p3, :cond_5

    .line 96
    .line 97
    invoke-interface {p0}, Lr7/I;->getServer()Lr7/y;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-static {p2, p1}, Lv7/E$a;->P(Lr7/y;Ljava/lang/Exception;)Lv7/E$a;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1, p0}, Lr7/P;->j(Lr7/I;)V

    .line 106
    .line 107
    .line 108
    return-object p1

    .line 109
    :cond_5
    :goto_2
    const-string p1, "Content-Encoding"

    .line 110
    .line 111
    invoke-virtual {p2, p1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    const-string v0, "gzip"

    .line 116
    .line 117
    invoke-virtual {v0, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result p3

    .line 121
    if-eqz p3, :cond_6

    .line 122
    .line 123
    new-instance p1, Lz7/f;

    .line 124
    .line 125
    invoke-direct {p1}, Lz7/f;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, p0}, Lr7/P;->j(Lr7/I;)V

    .line 129
    .line 130
    .line 131
    :goto_3
    move-object p0, p1

    .line 132
    goto :goto_4

    .line 133
    :cond_6
    const-string p3, "deflate"

    .line 134
    .line 135
    invoke-virtual {p2, p1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-eqz p1, :cond_7

    .line 144
    .line 145
    new-instance p1, Lz7/g;

    .line 146
    .line 147
    invoke-direct {p1}, Lz7/g;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, p0}, Lr7/P;->j(Lr7/I;)V

    .line 151
    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_7
    :goto_4
    return-object p0
.end method

.method public static d(Ljava/lang/String;Lv7/B;)Z
    .locals 1

    .line 1
    const-string v0, "Connection"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    invoke-static {p0}, Lv7/I;->a(Ljava/lang/String;)Lv7/I;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lv7/I;->c:Lv7/I;

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    return p0

    .line 21
    :cond_1
    const-string p0, "keep-alive"

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method public static e(Lv7/I;Lv7/B;)Z
    .locals 1

    .line 1
    const-string v0, "Connection"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    sget-object p1, Lv7/I;->c:Lv7/I;

    .line 10
    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    return p0

    .line 17
    :cond_1
    const-string p0, "keep-alive"

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method
