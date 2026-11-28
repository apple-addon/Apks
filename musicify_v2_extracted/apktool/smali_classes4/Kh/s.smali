.class public final LKh/s;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/s$a;,
        LKh/s$b;
    }
.end annotation


# direct methods
.method public static a(Lzh/j;Lzh/k;LDh/g;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lzh/j<",
            "TT;>;",
            "Lzh/k<",
            "-TR;>;",
            "LDh/g<",
            "-TT;+",
            "Lzh/j<",
            "+TR;>;>;)Z"
        }
    .end annotation

    .line 1
    instance-of v0, p0, LDh/i;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    :try_start_0
    check-cast p0, LDh/i;

    .line 7
    .line 8
    invoke-interface {p0}, LDh/i;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 15
    .line 16
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Lzh/k;->b()V

    .line 20
    .line 21
    .line 22
    return v0

    .line 23
    :cond_0
    :try_start_1
    invoke-interface {p2, p0}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string p2, "The mapper returned a null ObservableSource"

    .line 28
    .line 29
    invoke-static {p0, p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    check-cast p0, Lzh/j;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 33
    .line 34
    instance-of p2, p0, LDh/i;

    .line 35
    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    :try_start_2
    check-cast p0, LDh/i;

    .line 39
    .line 40
    invoke-interface {p0}, LDh/i;->get()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    if-nez p0, :cond_1

    .line 45
    .line 46
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 47
    .line 48
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Lzh/k;->b()V

    .line 52
    .line 53
    .line 54
    return v0

    .line 55
    :cond_1
    new-instance p2, LKh/s$a;

    .line 56
    .line 57
    invoke-direct {p2, p1, p0}, LKh/s$a;-><init>(Lzh/k;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p1, p2}, Lzh/k;->a(LAh/b;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, LKh/s$a;->run()V

    .line 64
    .line 65
    .line 66
    return v0

    .line 67
    :catchall_0
    move-exception p0

    .line 68
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    sget-object p2, LEh/c;->INSTANCE:LEh/c;

    .line 72
    .line 73
    invoke-interface {p1, p2}, Lzh/k;->a(LAh/b;)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-interface {p0, p1}, Lzh/j;->d(Lzh/k;)V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :catchall_1
    move-exception p0

    .line 85
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    sget-object p2, LEh/c;->INSTANCE:LEh/c;

    .line 89
    .line 90
    invoke-interface {p1, p2}, Lzh/k;->a(LAh/b;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_2
    move-exception p0

    .line 98
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    sget-object p2, LEh/c;->INSTANCE:LEh/c;

    .line 102
    .line 103
    invoke-interface {p1, p2}, Lzh/k;->a(LAh/b;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :goto_0
    return v0

    .line 110
    :cond_3
    const/4 p0, 0x0

    .line 111
    return p0
.end method
