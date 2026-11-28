.class public Lr7/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Z = false


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lr7/I;Lr7/G;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :cond_0
    invoke-interface {p0}, Lr7/I;->isPaused()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const-string v2, "handler: "

    .line 7
    .line 8
    if-nez v1, :cond_2

    .line 9
    .line 10
    invoke-interface {p0}, Lr7/I;->K()Ls7/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-lez v1, :cond_2

    .line 21
    .line 22
    invoke-interface {v0, p0, p1}, Ls7/d;->w(Lr7/I;Lr7/G;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-ne v1, v3, :cond_0

    .line 30
    .line 31
    invoke-interface {p0}, Lr7/I;->K()Ls7/d;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-ne v0, v1, :cond_0

    .line 36
    .line 37
    invoke-interface {p0}, Lr7/I;->isPaused()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_0

    .line 42
    .line 43
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 44
    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 64
    .line 65
    .line 66
    sget-boolean p0, Lr7/b0;->a:Z

    .line 67
    .line 68
    if-eqz p0, :cond_1

    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 72
    .line 73
    const-string p1, "mDataHandler failed to consume data, yet remains the mDataHandler."

    .line 74
    .line 75
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_2
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    invoke-interface {p0}, Lr7/I;->isPaused()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_3

    .line 90
    .line 91
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 92
    .line 93
    new-instance v3, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    new-instance v0, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v2, "emitter: "

    .line 117
    .line 118
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {v1, p0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 132
    .line 133
    .line 134
    :cond_3
    return-void
.end method

.method public static b(Lr7/I;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p0}, Lr7/I;->h()Ls7/a;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0, p1}, Lr7/b0;->c(Ls7/a;Ljava/lang/Exception;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static c(Ls7/a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public static d(Lr7/I;Ljava/lang/Class;)Lr7/I;
    .locals 1

    .line 1
    invoke-virtual {p1, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, LE7/b;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p0, LE7/a;

    .line 13
    .line 14
    invoke-interface {p0}, LE7/a;->getSocket()Lr7/A;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p1, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public static e(Lr7/A;Ljava/lang/Class;)Lr7/A;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lr7/A;",
            ">(",
            "Lr7/A;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, LE7/a;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p0, LE7/a;

    .line 13
    .line 14
    invoke-interface {p0}, LE7/a;->getSocket()Lr7/A;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p1, p0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public static f(Ljava/io/File;Lr7/L;Ls7/a;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    new-instance v0, Ljava/io/FileInputStream;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lr7/b0$g;

    .line 12
    .line 13
    invoke-direct {p0, v0, p2}, Lr7/b0$g;-><init>(Ljava/io/InputStream;Ls7/a;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, p1, p0}, Lr7/b0;->h(Ljava/io/InputStream;Lr7/L;Ls7/a;)V

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :catch_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 23
    invoke-interface {p2, p0}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :goto_1
    invoke-interface {p2, p0}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 28
    .line 29
    .line 30
    :goto_2
    return-void
.end method

.method public static g(Ljava/io/InputStream;JLr7/L;Ls7/a;)V
    .locals 7

    .line 1
    new-instance v6, Lr7/b0$a;

    .line 2
    .line 3
    invoke-direct {v6, p4}, Lr7/b0$a;-><init>(Ls7/a;)V

    .line 4
    .line 5
    .line 6
    new-instance p4, Lr7/b0$b;

    .line 7
    .line 8
    move-object v0, p4

    .line 9
    move-object v1, p3

    .line 10
    move-object v2, p0

    .line 11
    move-wide v3, p1

    .line 12
    move-object v5, v6

    .line 13
    invoke-direct/range {v0 .. v5}, Lr7/b0$b;-><init>(Lr7/L;Ljava/io/InputStream;JLs7/a;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p3, p4}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p3, v6}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p4}, Ls7/j;->a()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static h(Ljava/io/InputStream;Lr7/L;Ls7/a;)V
    .locals 2

    .line 1
    const-wide/32 v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0, v1, p1, p2}, Lr7/b0;->g(Ljava/io/InputStream;JLr7/L;Ls7/a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static i(Lr7/I;Lr7/L;Ls7/a;)V
    .locals 1

    .line 1
    new-instance v0, Lr7/b0$c;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lr7/b0$c;-><init>(Lr7/L;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, Lr7/I;->m(Ls7/d;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lr7/b0$d;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lr7/b0$d;-><init>(Lr7/I;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, v0}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lr7/b0$e;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1, p2}, Lr7/b0$e;-><init>(Lr7/I;Lr7/L;Ls7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p0, v0}, Lr7/I;->L(Ls7/a;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, Lr7/b0$f;

    .line 26
    .line 27
    invoke-direct {p0, v0}, Lr7/b0$f;-><init>(Ls7/a;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, p0}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public static j(Lr7/A;Lr7/A;Ls7/a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lr7/b0;->i(Lr7/I;Lr7/L;Ls7/a;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p0, p2}, Lr7/b0;->i(Lr7/I;Lr7/L;Ls7/a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static k(Lr7/L;)V
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p0}, Lr7/L;->getWriteableCallback()Ls7/j;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0}, Lr7/b0;->l(Ls7/j;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static l(Ls7/j;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ls7/j;->a()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public static m(Lr7/L;Lr7/G;Ls7/a;)V
    .locals 1

    .line 1
    new-instance v0, Lr7/b0$h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lr7/b0$h;-><init>(Lr7/L;Lr7/G;Ls7/a;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0}, Ls7/j;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static n(Lr7/L;[BLs7/a;)V
    .locals 1

    .line 1
    array-length v0, p1

    .line 2
    invoke-static {v0}, Lr7/G;->y(I)Ljava/nio/ByteBuffer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 10
    .line 11
    .line 12
    new-instance p1, Lr7/G;

    .line 13
    .line 14
    invoke-direct {p1}, Lr7/G;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 18
    .line 19
    .line 20
    invoke-static {p0, p1, p2}, Lr7/b0;->m(Lr7/L;Lr7/G;Ls7/a;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
