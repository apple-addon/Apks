.class public final LCa/V;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/V$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TU;>;"
        }
    .end annotation
.end field

.field public final b:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TU;+",
            "Lja/Q<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field public final c:Lra/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/g<",
            "-TU;>;"
        }
    .end annotation
.end field

.field public final d:Z


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "TU;>;",
            "Lra/o<",
            "-TU;+",
            "Lja/Q<",
            "+TT;>;>;",
            "Lra/g<",
            "-TU;>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/V;->a:Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    iput-object p2, p0, LCa/V;->b:Lra/o;

    .line 7
    .line 8
    iput-object p3, p0, LCa/V;->c:Lra/g;

    .line 9
    .line 10
    iput-boolean p4, p0, LCa/V;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LCa/V;->a:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 7
    :try_start_1
    iget-object v1, p0, LCa/V;->b:Lra/o;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "The singleFunction returned a null SingleSource"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lja/Q;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    new-instance v2, LCa/V$a;

    .line 22
    .line 23
    iget-boolean v3, p0, LCa/V;->d:Z

    .line 24
    .line 25
    iget-object v4, p0, LCa/V;->c:Lra/g;

    .line 26
    .line 27
    invoke-direct {v2, p1, v0, v3, v4}, LCa/V$a;-><init>(Lja/N;Ljava/lang/Object;ZLra/g;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v1, v2}, Lja/Q;->a(Lja/N;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    invoke-static {v1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    iget-boolean v2, p0, LCa/V;->d:Z

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    :try_start_2
    iget-object v2, p0, LCa/V;->c:Lra/g;

    .line 43
    .line 44
    invoke-interface {v2, v0}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_1
    move-exception v2

    .line 49
    invoke-static {v2}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    new-instance v3, Lpa/a;

    .line 53
    .line 54
    const/4 v4, 0x2

    .line 55
    new-array v4, v4, [Ljava/lang/Throwable;

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    aput-object v1, v4, v5

    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    aput-object v2, v4, v1

    .line 62
    .line 63
    invoke-direct {v3, v4}, Lpa/a;-><init>([Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    move-object v1, v3

    .line 67
    :cond_0
    :goto_0
    invoke-static {v1, p1}, Lsa/e;->l(Ljava/lang/Throwable;Lja/N;)V

    .line 68
    .line 69
    .line 70
    iget-boolean p1, p0, LCa/V;->d:Z

    .line 71
    .line 72
    if-nez p1, :cond_1

    .line 73
    .line 74
    :try_start_3
    iget-object p1, p0, LCa/V;->c:Lra/g;

    .line 75
    .line 76
    invoke-interface {p1, v0}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    :goto_1
    return-void

    .line 88
    :catchall_3
    move-exception v0

    .line 89
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v0, p1}, Lsa/e;->l(Ljava/lang/Throwable;Lja/N;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method
