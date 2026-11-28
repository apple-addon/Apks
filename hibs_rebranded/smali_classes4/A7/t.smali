.class public LA7/t;
.super LA7/b;
.source "SourceFile"


# instance fields
.field public i:Lv7/d;


# direct methods
.method public constructor <init>(Lr7/y;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LA7/b;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lv7/d;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lv7/d;-><init>(Lr7/y;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LA7/t;->i:Lv7/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public K(LA7/v;LA7/c;LA7/e;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2, p3}, LA7/b;->K(LA7/v;LA7/c;LA7/e;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    :try_start_0
    invoke-interface {p2}, LA7/c;->getPath()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    new-instance p1, Ljava/lang/Exception;

    .line 23
    .line 24
    const-string v0, "no host or full uri provided"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :catch_0
    :try_start_1
    invoke-interface {p2}, LA7/c;->getHeaders()Lv7/B;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "Host"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 40
    const-string v0, ":"

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    const/4 v1, 0x2

    .line 45
    :try_start_2
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    array-length v3, v2

    .line 50
    if-ne v3, v1, :cond_2

    .line 51
    .line 52
    const/4 p1, 0x0

    .line 53
    aget-object p1, v2, p1

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    aget-object v1, v2, v1

    .line 57
    .line 58
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    goto :goto_0

    .line 63
    :catch_1
    move-exception p1

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const/16 v1, 0x50

    .line 66
    .line 67
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v3, "http://"

    .line 73
    .line 74
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-interface {p2}, LA7/c;->getPath()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    :goto_1
    iget-object v0, p0, LA7/t;->i:Lv7/d;

    .line 102
    .line 103
    new-instance v1, Lv7/m;

    .line 104
    .line 105
    invoke-interface {p2}, LA7/c;->getMethod()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-interface {p2}, LA7/c;->getHeaders()Lv7/B;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-direct {v1, p1, v2, p2}, Lv7/m;-><init>(Landroid/net/Uri;Ljava/lang/String;Lv7/B;)V

    .line 114
    .line 115
    .line 116
    new-instance p1, LA7/t$a;

    .line 117
    .line 118
    invoke-direct {p1, p0, p3}, LA7/t$a;-><init>(LA7/t;LA7/e;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v1, p1}, Lv7/d;->q(Lv7/m;Ly7/a;)Lu7/B;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :goto_2
    const/16 p2, 0x1f4

    .line 126
    .line 127
    invoke-interface {p3, p2}, LA7/e;->code(I)LA7/e;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-interface {p3, p1}, LA7/e;->send(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    :goto_3
    return-void
.end method

.method public L(LA7/c;LA7/e;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method
