.class public final LIh/h;
.super LIh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/h$a;,
        LIh/h$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "LIh/b<",
        "TT;TU;>;"
    }
.end annotation


# instance fields
.field public final c:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "-TT;+",
            "Lzk/a<",
            "+TU;>;>;"
        }
    .end annotation
.end field

.field public final d:I

.field public final e:I


# direct methods
.method public constructor <init>(Lzh/c;LDh/g;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LIh/h;->c:LDh/g;

    .line 5
    .line 6
    iput p3, p0, LIh/h;->d:I

    .line 7
    .line 8
    iput p4, p0, LIh/h;->e:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 4

    .line 1
    iget-object v0, p0, LIh/b;->b:Lzh/c;

    .line 2
    .line 3
    instance-of v1, v0, LDh/i;

    .line 4
    .line 5
    iget-object v2, p0, LIh/h;->c:LDh/g;

    .line 6
    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    :try_start_0
    check-cast v0, LDh/i;

    .line 10
    .line 11
    invoke-interface {v0}, LDh/i;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    sget-object p0, LQh/d;->INSTANCE:LQh/d;

    .line 18
    .line 19
    invoke-interface {p1, p0}, Lzk/b;->d(Lzk/c;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Lzk/b;->b()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    :try_start_1
    invoke-interface {v2, p0}, LDh/g;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v0, "The mapper returned a null Publisher"

    .line 31
    .line 32
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    check-cast p0, Lzk/a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 36
    .line 37
    instance-of v0, p0, LDh/i;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    :try_start_2
    check-cast p0, LDh/i;

    .line 42
    .line 43
    invoke-interface {p0}, LDh/i;->get()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    sget-object p0, LQh/d;->INSTANCE:LQh/d;

    .line 50
    .line 51
    invoke-interface {p1, p0}, Lzk/b;->d(Lzk/c;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1}, Lzk/b;->b()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance v0, LQh/e;

    .line 59
    .line 60
    invoke-direct {v0, p1, p0}, LQh/e;-><init>(Lzh/f;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :catchall_0
    move-exception p0

    .line 68
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-interface {p0, p1}, Lzk/a;->a(Lzh/f;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :catchall_1
    move-exception p0

    .line 80
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :catchall_2
    move-exception p0

    .line 88
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    invoke-static {p0, p1}, LQh/d;->a(Ljava/lang/Throwable;Lzk/b;)V

    .line 92
    .line 93
    .line 94
    :goto_0
    return-void

    .line 95
    :cond_3
    new-instance v1, LIh/h$b;

    .line 96
    .line 97
    iget v3, p0, LIh/h;->d:I

    .line 98
    .line 99
    iget p0, p0, LIh/h;->e:I

    .line 100
    .line 101
    invoke-direct {v1, p1, v2, v3, p0}, LIh/h$b;-><init>(Lzh/f;LDh/g;II)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Lzh/c;->g(Lzh/f;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method
