.class public final synthetic LC3/e;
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
    iput p2, p0, LC3/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC3/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LC3/e;->c:Ljava/lang/Object;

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
    iget v0, p0, LC3/e;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC3/e;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lq8/Bb;

    .line 9
    .line 10
    iget-object v1, v0, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/widget/TextView;->getLineCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object p0, p0, LC3/e;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->b:Ljava/lang/Integer;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->a:Ljava/lang/Integer;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$C;->a(Lq8/Bb;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void

    .line 34
    :pswitch_0
    const-string v0, "$transitionInfo"

    .line 35
    .line 36
    iget-object v1, p0, LC3/e;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Landroidx/fragment/app/i$c;

    .line 39
    .line 40
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v0, "$operation"

    .line 44
    .line 45
    iget-object p0, p0, LC3/e;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Landroidx/fragment/app/d0$b;

    .line 48
    .line 49
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Landroidx/fragment/app/i$b;->a()V

    .line 53
    .line 54
    .line 55
    const/4 v0, 0x2

    .line 56
    invoke-static {v0}, Landroidx/fragment/app/G;->M(I)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    invoke-virtual {p0}, Landroidx/fragment/app/d0$b;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void

    .line 66
    :pswitch_1
    iget-object v0, p0, LC3/e;->b:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, LJ4/G2;

    .line 69
    .line 70
    iget-object v0, v0, LJ4/G2;->g:LJ4/i4;

    .line 71
    .line 72
    iget-object p0, p0, LC3/e;->c:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p0, LJ4/q2$e;

    .line 75
    .line 76
    new-instance v1, LA6/m;

    .line 77
    .line 78
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-static {v1}, LJ4/i4;->R3(LC3/o;)LD9/o;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const/4 v2, 0x3

    .line 86
    const/high16 v3, -0x80000000

    .line 87
    .line 88
    invoke-virtual {v0, p0, v3, v2, v1}, LJ4/i4;->P3(LJ4/q2$e;IILJ4/i4$f;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :pswitch_2
    iget-object v0, p0, LC3/e;->b:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v0, LJ4/D;

    .line 95
    .line 96
    iget-object p0, p0, LC3/e;->c:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, LJ4/B;

    .line 99
    .line 100
    iput-object p0, v0, LJ4/D;->j:LJ4/B;

    .line 101
    .line 102
    iget-boolean v1, v0, LJ4/D;->k:Z

    .line 103
    .line 104
    if-eqz v1, :cond_2

    .line 105
    .line 106
    invoke-virtual {v0, p0}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    new-instance v1, LJ4/C;

    .line 110
    .line 111
    invoke-direct {v1, v0, p0}, LJ4/C;-><init>(LJ4/D;LJ4/B;)V

    .line 112
    .line 113
    .line 114
    new-instance p0, LE1/V;

    .line 115
    .line 116
    const/4 v2, 0x1

    .line 117
    invoke-direct {p0, v0, v2}, LE1/V;-><init>(Ljava/lang/Object;I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1, p0}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :pswitch_3
    iget-object v0, p0, LC3/e;->b:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v0, LC3/f;

    .line 127
    .line 128
    iget v1, v0, LC3/f;->f:I

    .line 129
    .line 130
    add-int/lit8 v1, v1, -0x1

    .line 131
    .line 132
    iput v1, v0, LC3/f;->f:I

    .line 133
    .line 134
    if-nez v1, :cond_3

    .line 135
    .line 136
    iget-object p0, p0, LC3/e;->c:Ljava/lang/Object;

    .line 137
    .line 138
    invoke-virtual {v0, p0}, LC3/f;->b(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_3
    return-void

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
