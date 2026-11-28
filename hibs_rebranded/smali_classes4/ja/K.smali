.class public abstract Lja/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/Q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lja/Q<",
        "TT;>;"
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

.method public static A(Lja/O;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/O<",
            "TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LCa/d;-><init>(Lja/O;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static A0(Ljava/lang/Iterable;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lja/K;->B0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static A1(Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lra/m;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT1;>;",
            "Lja/Q<",
            "+TT2;>;",
            "Lja/Q<",
            "+TT3;>;",
            "Lja/Q<",
            "+TT4;>;",
            "Lja/Q<",
            "+TT5;>;",
            "Lja/Q<",
            "+TT6;>;",
            "Lja/Q<",
            "+TT7;>;",
            "Lja/Q<",
            "+TT8;>;",
            "Lra/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "source6 is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "source7 is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v0, "source8 is null"

    .line 37
    .line 38
    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    invoke-static {p8}, Lta/a;->D(Lra/m;)Lra/o;

    .line 42
    .line 43
    .line 44
    move-result-object p8

    .line 45
    const/16 v0, 0x8

    .line 46
    .line 47
    new-array v0, v0, [Lja/Q;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    aput-object p0, v0, v1

    .line 51
    .line 52
    const/4 p0, 0x1

    .line 53
    aput-object p1, v0, p0

    .line 54
    .line 55
    const/4 p0, 0x2

    .line 56
    aput-object p2, v0, p0

    .line 57
    .line 58
    const/4 p0, 0x3

    .line 59
    aput-object p3, v0, p0

    .line 60
    .line 61
    const/4 p0, 0x4

    .line 62
    aput-object p4, v0, p0

    .line 63
    .line 64
    const/4 p0, 0x5

    .line 65
    aput-object p5, v0, p0

    .line 66
    .line 67
    const/4 p0, 0x6

    .line 68
    aput-object p6, v0, p0

    .line 69
    .line 70
    const/4 p0, 0x7

    .line 71
    aput-object p7, v0, p0

    .line 72
    .line 73
    invoke-static {p8, v0}, Lja/K;->I1(Lra/o;[Lja/Q;)Lja/K;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method public static B(Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "singleSupplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/e;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LCa/e;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static B0(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/e0;

    .line 7
    .line 8
    invoke-static {}, LCa/F;->c()Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    const v5, 0x7fffffff

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lja/l;->U()I

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    const/4 v4, 0x1

    .line 20
    move-object v1, v0

    .line 21
    move-object v2, p0

    .line 22
    invoke-direct/range {v1 .. v6}, Lxa/e0;-><init>(Lorg/reactivestreams/Publisher;Lra/o;ZII)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static B1(Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lra/l;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT1;>;",
            "Lja/Q<",
            "+TT2;>;",
            "Lja/Q<",
            "+TT3;>;",
            "Lja/Q<",
            "+TT4;>;",
            "Lja/Q<",
            "+TT5;>;",
            "Lja/Q<",
            "+TT6;>;",
            "Lja/Q<",
            "+TT7;>;",
            "Lra/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "source6 is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "source7 is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    invoke-static {p7}, Lta/a;->C(Lra/l;)Lra/o;

    .line 37
    .line 38
    .line 39
    move-result-object p7

    .line 40
    const/4 v0, 0x7

    .line 41
    new-array v0, v0, [Lja/Q;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    aput-object p0, v0, v1

    .line 45
    .line 46
    const/4 p0, 0x1

    .line 47
    aput-object p1, v0, p0

    .line 48
    .line 49
    const/4 p0, 0x2

    .line 50
    aput-object p2, v0, p0

    .line 51
    .line 52
    const/4 p0, 0x3

    .line 53
    aput-object p3, v0, p0

    .line 54
    .line 55
    const/4 p0, 0x4

    .line 56
    aput-object p4, v0, p0

    .line 57
    .line 58
    const/4 p0, 0x5

    .line 59
    aput-object p5, v0, p0

    .line 60
    .line 61
    const/4 p0, 0x6

    .line 62
    aput-object p6, v0, p0

    .line 63
    .line 64
    invoke-static {p7, v0}, Lja/K;->I1(Lra/o;[Lja/Q;)Lja/K;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method public static C1(Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lra/k;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT1;>;",
            "Lja/Q<",
            "+TT2;>;",
            "Lja/Q<",
            "+TT3;>;",
            "Lja/Q<",
            "+TT4;>;",
            "Lja/Q<",
            "+TT5;>;",
            "Lja/Q<",
            "+TT6;>;",
            "Lra/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "source6 is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    invoke-static {p6}, Lta/a;->B(Lra/k;)Lra/o;

    .line 32
    .line 33
    .line 34
    move-result-object p6

    .line 35
    const/4 v0, 0x6

    .line 36
    new-array v0, v0, [Lja/Q;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    aput-object p0, v0, v1

    .line 40
    .line 41
    const/4 p0, 0x1

    .line 42
    aput-object p1, v0, p0

    .line 43
    .line 44
    const/4 p0, 0x2

    .line 45
    aput-object p2, v0, p0

    .line 46
    .line 47
    const/4 p0, 0x3

    .line 48
    aput-object p3, v0, p0

    .line 49
    .line 50
    const/4 p0, 0x4

    .line 51
    aput-object p4, v0, p0

    .line 52
    .line 53
    const/4 p0, 0x5

    .line 54
    aput-object p5, v0, p0

    .line 55
    .line 56
    invoke-static {p6, v0}, Lja/K;->I1(Lra/o;[Lja/Q;)Lja/K;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public static D0()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, LCa/J;->a:Lja/K;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static D1(Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lra/j;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT1;>;",
            "Lja/Q<",
            "+TT2;>;",
            "Lja/Q<",
            "+TT3;>;",
            "Lja/Q<",
            "+TT4;>;",
            "Lja/Q<",
            "+TT5;>;",
            "Lra/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    invoke-static {p5}, Lta/a;->A(Lra/j;)Lra/o;

    .line 27
    .line 28
    .line 29
    move-result-object p5

    .line 30
    const/4 v0, 0x5

    .line 31
    new-array v0, v0, [Lja/Q;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    aput-object p0, v0, v1

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    aput-object p1, v0, p0

    .line 38
    .line 39
    const/4 p0, 0x2

    .line 40
    aput-object p2, v0, p0

    .line 41
    .line 42
    const/4 p0, 0x3

    .line 43
    aput-object p3, v0, p0

    .line 44
    .line 45
    const/4 p0, 0x4

    .line 46
    aput-object p4, v0, p0

    .line 47
    .line 48
    invoke-static {p5, v0}, Lja/K;->I1(Lra/o;[Lja/Q;)Lja/K;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public static E1(Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lra/i;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT1;>;",
            "Lja/Q<",
            "+TT2;>;",
            "Lja/Q<",
            "+TT3;>;",
            "Lja/Q<",
            "+TT4;>;",
            "Lra/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-static {p4}, Lta/a;->z(Lra/i;)Lra/o;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    const/4 v0, 0x4

    .line 26
    new-array v0, v0, [Lja/Q;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    aput-object p0, v0, v1

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    aput-object p1, v0, p0

    .line 33
    .line 34
    const/4 p0, 0x2

    .line 35
    aput-object p2, v0, p0

    .line 36
    .line 37
    const/4 p0, 0x3

    .line 38
    aput-object p3, v0, p0

    .line 39
    .line 40
    invoke-static {p4, v0}, Lja/K;->I1(Lra/o;[Lja/Q;)Lja/K;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static F1(Lja/Q;Lja/Q;Lja/Q;Lra/h;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT1;>;",
            "Lja/Q<",
            "+TT2;>;",
            "Lja/Q<",
            "+TT3;>;",
            "Lra/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-static {p3}, Lta/a;->y(Lra/h;)Lra/o;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    const/4 v0, 0x3

    .line 21
    new-array v0, v0, [Lja/Q;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    aput-object p0, v0, v1

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    aput-object p1, v0, p0

    .line 28
    .line 29
    const/4 p0, 0x2

    .line 30
    aput-object p2, v0, p0

    .line 31
    .line 32
    invoke-static {p3, v0}, Lja/K;->I1(Lra/o;[Lja/Q;)Lja/K;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static G1(Lja/Q;Lja/Q;Lra/c;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT1;>;",
            "Lja/Q<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Lta/a;->x(Lra/c;)Lra/o;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const/4 v0, 0x2

    .line 16
    new-array v0, v0, [Lja/Q;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aput-object p0, v0, v1

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    aput-object p1, v0, p0

    .line 23
    .line 24
    invoke-static {p2, v0}, Lja/K;->I1(Lra/o;[Lja/Q;)Lja/K;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static H1(Ljava/lang/Iterable;Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/Q<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "zipper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "sources is null"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LCa/X;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LCa/X;-><init>(Ljava/lang/Iterable;Lra/o;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static varargs I1(Lra/o;[Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;[",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "zipper is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "sources is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    array-length v0, p1

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lja/K;->V(Ljava/lang/Throwable;)Lja/K;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance v0, LCa/W;

    .line 25
    .line 26
    invoke-direct {v0, p1, p0}, LCa/W;-><init>([Lja/Q;Lra/o;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static U(Lja/Q;Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "first is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "second is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LCa/t;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LCa/t;-><init>(Lja/Q;Lja/Q;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static V(Ljava/lang/Throwable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "error is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lta/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lja/K;->W(Ljava/util/concurrent/Callable;)Lja/K;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static W(Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "errorSupplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/u;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LCa/u;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static e(Ljava/lang/Iterable;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p0}, LCa/a;-><init>([Lja/Q;Ljava/lang/Iterable;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static varargs f([Lja/Q;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, LCa/F;->a()Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0}, Lja/K;->W(Ljava/util/concurrent/Callable;)Lja/K;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    array-length v0, p0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    aget-object p0, p0, v0

    .line 19
    .line 20
    invoke-static {p0}, Lja/K;->y1(Lja/Q;)Lja/K;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v0, LCa/a;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, p0, v1}, LCa/a;-><init>([Lja/Q;Ljava/lang/Iterable;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static f0(Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "callable is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/B;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LCa/B;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static g0(Ljava/util/concurrent/Future;)Lja/K;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, Lja/l;->N2(Ljava/util/concurrent/Future;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static h0(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lja/K;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lja/l;->O2(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static i0(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/K;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lja/l;->P2(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static j0(Ljava/util/concurrent/Future;Lja/J;)Lja/K;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;",
            "Lja/J;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lja/l;->Q2(Ljava/util/concurrent/Future;Lja/J;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static k0(Lja/G;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "observableSource is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/f1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, LAa/f1;-><init>(Lja/G;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static l0(Lorg/reactivestreams/Publisher;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->d:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "publisher is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/C;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LCa/C;-><init>(Lorg/reactivestreams/Publisher;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static l1(JLjava/util/concurrent/TimeUnit;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/K<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, p2, v0}, Lja/K;->m1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static m(Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lja/Q;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p0, v0, v1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v0, p0

    .line 19
    .line 20
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lja/K;->q(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static m1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/K<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LCa/Q;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, LCa/Q;-><init>(JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static n(Lja/Q;Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v0, v0, [Lja/Q;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, v0, v1

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v0, p0

    .line 24
    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v0, p0

    .line 27
    .line 28
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Lja/K;->q(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static o(Lja/Q;Lja/Q;Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v0, v0, [Lja/Q;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    aput-object p0, v0, v1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v0, p0

    .line 29
    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v0, p0

    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v0, p0

    .line 35
    .line 36
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lja/K;->q(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static o0(Ljava/lang/Object;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "value is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/G;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LCa/G;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static p(Ljava/lang/Iterable;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lja/K;->q(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static q(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p0, v0}, Lja/K;->r(Lorg/reactivestreams/Publisher;I)Lja/l;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static r(Lorg/reactivestreams/Publisher;I)Lja/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/Q<",
            "+TT;>;>;I)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "prefetch"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    .line 10
    .line 11
    new-instance v0, Lxa/z;

    .line 12
    .line 13
    invoke-static {}, LCa/F;->c()Lra/o;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, LHa/j;->a:LHa/j;

    .line 18
    .line 19
    invoke-direct {v0, p0, v1, p1, v2}, Lxa/z;-><init>(Lorg/reactivestreams/Publisher;Lra/o;ILHa/j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static r0(Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lja/Q;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p0, v0, v1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v0, p0

    .line 19
    .line 20
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lja/K;->v0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static s(Lja/G;)Lja/B;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/v;

    .line 7
    .line 8
    invoke-static {}, LCa/F;->d()Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x2

    .line 13
    sget-object v3, LHa/j;->a:LHa/j;

    .line 14
    .line 15
    invoke-direct {v0, p0, v1, v2, v3}, LAa/v;-><init>(Lja/G;Lra/o;ILHa/j;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static s0(Lja/Q;Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v0, v0, [Lja/Q;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, v0, v1

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v0, p0

    .line 24
    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v0, p0

    .line 27
    .line 28
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Lja/K;->v0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static varargs t([Lja/Q;)Lja/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lxa/w;

    .line 2
    .line 3
    invoke-static {p0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, LCa/F;->c()Lra/o;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x2

    .line 12
    sget-object v3, LHa/j;->b:LHa/j;

    .line 13
    .line 14
    invoke-direct {v0, p0, v1, v2, v3}, Lxa/w;-><init>(Lja/l;Lra/o;ILHa/j;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static t0(Lja/Q;Lja/Q;Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v0, v0, [Lja/Q;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    aput-object p0, v0, v1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v0, p0

    .line 29
    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v0, p0

    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v0, p0

    .line 35
    .line 36
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lja/K;->v0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static t1(Lja/l;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/l<",
            "TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/s1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lxa/s1;-><init>(Lja/l;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static varargs u([Lja/Q;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, LCa/F;->c()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->V0(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static u0(Ljava/lang/Iterable;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lja/K;->v0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static u1(Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onSubscribe is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lja/K;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, LCa/D;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LCa/D;-><init>(Lja/Q;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string v0, "unsafeCreate(Single) should be upgraded"

    .line 23
    .line 24
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public static v(Ljava/lang/Iterable;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, Lja/l;->R2(Ljava/lang/Iterable;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, LCa/F;->c()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->V0(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static v0(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lxa/e0;

    .line 7
    .line 8
    invoke-static {}, LCa/F;->c()Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    const v5, 0x7fffffff

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lja/l;->U()I

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    const/4 v4, 0x0

    .line 20
    move-object v1, v0

    .line 21
    move-object v2, p0

    .line 22
    invoke-direct/range {v1 .. v6}, Lxa/e0;-><init>(Lorg/reactivestreams/Publisher;Lra/o;ZII)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static w(Lorg/reactivestreams/Publisher;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, Lja/l;->S2(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, LCa/F;->c()Lra/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lja/l;->V0(Lra/o;)Lja/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static w0(Lja/Q;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/v;

    .line 7
    .line 8
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p0, v1}, LCa/v;-><init>(Lja/Q;Lra/o;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static w1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TU;>;",
            "Lra/o<",
            "-TU;+",
            "Lja/Q<",
            "+TT;>;>;",
            "Lra/g<",
            "-TU;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Lja/K;->x1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/K;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static x0(Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lja/Q;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p0, v0, v1

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v0, p0

    .line 19
    .line 20
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lja/K;->B0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static x1(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TU;>;",
            "Lra/o<",
            "-TU;+",
            "Lja/Q<",
            "+TT;>;>;",
            "Lra/g<",
            "-TU;>;Z)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "resourceSupplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "singleFunction is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "disposer is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance v0, LCa/V;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, LCa/V;-><init>(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static y0(Lja/Q;Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v0, v0, [Lja/Q;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, v0, v1

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v0, p0

    .line 24
    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v0, p0

    .line 27
    .line 28
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Lja/K;->B0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static y1(Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lja/K;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lja/K;

    .line 11
    .line 12
    invoke-static {p0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, LCa/D;

    .line 18
    .line 19
    invoke-direct {v0, p0}, LCa/D;-><init>(Lja/Q;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static z0(Lja/Q;Lja/Q;Lja/Q;Lja/Q;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v0, v0, [Lja/Q;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    aput-object p0, v0, v1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v0, p0

    .line 29
    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v0, p0

    .line 32
    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v0, p0

    .line 35
    .line 36
    invoke-static {v0}, Lja/l;->L2([Ljava/lang/Object;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lja/K;->B0(Lorg/reactivestreams/Publisher;)Lja/l;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static z1(Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lja/Q;Lra/n;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "T9:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TT1;>;",
            "Lja/Q<",
            "+TT2;>;",
            "Lja/Q<",
            "+TT3;>;",
            "Lja/Q<",
            "+TT4;>;",
            "Lja/Q<",
            "+TT5;>;",
            "Lja/Q<",
            "+TT6;>;",
            "Lja/Q<",
            "+TT7;>;",
            "Lja/Q<",
            "+TT8;>;",
            "Lja/Q<",
            "+TT9;>;",
            "Lra/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "source1 is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "source2 is null"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "source3 is null"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "source4 is null"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    const-string v0, "source5 is null"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    const-string v0, "source6 is null"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v0, "source7 is null"

    .line 32
    .line 33
    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v0, "source8 is null"

    .line 37
    .line 38
    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const-string v0, "source9 is null"

    .line 42
    .line 43
    invoke-static {p8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    invoke-static {p9}, Lta/a;->E(Lra/n;)Lra/o;

    .line 47
    .line 48
    .line 49
    move-result-object p9

    .line 50
    const/16 v0, 0x9

    .line 51
    .line 52
    new-array v0, v0, [Lja/Q;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    aput-object p0, v0, v1

    .line 56
    .line 57
    const/4 p0, 0x1

    .line 58
    aput-object p1, v0, p0

    .line 59
    .line 60
    const/4 p0, 0x2

    .line 61
    aput-object p2, v0, p0

    .line 62
    .line 63
    const/4 p0, 0x3

    .line 64
    aput-object p3, v0, p0

    .line 65
    .line 66
    const/4 p0, 0x4

    .line 67
    aput-object p4, v0, p0

    .line 68
    .line 69
    const/4 p0, 0x5

    .line 70
    aput-object p5, v0, p0

    .line 71
    .line 72
    const/4 p0, 0x6

    .line 73
    aput-object p6, v0, p0

    .line 74
    .line 75
    const/4 p0, 0x7

    .line 76
    aput-object p7, v0, p0

    .line 77
    .line 78
    const/16 p0, 0x8

    .line 79
    .line 80
    aput-object p8, v0, p0

    .line 81
    .line 82
    invoke-static {p9, v0}, Lja/K;->I1(Lra/o;[Lja/Q;)Lja/K;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method


# virtual methods
.method public final C(JLjava/util/concurrent/TimeUnit;)Lja/K;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/K;->E(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final C0(Lja/Q;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lja/K;->r0(Lja/Q;Lja/Q;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final D(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/K;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lja/K;->E(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final E(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/K;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LCa/f;

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    move-object v2, p0

    .line 15
    move-wide v3, p1

    .line 16
    move-object v5, p3

    .line 17
    move-object v6, p4

    .line 18
    move v7, p5

    .line 19
    invoke-direct/range {v1 .. v7}, LCa/f;-><init>(Lja/Q;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final E0(Lja/J;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/K;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/K;-><init>(Lja/Q;Lja/J;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final F(JLjava/util/concurrent/TimeUnit;Z)Lja/K;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/K;->E(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final F0(Lja/K;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/K<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "resumeSingleInCaseOfError is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->n(Ljava/lang/Object;)Lra/o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/K;->G0(Lra/o;)Lja/K;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final G(JLjava/util/concurrent/TimeUnit;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lja/K;->H(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final G0(Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "resumeFunctionInCaseOfError is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/M;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/M;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final H(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/K;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    invoke-static {p1, p2, p3, p4}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lja/K;->J(Lja/G;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final H0(Lra/o;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "Ljava/lang/Throwable;",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "resumeFunction is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/L;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, LCa/L;-><init>(Lja/Q;Lra/o;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final I(Lja/i;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/g;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/g;-><init>(Lja/Q;Lja/i;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final I0(Ljava/lang/Object;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "value is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/L;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1, p1}, LCa/L;-><init>(Lja/Q;Lra/o;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final J(Lja/G;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/h;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/h;-><init>(Lja/Q;Lja/G;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final J0()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LCa/k;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LCa/k;-><init>(Lja/Q;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final J1(Lja/Q;Lra/c;)Lja/K;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lja/K;->G1(Lja/Q;Lja/Q;Lra/c;)Lja/K;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final K(Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "TU;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/j;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/j;-><init>(Lja/Q;Lja/Q;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final K0()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lja/l;->N4()Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final L(Lorg/reactivestreams/Publisher;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/i;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/i;-><init>(Lja/Q;Lorg/reactivestreams/Publisher;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final L0(J)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lja/l;->O4(J)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final M(Lra/g;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "doAfterSuccess is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/l;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/l;-><init>(Lja/Q;Lra/g;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final M0(Lra/e;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/e;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->P4(Lra/e;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final N(Lra/a;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onAfterTerminate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/m;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/m;-><init>(Lja/Q;Lra/a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final N0(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "Ljava/lang/Object;",
            ">;+",
            "Lorg/reactivestreams/Publisher<",
            "*>;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->Q4(Lra/o;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final O(Lra/a;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onFinally is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/n;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/n;-><init>(Lja/Q;Lra/a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final O0()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lja/l;->h5()Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final P(Lra/a;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onDispose is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/o;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/o;-><init>(Lja/Q;Lra/a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final P0(J)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lja/l;->i5(J)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Q(Lra/g;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onError is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/p;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/p;-><init>(Lja/Q;Lra/g;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Q0(JLra/r;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, Lja/l;->j5(JLra/r;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final R(Lra/b;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/b<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onEvent is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/q;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/q;-><init>(Lja/Q;Lra/b;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final R0(Lra/d;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/d<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->k5(Lra/d;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final S(Lra/g;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onSubscribe is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/r;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/r;-><init>(Lja/Q;Lra/g;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final S0(Lra/r;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->l5(Lra/r;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final T(Lra/g;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onSuccess is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/s;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/s;-><init>(Lja/Q;Lra/g;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final T0(Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Lja/l<",
            "Ljava/lang/Throwable;",
            ">;+",
            "Lorg/reactivestreams/Publisher<",
            "*>;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/K;->p1()Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lja/l;->n5(Lra/o;)Lja/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lja/K;->t1(Lja/l;)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final U0()Loa/c;
    .locals 2
    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lta/a;->f:Lra/g;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lja/K;->X0(Lra/g;Lra/g;)Loa/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final V0(Lra/b;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/b<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onCallback is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lva/d;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lva/d;-><init>(Lra/b;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lja/K;->a(Lja/N;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final W0(Lra/g;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Lta/a;->f:Lra/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lja/K;->X0(Lra/g;Lra/g;)Loa/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final X(Lra/r;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lya/y;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lya/y;-><init>(Lja/Q;Lra/r;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final X0(Lra/g;Lra/g;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onSuccess is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "onError is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lva/k;

    .line 12
    .line 13
    invoke-direct {v0, p1, p2}, Lva/k;-><init>(Lra/g;Lra/g;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lja/K;->a(Lja/N;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final Y(Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/v;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/v;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public abstract Y0(Lja/N;)V
    .param p1    # Lja/N;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final Z(Lra/o;)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/w;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/w;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Z0(Lja/J;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/N;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/N;-><init>(Lja/Q;Lja/J;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final a(Lja/N;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "subscriber is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LLa/a;->g0(Lja/K;Lja/N;)Lja/N;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "subscriber returned by the RxJavaPlugins hook is null"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p0, p1}, Lja/K;->Y0(Lja/N;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Ljava/lang/NullPointerException;

    .line 24
    .line 25
    const-string v1, "subscribeActual failed"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :catch_0
    move-exception p1

    .line 35
    throw p1
.end method

.method public final a0(Lra/o;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;)",
            "Lja/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/z;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/z;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final a1(Lja/N;)Lja/N;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lja/N<",
            "-TT;>;>(TE;)TE;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lja/K;->a(Lja/N;)V

    .line 2
    .line 3
    .line 4
    return-object p1
.end method

.method public final b0(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lza/r;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lza/r;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final b1(Lja/i;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwa/M;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lwa/M;-><init>(Lja/i;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lja/K;->d1(Lorg/reactivestreams/Publisher;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final c0(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;)",
            "Lja/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/A;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/A;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final c1(Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/Q<",
            "+TE;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/S;

    .line 7
    .line 8
    invoke-direct {v0, p1}, LCa/S;-><init>(Lja/Q;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lja/K;->d1(Lorg/reactivestreams/Publisher;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final d0(Lra/o;)Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;)",
            "Lja/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/x;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/x;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final d1(Lorg/reactivestreams/Publisher;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "TE;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/O;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/O;-><init>(Lja/Q;Lorg/reactivestreams/Publisher;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final e0(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/y;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/y;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final e1()LJa/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJa/n<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LJa/n;

    .line 2
    .line 3
    invoke-direct {v0}, LJa/n;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/K;->a(Lja/N;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final f1(Z)LJa/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "LJa/n<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LJa/n;

    .line 2
    .line 3
    invoke-direct {v0}, LJa/n;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LJa/n;->cancel()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Lja/K;->a(Lja/N;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final g(Lja/Q;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lja/Q;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    invoke-static {v0}, Lja/K;->f([Lja/Q;)Lja/K;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final g1(JLjava/util/concurrent/TimeUnit;)Lja/K;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lja/K;->k1(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/Q;)Lja/K;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final h(Lja/L;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lja/L;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/L<",
            "TT;+TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "converter is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lja/L;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/L;->a(Lja/K;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final h1(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/K;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lja/K;->k1(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/Q;)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final i()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lva/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lva/h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/K;->a(Lja/N;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lva/h;->b()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final i1(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/Q;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-virtual/range {p0 .. p5}, Lja/K;->k1(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/Q;)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final j()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LCa/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LCa/b;-><init>(Lja/Q;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final j1(JLjava/util/concurrent/TimeUnit;Lja/Q;)Lja/K;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LNa/b;->a()Lja/J;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    move-object v1, p0

    .line 11
    move-wide v2, p1

    .line 12
    move-object v4, p3

    .line 13
    move-object v6, p4

    .line 14
    invoke-virtual/range {v1 .. v6}, Lja/K;->k1(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/Q;)Lja/K;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final k(Ljava/lang/Class;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+TU;>;)",
            "Lja/K<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "clazz is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->e(Ljava/lang/Class;)Lra/o;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/K;->q0(Lra/o;)Lja/K;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final k1(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/Q;)Lja/K;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "unit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LCa/P;

    .line 12
    .line 13
    move-object v1, v0

    .line 14
    move-object v2, p0

    .line 15
    move-wide v3, p1

    .line 16
    move-object v5, p3

    .line 17
    move-object v6, p4

    .line 18
    move-object v7, p5

    .line 19
    invoke-direct/range {v1 .. v7}, LCa/P;-><init>(Lja/Q;JLjava/util/concurrent/TimeUnit;Lja/J;Lja/Q;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final l(Lja/S;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/S<",
            "-TT;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "transformer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lja/S;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/S;->a(Lja/K;)Lja/Q;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lja/K;->y1(Lja/Q;)Lja/K;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final m0()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LCa/E;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LCa/E;-><init>(Lja/Q;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final n0()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lwa/u;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lwa/u;-><init>(Lja/Q;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final n1(Lra/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/K<",
            "TT;>;TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "convert is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lra/o;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    return-object p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    throw p1
.end method

.method public final o1()Lja/c;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lwa/u;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lwa/u;-><init>(Lja/Q;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final p0(Lja/P;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/P<",
            "+TR;-TT;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "onLift is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/H;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/H;-><init>(Lja/Q;Lja/P;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final p1()Lja/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    instance-of v0, p0, Lua/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lua/b;

    .line 7
    .line 8
    invoke-interface {v0}, Lua/b;->d()Lja/l;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, LCa/S;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LCa/S;-><init>(Lja/Q;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->R(Lja/l;)Lja/l;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final q0(Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/I;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/I;-><init>(Lja/Q;Lra/o;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final q1()Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lva/r;

    .line 2
    .line 3
    invoke-direct {v0}, Lva/r;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/K;->a1(Lja/N;)Lja/N;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/concurrent/Future;

    .line 11
    .line 12
    return-object v0
.end method

.method public final r1()Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    instance-of v0, p0, Lua/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lua/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lua/c;->c()Lja/s;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lya/M;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lya/M;-><init>(Lja/Q;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final s1()Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    instance-of v0, p0, Lua/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lua/d;

    .line 7
    .line 8
    invoke-interface {v0}, Lua/d;->b()Lja/B;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, LCa/T;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LCa/T;-><init>(Lja/Q;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final v1(Lja/J;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LCa/U;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LCa/U;-><init>(Lja/Q;Lja/J;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final x(Lja/Q;)Lja/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->b:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lja/K;->m(Lja/Q;Lja/Q;)Lja/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final y(Ljava/lang/Object;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/b;->d()Lra/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lja/K;->z(Ljava/lang/Object;Lra/d;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Ljava/lang/Object;Lra/d;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lra/d<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)",
            "Lja/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "value is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "comparer is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LCa/c;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LCa/c;-><init>(Lja/Q;Ljava/lang/Object;Lra/d;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
