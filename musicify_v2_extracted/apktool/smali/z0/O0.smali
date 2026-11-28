.class public abstract Lz0/O0;
.super Lz0/C;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lz0/C<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public abstract b(Ljava/lang/Object;)Lz0/P0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lz0/P0<",
            "TT;>;"
        }
    .end annotation
.end method

.method public final c(Lz0/P0;Lz0/I1;)Lz0/I1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/P0<",
            "TT;>;",
            "Lz0/I1<",
            "TT;>;)",
            "Lz0/I1<",
            "TT;>;"
        }
    .end annotation

    .line 1
    instance-of p0, p2, Lz0/U;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    iget-boolean p0, p1, Lz0/P0;->d:Z

    .line 7
    .line 8
    if-eqz p0, :cond_3

    .line 9
    .line 10
    move-object v0, p2

    .line 11
    check-cast v0, Lz0/U;

    .line 12
    .line 13
    iget-object p0, v0, Lz0/U;->a:Lz0/t0;

    .line 14
    .line 15
    invoke-virtual {p1}, Lz0/P0;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-interface {p0, p2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    instance-of p0, p2, Lz0/F1;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    iget-boolean p0, p1, Lz0/P0;->b:Z

    .line 28
    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    iget-object p0, p1, Lz0/P0;->e:Ljava/lang/Object;

    .line 32
    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    :cond_1
    iget-boolean p0, p1, Lz0/P0;->d:Z

    .line 36
    .line 37
    if-nez p0, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1}, Lz0/P0;->a()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p2, Lz0/F1;

    .line 44
    .line 45
    iget-object v1, p2, Lz0/F1;->a:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_3

    .line 52
    .line 53
    :goto_0
    move-object v0, p2

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    instance-of p0, p2, Lz0/K;

    .line 56
    .line 57
    if-eqz p0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    check-cast p2, Lz0/K;

    .line 63
    .line 64
    iget-object p0, p2, Lz0/K;->a:Loi/l;

    .line 65
    .line 66
    if-nez p0, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    :goto_1
    if-nez v0, :cond_6

    .line 70
    .line 71
    iget-boolean p0, p1, Lz0/P0;->d:Z

    .line 72
    .line 73
    if-eqz p0, :cond_5

    .line 74
    .line 75
    new-instance p0, Lz0/U;

    .line 76
    .line 77
    iget-object p2, p1, Lz0/P0;->c:Lz0/t1;

    .line 78
    .line 79
    if-nez p2, :cond_4

    .line 80
    .line 81
    sget-object p2, Lz0/G1;->a:Lz0/G1;

    .line 82
    .line 83
    :cond_4
    new-instance v0, Lz0/C0;

    .line 84
    .line 85
    iget-object p1, p1, Lz0/P0;->e:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-direct {v0, p1, p2}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 88
    .line 89
    .line 90
    invoke-direct {p0, v0}, Lz0/U;-><init>(Lz0/t0;)V

    .line 91
    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_5
    new-instance p0, Lz0/F1;

    .line 95
    .line 96
    invoke-virtual {p1}, Lz0/P0;->a()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-direct {p0, p1}, Lz0/F1;-><init>(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_6
    return-object v0
.end method
