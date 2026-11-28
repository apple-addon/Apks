.class public final synthetic Lb0/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lz1/X;

.field public final synthetic b:LO1/n;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lz1/c;

.field public final synthetic e:LO1/c;

.field public final synthetic f:LD1/f$a;


# direct methods
.method public synthetic constructor <init>(Lz1/X;LO1/n;Ljava/util/List;Lz1/c;LO1/c;LD1/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/T;->a:Lz1/X;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/T;->b:LO1/n;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/T;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/T;->d:Lz1/c;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/T;->e:LO1/c;

    .line 13
    .line 14
    iput-object p6, p0, Lb0/T;->f:LD1/f$a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    .line 1
    iget-object v0, p0, Lb0/T;->a:Lz1/X;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/T;->b:LO1/n;

    .line 4
    .line 5
    iget-object v3, p0, Lb0/T;->d:Lz1/c;

    .line 6
    .line 7
    iget-object v6, p0, Lb0/T;->e:LO1/c;

    .line 8
    .line 9
    iget-object v7, p0, Lb0/T;->f:LD1/f$a;

    .line 10
    .line 11
    const-string v2, "BackgroundTextMeasurement"

    .line 12
    .line 13
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-static {}, LM0/n;->j()LM0/g;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    instance-of v4, v2, LM0/b;

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    check-cast v2, LM0/b;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v2, v5

    .line 29
    :goto_0
    if-eqz v2, :cond_2

    .line 30
    .line 31
    invoke-virtual {v2, v5, v5}, LM0/b;->C(Loi/l;Loi/l;)LM0/b;

    .line 32
    .line 33
    .line 34
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 35
    if-eqz v8, :cond_2

    .line 36
    .line 37
    :try_start_1
    invoke-virtual {v8}, LM0/g;->j()LM0/g;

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
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    iget-object p0, p0, Lb0/T;->c:Ljava/util/List;

    .line 46
    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    :try_start_3
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 50
    .line 51
    :cond_1
    move-object v5, p0

    .line 52
    new-instance v2, Lz1/t;

    .line 53
    .line 54
    invoke-direct/range {v2 .. v7}, Lz1/t;-><init>(Lz1/c;Lz1/X;Ljava/util/List;LO1/c;LD1/f$a;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Lz1/t;->b()F

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 61
    .line 62
    :try_start_4
    invoke-static {v9}, LM0/g;->q(LM0/g;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 63
    .line 64
    .line 65
    :try_start_5
    invoke-virtual {v8}, LM0/b;->w()LM0/i;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, LM0/i;->a()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v8}, LM0/b;->c()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 73
    .line 74
    .line 75
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    move-object p0, v0

    .line 81
    :try_start_6
    invoke-static {v9}, LM0/g;->q(LM0/g;)V

    .line 82
    .line 83
    .line 84
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    move-object p0, v0

    .line 87
    :try_start_7
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 88
    :catchall_2
    move-exception v0

    .line 89
    move-object p0, v0

    .line 90
    :try_start_8
    invoke-virtual {v8}, LM0/b;->c()V

    .line 91
    .line 92
    .line 93
    throw p0

    .line 94
    :catchall_3
    move-exception v0

    .line 95
    move-object p0, v0

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 98
    .line 99
    const-string v0, "Cannot create a mutable snapshot of an read-only snapshot"

    .line 100
    .line 101
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 105
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 106
    .line 107
    .line 108
    throw p0
.end method
