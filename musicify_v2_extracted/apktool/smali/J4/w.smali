.class public final synthetic LJ4/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/w;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/w;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/w;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LJ4/w;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lq8/zb;

    .line 11
    .line 12
    iget-object p0, v1, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/widget/TextView;->getLineCount()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;

    .line 23
    .line 24
    iput-object p0, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->b:Ljava/lang/Integer;

    .line 25
    .line 26
    iget-object p0, v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->a:Ljava/lang/Integer;

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$y;->a(Lq8/zb;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void

    .line 34
    :pswitch_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    check-cast v0, LNj/l;

    .line 37
    .line 38
    check-cast v1, LOj/d;

    .line 39
    .line 40
    invoke-virtual {v0, v1, p0}, LNj/l;->C(LNj/C;Lkotlin/Unit;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :pswitch_1
    sget p0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;->a:I

    .line 45
    .line 46
    const/4 p0, 0x0

    .line 47
    check-cast v0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;

    .line 48
    .line 49
    check-cast v1, Landroid/app/job/JobParameters;

    .line 50
    .line 51
    invoke-virtual {v0, v1, p0}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_2
    sget p0, LJ4/k3;->k:I

    .line 56
    .line 57
    check-cast v0, LJ4/k3;

    .line 58
    .line 59
    invoke-virtual {v0}, LJ4/k3;->c()LJ4/o2;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    iget-object p0, p0, LJ4/o2;->h:Ljava/util/HashMap;

    .line 64
    .line 65
    check-cast v1, LJ4/q2;

    .line 66
    .line 67
    invoke-virtual {p0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, LJ4/o2$a;

    .line 72
    .line 73
    if-eqz p0, :cond_1

    .line 74
    .line 75
    iget-object p0, p0, LJ4/o2$a;->a:LJ4/D;

    .line 76
    .line 77
    invoke-static {p0}, LJ4/B;->o0(LZf/q;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    const/4 p0, 0x0

    .line 81
    iget-object v0, v1, LJ4/q2;->a:LJ4/G2;

    .line 82
    .line 83
    iput-object p0, v0, LJ4/G2;->w:LJ4/k3$a;

    .line 84
    .line 85
    return-void

    .line 86
    :pswitch_3
    check-cast v0, LJ4/G2;

    .line 87
    .line 88
    iget-object p0, v0, LJ4/G2;->g:LJ4/i4;

    .line 89
    .line 90
    check-cast v1, LJ4/q2$e;

    .line 91
    .line 92
    new-instance v0, LHd/b;

    .line 93
    .line 94
    const/4 v2, 0x2

    .line 95
    invoke-direct {v0, v2}, LHd/b;-><init>(I)V

    .line 96
    .line 97
    .line 98
    invoke-static {v0}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const/16 v2, 0x9

    .line 103
    .line 104
    const/high16 v3, -0x80000000

    .line 105
    .line 106
    invoke-virtual {p0, v1, v3, v2, v0}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :pswitch_4
    check-cast v0, LJ4/D;

    .line 111
    .line 112
    check-cast v1, LJ4/x;

    .line 113
    .line 114
    iput-object v1, v0, LJ4/D;->j:LJ4/B;

    .line 115
    .line 116
    iget-boolean p0, v0, LJ4/D;->k:Z

    .line 117
    .line 118
    if-eqz p0, :cond_2

    .line 119
    .line 120
    invoke-virtual {v0, v1}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    :cond_2
    new-instance p0, LJ4/C;

    .line 124
    .line 125
    invoke-direct {p0, v0, v1}, LJ4/C;-><init>(LJ4/D;LJ4/B;)V

    .line 126
    .line 127
    .line 128
    new-instance v1, LE1/V;

    .line 129
    .line 130
    const/4 v2, 0x1

    .line 131
    invoke-direct {v1, v0, v2}, LE1/V;-><init>(Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, p0, v1}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    nop

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
