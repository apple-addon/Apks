.class public abstract Lja/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/G;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lja/G<",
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

.method public static amb(Ljava/lang/Iterable;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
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
    new-instance v0, LAa/h;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p0}, LAa/h;-><init>([Lja/G;Ljava/lang/Iterable;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static varargs ambArray([Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;)",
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
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lja/B;->empty()Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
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
    invoke-static {p0}, Lja/B;->wrap(Lja/G;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v0, LAa/h;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, p0, v1}, LAa/h;-><init>([Lja/G;Ljava/lang/Iterable;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static bufferSize()I
    .locals 1

    .line 1
    invoke-static {}, Lja/l;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static combineLatest(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/n;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lja/G<",
            "+TT6;>;",
            "Lja/G<",
            "+TT7;>;",
            "Lja/G<",
            "+TT8;>;",
            "Lja/G<",
            "+TT9;>;",
            "Lra/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 56
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 57
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 63
    const-string v0, "source8 is null"

    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    const-string v0, "source9 is null"

    invoke-static {p8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    invoke-static {p9}, Lta/a;->E(Lra/n;)Lra/o;

    move-result-object p9

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/16 v1, 0x9

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    const/4 p0, 0x5

    aput-object p5, v1, p0

    const/4 p0, 0x6

    aput-object p6, v1, p0

    const/4 p0, 0x7

    aput-object p7, v1, p0

    const/16 p0, 0x8

    aput-object p8, v1, p0

    invoke-static {p9, v0, v1}, Lja/B;->combineLatest(Lra/o;I[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/m;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lja/G<",
            "+TT6;>;",
            "Lja/G<",
            "+TT7;>;",
            "Lja/G<",
            "+TT8;>;",
            "Lra/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 47
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 48
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 54
    const-string v0, "source8 is null"

    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    invoke-static {p8}, Lta/a;->D(Lra/m;)Lra/o;

    move-result-object p8

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/16 v1, 0x8

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    const/4 p0, 0x5

    aput-object p5, v1, p0

    const/4 p0, 0x6

    aput-object p6, v1, p0

    const/4 p0, 0x7

    aput-object p7, v1, p0

    invoke-static {p8, v0, v1}, Lja/B;->combineLatest(Lra/o;I[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/l;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lja/G<",
            "+TT6;>;",
            "Lja/G<",
            "+TT7;>;",
            "Lra/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 39
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    invoke-static {p7}, Lta/a;->C(Lra/l;)Lra/o;

    move-result-object p7

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x7

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    const/4 p0, 0x5

    aput-object p5, v1, p0

    const/4 p0, 0x6

    aput-object p6, v1, p0

    invoke-static {p7, v0, v1}, Lja/B;->combineLatest(Lra/o;I[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/k;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lja/G<",
            "+TT6;>;",
            "Lra/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 32
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    invoke-static {p6}, Lta/a;->B(Lra/k;)Lra/o;

    move-result-object p6

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x6

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    const/4 p0, 0x5

    aput-object p5, v1, p0

    invoke-static {p6, v0, v1}, Lja/B;->combineLatest(Lra/o;I[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/j;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lra/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 26
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    invoke-static {p5}, Lta/a;->A(Lra/j;)Lra/o;

    move-result-object p5

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x5

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    invoke-static {p5, v0, v1}, Lja/B;->combineLatest(Lra/o;I[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Lja/G;Lja/G;Lja/G;Lja/G;Lra/i;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lra/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 21
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    invoke-static {p4}, Lta/a;->z(Lra/i;)Lra/o;

    move-result-object p4

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x4

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    invoke-static {p4, v0, v1}, Lja/B;->combineLatest(Lra/o;I[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Lja/G;Lja/G;Lja/G;Lra/h;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lra/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 17
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    invoke-static {p3}, Lta/a;->y(Lra/h;)Lra/o;

    move-result-object p3

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x3

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    invoke-static {p3, v0, v1}, Lja/B;->combineLatest(Lra/o;I[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Lja/G;Lja/G;Lra/c;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 14
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    invoke-static {p2}, Lta/a;->x(Lra/c;)Lra/o;

    move-result-object p2

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x2

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {p2, v0, v1}, Lja/B;->combineLatest(Lra/o;I[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Ljava/lang/Iterable;Lra/o;)Lja/B;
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
            "Lja/G<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, v0}, Lja/B;->combineLatest(Ljava/lang/Iterable;Lra/o;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Ljava/lang/Iterable;Lra/o;I)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "combiner is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    shl-int/lit8 v5, p2, 0x1

    .line 6
    new-instance p2, LAa/u;

    const/4 v2, 0x0

    const/4 v6, 0x0

    move-object v1, p2

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, LAa/u;-><init>([Lja/G;Ljava/lang/Iterable;Lra/o;IZ)V

    invoke-static {p2}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs combineLatest(Lra/o;I[Lja/G;)Lja/B;
    .locals 0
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
            "+TR;>;I[",
            "Lja/G<",
            "+TT;>;)",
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
    invoke-static {p2, p0, p1}, Lja/B;->combineLatest([Lja/G;Lra/o;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest([Lja/G;Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, v0}, Lja/B;->combineLatest([Lja/G;Lra/o;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest([Lja/G;Lra/o;I)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 8
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    array-length v0, p0

    if-nez v0, :cond_0

    .line 10
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object p0

    return-object p0

    .line 11
    :cond_0
    const-string v0, "combiner is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    shl-int/lit8 v5, p2, 0x1

    .line 13
    new-instance p2, LAa/u;

    const/4 v3, 0x0

    const/4 v6, 0x0

    move-object v1, p2

    move-object v2, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, LAa/u;-><init>([Lja/G;Ljava/lang/Iterable;Lra/o;IZ)V

    invoke-static {p2}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatestDelayError(Ljava/lang/Iterable;Lra/o;)Lja/B;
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
            "Lja/G<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 8
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, v0}, Lja/B;->combineLatestDelayError(Ljava/lang/Iterable;Lra/o;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatestDelayError(Ljava/lang/Iterable;Lra/o;I)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "combiner is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    shl-int/lit8 v5, p2, 0x1

    .line 12
    new-instance p2, LAa/u;

    const/4 v2, 0x0

    const/4 v6, 0x1

    move-object v1, p2

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, LAa/u;-><init>([Lja/G;Ljava/lang/Iterable;Lra/o;IZ)V

    invoke-static {p2}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs combineLatestDelayError(Lra/o;I[Lja/G;)Lja/B;
    .locals 0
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
            "+TR;>;I[",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {p2, p0, p1}, Lja/B;->combineLatestDelayError([Lja/G;Lra/o;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatestDelayError([Lja/G;Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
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
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, v0}, Lja/B;->combineLatestDelayError([Lja/G;Lra/o;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatestDelayError([Lja/G;Lra/o;I)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    const-string v0, "combiner is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    array-length v0, p0

    if-nez v0, :cond_0

    .line 6
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object p0

    return-object p0

    :cond_0
    shl-int/lit8 v4, p2, 0x1

    .line 7
    new-instance p2, LAa/u;

    const/4 v2, 0x0

    const/4 v5, 0x1

    move-object v0, p2

    move-object v1, p0

    move-object v3, p1

    invoke-direct/range {v0 .. v5}, LAa/u;-><init>([Lja/G;Ljava/lang/Iterable;Lra/o;IZ)V

    invoke-static {p2}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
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

    .line 3
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {p0, v0}, Lja/B;->concat(Lja/G;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lja/G;I)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
            "+TT;>;>;I)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "prefetch"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 6
    new-instance v0, LAa/v;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    sget-object v2, LHa/j;->a:LHa/j;

    invoke-direct {v0, p0, v1, p1, v2}, LAa/v;-><init>(Lja/G;Lra/o;ILHa/j;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lja/G;Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x2

    .line 9
    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    invoke-static {v0}, Lja/B;->concatArray([Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lja/G;Lja/G;Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 10
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x3

    .line 13
    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    invoke-static {v0}, Lja/B;->concatArray([Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lja/G;Lja/G;Lja/G;Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 14
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x4

    .line 18
    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    invoke-static {v0}, Lja/B;->concatArray([Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Ljava/lang/Iterable;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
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

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v1, v2}, Lja/B;->concatMapDelayError(Lra/o;IZ)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs concatArray([Lja/G;)Lja/B;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;)",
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
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lja/B;->empty()Lja/B;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v0, p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object p0, p0, v0

    .line 15
    .line 16
    invoke-static {p0}, Lja/B;->wrap(Lja/G;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    new-instance v0, LAa/v;

    .line 22
    .line 23
    invoke-static {p0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Lta/a;->k()Lra/o;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {}, Lja/B;->bufferSize()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    sget-object v3, LHa/j;->b:LHa/j;

    .line 36
    .line 37
    invoke-direct {v0, p0, v1, v2, v3}, LAa/v;-><init>(Lja/G;Lra/o;ILHa/j;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static varargs concatArrayDelayError([Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;)",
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
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lja/B;->empty()Lja/B;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v0, p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object p0, p0, v0

    .line 15
    .line 16
    invoke-static {p0}, Lja/B;->wrap(Lja/G;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    invoke-static {p0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lja/B;->concatDelayError(Lja/G;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static varargs concatArrayEager(II[Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {p2}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p2

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p0, p1, v1}, Lja/B;->concatMapEagerDelayError(Lra/o;IIZ)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs concatArrayEager([Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;)",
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
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-static {v0, v1, p0}, Lja/B;->concatArrayEager(II[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concatDelayError(Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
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

    .line 3
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Lja/B;->concatDelayError(Lja/G;IZ)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concatDelayError(Lja/G;IZ)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
            "+TT;>;>;IZ)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "prefetch is null"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 6
    new-instance v0, LAa/v;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    if-eqz p2, :cond_0

    sget-object p2, LHa/j;->c:LHa/j;

    goto :goto_0

    :cond_0
    sget-object p2, LHa/j;->b:LHa/j;

    :goto_0
    invoke-direct {v0, p0, v1, p1, p2}, LAa/v;-><init>(Lja/G;Lra/o;ILHa/j;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concatDelayError(Ljava/lang/Iterable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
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

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {p0}, Lja/B;->concatDelayError(Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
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
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-static {p0, v0, v1}, Lja/B;->concatEager(Lja/G;II)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Lja/G;II)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
            "+TT;>;>;II)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {p0}, Lja/B;->wrap(Lja/G;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    invoke-virtual {p0, v0, p1, p2}, Lja/B;->concatMapEager(Lra/o;II)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Ljava/lang/Iterable;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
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

    .line 3
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-static {p0, v0, v1}, Lja/B;->concatEager(Ljava/lang/Iterable;II)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Ljava/lang/Iterable;II)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;II)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, p2, v1}, Lja/B;->concatMapEagerDelayError(Lra/o;IIZ)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static create(Lja/E;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/E<",
            "TT;>;)",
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
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/C;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LAa/C;-><init>(Lja/E;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static defer(Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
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
    const-string v0, "supplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/F;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LAa/F;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static empty()Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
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
    sget-object v0, LAa/U;->a:Lja/B;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static error(Ljava/lang/Throwable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "e is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    invoke-static {p0}, Lta/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    move-result-object p0

    invoke-static {p0}, Lja/B;->error(Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static error(Ljava/util/concurrent/Callable;)Lja/B;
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
    const-string v0, "errorSupplier is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/V;

    invoke-direct {v0, p0}, LAa/V;-><init>(Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs fromArray([Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)",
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
    const-string v0, "items is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lja/B;->empty()Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    array-length v0, p0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    aget-object p0, p0, v0

    .line 20
    .line 21
    invoke-static {p0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    new-instance v0, LAa/d0;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LAa/d0;-><init>([Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static fromCallable(Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TT;>;)",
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
    const-string v0, "supplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/e0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LAa/e0;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;)Lja/B;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;)",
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
    const-string v0, "future is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/f0;

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    invoke-direct {v0, p0, v1, v2, v3}, LAa/f0;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "future is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, LAa/f0;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/f0;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 1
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
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 6
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    invoke-static {p0, p1, p2, p3}, Lja/B;->fromFuture(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lja/B;

    move-result-object p0

    .line 8
    invoke-virtual {p0, p4}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 9
    const-string v0, "scheduler is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    invoke-static {p0}, Lja/B;->fromFuture(Ljava/util/concurrent/Future;)Lja/B;

    move-result-object p0

    .line 11
    invoke-virtual {p0, p1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static fromIterable(Ljava/lang/Iterable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+TT;>;)",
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
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/g0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LAa/g0;-><init>(Ljava/lang/Iterable;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static fromPublisher(Lorg/reactivestreams/Publisher;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)",
            "Lja/B<",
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
    new-instance v0, LAa/h0;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LAa/h0;-><init>(Lorg/reactivestreams/Publisher;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static generate(Ljava/util/concurrent/Callable;Lra/b;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lra/b<",
            "TS;",
            "Lja/k<",
            "TT;>;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const-string v0, "generator  is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, LAa/p0;->l(Lra/b;)Lra/c;

    move-result-object p1

    invoke-static {}, Lta/a;->h()Lra/g;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lja/B;->generate(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static generate(Ljava/util/concurrent/Callable;Lra/b;Lra/g;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lra/b<",
            "TS;",
            "Lja/k<",
            "TT;>;>;",
            "Lra/g<",
            "-TS;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    const-string v0, "generator  is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    invoke-static {p1}, LAa/p0;->l(Lra/b;)Lra/c;

    move-result-object p1

    invoke-static {p0, p1, p2}, Lja/B;->generate(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static generate(Ljava/util/concurrent/Callable;Lra/c;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lra/c<",
            "TS;",
            "Lja/k<",
            "TT;>;TS;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    invoke-static {}, Lta/a;->h()Lra/g;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lja/B;->generate(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static generate(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lra/c<",
            "TS;",
            "Lja/k<",
            "TT;>;TS;>;",
            "Lra/g<",
            "-TS;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 10
    const-string v0, "initialState is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "generator  is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "disposeState is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    new-instance v0, LAa/j0;

    invoke-direct {v0, p0, p1, p2}, LAa/j0;-><init>(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static generate(Lra/g;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/g<",
            "Lja/k<",
            "TT;>;>;)",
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
    const-string v0, "generator  is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {}, Lta/a;->u()Ljava/util/concurrent/Callable;

    move-result-object v0

    .line 3
    invoke-static {p0}, LAa/p0;->m(Lra/g;)Lra/c;

    move-result-object p0

    invoke-static {}, Lta/a;->h()Lra/g;

    move-result-object v1

    .line 4
    invoke-static {v0, p0, v1}, Lja/B;->generate(Ljava/util/concurrent/Callable;Lra/c;Lra/g;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static interval(JJLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 3
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v5

    move-wide v0, p0

    move-wide v2, p2

    move-object v4, p4

    invoke-static/range {v0 .. v5}, Lja/B;->interval(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static interval(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 4
    const-string v0, "unit is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "scheduler is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/q0;

    const-wide/16 v1, 0x0

    invoke-static {v1, v2, p0, p1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p0

    invoke-static {v1, v2, p2, p3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    move-object v1, v0

    move-wide v2, p0

    move-object v6, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, LAa/q0;-><init>(JJLjava/util/concurrent/TimeUnit;Lja/J;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static interval(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 7
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v5

    move-wide v0, p0

    move-wide v2, p0

    move-object v4, p2

    invoke-static/range {v0 .. v5}, Lja/B;->interval(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static interval(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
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
    move-wide v0, p0

    move-wide v2, p0

    move-object v4, p2

    move-object v5, p3

    .line 2
    invoke-static/range {v0 .. v5}, Lja/B;->interval(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static intervalRange(JJJJLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 8
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v9

    move-wide v0, p0

    move-wide v2, p2

    move-wide v4, p4

    move-wide/from16 v6, p6

    move-object/from16 v8, p8

    invoke-static/range {v0 .. v9}, Lja/B;->intervalRange(JJJJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public static intervalRange(JJJJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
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
    move-wide/from16 v0, p2

    move-wide/from16 v2, p4

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    const-wide/16 v4, 0x0

    cmp-long v6, v0, v4

    if-ltz v6, :cond_3

    if-nez v6, :cond_0

    .line 2
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object v0

    invoke-virtual {v0, v2, v3, v9, v10}, Lja/B;->delay(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object v0

    return-object v0

    :cond_0
    const-wide/16 v6, 0x1

    sub-long/2addr v0, v6

    add-long v6, p0, v0

    cmp-long v0, p0, v4

    if-lez v0, :cond_2

    cmp-long v0, v6, v4

    if-ltz v0, :cond_1

    goto :goto_0

    .line 3
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Overflow! start + count is bigger than Long.MAX_VALUE"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 4
    :cond_2
    :goto_0
    const-string v0, "unit is null"

    invoke-static {v9, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "scheduler is null"

    invoke-static {v10, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v11, LAa/r0;

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v12

    move-wide/from16 v0, p6

    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v14

    move-object v0, v11

    move-wide/from16 v1, p0

    move-wide v3, v6

    move-wide v5, v12

    move-wide v7, v14

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    invoke-direct/range {v0 .. v10}, LAa/r0;-><init>(JJJJLjava/util/concurrent/TimeUnit;Lja/J;)V

    invoke-static {v11}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object v0

    return-object v0

    .line 7
    :cond_3
    new-instance v2, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "count >= 0 required but it was "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public static just(Ljava/lang/Object;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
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
    const-string v0, "The item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/t0;

    invoke-direct {v0, p0}, LAa/t0;-><init>(Ljava/lang/Object;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "The third item is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x3

    .line 9
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 10
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "The third item is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    const-string v0, "The fourth item is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x4

    .line 14
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 15
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v0, "The third item is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "The fourth item is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "The fifth item is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x5

    .line 20
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 21
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    const-string v0, "The third item is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    const-string v0, "The fourth item is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    const-string v0, "The fifth item is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "The sixth item is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x6

    .line 27
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 28
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    const-string v0, "The third item is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "The fourth item is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    const-string v0, "The fifth item is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    const-string v0, "The sixth item is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    const-string v0, "The seventh item is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x7

    .line 35
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    const/4 p0, 0x6

    aput-object p6, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 36
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    const-string v0, "The third item is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    const-string v0, "The fourth item is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    const-string v0, "The fifth item is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    const-string v0, "The sixth item is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    const-string v0, "The seventh item is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    const-string v0, "The eighth item is null"

    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/16 v0, 0x8

    .line 44
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    const/4 p0, 0x6

    aput-object p6, v0, p0

    const/4 p0, 0x7

    aput-object p7, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 45
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    const-string v0, "The third item is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 48
    const-string v0, "The fourth item is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    const-string v0, "The fifth item is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    const-string v0, "The sixth item is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    const-string v0, "The seventh item is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    const-string v0, "The eighth item is null"

    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    const-string v0, "The ninth item is null"

    invoke-static {p8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/16 v0, 0x9

    .line 54
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    const/4 p0, 0x6

    aput-object p6, v0, p0

    const/4 p0, 0x7

    aput-object p7, v0, p0

    const/16 p0, 0x8

    aput-object p8, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 55
    const-string v0, "The first item is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    const-string v0, "The second item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 57
    const-string v0, "The third item is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    const-string v0, "The fourth item is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    const-string v0, "The fifth item is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    const-string v0, "The sixth item is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    const-string v0, "The seventh item is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    const-string v0, "The eighth item is null"

    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 63
    const-string v0, "The ninth item is null"

    invoke-static {p8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    const-string v0, "The tenth item is null"

    invoke-static {p9, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/16 v0, 0xa

    .line 65
    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    const/4 p0, 0x6

    aput-object p6, v0, p0

    const/4 p0, 0x7

    aput-object p7, v0, p0

    const/16 p0, 0x8

    aput-object p8, v0, p0

    const/16 p0, 0x9

    aput-object p9, v0, p0

    invoke-static {v0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lja/G;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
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

    .line 4
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, LAa/X;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v3

    const v5, 0x7fffffff

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    const/4 v4, 0x0

    move-object v1, v0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LAa/X;-><init>(Lja/G;Lra/o;ZII)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lja/G;I)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
            "+TT;>;>;I)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v0, "maxConcurrency"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 8
    new-instance v0, LAa/X;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v1, v0

    move-object v2, p0

    move v5, p1

    invoke-direct/range {v1 .. v6}, LAa/X;-><init>(Lja/G;Lra/o;ZII)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lja/G;Lja/G;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x2

    .line 11
    new-array v1, v0, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {v1}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object p1

    invoke-virtual {p0, p1, v2, v0}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lja/G;Lja/G;Lja/G;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 12
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x3

    .line 15
    new-array v1, v0, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    invoke-static {v1}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object p1

    invoke-virtual {p0, p1, v2, v0}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lja/G;Lja/G;Lja/G;Lja/G;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 16
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x4

    .line 20
    new-array v1, v0, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    invoke-static {v1}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object p1

    invoke-virtual {p0, p1, v2, v0}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Ljava/lang/Iterable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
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

    .line 2
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    invoke-virtual {p0, v0}, Lja/B;->flatMap(Lra/o;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Ljava/lang/Iterable;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;I)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lja/B;->flatMap(Lra/o;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Ljava/lang/Iterable;II)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;II)",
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
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, p1, p2}, Lja/B;->flatMap(Lra/o;ZII)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArray(II[Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lja/G<",
            "+TT;>;)",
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
    invoke-static {p2}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p2

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1, p0, p1}, Lja/B;->flatMap(Lra/o;ZII)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArray([Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {p0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object v0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    array-length p0, p0

    invoke-virtual {v0, v1, p0}, Lja/B;->flatMap(Lra/o;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArrayDelayError(II[Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lja/G<",
            "+TT;>;)",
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
    invoke-static {p2}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p2

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p2, v0, v1, p0, p1}, Lja/B;->flatMap(Lra/o;ZII)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArrayDelayError([Lja/G;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {p0}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object v0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    const/4 v2, 0x1

    array-length p0, p0

    invoke-virtual {v0, v1, v2, p0}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lja/G;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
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

    .line 4
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, LAa/X;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v3

    const v5, 0x7fffffff

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    const/4 v4, 0x1

    move-object v1, v0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LAa/X;-><init>(Lja/G;Lra/o;ZII)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lja/G;I)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
            "+TT;>;>;I)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v0, "maxConcurrency"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 8
    new-instance v0, LAa/X;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v3

    const/4 v4, 0x1

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v1, v0

    move-object v2, p0

    move v5, p1

    invoke-direct/range {v1 .. v6}, LAa/X;-><init>(Lja/G;Lra/o;ZII)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lja/G;Lja/G;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x2

    .line 11
    new-array v1, v0, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {v1}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p1

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    invoke-virtual {p1, v1, p0, v0}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lja/G;Lja/G;Lja/G;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 12
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x3

    .line 15
    new-array v1, v0, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p1, 0x2

    aput-object p2, v1, p1

    invoke-static {v1}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p1

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object p2

    invoke-virtual {p1, p2, p0, v0}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lja/G;Lja/G;Lja/G;Lja/G;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 16
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x4

    .line 20
    new-array v1, v0, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p1, 0x2

    aput-object p2, v1, p1

    const/4 p1, 0x3

    aput-object p3, v1, p1

    invoke-static {v1}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    move-result-object p1

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object p2

    invoke-virtual {p1, p2, p0, v0}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Ljava/lang/Iterable;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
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
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Lja/B;->flatMap(Lra/o;Z)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Ljava/lang/Iterable;I)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;I)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1, p1}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Ljava/lang/Iterable;II)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;II)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {p0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1, p1, p2}, Lja/B;->flatMap(Lra/o;ZII)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static never()Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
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
    sget-object v0, LAa/D0;->a:Lja/B;

    .line 2
    .line 3
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static range(II)Lja/B;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lja/B<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lja/B;->empty()Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    if-ne p1, v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_1
    int-to-long v0, p0

    .line 23
    add-int/lit8 v2, p1, -0x1

    .line 24
    .line 25
    int-to-long v2, v2

    .line 26
    add-long/2addr v0, v2

    .line 27
    const-wide/32 v2, 0x7fffffff

    .line 28
    .line 29
    .line 30
    cmp-long v4, v0, v2

    .line 31
    .line 32
    if-gtz v4, :cond_2

    .line 33
    .line 34
    new-instance v0, LAa/J0;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, LAa/J0;-><init>(II)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 45
    .line 46
    const-string p1, "Integer overflow"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 53
    .line 54
    new-instance v0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v1, "count >= 0 required but it was "

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0
.end method

.method public static rangeLong(JJ)Lja/B;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lja/B<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-ltz v2, :cond_4

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lja/B;->empty()Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const-wide/16 v2, 0x1

    .line 15
    .line 16
    cmp-long v4, p2, v2

    .line 17
    .line 18
    if-nez v4, :cond_1

    .line 19
    .line 20
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    sub-long v2, p2, v2

    .line 30
    .line 31
    add-long/2addr v2, p0

    .line 32
    cmp-long v4, p0, v0

    .line 33
    .line 34
    if-lez v4, :cond_3

    .line 35
    .line 36
    cmp-long v4, v2, v0

    .line 37
    .line 38
    if-ltz v4, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string p1, "Overflow! start + count is bigger than Long.MAX_VALUE"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_3
    :goto_0
    new-instance v0, LAa/K0;

    .line 50
    .line 51
    invoke-direct {v0, p0, p1, p2, p3}, LAa/K0;-><init>(JJ)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v0, "count >= 0 required but it was "

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p0
.end method

.method public static sequenceEqual(Lja/G;Lja/G;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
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
    invoke-static {}, Lta/b;->d()Lra/d;

    move-result-object v0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-static {p0, p1, v0, v1}, Lja/B;->sequenceEqual(Lja/G;Lja/G;Lra/d;I)Lja/K;

    move-result-object p0

    return-object p0
.end method

.method public static sequenceEqual(Lja/G;Lja/G;I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;I)",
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

    .line 8
    invoke-static {}, Lta/b;->d()Lra/d;

    move-result-object v0

    invoke-static {p0, p1, v0, p2}, Lja/B;->sequenceEqual(Lja/G;Lja/G;Lra/d;I)Lja/K;

    move-result-object p0

    return-object p0
.end method

.method public static sequenceEqual(Lja/G;Lja/G;Lra/d;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lra/d<",
            "-TT;-TT;>;)",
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

    .line 2
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, p2, v0}, Lja/B;->sequenceEqual(Lja/G;Lja/G;Lra/d;I)Lja/K;

    move-result-object p0

    return-object p0
.end method

.method public static sequenceEqual(Lja/G;Lja/G;Lra/d;I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT;>;",
            "Lja/G<",
            "+TT;>;",
            "Lra/d<",
            "-TT;-TT;>;I)",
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

    .line 3
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "isEqual is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSize"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 7
    new-instance v0, LAa/c1;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/c1;-><init>(Lja/G;Lja/G;Lra/d;I)V

    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    move-result-object p0

    return-object p0
.end method

.method public static switchOnNext(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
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

    .line 4
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {p0, v0}, Lja/B;->switchOnNext(Lja/G;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static switchOnNext(Lja/G;I)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
            "+TT;>;>;I)",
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

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 3
    new-instance v0, LAa/n1;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, p0, v1, p1, v2}, LAa/n1;-><init>(Lja/G;Lra/o;IZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static switchOnNextDelayError(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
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
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-static {p0, v0}, Lja/B;->switchOnNextDelayError(Lja/G;I)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static switchOnNextDelayError(Lja/G;I)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
            "+TT;>;>;I)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "prefetch"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    new-instance v0, LAa/n1;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, p0, v1, p1, v2}, LAa/n1;-><init>(Lja/G;Lra/o;IZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static timer(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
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

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static timer(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 2
    const-string v0, "unit is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "scheduler is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, LAa/A1;

    const-wide/16 v1, 0x0

    invoke-static {p0, p1, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p0

    invoke-direct {v0, p0, p1, p2, p3}, LAa/A1;-><init>(JLjava/util/concurrent/TimeUnit;Lja/J;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static unsafeCreate(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TT;>;)",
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
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "onSubscribe is null"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    instance-of v0, p0, Lja/B;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LAa/i0;

    .line 16
    .line 17
    invoke-direct {v0, p0}, LAa/i0;-><init>(Lja/G;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    const-string v0, "unsafeCreate(Observable) should be upgraded"

    .line 28
    .line 29
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0
.end method

.method public static using(Ljava/util/concurrent/Callable;Lra/o;Lra/g;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TD;>;",
            "Lra/o<",
            "-TD;+",
            "Lja/G<",
            "+TT;>;>;",
            "Lra/g<",
            "-TD;>;)",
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
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Lja/B;->using(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static using(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TD;>;",
            "Lra/o<",
            "-TD;+",
            "Lja/G<",
            "+TT;>;>;",
            "Lra/g<",
            "-TD;>;Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "resourceSupplier is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "sourceSupplier is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "disposer is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/E1;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/E1;-><init>(Ljava/util/concurrent/Callable;Lra/o;Lra/g;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static wrap(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TT;>;)",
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
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lja/B;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lja/B;

    .line 11
    .line 12
    invoke-static {p0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, LAa/i0;

    .line 18
    .line 19
    invoke-direct {v0, p0}, LAa/i0;-><init>(Lja/G;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/n;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lja/G<",
            "+TT6;>;",
            "Lja/G<",
            "+TT7;>;",
            "Lja/G<",
            "+TT8;>;",
            "Lja/G<",
            "+TT9;>;",
            "Lra/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 57
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 63
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    const-string v0, "source8 is null"

    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    const-string v0, "source9 is null"

    invoke-static {p8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 66
    invoke-static {p9}, Lta/a;->E(Lra/n;)Lra/o;

    move-result-object p9

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/16 v1, 0x9

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    const/4 p0, 0x5

    aput-object p5, v1, p0

    const/4 p0, 0x6

    aput-object p6, v1, p0

    const/4 p0, 0x7

    aput-object p7, v1, p0

    const/16 p0, 0x8

    aput-object p8, v1, p0

    invoke-static {p9, v2, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/m;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lja/G<",
            "+TT6;>;",
            "Lja/G<",
            "+TT7;>;",
            "Lja/G<",
            "+TT8;>;",
            "Lra/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 48
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 54
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    const-string v0, "source8 is null"

    invoke-static {p7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    invoke-static {p8}, Lta/a;->D(Lra/m;)Lra/o;

    move-result-object p8

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/16 v1, 0x8

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    const/4 p0, 0x5

    aput-object p5, v1, p0

    const/4 p0, 0x6

    aput-object p6, v1, p0

    const/4 p0, 0x7

    aput-object p7, v1, p0

    invoke-static {p8, v2, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/l;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lja/G<",
            "+TT6;>;",
            "Lja/G<",
            "+TT7;>;",
            "Lra/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 40
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    invoke-static {p7}, Lta/a;->C(Lra/l;)Lra/o;

    move-result-object p7

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x7

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    const/4 p0, 0x5

    aput-object p5, v1, p0

    const/4 p0, 0x6

    aput-object p6, v1, p0

    invoke-static {p7, v2, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/k;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lja/G<",
            "+TT6;>;",
            "Lra/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 33
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    invoke-static {p6}, Lta/a;->B(Lra/k;)Lra/o;

    move-result-object p6

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x6

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    const/4 p0, 0x5

    aput-object p5, v1, p0

    invoke-static {p6, v2, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lja/G;Lja/G;Lja/G;Lra/j;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lja/G<",
            "+TT5;>;",
            "Lra/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 27
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    invoke-static {p5}, Lta/a;->A(Lra/j;)Lra/o;

    move-result-object p5

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x5

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    const/4 p0, 0x4

    aput-object p4, v1, p0

    invoke-static {p5, v2, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lja/G;Lja/G;Lra/i;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lja/G<",
            "+TT4;>;",
            "Lra/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 22
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    invoke-static {p4}, Lta/a;->z(Lra/i;)Lra/o;

    move-result-object p4

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x4

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    invoke-static {p4, v2, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lja/G;Lra/h;)Lja/B;
    .locals 3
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lja/G<",
            "+TT3;>;",
            "Lra/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 18
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    invoke-static {p3}, Lta/a;->y(Lra/h;)Lra/o;

    move-result-object p3

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x3

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    invoke-static {p3, v2, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lra/c;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p2}, Lta/a;->x(Lra/c;)Lra/o;

    move-result-object p2

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x2

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {p2, v2, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lra/c;Z)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;Z)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 12
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    invoke-static {p2}, Lta/a;->x(Lra/c;)Lra/o;

    move-result-object p2

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x2

    new-array v1, v1, [Lja/G;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {p2, p3, v0, v1}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lja/G;Lra/c;ZI)Lja/B;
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
            "Lja/G<",
            "+TT1;>;",
            "Lja/G<",
            "+TT2;>;",
            "Lra/c<",
            "-TT1;-TT2;+TR;>;ZI)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 15
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    invoke-static {p2}, Lta/a;->x(Lra/c;)Lra/o;

    move-result-object p2

    const/4 v0, 0x2

    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    invoke-static {p2, p3, p4, v0}, Lja/B;->zipArray(Lra/o;ZI[Lja/G;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lja/G;Lra/o;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+",
            "Lja/G<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "zipper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/B1;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, LAa/B1;-><init>(Lja/G;I)V

    .line 7
    invoke-static {p1}, LAa/p0;->n(Lra/o;)Lra/o;

    move-result-object p0

    invoke-virtual {v0, p0}, Lja/B;->flatMap(Lra/o;)Lja/B;

    move-result-object p0

    .line 8
    invoke-static {p0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Ljava/lang/Iterable;Lra/o;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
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
    const-string v0, "zipper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v0, LAa/M1;

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v5

    const/4 v6, 0x0

    const/4 v2, 0x0

    move-object v1, v0

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, LAa/M1;-><init>([Lja/G;Ljava/lang/Iterable;Lra/o;IZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p0

    return-object p0
.end method

.method public static varargs zipArray(Lra/o;ZI[Lja/G;)Lja/B;
    .locals 7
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
            "+TR;>;ZI[",
            "Lja/G<",
            "+TT;>;)",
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
    array-length v0, p3

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lja/B;->empty()Lja/B;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    const-string v0, "zipper is null"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    const-string v0, "bufferSize"

    .line 15
    .line 16
    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 17
    .line 18
    .line 19
    new-instance v0, LAa/M1;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    move-object v1, v0

    .line 23
    move-object v2, p3

    .line 24
    move-object v4, p0

    .line 25
    move v5, p2

    .line 26
    move v6, p1

    .line 27
    invoke-direct/range {v1 .. v6}, LAa/M1;-><init>([Lja/G;Ljava/lang/Iterable;Lra/o;IZ)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static zipIterable(Ljava/lang/Iterable;Lra/o;ZI)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "+TT;>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;ZI)",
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
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 14
    .line 15
    .line 16
    new-instance v0, LAa/M1;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v1, v0

    .line 20
    move-object v3, p0

    .line 21
    move-object v4, p1

    .line 22
    move v5, p3

    .line 23
    move v6, p2

    .line 24
    invoke-direct/range {v1 .. v6}, LAa/M1;-><init>([Lja/G;Ljava/lang/Iterable;Lra/o;IZ)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method


# virtual methods
.method public final a(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            "Lra/a;",
            ")",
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
    const-string v0, "onNext is null"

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
    const-string v0, "onComplete is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "onAfterTerminate is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, LAa/O;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p4

    .line 29
    invoke-direct/range {v1 .. v6}, LAa/O;-><init>(Lja/G;Lra/g;Lra/g;Lra/a;Lra/a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final all(Lra/r;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/g;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/g;-><init>(Lja/G;Lra/r;)V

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

.method public final ambWith(Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lja/G;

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
    invoke-static {v0}, Lja/B;->ambArray([Lja/G;)Lja/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final any(Lra/r;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/j;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/j;-><init>(Lja/G;Lra/r;)V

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

.method public final as(Lja/C;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lja/C;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/C<",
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
    check-cast p1, Lja/C;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/C;->a(Lja/B;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final b(JLjava/util/concurrent/TimeUnit;Lja/G;Lja/J;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/G<",
            "+TT;>;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "timeUnit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LAa/z1;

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
    move-object v6, p5

    .line 18
    move-object v7, p4

    .line 19
    invoke-direct/range {v1 .. v7}, LAa/z1;-><init>(Lja/B;JLjava/util/concurrent/TimeUnit;Lja/J;Lja/G;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final blockingFirst()Ljava/lang/Object;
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
    new-instance v0, Lva/f;

    invoke-direct {v0}, Lva/f;-><init>()V

    .line 2
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 3
    invoke-virtual {v0}, Lva/e;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final blockingFirst(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    new-instance v0, Lva/f;

    invoke-direct {v0}, Lva/f;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 7
    invoke-virtual {v0}, Lva/e;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    move-object p1, v0

    :cond_0
    return-object p1
.end method

.method public final blockingForEach(Lra/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0}, Lja/B;->blockingIterable()Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p1, v1}, Lra/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    check-cast v0, Loa/c;

    .line 28
    .line 29
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    throw p1

    .line 37
    :cond_0
    return-void
.end method

.method public final blockingIterable()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, v0}, Lja/B;->blockingIterable(I)Ljava/lang/Iterable;

    move-result-object v0

    return-object v0
.end method

.method public final blockingIterable(I)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 3
    new-instance v0, LAa/b;

    invoke-direct {v0, p0, p1}, LAa/b;-><init>(Lja/G;I)V

    return-object v0
.end method

.method public final blockingLast()Ljava/lang/Object;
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
    new-instance v0, Lva/g;

    invoke-direct {v0}, Lva/g;-><init>()V

    .line 2
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 3
    invoke-virtual {v0}, Lva/e;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final blockingLast(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    new-instance v0, Lva/g;

    invoke-direct {v0}, Lva/g;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 7
    invoke-virtual {v0}, Lva/e;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    move-object p1, v0

    :cond_0
    return-object p1
.end method

.method public final blockingLatest()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LAa/c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/c;-><init>(Lja/G;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final blockingMostRecent(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LAa/d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LAa/d;-><init>(Lja/G;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final blockingNext()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LAa/e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/e;-><init>(Lja/G;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final blockingSingle()Ljava/lang/Object;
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
    invoke-virtual {p0}, Lja/B;->singleElement()Lja/s;

    move-result-object v0

    invoke-virtual {v0}, Lja/s;->h()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final blockingSingle(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    invoke-virtual {p0, p1}, Lja/B;->single(Ljava/lang/Object;)Lja/K;

    move-result-object p1

    invoke-virtual {p1}, Lja/K;->i()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final blockingSubscribe()V
    .locals 0
    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, LAa/l;->a(Lja/G;)V

    return-void
.end method

.method public final blockingSubscribe(Lja/I;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    invoke-static {p0, p1}, LAa/l;->b(Lja/G;Lja/I;)V

    return-void
.end method

.method public final blockingSubscribe(Lra/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    sget-object v0, Lta/a;->f:Lra/g;

    sget-object v1, Lta/a;->c:Lra/a;

    invoke-static {p0, p1, v0, v1}, LAa/l;->c(Lja/G;Lra/g;Lra/g;Lra/a;)V

    return-void
.end method

.method public final blockingSubscribe(Lra/g;Lra/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    sget-object v0, Lta/a;->c:Lra/a;

    invoke-static {p0, p1, p2, v0}, LAa/l;->c(Lja/G;Lra/g;Lra/g;Lra/a;)V

    return-void
.end method

.method public final blockingSubscribe(Lra/g;Lra/g;Lra/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            ")V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    invoke-static {p0, p1, p2, p3}, LAa/l;->c(Lja/G;Lra/g;Lra/g;Lra/a;)V

    return-void
.end method

.method public final buffer(I)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p1}, Lja/B;->buffer(II)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(II)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lja/B;->buffer(IILjava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(IILjava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(II",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "count"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    const-string v0, "skip"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 5
    const-string v0, "bufferSupplier is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/m;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/m;-><init>(Lja/G;IILjava/util/concurrent/Callable;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(ILjava/util/concurrent/Callable;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(I",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    invoke-virtual {p0, p1, p1, p2}, Lja/B;->buffer(IILjava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JJLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 8
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v6

    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    move-result-object v7

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lja/B;->buffer(JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 9
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    move-result-object v7

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v7}, Lja/B;->buffer(JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;)Lja/B;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 10
    const-string v0, "unit is null"

    move-object/from16 v7, p5

    invoke-static {v7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "scheduler is null"

    move-object/from16 v8, p6

    invoke-static {v8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "bufferSupplier is null"

    move-object/from16 v9, p7

    invoke-static {v9, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    new-instance v0, LAa/q;

    const v10, 0x7fffffff

    const/4 v11, 0x0

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-wide v5, p3

    invoke-direct/range {v1 .. v11}, LAa/q;-><init>(Lja/G;JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;IZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 14
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    const v5, 0x7fffffff

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lja/B;->buffer(JLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;I)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "I)",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 15
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    invoke-virtual/range {v0 .. v5}, Lja/B;->buffer(JLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 22
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    move-result-object v6

    const/4 v7, 0x0

    const v5, 0x7fffffff

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v7}, Lja/B;->buffer(JLjava/util/concurrent/TimeUnit;Lja/J;ILjava/util/concurrent/Callable;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "I)",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 16
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    move-result-object v6

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v7}, Lja/B;->buffer(JLjava/util/concurrent/TimeUnit;Lja/J;ILjava/util/concurrent/Callable;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;Lja/J;ILjava/util/concurrent/Callable;Z)Lja/B;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "I",
            "Ljava/util/concurrent/Callable<",
            "TU;>;Z)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 17
    const-string v0, "unit is null"

    move-object v7, p3

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "scheduler is null"

    move-object/from16 v8, p4

    invoke-static {v8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "bufferSupplier is null"

    move-object/from16 v9, p6

    invoke-static {v9, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    const-string v0, "count"

    move/from16 v10, p5

    invoke-static {v10, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 21
    new-instance v0, LAa/q;

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-wide v5, p1

    move/from16 v11, p7

    invoke-direct/range {v1 .. v11}, LAa/q;-><init>(Lja/G;JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;IZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final buffer(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TB;>;)",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 28
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lja/B;->buffer(Lja/G;Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Lja/G;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TB;>;I)",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 29
    const-string v0, "initialCapacity"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 30
    invoke-static {p2}, Lta/a;->f(I)Ljava/util/concurrent/Callable;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lja/B;->buffer(Lja/G;Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Lja/G;Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Lja/G<",
            "TB;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 31
    const-string v0, "boundary is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    const-string v0, "bufferSupplier is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    new-instance v0, LAa/p;

    invoke-direct {v0, p0, p1, p2}, LAa/p;-><init>(Lja/G;Lja/G;Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Lja/G;Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TOpening:",
            "Ljava/lang/Object;",
            "TClosing:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TTOpening;>;",
            "Lra/o<",
            "-TTOpening;+",
            "Lja/G<",
            "+TTClosing;>;>;)",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 23
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lja/B;->buffer(Lja/G;Lra/o;Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Lja/G;Lra/o;Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TOpening:",
            "Ljava/lang/Object;",
            "TClosing:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Lja/G<",
            "+TTOpening;>;",
            "Lra/o<",
            "-TTOpening;+",
            "Lja/G<",
            "+TTClosing;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 24
    const-string v0, "openingIndicator is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    const-string v0, "closingIndicator is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "bufferSupplier is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    new-instance v0, LAa/n;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/n;-><init>(Lja/G;Lja/G;Lra/o;Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
            "TB;>;>;)",
            "Lja/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 34
    invoke-static {}, LHa/b;->b()Ljava/util/concurrent/Callable;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lja/B;->buffer(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
            "TB;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 35
    const-string v0, "boundarySupplier is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v0, "bufferSupplier is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    new-instance v0, LAa/o;

    invoke-direct {v0, p0, p1, p2}, LAa/o;-><init>(Lja/G;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lja/G;Lra/o;Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TV;>;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "itemTimeoutIndicator is null"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/y1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2, p3}, LAa/y1;-><init>(Lja/B;Lja/G;Lra/o;Lja/G;)V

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

.method public final cache()Lja/B;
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
    invoke-static {p0}, LAa/r;->e(Lja/B;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final cacheWithInitialCapacity(I)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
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
    invoke-static {p0, p1}, LAa/r;->f(Lja/B;I)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final cast(Ljava/lang/Class;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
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
    invoke-virtual {p0, p1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final collect(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TU;>;",
            "Lra/b<",
            "-TU;-TT;>;)",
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
    const-string v0, "initialValueSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "collector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LAa/t;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LAa/t;-><init>(Lja/G;Ljava/util/concurrent/Callable;Lra/b;)V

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

.method public final collectInto(Ljava/lang/Object;Lra/b;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(TU;",
            "Lra/b<",
            "-TU;-TT;>;)",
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
    const-string v0, "initialValue is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lja/B;->collect(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final compose(Lja/H;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/H<",
            "-TT;+TR;>;)",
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
    const-string v0, "composer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lja/H;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lja/H;->a(Lja/B;)Lja/G;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lja/B;->wrap(Lja/G;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final concatMap(Lra/o;)Lja/B;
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/B;->concatMap(Lra/o;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMap(Lra/o;I)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 5
    instance-of v0, p0, Lua/m;

    if-eqz v0, :cond_1

    .line 6
    move-object p2, p0

    check-cast p2, Lua/m;

    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 7
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object p1

    return-object p1

    .line 8
    :cond_0
    invoke-static {p2, p1}, LAa/Y0;->a(Ljava/lang/Object;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1

    .line 9
    :cond_1
    new-instance v0, LAa/v;

    sget-object v1, LHa/j;->a:LHa/j;

    invoke-direct {v0, p0, p1, p2, v1}, LAa/v;-><init>(Lja/G;Lra/o;ILHa/j;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapCompletable(Lra/o;)Lja/c;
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/B;->concatMapCompletable(Lra/o;I)Lja/c;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapCompletable(Lra/o;I)Lja/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;I)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "capacityHint"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 5
    new-instance v0, Lza/k;

    sget-object v1, LHa/j;->a:LHa/j;

    invoke-direct {v0, p0, p1, v1, p2}, Lza/k;-><init>(Lja/B;Lra/o;LHa/j;I)V

    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapCompletableDelayError(Lra/o;)Lja/c;
    .locals 2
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
    const/4 v0, 0x1

    const/4 v1, 0x2

    .line 2
    invoke-virtual {p0, p1, v0, v1}, Lja/B;->concatMapCompletableDelayError(Lra/o;ZI)Lja/c;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapCompletableDelayError(Lra/o;Z)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;Z)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, p1, p2, v0}, Lja/B;->concatMapCompletableDelayError(Lra/o;ZI)Lja/c;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapCompletableDelayError(Lra/o;ZI)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;ZI)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 7
    new-instance v0, Lza/k;

    if-eqz p2, :cond_0

    sget-object p2, LHa/j;->c:LHa/j;

    goto :goto_0

    :cond_0
    sget-object p2, LHa/j;->b:LHa/j;

    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lza/k;-><init>(Lja/B;Lra/o;LHa/j;I)V

    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapDelayError(Lra/o;)Lja/B;
    .locals 2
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
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v0, v1}, Lja/B;->concatMapDelayError(Lra/o;IZ)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapDelayError(Lra/o;IZ)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;IZ)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    instance-of v0, p0, Lua/m;

    if-eqz v0, :cond_1

    .line 5
    move-object p2, p0

    check-cast p2, Lua/m;

    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 6
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    invoke-static {p2, p1}, LAa/Y0;->a(Ljava/lang/Object;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1

    .line 8
    :cond_1
    new-instance v0, LAa/v;

    if-eqz p3, :cond_2

    sget-object p3, LHa/j;->c:LHa/j;

    goto :goto_0

    :cond_2
    sget-object p3, LHa/j;->b:LHa/j;

    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, LAa/v;-><init>(Lja/G;Lra/o;ILHa/j;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapEager(Lra/o;)Lja/B;
    .locals 2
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
    const v0, 0x7fffffff

    .line 2
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1}, Lja/B;->concatMapEager(Lra/o;II)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapEager(Lra/o;II)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;II)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "maxConcurrency"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 5
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 6
    new-instance v0, LAa/w;

    sget-object v4, LHa/j;->a:LHa/j;

    move-object v1, v0

    move-object v2, p0

    move-object v3, p1

    move v5, p2

    move v6, p3

    invoke-direct/range {v1 .. v6}, LAa/w;-><init>(Lja/G;Lra/o;LHa/j;II)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapEagerDelayError(Lra/o;IIZ)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;IIZ)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "maxConcurrency"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 5
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 6
    new-instance v0, LAa/w;

    if-eqz p4, :cond_0

    sget-object p4, LHa/j;->c:LHa/j;

    :goto_0
    move-object v4, p4

    goto :goto_1

    :cond_0
    sget-object p4, LHa/j;->b:LHa/j;

    goto :goto_0

    :goto_1
    move-object v1, v0

    move-object v2, p0

    move-object v3, p1

    move v5, p2

    move v6, p3

    invoke-direct/range {v1 .. v6}, LAa/w;-><init>(Lja/G;Lra/o;LHa/j;II)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapEagerDelayError(Lra/o;Z)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;Z)",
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
    const v0, 0x7fffffff

    .line 2
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1, p2}, Lja/B;->concatMapEagerDelayError(Lra/o;IIZ)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapIterable(Lra/o;)Lja/B;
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

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/c0;

    invoke-direct {v0, p0, p1}, LAa/c0;-><init>(Lja/G;Lra/o;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapIterable(Lra/o;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;I)",
            "Lja/B<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 5
    invoke-static {p1}, LAa/p0;->a(Lra/o;)Lra/o;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lja/B;->concatMap(Lra/o;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybe(Lra/o;)Lja/B;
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/B;->concatMapMaybe(Lra/o;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybe(Lra/o;I)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 5
    new-instance v0, Lza/l;

    sget-object v1, LHa/j;->a:LHa/j;

    invoke-direct {v0, p0, p1, v1, p2}, Lza/l;-><init>(Lja/B;Lra/o;LHa/j;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybeDelayError(Lra/o;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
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
    const/4 v0, 0x1

    const/4 v1, 0x2

    .line 2
    invoke-virtual {p0, p1, v0, v1}, Lja/B;->concatMapMaybeDelayError(Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybeDelayError(Lra/o;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;Z)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, p1, p2, v0}, Lja/B;->concatMapMaybeDelayError(Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybeDelayError(Lra/o;ZI)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;ZI)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 7
    new-instance v0, Lza/l;

    if-eqz p2, :cond_0

    sget-object p2, LHa/j;->c:LHa/j;

    goto :goto_0

    :cond_0
    sget-object p2, LHa/j;->b:LHa/j;

    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lza/l;-><init>(Lja/B;Lra/o;LHa/j;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapSingle(Lra/o;)Lja/B;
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/B;->concatMapSingle(Lra/o;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapSingle(Lra/o;I)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 5
    new-instance v0, Lza/m;

    sget-object v1, LHa/j;->a:LHa/j;

    invoke-direct {v0, p0, p1, v1, p2}, Lza/m;-><init>(Lja/B;Lra/o;LHa/j;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapSingleDelayError(Lra/o;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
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
    const/4 v0, 0x1

    const/4 v1, 0x2

    .line 2
    invoke-virtual {p0, p1, v0, v1}, Lja/B;->concatMapSingleDelayError(Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapSingleDelayError(Lra/o;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;Z)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-virtual {p0, p1, p2, v0}, Lja/B;->concatMapSingleDelayError(Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapSingleDelayError(Lra/o;ZI)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;ZI)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 7
    new-instance v0, Lza/m;

    if-eqz p2, :cond_0

    sget-object p2, LHa/j;->c:LHa/j;

    goto :goto_0

    :cond_0
    sget-object p2, LHa/j;->b:LHa/j;

    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lza/m;-><init>(Lja/B;Lra/o;LHa/j;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatWith(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {p0, p1}, Lja/B;->concat(Lja/G;Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatWith(Lja/Q;)Lja/B;
    .locals 1
    .param p1    # Lja/Q;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, LAa/z;

    invoke-direct {v0, p0, p1}, LAa/z;-><init>(Lja/B;Lja/Q;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatWith(Lja/i;)Lja/B;
    .locals 1
    .param p1    # Lja/i;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    new-instance v0, LAa/x;

    invoke-direct {v0, p0, p1}, LAa/x;-><init>(Lja/B;Lja/i;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final concatWith(Lja/y;)Lja/B;
    .locals 1
    .param p1    # Lja/y;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/y;

    invoke-direct {v0, p0, p1}, LAa/y;-><init>(Lja/B;Lja/y;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final contains(Ljava/lang/Object;)Lja/K;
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
    const-string v0, "element is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->i(Ljava/lang/Object;)Lra/r;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/B;->any(Lra/r;)Lja/K;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final count()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LAa/B;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/B;-><init>(Lja/G;)V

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

.method public final debounce(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 3
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->debounce(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final debounce(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 4
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/E;

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, LAa/E;-><init>(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final debounce(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TU;>;>;)",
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
    const-string v0, "debounceSelector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/D;

    invoke-direct {v0, p0, p1}, LAa/D;-><init>(Lja/G;Lra/o;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final defaultIfEmpty(Ljava/lang/Object;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "defaultItem is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lja/B;->switchIfEmpty(Lja/G;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 5
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lja/B;->delay(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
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

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-virtual/range {v0 .. v5}, Lja/B;->delay(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 7
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    new-instance v0, LAa/G;

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-direct/range {v1 .. v7}, LAa/G;-><init>(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;Z)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 6
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    invoke-virtual/range {v0 .. v5}, Lja/B;->delay(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final delay(Lja/G;Lra/o;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TV;>;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 10
    invoke-virtual {p0, p1}, Lja/B;->delaySubscription(Lja/G;)Lja/B;

    move-result-object p1

    invoke-virtual {p1, p2}, Lja/B;->delay(Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final delay(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TU;>;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "itemDelay is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    invoke-static {p1}, LAa/p0;->c(Lra/o;)Lra/o;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 3
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->delaySubscription(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 4
    invoke-static {p1, p2, p3, p4}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->delaySubscription(Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;)",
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
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/H;

    invoke-direct {v0, p0, p1}, LAa/H;-><init>(Lja/G;Lja/G;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final dematerialize()Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T2:",
            "Ljava/lang/Object;",
            ">()",
            "Lja/B<",
            "TT2;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LAa/I;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/I;-><init>(Lja/G;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final distinct()Lja/B;
    .locals 2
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
    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    invoke-static {}, Lta/a;->g()Ljava/util/concurrent/Callable;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lja/B;->distinct(Lra/o;Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final distinct(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;TK;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    invoke-static {}, Lta/a;->g()Ljava/util/concurrent/Callable;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lja/B;->distinct(Lra/o;Ljava/util/concurrent/Callable;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final distinct(Lra/o;Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;TK;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Collection<",
            "-TK;>;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "collectionSupplier is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, LAa/K;

    invoke-direct {v0, p0, p1, p2}, LAa/K;-><init>(Lja/G;Lra/o;Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final distinctUntilChanged()Lja/B;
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
    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    invoke-virtual {p0, v0}, Lja/B;->distinctUntilChanged(Lra/o;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final distinctUntilChanged(Lra/d;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/d<",
            "-TT;-TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "comparer is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, LAa/L;

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    invoke-direct {v0, p0, v1, p1}, LAa/L;-><init>(Lja/G;Lra/o;Lra/d;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final distinctUntilChanged(Lra/o;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;TK;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v0, LAa/L;

    invoke-static {}, Lta/b;->d()Lra/d;

    move-result-object v1

    invoke-direct {v0, p0, p1, v1}, LAa/L;-><init>(Lja/G;Lra/o;Lra/d;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final doAfterNext(Lra/g;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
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
    const-string v0, "onAfterNext is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/M;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/M;-><init>(Lja/G;Lra/g;)V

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

.method public final doAfterTerminate(Lra/a;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    const-string v0, "onFinally is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lta/a;->c:Lra/a;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1, v2, p1}, Lja/B;->a(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final doFinally(Lra/a;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    const-string v0, "onFinally is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/N;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/N;-><init>(Lja/G;Lra/a;)V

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

.method public final doOnComplete(Lra/a;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lta/a;->c:Lra/a;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, p1, v2}, Lja/B;->a(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final doOnDispose(Lra/a;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1}, Lja/B;->doOnLifecycle(Lra/g;Lra/a;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final doOnEach(Lja/I;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    const-string v0, "observer is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    invoke-static {p1}, LAa/p0;->f(Lja/I;)Lra/g;

    move-result-object v0

    .line 8
    invoke-static {p1}, LAa/p0;->e(Lja/I;)Lra/g;

    move-result-object v1

    .line 9
    invoke-static {p1}, LAa/p0;->d(Lja/I;)Lra/a;

    move-result-object p1

    sget-object v2, Lta/a;->c:Lra/a;

    .line 10
    invoke-virtual {p0, v0, v1, p1, v2}, Lja/B;->a(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final doOnEach(Lra/g;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Lja/A<",
            "TT;>;>;)",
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
    const-string v0, "consumer is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {p1}, Lta/a;->t(Lra/g;)Lra/g;

    move-result-object v0

    .line 3
    invoke-static {p1}, Lta/a;->s(Lra/g;)Lra/g;

    move-result-object v1

    .line 4
    invoke-static {p1}, Lta/a;->r(Lra/g;)Lra/a;

    move-result-object p1

    sget-object v2, Lta/a;->c:Lra/a;

    .line 5
    invoke-virtual {p0, v0, v1, p1, v2}, Lja/B;->a(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final doOnError(Lra/g;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lta/a;->c:Lra/a;

    .line 6
    .line 7
    invoke-virtual {p0, v0, p1, v1, v1}, Lja/B;->a(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/B;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final doOnLifecycle(Lra/g;Lra/a;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;",
            "Lra/a;",
            ")",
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
    const-string v0, "onSubscribe is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "onDispose is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LAa/P;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LAa/P;-><init>(Lja/B;Lra/g;Lra/a;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final doOnNext(Lra/g;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;)",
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
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lta/a;->c:Lra/a;

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, v1, v1}, Lja/B;->a(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/B;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final doOnSubscribe(Lra/g;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;)",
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
    sget-object v0, Lta/a;->c:Lra/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lja/B;->doOnLifecycle(Lra/g;Lra/a;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final doOnTerminate(Lra/a;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/a;",
            ")",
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
    const-string v0, "onTerminate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lta/a;->h()Lra/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lta/a;->a(Lra/a;)Lra/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lta/a;->c:Lra/a;

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1, p1, v2}, Lja/B;->a(Lra/g;Lra/g;Lra/a;Lra/a;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final elementAt(JLjava/lang/Object;)Lja/K;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTT;)",
            "Lja/K<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    .line 5
    const-string v0, "defaultItem is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/T;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/T;-><init>(Lja/G;JLjava/lang/Object;)V

    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    new-instance p3, Ljava/lang/IndexOutOfBoundsException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "index >= 0 required but it was "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p3
.end method

.method public final elementAt(J)Lja/s;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    .line 2
    new-instance v0, LAa/S;

    invoke-direct {v0, p0, p1, p2}, LAa/S;-><init>(Lja/G;J)V

    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "index >= 0 required but it was "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final elementAtOrError(J)Lja/K;
    .locals 3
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_0

    .line 6
    .line 7
    new-instance v0, LAa/T;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p0, p1, p2, v1}, LAa/T;-><init>(Lja/G;JLjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "index >= 0 required but it was "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public final filter(Lra/r;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/W;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/W;-><init>(Lja/G;Lra/r;)V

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

.method public final first(Ljava/lang/Object;)Lja/K;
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1}, Lja/B;->elementAt(JLjava/lang/Object;)Lja/K;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final firstElement()Lja/s;
    .locals 2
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lja/B;->elementAt(J)Lja/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final firstOrError()Lja/K;
    .locals 2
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
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lja/B;->elementAtOrError(J)Lja/K;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final flatMap(Lra/o;)Lja/B;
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/B;->flatMap(Lra/o;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;I)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, p2, v1}, Lja/B;->flatMap(Lra/o;ZII)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;Lra/c;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 26
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v4

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v5

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v5}, Lja/B;->flatMap(Lra/o;Lra/c;ZII)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;Lra/c;I)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v4, p3

    invoke-virtual/range {v0 .. v5}, Lja/B;->flatMap(Lra/o;Lra/c;ZII)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;Lra/c;Z)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;Z)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 27
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v4

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-virtual/range {v0 .. v5}, Lja/B;->flatMap(Lra/o;Lra/c;ZII)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;Lra/c;ZI)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;ZI)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 28
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-virtual/range {v0 .. v5}, Lja/B;->flatMap(Lra/o;Lra/c;ZII)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;Lra/c;ZII)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;ZII)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 29
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    const-string v0, "combiner is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    invoke-static {p1, p2}, LAa/p0;->b(Lra/o;Lra/c;)Lra/o;

    move-result-object p1

    invoke-virtual {p0, p1, p3, p4, p5}, Lja/B;->flatMap(Lra/o;ZII)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;Lra/o;Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/G<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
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

    .line 18
    const-string v0, "onNextMapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "onErrorMapper is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    const-string v0, "onCompleteSupplier is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    new-instance v0, LAa/y0;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/y0;-><init>(Lja/G;Lra/o;Lra/o;Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, Lja/B;->merge(Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;Lra/o;Ljava/util/concurrent/Callable;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;",
            "Lra/o<",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/G<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
            "+TR;>;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 22
    const-string v0, "onNextMapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    const-string v0, "onErrorMapper is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    const-string v0, "onCompleteSupplier is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    new-instance v0, LAa/y0;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/y0;-><init>(Lja/G;Lra/o;Lra/o;Ljava/util/concurrent/Callable;)V

    invoke-static {v0, p4}, Lja/B;->merge(Lja/G;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;Z)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    const v0, 0x7fffffff

    .line 8
    invoke-virtual {p0, p1, p2, v0}, Lja/B;->flatMap(Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;ZI)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;ZI)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->flatMap(Lra/o;ZII)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lra/o;ZII)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;ZII)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 10
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "maxConcurrency"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 12
    const-string v0, "bufferSize"

    invoke-static {p4, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 13
    instance-of v0, p0, Lua/m;

    if-eqz v0, :cond_1

    .line 14
    move-object p2, p0

    check-cast p2, Lua/m;

    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 15
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object p1

    return-object p1

    .line 16
    :cond_0
    invoke-static {p2, p1}, LAa/Y0;->a(Ljava/lang/Object;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1

    .line 17
    :cond_1
    new-instance v6, LAa/X;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    invoke-direct/range {v0 .. v5}, LAa/X;-><init>(Lja/G;Lra/o;ZII)V

    invoke-static {v6}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapCompletable(Lra/o;)Lja/c;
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/B;->flatMapCompletable(Lra/o;Z)Lja/c;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapCompletable(Lra/o;Z)Lja/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-TT;+",
            "Lja/i;",
            ">;Z)",
            "Lja/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, LAa/Z;

    invoke-direct {v0, p0, p1, p2}, LAa/Z;-><init>(Lja/G;Lra/o;Z)V

    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapIterable(Lra/o;)Lja/B;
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

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/c0;

    invoke-direct {v0, p0, p1}, LAa/c0;-><init>(Lja/G;Lra/o;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapIterable(Lra/o;Lra/c;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;",
            "Lra/c<",
            "-TT;-TU;+TV;>;)",
            "Lja/B<",
            "TV;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "resultSelector is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-static {p1}, LAa/p0;->a(Lra/o;)Lra/o;

    move-result-object v2

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v5

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    const/4 v4, 0x0

    move-object v1, p0

    move-object v3, p2

    invoke-virtual/range {v1 .. v6}, Lja/B;->flatMap(Lra/o;Lra/c;ZII)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapMaybe(Lra/o;)Lja/B;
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/B;->flatMapMaybe(Lra/o;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapMaybe(Lra/o;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
            "+TR;>;>;Z)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, LAa/a0;

    invoke-direct {v0, p0, p1, p2}, LAa/a0;-><init>(Lja/G;Lra/o;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapSingle(Lra/o;)Lja/B;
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lja/B;->flatMapSingle(Lra/o;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapSingle(Lra/o;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;Z)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, LAa/b0;

    invoke-direct {v0, p0, p1, p2}, LAa/b0;-><init>(Lja/G;Lra/o;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final forEach(Lra/g;)Loa/c;
    .locals 0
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
    invoke-virtual {p0, p1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final forEachWhile(Lra/r;)Loa/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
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

    sget-object v1, Lta/a;->c:Lra/a;

    invoke-virtual {p0, p1, v0, v1}, Lja/B;->forEachWhile(Lra/r;Lra/g;Lra/a;)Loa/c;

    move-result-object p1

    return-object p1
.end method

.method public final forEachWhile(Lra/r;Lra/g;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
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

    .line 2
    sget-object v0, Lta/a;->c:Lra/a;

    invoke-virtual {p0, p1, p2, v0}, Lja/B;->forEachWhile(Lra/r;Lra/g;Lra/a;)Loa/c;

    move-result-object p1

    return-object p1
.end method

.method public final forEachWhile(Lra/r;Lra/g;Lra/a;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            ")",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "onNext is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "onError is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "onComplete is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lva/p;

    invoke-direct {v0, p1, p2, p3}, Lva/p;-><init>(Lra/r;Lra/g;Lra/a;)V

    .line 7
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    return-object v0
.end method

.method public final groupBy(Lra/o;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;)",
            "Lja/B<",
            "LIa/b<",
            "TK;TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v2

    invoke-virtual {p0, p1, v0, v1, v2}, Lja/B;->groupBy(Lra/o;Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final groupBy(Lra/o;Lra/o;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;)",
            "Lja/B<",
            "LIa/b<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, p2, v0, v1}, Lja/B;->groupBy(Lra/o;Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final groupBy(Lra/o;Lra/o;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;Z)",
            "Lja/B<",
            "LIa/b<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->groupBy(Lra/o;Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final groupBy(Lra/o;Lra/o;ZI)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;ZI)",
            "Lja/B<",
            "LIa/b<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v0, "valueSelector is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "bufferSize"

    invoke-static {p4, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 9
    new-instance v0, LAa/k0;

    move-object v1, v0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p4

    move v6, p3

    invoke-direct/range {v1 .. v6}, LAa/k0;-><init>(Lja/G;Lra/o;Lra/o;IZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final groupBy(Lra/o;Z)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;Z)",
            "Lja/B<",
            "LIa/b<",
            "TK;TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, p2, v1}, Lja/B;->groupBy(Lra/o;Lra/o;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final groupJoin(Lja/G;Lra/o;Lra/o;Lra/c;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TRight:",
            "Ljava/lang/Object;",
            "T",
            "LeftEnd:Ljava/lang/Object;",
            "TRightEnd:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TTRight;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lra/o<",
            "-TTRight;+",
            "Lja/G<",
            "TTRightEnd;>;>;",
            "Lra/c<",
            "-TT;-",
            "Lja/B<",
            "TTRight;>;+TR;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "leftEnd is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "rightEnd is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "resultSelector is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, LAa/l0;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p4

    .line 29
    invoke-direct/range {v1 .. v6}, LAa/l0;-><init>(Lja/G;Lja/G;Lra/o;Lra/o;Lra/c;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final hide()Lja/B;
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
    new-instance v0, LAa/m0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/m0;-><init>(Lja/G;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final ignoreElements()Lja/c;
    .locals 1
    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LAa/o0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/o0;-><init>(Lja/G;)V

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

.method public final isEmpty()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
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
    invoke-static {}, Lta/a;->b()Lra/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lja/B;->all(Lra/r;)Lja/K;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final join(Lja/G;Lra/o;Lra/o;Lra/c;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TRight:",
            "Ljava/lang/Object;",
            "T",
            "LeftEnd:Ljava/lang/Object;",
            "TRightEnd:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TTRight;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lra/o<",
            "-TTRight;+",
            "Lja/G<",
            "TTRightEnd;>;>;",
            "Lra/c<",
            "-TT;-TTRight;+TR;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "leftEnd is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    const-string v0, "rightEnd is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string v0, "resultSelector is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance v0, LAa/s0;

    .line 22
    .line 23
    move-object v1, v0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p4

    .line 29
    invoke-direct/range {v1 .. v6}, LAa/s0;-><init>(Lja/G;Lja/G;Lra/o;Lra/o;Lra/c;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final last(Ljava/lang/Object;)Lja/K;
    .locals 1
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
    const-string v0, "defaultItem is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/v0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/v0;-><init>(Lja/G;Ljava/lang/Object;)V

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

.method public final lastElement()Lja/s;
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
    new-instance v0, LAa/u0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/u0;-><init>(Lja/G;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final lastOrError()Lja/K;
    .locals 2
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
    new-instance v0, LAa/v0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LAa/v0;-><init>(Lja/G;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final lift(Lja/F;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/F<",
            "+TR;-TT;>;)",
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
    const-string v0, "onLift is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/w0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/w0;-><init>(Lja/G;Lja/F;)V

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

.method public final map(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TR;>;)",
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
    new-instance v0, LAa/x0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/x0;-><init>(Lja/G;Lra/o;)V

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

.method public final materialize()Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "Lja/A<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, LAa/z0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/z0;-><init>(Lja/G;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final mergeWith(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {p0, p1}, Lja/B;->merge(Lja/G;Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final mergeWith(Lja/Q;)Lja/B;
    .locals 1
    .param p1    # Lja/Q;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, LAa/C0;

    invoke-direct {v0, p0, p1}, LAa/C0;-><init>(Lja/B;Lja/Q;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final mergeWith(Lja/i;)Lja/B;
    .locals 1
    .param p1    # Lja/i;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/i;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    new-instance v0, LAa/A0;

    invoke-direct {v0, p0, p1}, LAa/A0;-><init>(Lja/B;Lja/i;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final mergeWith(Lja/y;)Lja/B;
    .locals 1
    .param p1    # Lja/y;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/B0;

    invoke-direct {v0, p0, p1}, LAa/B0;-><init>(Lja/B;Lja/y;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final observeOn(Lja/J;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1}, Lja/B;->observeOn(Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final observeOn(Lja/J;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 3
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, v0}, Lja/B;->observeOn(Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final observeOn(Lja/J;ZI)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            "ZI)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 4
    const-string v0, "scheduler is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "bufferSize"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 6
    new-instance v0, LAa/E0;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/E0;-><init>(Lja/G;Lja/J;ZI)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final ofType(Ljava/lang/Class;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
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
    const-string v0, "clazz is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lta/a;->l(Ljava/lang/Class;)Lra/r;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lja/B;->cast(Ljava/lang/Class;)Lja/B;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final onErrorResumeNext(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "next is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    invoke-static {p1}, Lta/a;->n(Ljava/lang/Object;)Lra/o;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->onErrorResumeNext(Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final onErrorResumeNext(Lra/o;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lja/G<",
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
    const-string v0, "resumeFunction is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/F0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LAa/F0;-><init>(Lja/G;Lra/o;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final onErrorReturn(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+TT;>;)",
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
    const-string v0, "valueSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/G0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/G0;-><init>(Lja/G;Lra/o;)V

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

.method public final onErrorReturnItem(Ljava/lang/Object;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "item is null"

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
    invoke-virtual {p0, p1}, Lja/B;->onErrorReturn(Lra/o;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final onExceptionResumeNext(Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;)",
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
    const-string v0, "next is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/F0;

    .line 7
    .line 8
    invoke-static {p1}, Lta/a;->n(Ljava/lang/Object;)Lra/o;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, p0, p1, v1}, LAa/F0;-><init>(Lja/G;Lra/o;Z)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final onTerminateDetach()Lja/B;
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
    new-instance v0, LAa/J;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/J;-><init>(Lja/G;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final publish()LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, LAa/H0;->o(Lja/G;)LIa/a;

    move-result-object v0

    return-object v0
.end method

.method public final publish(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v0, LAa/I0;

    invoke-direct {v0, p0, p1}, LAa/I0;-><init>(Lja/G;Lra/o;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final reduce(Ljava/lang/Object;Lra/c;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
            "Lja/K<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "seed is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "reducer is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, LAa/M0;

    invoke-direct {v0, p0, p1, p2}, LAa/M0;-><init>(Lja/G;Ljava/lang/Object;Lra/c;)V

    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final reduce(Lra/c;)Lja/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/c<",
            "TT;TT;TT;>;)",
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
    const-string v0, "reducer is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/L0;

    invoke-direct {v0, p0, p1}, LAa/L0;-><init>(Lja/G;Lra/c;)V

    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    move-result-object p1

    return-object p1
.end method

.method public final reduceWith(Ljava/util/concurrent/Callable;Lra/c;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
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
    const-string v0, "seedSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "reducer is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LAa/N0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LAa/N0;-><init>(Lja/G;Ljava/util/concurrent/Callable;Lra/c;)V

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

.method public final repeat()Lja/B;
    .locals 2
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
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    invoke-virtual {p0, v0, v1}, Lja/B;->repeat(J)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final repeat(J)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_1

    if-nez v2, :cond_0

    .line 4
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    new-instance v0, LAa/P0;

    invoke-direct {v0, p0, p1, p2}, LAa/P0;-><init>(Lja/B;J)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    .line 6
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "times >= 0 required but it was "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final repeatUntil(Lra/e;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/e;",
            ")",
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
    const-string v0, "stop is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/Q0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/Q0;-><init>(Lja/B;Lra/e;)V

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

.method public final repeatWhen(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "Ljava/lang/Object;",
            ">;+",
            "Lja/G<",
            "*>;>;)",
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
    const-string v0, "handler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/R0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/R0;-><init>(Lja/G;Lra/o;)V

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

.method public final replay()LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {p0}, LAa/S0;->s(Lja/G;)LIa/a;

    move-result-object v0

    return-object v0
.end method

.method public final replay(I)LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 30
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 31
    invoke-static {p0, p1}, LAa/S0;->o(Lja/G;I)LIa/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(IJLjava/util/concurrent/TimeUnit;)LIa/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 32
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v5

    move-object v0, p0

    move v1, p1

    move-wide v2, p2

    move-object v4, p4

    invoke-virtual/range {v0 .. v5}, Lja/B;->replay(IJLjava/util/concurrent/TimeUnit;Lja/J;)LIa/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(IJLjava/util/concurrent/TimeUnit;Lja/J;)LIa/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 33
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 34
    const-string v0, "unit is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    const-string v0, "scheduler is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-object v0, p0

    move-wide v1, p2

    move-object v3, p4

    move-object v4, p5

    move v5, p1

    .line 36
    invoke-static/range {v0 .. v5}, LAa/S0;->q(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;I)LIa/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(ILja/J;)LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lja/J;",
            ")",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 37
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 38
    invoke-virtual {p0, p1}, Lja/B;->replay(I)LIa/a;

    move-result-object p1

    invoke-static {p1, p2}, LAa/S0;->u(LIa/a;Lja/J;)LIa/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(JLjava/util/concurrent/TimeUnit;)LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 39
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->replay(JLjava/util/concurrent/TimeUnit;Lja/J;)LIa/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(JLjava/util/concurrent/TimeUnit;Lja/J;)LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 40
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    invoke-static {p0, p1, p2, p3, p4}, LAa/S0;->p(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;)LIa/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lja/J;)LIa/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "LIa/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 43
    const-string v0, "scheduler is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    invoke-virtual {p0}, Lja/B;->replay()LIa/a;

    move-result-object v0

    invoke-static {v0, p1}, LAa/S0;->u(LIa/a;Lja/J;)LIa/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    invoke-static {p0}, LAa/p0;->g(Lja/B;)Ljava/util/concurrent/Callable;

    move-result-object v0

    invoke-static {v0, p1}, LAa/S0;->t(Ljava/util/concurrent/Callable;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lra/o;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 6
    invoke-static {p0, p2}, LAa/p0;->h(Lja/B;I)Ljava/util/concurrent/Callable;

    move-result-object p2

    invoke-static {p2, p1}, LAa/S0;->t(Ljava/util/concurrent/Callable;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lra/o;IJLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 7
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v6

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v6}, Lja/B;->replay(Lra/o;IJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lra/o;IJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 8
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 10
    const-string v0, "unit is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "scheduler is null"

    invoke-static {p6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-object v0, p0

    move v1, p2

    move-wide v2, p3

    move-object v4, p5

    move-object v5, p6

    .line 12
    invoke-static/range {v0 .. v5}, LAa/p0;->i(Lja/B;IJLjava/util/concurrent/TimeUnit;Lja/J;)Ljava/util/concurrent/Callable;

    move-result-object p2

    .line 13
    invoke-static {p2, p1}, LAa/S0;->t(Ljava/util/concurrent/Callable;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lra/o;ILja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;I",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 14
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    const-string v0, "scheduler is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 17
    invoke-static {p0, p2}, LAa/p0;->h(Lja/B;I)Ljava/util/concurrent/Callable;

    move-result-object p2

    .line 18
    invoke-static {p1, p3}, LAa/p0;->k(Lra/o;Lja/J;)Lra/o;

    move-result-object p1

    .line 19
    invoke-static {p2, p1}, LAa/S0;->t(Ljava/util/concurrent/Callable;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lra/o;JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 20
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-object v4, p4

    invoke-virtual/range {v0 .. v5}, Lja/B;->replay(Lra/o;JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lra/o;JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 21
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v0, "unit is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    const-string v0, "scheduler is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    invoke-static {p0, p2, p3, p4, p5}, LAa/p0;->j(Lja/B;JLjava/util/concurrent/TimeUnit;Lja/J;)Ljava/util/concurrent/Callable;

    move-result-object p2

    invoke-static {p2, p1}, LAa/S0;->t(Ljava/util/concurrent/Callable;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lra/o;Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "TT;>;+",
            "Lja/G<",
            "TR;>;>;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 25
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "scheduler is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    invoke-static {p0}, LAa/p0;->g(Lja/B;)Ljava/util/concurrent/Callable;

    move-result-object v0

    .line 28
    invoke-static {p1, p2}, LAa/p0;->k(Lra/o;Lja/J;)Lra/o;

    move-result-object p1

    .line 29
    invoke-static {v0, p1}, LAa/S0;->t(Ljava/util/concurrent/Callable;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final retry()Lja/B;
    .locals 3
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
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    invoke-static {}, Lta/a;->c()Lra/r;

    move-result-object v2

    invoke-virtual {p0, v0, v1, v2}, Lja/B;->retry(JLra/r;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final retry(J)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 11
    invoke-static {}, Lta/a;->c()Lra/r;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lja/B;->retry(JLra/r;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final retry(JLra/r;)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    .line 4
    const-string v0, "predicate is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, LAa/U0;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/U0;-><init>(Lja/B;JLra/r;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    new-instance p3, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "times >= 0 required but it was "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p3
.end method

.method public final retry(Lra/d;)Lja/B;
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
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    const-string v0, "predicate is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    new-instance v0, LAa/T0;

    invoke-direct {v0, p0, p1}, LAa/T0;-><init>(Lja/B;Lra/d;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final retry(Lra/r;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    const-wide v0, 0x7fffffffffffffffL

    .line 8
    invoke-virtual {p0, v0, v1, p1}, Lja/B;->retry(JLra/r;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final retryUntil(Lra/e;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/e;",
            ")",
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
    const-string v0, "stop is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-wide v0, 0x7fffffffffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lta/a;->v(Lra/e;)Lra/r;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, v0, v1, p1}, Lja/B;->retry(JLra/r;)Lja/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final retryWhen(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/o<",
            "-",
            "Lja/B<",
            "Ljava/lang/Throwable;",
            ">;+",
            "Lja/G<",
            "*>;>;)",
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
    const-string v0, "handler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/V0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/V0;-><init>(Lja/G;Lra/o;)V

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

.method public final safeSubscribe(Lja/I;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "s is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LJa/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lja/B;->subscribe(Lja/I;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, LJa/l;

    .line 15
    .line 16
    invoke-direct {v0, p1}, LJa/l;-><init>(Lja/I;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public final sample(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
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

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->sample(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final sample(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 3
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, LAa/W0;

    const/4 v7, 0x0

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v7}, LAa/W0;-><init>(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final sample(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 6
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    new-instance v0, LAa/W0;

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-direct/range {v1 .. v7}, LAa/W0;-><init>(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final sample(JLjava/util/concurrent/TimeUnit;Z)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 2
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    invoke-virtual/range {v0 .. v5}, Lja/B;->sample(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final sample(Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    const-string v0, "sampler is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    new-instance v0, LAa/X0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LAa/X0;-><init>(Lja/G;Lja/G;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final sample(Lja/G;Z)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 11
    const-string v0, "sampler is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    new-instance v0, LAa/X0;

    invoke-direct {v0, p0, p1, p2}, LAa/X0;-><init>(Lja/G;Lja/G;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final scan(Ljava/lang/Object;Lra/c;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "seed is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    invoke-static {p1}, Lta/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lja/B;->scanWith(Ljava/util/concurrent/Callable;Lra/c;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final scan(Lra/c;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/c<",
            "TT;TT;TT;>;)",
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
    const-string v0, "accumulator is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/Z0;

    invoke-direct {v0, p0, p1}, LAa/Z0;-><init>(Lja/G;Lra/c;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final scanWith(Ljava/util/concurrent/Callable;Lra/c;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lra/c<",
            "TR;-TT;TR;>;)",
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
    const-string v0, "seedSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    const-string v0, "accumulator is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    new-instance v0, LAa/a1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, LAa/a1;-><init>(Lja/G;Ljava/util/concurrent/Callable;Lra/c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final serialize()Lja/B;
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
    new-instance v0, LAa/d1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/d1;-><init>(Lja/B;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final share()Lja/B;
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
    invoke-virtual {p0}, Lja/B;->publish()LIa/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LIa/a;->i()Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final single(Ljava/lang/Object;)Lja/K;
    .locals 1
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
    const-string v0, "defaultItem is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/f1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/f1;-><init>(Lja/G;Ljava/lang/Object;)V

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

.method public final singleElement()Lja/s;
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
    new-instance v0, LAa/e1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAa/e1;-><init>(Lja/G;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LLa/a;->S(Lja/s;)Lja/s;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final singleOrError()Lja/K;
    .locals 2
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
    new-instance v0, LAa/f1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LAa/f1;-><init>(Lja/G;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final skip(J)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-gtz v2, :cond_0

    .line 2
    invoke-static {p0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance v0, LAa/g1;

    invoke-direct {v0, p0, p1, p2}, LAa/g1;-><init>(Lja/G;J)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final skip(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 4
    invoke-static {p1, p2, p3}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;)Lja/B;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->skipUntil(Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final skip(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 5
    invoke-static {p1, p2, p3, p4}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->skipUntil(Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(I)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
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
    if-ltz p1, :cond_1

    if-nez p1, :cond_0

    .line 2
    invoke-static {p0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance v0, LAa/h1;

    invoke-direct {v0, p0, p1}, LAa/h1;-><init>(Lja/G;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    .line 4
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "count >= 0 required but it was "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .line 7
    invoke-static {}, LNa/b;->h()Lja/J;

    move-result-object v4

    const/4 v5, 0x0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v6}, Lja/B;->skipLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 5
    const/4 v5, 0x0

    .line 6
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v6}, Lja/B;->skipLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 9
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v6}, Lja/B;->skipLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "ZI)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 10
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "bufferSize"

    invoke-static {p6, v0}, Lta/b;->h(ILjava/lang/String;)I

    shl-int/lit8 v7, p6, 0x1

    .line 13
    new-instance p6, LAa/i1;

    move-object v1, p6

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v8, p5

    invoke-direct/range {v1 .. v8}, LAa/i1;-><init>(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;IZ)V

    invoke-static {p6}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;Z)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .line 8
    invoke-static {}, LNa/b;->h()Lja/J;

    move-result-object v4

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    invoke-virtual/range {v0 .. v6}, Lja/B;->skipLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final skipUntil(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/j1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/j1;-><init>(Lja/G;Lja/G;)V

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

.method public final skipWhile(Lra/r;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/k1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/k1;-><init>(Lja/G;Lra/r;)V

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

.method public final sorted()Lja/B;
    .locals 2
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
    invoke-virtual {p0}, Lja/B;->toList()Lja/K;

    move-result-object v0

    invoke-virtual {v0}, Lja/K;->s1()Lja/B;

    move-result-object v0

    invoke-static {}, Lta/a;->p()Ljava/util/Comparator;

    move-result-object v1

    invoke-static {v1}, Lta/a;->o(Ljava/util/Comparator;)Lra/o;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object v0

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->flatMapIterable(Lra/o;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final sorted(Ljava/util/Comparator;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "sortFunction is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    invoke-virtual {p0}, Lja/B;->toList()Lja/K;

    move-result-object v0

    invoke-virtual {v0}, Lja/K;->s1()Lja/B;

    move-result-object v0

    invoke-static {p1}, Lta/a;->o(Ljava/util/Comparator;)Lra/o;

    move-result-object p1

    invoke-virtual {v0, p1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->flatMapIterable(Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final startWith(Lja/G;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x2

    .line 3
    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p0, v0, p1

    invoke-static {v0}, Lja/B;->concatArray([Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final startWith(Ljava/lang/Iterable;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+TT;>;)",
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
    invoke-static {p1}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    move-result-object p1

    const/4 v0, 0x2

    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p0, v0, p1

    invoke-static {v0}, Lja/B;->concatArray([Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final startWith(Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "item is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p1

    const/4 v0, 0x2

    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p0, v0, p1

    invoke-static {v0}, Lja/B;->concatArray([Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final varargs startWithArray([Ljava/lang/Object;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TT;)",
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
    invoke-static {p1}, Lja/B;->fromArray([Ljava/lang/Object;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lja/B;->empty()Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    new-array v0, v0, [Lja/G;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p1, v0, v1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    aput-object p0, v0, p1

    .line 24
    .line 25
    invoke-static {v0}, Lja/B;->concatArray([Lja/G;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final subscribe()Loa/c;
    .locals 4
    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->h()Lra/g;

    move-result-object v0

    sget-object v1, Lta/a;->f:Lra/g;

    sget-object v2, Lta/a;->c:Lra/a;

    invoke-static {}, Lta/a;->h()Lra/g;

    move-result-object v3

    invoke-virtual {p0, v0, v1, v2, v3}, Lja/B;->subscribe(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;

    move-result-object v0

    return-object v0
.end method

.method public final subscribe(Lra/g;)Loa/c;
    .locals 3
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

    .line 2
    sget-object v0, Lta/a;->f:Lra/g;

    sget-object v1, Lta/a;->c:Lra/a;

    invoke-static {}, Lta/a;->h()Lra/g;

    move-result-object v2

    invoke-virtual {p0, p1, v0, v1, v2}, Lja/B;->subscribe(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;

    move-result-object p1

    return-object p1
.end method

.method public final subscribe(Lra/g;Lra/g;)Loa/c;
    .locals 2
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

    .line 3
    sget-object v0, Lta/a;->c:Lra/a;

    invoke-static {}, Lta/a;->h()Lra/g;

    move-result-object v1

    invoke-virtual {p0, p1, p2, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;

    move-result-object p1

    return-object p1
.end method

.method public final subscribe(Lra/g;Lra/g;Lra/a;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            ")",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    invoke-static {}, Lta/a;->h()Lra/g;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->subscribe(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;

    move-result-object p1

    return-object p1
.end method

.method public final subscribe(Lra/g;Lra/g;Lra/a;Lra/g;)Loa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/g<",
            "-TT;>;",
            "Lra/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lra/a;",
            "Lra/g<",
            "-",
            "Loa/c;",
            ">;)",
            "Loa/c;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const-string v0, "onNext is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "onError is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v0, "onComplete is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "onSubscribe is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    new-instance v0, Lva/u;

    invoke-direct {v0, p1, p2, p3, p4}, Lva/u;-><init>(Lra/g;Lra/g;Lra/a;Lra/g;)V

    .line 10
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    return-object v0
.end method

.method public final subscribe(Lja/I;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 11
    const-string v0, "observer is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    :try_start_0
    invoke-static {p0, p1}, LLa/a;->f0(Lja/B;Lja/I;)Lja/I;

    move-result-object p1

    .line 13
    const-string v0, "Plugin returned null Observer"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    invoke-virtual {p0, p1}, Lja/B;->subscribeActual(Lja/I;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 15
    :goto_0
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 16
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 17
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Actually not, but can\'t throw other exceptions due to RS"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 19
    throw v0

    .line 20
    :goto_1
    throw p1
.end method

.method public abstract subscribeActual(Lja/I;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final subscribeOn(Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/B<",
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
    new-instance v0, LAa/l1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/l1;-><init>(Lja/G;Lja/J;)V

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

.method public final subscribeWith(Lja/I;)Lja/I;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lja/I<",
            "-TT;>;>(TE;)TE;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lja/B;->subscribe(Lja/I;)V

    .line 2
    .line 3
    .line 4
    return-object p1
.end method

.method public final switchIfEmpty(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/m1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/m1;-><init>(Lja/G;Lja/G;)V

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

.method public final switchMap(Lra/o;)Lja/B;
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
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lja/B;->switchMap(Lra/o;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final switchMap(Lra/o;I)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    instance-of v0, p0, Lua/m;

    if-eqz v0, :cond_1

    .line 5
    move-object p2, p0

    check-cast p2, Lua/m;

    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 6
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    invoke-static {p2, p1}, LAa/Y0;->a(Ljava/lang/Object;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1

    .line 8
    :cond_1
    new-instance v0, LAa/n1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, LAa/n1;-><init>(Lja/G;Lra/o;IZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final switchMapCompletable(Lra/o;)Lja/c;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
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
    new-instance v0, Lza/n;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/n;-><init>(Lja/B;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final switchMapCompletableDelayError(Lra/o;)Lja/c;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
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
    new-instance v0, Lza/n;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/n;-><init>(Lja/B;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->Q(Lja/c;)Lja/c;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final switchMapDelayError(Lra/o;)Lja/B;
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
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lja/B;->switchMapDelayError(Lra/o;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final switchMapDelayError(Lra/o;I)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "+TR;>;>;I)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    instance-of v0, p0, Lua/m;

    if-eqz v0, :cond_1

    .line 5
    move-object p2, p0

    check-cast p2, Lua/m;

    invoke-interface {p2}, Lua/m;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 6
    invoke-static {}, Lja/B;->empty()Lja/B;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    invoke-static {p2, p1}, LAa/Y0;->a(Ljava/lang/Object;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1

    .line 8
    :cond_1
    new-instance v0, LAa/n1;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p2, v1}, LAa/n1;-><init>(Lja/G;Lra/o;IZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final switchMapMaybe(Lra/o;)Lja/B;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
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
    new-instance v0, Lza/o;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/o;-><init>(Lja/B;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final switchMapMaybeDelayError(Lra/o;)Lja/B;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/y<",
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
    new-instance v0, Lza/o;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/o;-><init>(Lja/B;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final switchMapSingle(Lra/o;)Lja/B;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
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
    new-instance v0, Lza/p;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/p;-><init>(Lja/B;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final switchMapSingleDelayError(Lra/o;)Lja/B;
    .locals 2
    .param p1    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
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
    new-instance v0, Lza/p;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lza/p;-><init>(Lja/B;Lra/o;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final take(J)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    .line 2
    new-instance v0, LAa/o1;

    invoke-direct {v0, p0, p1, p2}, LAa/o1;-><init>(Lja/G;J)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "count >= 0 required but it was "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final take(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    invoke-static {p1, p2, p3}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;)Lja/B;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->takeUntil(Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final take(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 5
    invoke-static {p1, p2, p3, p4}, Lja/B;->timer(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->takeUntil(Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(I)Lja/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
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
    if-ltz p1, :cond_2

    if-nez p1, :cond_0

    .line 2
    new-instance p1, LAa/n0;

    invoke-direct {p1, p0}, LAa/n0;-><init>(Lja/G;)V

    invoke-static {p1}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    .line 3
    new-instance p1, LAa/q1;

    invoke-direct {p1, p0}, LAa/q1;-><init>(Lja/G;)V

    invoke-static {p1}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    .line 4
    :cond_1
    new-instance v0, LAa/p1;

    invoke-direct {v0, p0, p1}, LAa/p1;-><init>(Lja/G;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1

    .line 5
    :cond_2
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "count >= 0 required but it was "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final takeLast(JJLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .line 18
    invoke-static {}, LNa/b;->h()Lja/J;

    move-result-object v6

    const/4 v7, 0x0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v8

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v8}, Lja/B;->takeLast(JJLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 6
    const/4 v7, 0x0

    .line 7
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v8

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v8}, Lja/B;->takeLast(JJLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JJLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "ZI)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 8
    move-wide v2, p1

    .line 9
    const-string v0, "unit is null"

    move-object/from16 v6, p5

    invoke-static {v6, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "scheduler is null"

    move-object/from16 v7, p6

    invoke-static {v7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    move/from16 v8, p8

    invoke-static {v8, v0}, Lta/b;->h(ILjava/lang/String;)I

    const-wide/16 v0, 0x0

    cmp-long v4, v2, v0

    if-ltz v4, :cond_0

    .line 12
    new-instance v10, LAa/r1;

    move-object v0, v10

    move-object v1, p0

    move-wide v2, p1

    move-wide v4, p3

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p8

    move/from16 v9, p7

    invoke-direct/range {v0 .. v9}, LAa/r1;-><init>(Lja/G;JJLjava/util/concurrent/TimeUnit;Lja/J;IZ)V

    invoke-static {v10}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object v0

    return-object v0

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "count >= 0 required but it was "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .line 19
    invoke-static {}, LNa/b;->h()Lja/J;

    move-result-object v4

    const/4 v5, 0x0

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v6}, Lja/B;->takeLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 14
    const/4 v5, 0x0

    .line 15
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v6}, Lja/B;->takeLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 21
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v6}, Lja/B;->takeLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "ZI)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 16
    const-wide v1, 0x7fffffffffffffffL

    move-object v0, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    move v8, p6

    .line 17
    invoke-virtual/range {v0 .. v8}, Lja/B;->takeLast(JJLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;Z)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .line 20
    invoke-static {}, LNa/b;->h()Lja/J;

    move-result-object v4

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    invoke-virtual/range {v0 .. v6}, Lja/B;->takeLast(JLjava/util/concurrent/TimeUnit;Lja/J;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeUntil(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;)",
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
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, LAa/s1;

    invoke-direct {v0, p0, p1}, LAa/s1;-><init>(Lja/G;Lja/G;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeUntil(Lra/r;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "predicate is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, LAa/t1;

    invoke-direct {v0, p0, p1}, LAa/t1;-><init>(Lja/G;Lra/r;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final takeWhile(Lra/r;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lra/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    new-instance v0, LAa/u1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/u1;-><init>(Lja/G;Lra/r;)V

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

.method public final test()LJa/n;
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

    invoke-direct {v0}, LJa/n;-><init>()V

    .line 2
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    return-object v0
.end method

.method public final test(Z)LJa/n;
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

    .line 3
    new-instance v0, LJa/n;

    invoke-direct {v0}, LJa/n;-><init>()V

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {v0}, LJa/n;->dispose()V

    .line 5
    :cond_0
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lja/I;)V

    return-object v0
.end method

.method public final throttleFirst(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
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

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->throttleFirst(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleFirst(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 2
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, LAa/v1;

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, LAa/v1;-><init>(Lja/G;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLast(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lja/B;->sample(JLjava/util/concurrent/TimeUnit;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLast(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2, p3, p4}, Lja/B;->sample(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLatest(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 3
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lja/B;->throttleLatest(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLatest(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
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

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-virtual/range {v0 .. v5}, Lja/B;->throttleLatest(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLatest(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 5
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    new-instance v0, LAa/w1;

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-direct/range {v1 .. v7}, LAa/w1;-><init>(Lja/B;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLatest(JLjava/util/concurrent/TimeUnit;Z)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 4
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    invoke-virtual/range {v0 .. v5}, Lja/B;->throttleLatest(JLjava/util/concurrent/TimeUnit;Lja/J;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleWithTimeout(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lja/B;->debounce(JLjava/util/concurrent/TimeUnit;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final throttleWithTimeout(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2, p3, p4}, Lja/B;->debounce(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeInterval()Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lja/B;->timeInterval(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final timeInterval(Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/B<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p0, v0, p1}, Lja/B;->timeInterval(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeInterval(Ljava/util/concurrent/TimeUnit;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lja/B;->timeInterval(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeInterval(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "unit is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "scheduler is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/x1;

    invoke-direct {v0, p0, p1, p2}, LAa/x1;-><init>(Lja/G;Ljava/util/concurrent/TimeUnit;Lja/J;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 1
    const/4 v4, 0x0

    .line 2
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v5

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, Lja/B;->b(JLjava/util/concurrent/TimeUnit;Lja/G;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lja/G;)Lja/B;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 9
    const-string v0, "other is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v6

    move-object v1, p0

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    invoke-virtual/range {v1 .. v6}, Lja/B;->b(JLjava/util/concurrent/TimeUnit;Lja/G;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 3
    const/4 v4, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v5, p4

    .line 4
    invoke-virtual/range {v0 .. v5}, Lja/B;->b(JLjava/util/concurrent/TimeUnit;Lja/G;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lja/J;Lja/G;)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 11
    const-string v0, "other is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p5

    move-object v5, p4

    .line 12
    invoke-virtual/range {v0 .. v5}, Lja/B;->b(JLjava/util/concurrent/TimeUnit;Lja/G;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lja/G;Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TV;>;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 13
    const-string v0, "firstTimeoutIndicator is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, p1, p2, v0}, Lja/B;->c(Lja/G;Lra/o;Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lja/G;Lra/o;Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TV;>;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 15
    const-string v0, "firstTimeoutIndicator is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "other is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lja/B;->c(Lja/G;Lra/o;Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TV;>;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, p1, v0}, Lja/B;->c(Lja/G;Lra/o;Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lra/o;Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+",
            "Lja/G<",
            "TV;>;>;",
            "Lja/G<",
            "+TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    const-string v0, "other is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0, p1, p2}, Lja/B;->c(Lja/G;Lra/o;Lja/G;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timestamp()Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Lja/B;->timestamp(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final timestamp(Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/B<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p0, v0, p1}, Lja/B;->timestamp(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timestamp(Ljava/util/concurrent/TimeUnit;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lja/B;->timestamp(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final timestamp(Ljava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "LNa/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "unit is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "scheduler is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1, p2}, Lta/a;->w(Ljava/util/concurrent/TimeUnit;Lja/J;)Lra/o;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final to(Lra/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-",
            "Lja/B<",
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
    const-string v0, "converter is null"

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

.method public final toFlowable(Lja/b;)Lja/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/b;",
            ")",
            "Lja/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/b;
        value = .enum Lna/a;->c:Lna/a;
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    new-instance v0, Lxa/l0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lxa/l0;-><init>(Lja/B;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lja/B$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v1, p1

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq p1, v1, :cond_3

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    if-eq p1, v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lja/l;->j4()Lja/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    new-instance p1, Lxa/O0;

    .line 32
    .line 33
    invoke-direct {p1, v0}, Lxa/O0;-><init>(Lja/l;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, LLa/a;->R(Lja/l;)Lja/l;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    return-object v0

    .line 42
    :cond_2
    invoke-virtual {v0}, Lja/l;->t4()Lja/l;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_3
    invoke-virtual {v0}, Lja/l;->r4()Lja/l;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public final toFuture()Ljava/util/concurrent/Future;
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
    new-instance v0, Lva/q;

    .line 2
    .line 3
    invoke-direct {v0}, Lva/q;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lja/B;->subscribeWith(Lja/I;)Lja/I;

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

.method public final toList()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    invoke-virtual {p0, v0}, Lja/B;->toList(I)Lja/K;

    move-result-object v0

    return-object v0
.end method

.method public final toList(I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "capacityHint"

    invoke-static {p1, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 4
    new-instance v0, LAa/C1;

    invoke-direct {v0, p0, p1}, LAa/C1;-><init>(Lja/G;I)V

    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toList(Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lja/K<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    const-string v0, "collectionSupplier is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, LAa/C1;

    invoke-direct {v0, p0, p1}, LAa/C1;-><init>(Lja/G;Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, LLa/a;->U(Lja/K;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toMap(Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {}, LHa/m;->a()Ljava/util/concurrent/Callable;

    move-result-object v0

    invoke-static {p1}, Lta/a;->F(Lra/o;)Lra/b;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lja/B;->collect(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toMap(Lra/o;Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 3
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "valueSelector is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-static {}, LHa/m;->a()Ljava/util/concurrent/Callable;

    move-result-object v0

    invoke-static {p1, p2}, Lta/a;->G(Lra/o;Lra/o;)Lra/b;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lja/B;->collect(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toMap(Lra/o;Lra/o;Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Map<",
            "TK;TV;>;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v0, "valueSelector is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "mapSupplier is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    invoke-static {p1, p2}, Lta/a;->G(Lra/o;Lra/o;)Lra/b;

    move-result-object p1

    invoke-virtual {p0, p3, p1}, Lja/B;->collect(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toMultimap(Lra/o;)Lja/K;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TT;>;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->k()Lra/o;

    move-result-object v0

    .line 2
    invoke-static {}, LHa/m;->a()Ljava/util/concurrent/Callable;

    move-result-object v1

    .line 3
    invoke-static {}, LHa/b;->c()Lra/o;

    move-result-object v2

    .line 4
    invoke-virtual {p0, p1, v0, v1, v2}, Lja/B;->toMultimap(Lra/o;Lra/o;Ljava/util/concurrent/Callable;Lra/o;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toMultimap(Lra/o;Lra/o;)Lja/K;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    invoke-static {}, LHa/m;->a()Ljava/util/concurrent/Callable;

    move-result-object v0

    .line 6
    invoke-static {}, LHa/b;->c()Lra/o;

    move-result-object v1

    .line 7
    invoke-virtual {p0, p1, p2, v0, v1}, Lja/B;->toMultimap(Lra/o;Lra/o;Ljava/util/concurrent/Callable;Lra/o;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toMultimap(Lra/o;Lra/o;Ljava/util/concurrent/Callable;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 13
    invoke-static {}, LHa/b;->c()Lra/o;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lja/B;->toMultimap(Lra/o;Lra/o;Ljava/util/concurrent/Callable;Lra/o;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toMultimap(Lra/o;Lra/o;Ljava/util/concurrent/Callable;Lra/o;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;",
            "Lra/o<",
            "-TK;+",
            "Ljava/util/Collection<",
            "-TV;>;>;)",
            "Lja/K<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 8
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    const-string v0, "valueSelector is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "mapSupplier is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "collectionFactory is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    invoke-static {p1, p2, p4}, Lta/a;->H(Lra/o;Lra/o;Lra/o;)Lra/b;

    move-result-object p1

    invoke-virtual {p0, p3, p1}, Lja/B;->collect(Ljava/util/concurrent/Callable;Lra/b;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toSortedList()Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 1
    invoke-static {}, Lta/a;->q()Ljava/util/Comparator;

    move-result-object v0

    invoke-virtual {p0, v0}, Lja/B;->toSortedList(Ljava/util/Comparator;)Lja/K;

    move-result-object v0

    return-object v0
.end method

.method public final toSortedList(I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    invoke-static {}, Lta/a;->q()Ljava/util/Comparator;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lja/B;->toSortedList(Ljava/util/Comparator;I)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toSortedList(Ljava/util/Comparator;)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 2
    const-string v0, "comparator is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    invoke-virtual {p0}, Lja/B;->toList()Lja/K;

    move-result-object v0

    invoke-static {p1}, Lta/a;->o(Ljava/util/Comparator;)Lra/o;

    move-result-object p1

    invoke-virtual {v0, p1}, Lja/K;->q0(Lra/o;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final toSortedList(Ljava/util/Comparator;I)Lja/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;I)",
            "Lja/K<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "comparator is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0, p2}, Lja/B;->toList(I)Lja/K;

    move-result-object p2

    invoke-static {p1}, Lta/a;->o(Ljava/util/Comparator;)Lra/o;

    move-result-object p1

    invoke-virtual {p2, p1}, Lja/K;->q0(Lra/o;)Lja/K;

    move-result-object p1

    return-object p1
.end method

.method public final unsubscribeOn(Lja/J;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/J;",
            ")",
            "Lja/B<",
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
    new-instance v0, LAa/D1;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LAa/D1;-><init>(Lja/G;Lja/J;)V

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

.method public final window(J)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 5
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p1

    invoke-virtual/range {v0 .. v5}, Lja/B;->window(JJI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJ)Lja/B;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    invoke-virtual/range {v0 .. v5}, Lja/B;->window(JJI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJI)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJI)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    const-string v0, "count"

    invoke-static {p1, p2, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 8
    const-string v0, "skip"

    invoke-static {p3, p4, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 9
    const-string v0, "bufferSize"

    invoke-static {p5, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 10
    new-instance v0, LAa/F1;

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-wide v5, p3

    move v7, p5

    invoke-direct/range {v1 .. v7}, LAa/F1;-><init>(Lja/G;JJI)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 11
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v6

    invoke-static {}, Lja/B;->bufferSize()I

    move-result v7

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lja/B;->window(JJLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 12
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v7

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v7}, Lja/B;->window(JJLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJLjava/util/concurrent/TimeUnit;Lja/J;I)Lja/B;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "I)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 13
    const-string v0, "timespan"

    move-wide v3, p1

    invoke-static {p1, p2, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 14
    const-string v0, "timeskip"

    move-wide/from16 v5, p3

    invoke-static {v5, v6, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 15
    const-string v0, "bufferSize"

    move/from16 v11, p7

    invoke-static {v11, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 16
    const-string v0, "scheduler is null"

    move-object/from16 v8, p6

    invoke-static {v8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v0, "unit is null"

    move-object/from16 v7, p5

    invoke-static {v7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    new-instance v0, LAa/J1;

    const-wide v9, 0x7fffffffffffffffL

    const/4 v12, 0x0

    move-object v1, v0

    move-object v2, p0

    invoke-direct/range {v1 .. v12}, LAa/J1;-><init>(Lja/G;JJLjava/util/concurrent/TimeUnit;Lja/J;JIZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 19
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    const-wide v5, 0x7fffffffffffffffL

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v7}, Lja/B;->window(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;J)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "J)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 20
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-wide v5, p4

    invoke-virtual/range {v0 .. v7}, Lja/B;->window(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;JZ)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "JZ)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "io.reactivex:computation"
    .end annotation

    .line 21
    invoke-static {}, LNa/b;->a()Lja/J;

    move-result-object v4

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-wide v5, p4

    move v7, p6

    invoke-virtual/range {v0 .. v7}, Lja/B;->window(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;Lja/J;)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            ")",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 1
    const-wide v5, 0x7fffffffffffffffL

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-virtual/range {v0 .. v7}, Lja/B;->window(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;Lja/J;J)Lja/B;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "J)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 3
    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move-wide v5, p5

    .line 4
    invoke-virtual/range {v0 .. v7}, Lja/B;->window(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;Lja/J;JZ)Lja/B;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "JZ)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 22
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v8

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move-wide v5, p5

    move/from16 v7, p7

    invoke-virtual/range {v0 .. v8}, Lja/B;->window(JLjava/util/concurrent/TimeUnit;Lja/J;JZI)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;Lja/J;JZI)Lja/B;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "JZI)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "custom"
    .end annotation

    .line 23
    const-string v0, "bufferSize"

    move/from16 v11, p8

    invoke-static {v11, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 24
    const-string v0, "scheduler is null"

    move-object/from16 v8, p4

    invoke-static {v8, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    const-string v0, "unit is null"

    move-object/from16 v7, p3

    invoke-static {v7, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "count"

    move-wide/from16 v9, p5

    invoke-static {v9, v10, v0}, Lta/b;->i(JLjava/lang/String;)J

    .line 27
    new-instance v0, LAa/J1;

    move-object v1, v0

    move-object v2, p0

    move-wide v3, p1

    move-wide v5, p1

    move/from16 v12, p7

    invoke-direct/range {v1 .. v12}, LAa/J1;-><init>(Lja/G;JJLjava/util/concurrent/TimeUnit;Lja/J;JIZ)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object v0

    return-object v0
.end method

.method public final window(Lja/G;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TB;>;)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 28
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lja/B;->window(Lja/G;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(Lja/G;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TB;>;I)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 29
    const-string v0, "boundary is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 31
    new-instance v0, LAa/G1;

    invoke-direct {v0, p0, p1, p2}, LAa/G1;-><init>(Lja/G;Lja/G;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(Lja/G;Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;",
            "Lra/o<",
            "-TU;+",
            "Lja/G<",
            "TV;>;>;)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 32
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, v0}, Lja/B;->window(Lja/G;Lra/o;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(Lja/G;Lra/o;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "TU;>;",
            "Lra/o<",
            "-TU;+",
            "Lja/G<",
            "TV;>;>;I)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 33
    const-string v0, "openingIndicator is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    const-string v0, "closingIndicator is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    const-string v0, "bufferSize"

    invoke-static {p3, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 36
    new-instance v0, LAa/H1;

    invoke-direct {v0, p0, p1, p2, p3}, LAa/H1;-><init>(Lja/G;Lja/G;Lra/o;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(Ljava/util/concurrent/Callable;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
            "TB;>;>;)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 37
    invoke-static {}, Lja/B;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lja/B;->window(Ljava/util/concurrent/Callable;I)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final window(Ljava/util/concurrent/Callable;I)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lja/G<",
            "TB;>;>;I)",
            "Lja/B<",
            "Lja/B<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 38
    const-string v0, "boundary is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lta/b;->h(ILjava/lang/String;)I

    .line 40
    new-instance v0, LAa/I1;

    invoke-direct {v0, p0, p1, p2}, LAa/I1;-><init>(Lja/G;Ljava/util/concurrent/Callable;I)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final withLatestFrom(Lja/G;Lja/G;Lja/G;Lja/G;Lra/j;)Lja/B;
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
            "Lja/G<",
            "TT1;>;",
            "Lja/G<",
            "TT2;>;",
            "Lja/G<",
            "TT3;>;",
            "Lja/G<",
            "TT4;>;",
            "Lra/j<",
            "-TT;-TT1;-TT2;-TT3;-TT4;TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 15
    const-string v0, "o1 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "o2 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v0, "o3 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "o4 is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "combiner is null"

    invoke-static {p5, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    invoke-static {p5}, Lta/a;->A(Lra/j;)Lra/o;

    move-result-object p5

    const/4 v0, 0x4

    .line 21
    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p2, v0, p1

    const/4 p1, 0x2

    aput-object p3, v0, p1

    const/4 p1, 0x3

    aput-object p4, v0, p1

    invoke-virtual {p0, v0, p5}, Lja/B;->withLatestFrom([Lja/G;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final withLatestFrom(Lja/G;Lja/G;Lja/G;Lra/i;)Lja/B;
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
            "Lja/G<",
            "TT1;>;",
            "Lja/G<",
            "TT2;>;",
            "Lja/G<",
            "TT3;>;",
            "Lra/i<",
            "-TT;-TT1;-TT2;-TT3;TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 9
    const-string v0, "o1 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "o2 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "o3 is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "combiner is null"

    invoke-static {p4, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    invoke-static {p4}, Lta/a;->z(Lra/i;)Lra/o;

    move-result-object p4

    const/4 v0, 0x3

    .line 14
    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p2, v0, p1

    const/4 p1, 0x2

    aput-object p3, v0, p1

    invoke-virtual {p0, v0, p4}, Lja/B;->withLatestFrom([Lja/G;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final withLatestFrom(Lja/G;Lja/G;Lra/h;)Lja/B;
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
            "Lja/G<",
            "TT1;>;",
            "Lja/G<",
            "TT2;>;",
            "Lra/h<",
            "-TT;-TT1;-TT2;TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "o1 is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "o2 is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "combiner is null"

    invoke-static {p3, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    invoke-static {p3}, Lta/a;->y(Lra/h;)Lra/o;

    move-result-object p3

    const/4 v0, 0x2

    .line 8
    new-array v0, v0, [Lja/G;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p2, v0, p1

    invoke-virtual {p0, v0, p3}, Lja/B;->withLatestFrom([Lja/G;Lra/o;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final withLatestFrom(Lja/G;Lra/c;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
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
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    const-string v0, "combiner is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v0, LAa/K1;

    invoke-direct {v0, p0, p2, p1}, LAa/K1;-><init>(Lja/G;Lra/c;Lja/G;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final withLatestFrom(Ljava/lang/Iterable;Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/G<",
            "*>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 25
    const-string v0, "others is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "combiner is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    new-instance v0, LAa/L1;

    invoke-direct {v0, p0, p1, p2}, LAa/L1;-><init>(Lja/G;Ljava/lang/Iterable;Lra/o;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final withLatestFrom([Lja/G;Lra/o;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">([",
            "Lja/G<",
            "*>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 22
    const-string v0, "others is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    const-string v0, "combiner is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    new-instance v0, LAa/L1;

    invoke-direct {v0, p0, p1, p2}, LAa/L1;-><init>(Lja/G;[Lja/G;Lra/o;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final zipWith(Lja/G;Lra/c;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 4
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-static {p0, p1, p2}, Lja/B;->zip(Lja/G;Lja/G;Lra/c;)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final zipWith(Lja/G;Lra/c;Z)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;Z)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 6
    invoke-static {p0, p1, p2, p3}, Lja/B;->zip(Lja/G;Lja/G;Lra/c;Z)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final zipWith(Lja/G;Lra/c;ZI)Lja/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lja/G<",
            "+TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;ZI)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation runtime Lna/h;
        value = "none"
    .end annotation

    .line 7
    invoke-static {p0, p1, p2, p3, p4}, Lja/B;->zip(Lja/G;Lja/G;Lra/c;ZI)Lja/B;

    move-result-object p1

    return-object p1
.end method

.method public final zipWith(Ljava/lang/Iterable;Lra/c;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "TU;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;)",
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
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    const-string v0, "zipper is null"

    invoke-static {p2, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v0, LAa/N1;

    invoke-direct {v0, p0, p1, p2}, LAa/N1;-><init>(Lja/B;Ljava/lang/Iterable;Lra/c;)V

    invoke-static {v0}, LLa/a;->T(Lja/B;)Lja/B;

    move-result-object p1

    return-object p1
.end method
