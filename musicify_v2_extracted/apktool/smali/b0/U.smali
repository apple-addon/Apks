.class public final synthetic Lb0/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lz1/X;

.field public final synthetic b:LO1/n;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LO1/c;

.field public final synthetic e:LD1/f$a;


# direct methods
.method public synthetic constructor <init>(Lz1/X;LO1/n;Ljava/lang/String;LO1/c;LD1/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/U;->a:Lz1/X;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/U;->b:LO1/n;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/U;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/U;->d:LO1/c;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/U;->e:LD1/f$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lb0/U;->a:Lz1/X;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/U;->b:LO1/n;

    .line 4
    .line 5
    iget-object v3, p0, Lb0/U;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v8, p0, Lb0/U;->d:LO1/c;

    .line 8
    .line 9
    iget-object v7, p0, Lb0/U;->e:LD1/f$a;

    .line 10
    .line 11
    const-string p0, "BackgroundTextMeasurement"

    .line 12
    .line 13
    invoke-static {p0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    instance-of v2, p0, LM0/b;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    check-cast p0, LM0/b;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object p0, v4

    .line 29
    :goto_0
    if-eqz p0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, v4, v4}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 32
    .line 33
    .line 34
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    :try_start_1
    invoke-virtual {p0}, LM0/g;->j()LM0/g;

    .line 38
    .line 39
    .line 40
    move-result-object v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 41
    :try_start_2
    invoke-static {v0, v1}, Lz1/Y;->a(Lz1/X;LO1/n;)Lz1/X;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 46
    .line 47
    new-instance v2, LH1/d;

    .line 48
    .line 49
    move-object v6, v5

    .line 50
    invoke-direct/range {v2 .. v8}, LH1/d;-><init>(Ljava/lang/String;Lz1/X;Ljava/util/List;Ljava/util/List;LD1/f$a;LO1/c;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, LH1/d;->b()F

    .line 54
    .line 55
    .line 56
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 57
    .line 58
    :try_start_3
    invoke-static {v9}, LM0/g;->q(LM0/g;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    .line 60
    .line 61
    :try_start_4
    invoke-virtual {p0}, LM0/b;->w()LM0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, LM0/i;->a()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, LM0/b;->c()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 69
    .line 70
    .line 71
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception v0

    .line 76
    :try_start_5
    invoke-static {v9}, LM0/g;->q(LM0/g;)V

    .line 77
    .line 78
    .line 79
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 80
    :catchall_1
    move-exception v0

    .line 81
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 82
    :catchall_2
    move-exception v0

    .line 83
    :try_start_7
    invoke-virtual {p0}, LM0/b;->c()V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :catchall_3
    move-exception v0

    .line 88
    move-object p0, v0

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    const-string v0, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 93
    .line 94
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 98
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 99
    .line 100
    .line 101
    throw p0
.end method
