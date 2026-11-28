.class public final Lׅ/oo0;
.super Lׅ/pd;
.source "_"

# interfaces
.implements Lׅ/z11;
.implements Lׅ/f21;
.implements Lׅ/b21;
.implements Lׅ/d21;
.implements Lׅ/a21;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final D:Lcom/maxmpz/widget/MsgBus;

.field public final E:Lcom/maxmpz/widget/MsgBus;

.field public final F:Landroid/app/Activity;

.field public G:Z

.field public I:Z

.field public J:Z

.field public L:I

.field public final M:Landroid/os/Handler;

.field public N:J

.field public Q:Lׅ/ii1;

.field public R:Lcom/maxmpz/widget/player/list/LyricsItemView;

.field public S:Z

.field public final T:Lׅ/no0;

.field public final U:Lׅ/no0;

.field public final k:Lׅ/lo0;

.field public l:Lׅ/ik0;

.field public m:I

.field public n:I

.field public q:Z

.field public r:Lׅ/to0;

.field public s:I

.field public t:J

.field public final u:Landroid/os/Handler;

.field public v:Z

.field public final w:Lcom/maxmpz/widget/StateBus;

.field public final z:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Lׅ/n21;Lׅ/ii1;Lׅ/n21;)V
    .locals 3

    .line 18
    invoke-direct {p0, p1, p2, p3}, Lׅ/pd;-><init>(Lׅ/g21;Lׅ/ii1;Lׅ/v11;)V

    .line 19
    new-instance p2, Lׅ/lo0;

    invoke-direct {p2}, Lׅ/lo0;-><init>()V

    iput-object p2, p0, Lׅ/oo0;->k:Lׅ/lo0;

    .line 20
    new-instance p2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p2, p0, Lׅ/oo0;->u:Landroid/os/Handler;

    const/4 p2, 0x1

    .line 21
    iput-boolean p2, p0, Lׅ/oo0;->v:Z

    .line 22
    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p3, p0, Lׅ/oo0;->M:Landroid/os/Handler;

    .line 23
    iput p2, p0, Lׅ/pd;->e:I

    .line 24
    new-instance p3, Lׅ/no0;

    invoke-direct {p3, p0, p2}, Lׅ/no0;-><init>(Lׅ/oo0;I)V

    iput-object p3, p0, Lׅ/oo0;->T:Lׅ/no0;

    .line 25
    new-instance p2, Lׅ/no0;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, Lׅ/no0;-><init>(Lׅ/oo0;I)V

    iput-object p2, p0, Lׅ/oo0;->U:Lׅ/no0;

    .line 26
    iget-object p2, p1, Lׅ/n21;->B:Landroid/content/Context;

    .line 27
    iget-object p3, p1, Lׅ/n21;->H:Lcom/maxmpz/widget/StateBus;

    .line 28
    iput-object p3, p0, Lׅ/oo0;->w:Lcom/maxmpz/widget/StateBus;

    .line 29
    invoke-interface {p3}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    iput-object v0, p0, Lׅ/oo0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 30
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    const v2, 0x7f0d015b

    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v1

    iput-object v1, p0, Lׅ/oo0;->D:Lcom/maxmpz/widget/MsgBus;

    .line 31
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    if-eq p3, v1, :cond_0

    invoke-interface {v0}, Lcom/maxmpz/widget/MsgBus;->getId()I

    move-result p3

    const v0, 0x7f0d0033

    if-ne p3, v0, :cond_0

    .line 32
    iget-object p1, p1, Lׅ/n21;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 33
    iput-object p1, p0, Lׅ/oo0;->E:Lcom/maxmpz/widget/MsgBus;

    .line 34
    invoke-static {p2}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p1

    iput-object p1, p0, Lׅ/oo0;->F:Landroid/app/Activity;

    return-void

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public constructor <init>(Lׅ/oo0;IZ)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lׅ/sd;-><init>(Lׅ/pd;IZ)V

    .line 2
    iget-object p2, p1, Lׅ/pd;->j:Landroid/net/Uri;

    iput-object p2, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 3
    new-instance p2, Lׅ/lo0;

    invoke-direct {p2}, Lׅ/lo0;-><init>()V

    iput-object p2, p0, Lׅ/oo0;->k:Lׅ/lo0;

    .line 4
    new-instance p2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p2, p0, Lׅ/oo0;->u:Landroid/os/Handler;

    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lׅ/oo0;->v:Z

    .line 6
    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p3, p0, Lׅ/oo0;->M:Landroid/os/Handler;

    .line 7
    iput p2, p0, Lׅ/pd;->e:I

    .line 8
    new-instance p3, Lׅ/no0;

    const/4 v0, 0x1

    invoke-direct {p3, p0, v0}, Lׅ/no0;-><init>(Lׅ/oo0;I)V

    iput-object p3, p0, Lׅ/oo0;->T:Lׅ/no0;

    .line 9
    new-instance p3, Lׅ/no0;

    const/4 v0, 0x0

    invoke-direct {p3, p0, v0}, Lׅ/no0;-><init>(Lׅ/oo0;I)V

    iput-object p3, p0, Lׅ/oo0;->U:Lׅ/no0;

    .line 10
    iget-object p3, p1, Lׅ/oo0;->w:Lcom/maxmpz/widget/StateBus;

    iput-object p3, p0, Lׅ/oo0;->w:Lcom/maxmpz/widget/StateBus;

    .line 11
    iget-object p3, p1, Lׅ/oo0;->z:Lcom/maxmpz/widget/MsgBus;

    iput-object p3, p0, Lׅ/oo0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 12
    iget-object p3, p1, Lׅ/oo0;->E:Lcom/maxmpz/widget/MsgBus;

    iput-object p3, p0, Lׅ/oo0;->E:Lcom/maxmpz/widget/MsgBus;

    .line 13
    iget-object p3, p1, Lׅ/oo0;->D:Lcom/maxmpz/widget/MsgBus;

    iput-object p3, p0, Lׅ/oo0;->D:Lcom/maxmpz/widget/MsgBus;

    .line 14
    iget-object p1, p1, Lׅ/oo0;->F:Landroid/app/Activity;

    iput-object p1, p0, Lׅ/oo0;->F:Landroid/app/Activity;

    .line 15
    iget-object p1, p0, Lׅ/sd;->О:Lׅ/kl0;

    check-cast p1, Lׅ/fo0;

    invoke-virtual {p0, p1}, Lׅ/oo0;->S0(Lׅ/fo0;)V

    .line 16
    iget-object p1, p0, Lׅ/sd;->p:Lׅ/x61;

    invoke-interface {p1}, Lׅ/x61;->X()V

    .line 17
    iput-boolean p2, p0, Lׅ/oo0;->S:Z

    return-void
.end method

.method public static final R0(Lׅ/oo0;)V
    .locals 0

    .line 1
    invoke-super {p0}, Lׅ/sd;->k0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static Y0(Lׅ/oo0;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oo0;->w:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d00aa

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget v1, p0, Lׅ/oo0;->L:I

    .line 11
    .line 12
    sub-int/2addr v0, v1

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    and-int/lit8 p1, p1, 0x2

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    :goto_0
    invoke-virtual {p0, v0, p1, v1, v2}, Lׅ/oo0;->X0(IZZZ)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static a1(Lׅ/oo0;IIZI)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/oo0;->w:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    and-int/lit8 v1, p4, 0x1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const p1, 0x7f0d00aa

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget v1, p0, Lׅ/oo0;->L:I

    .line 16
    .line 17
    sub-int/2addr p1, v1

    .line 18
    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    :cond_0
    and-int/lit8 v1, p4, 0x2

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    const p2, 0x7f0d00a7

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, p2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    :cond_1
    and-int/lit8 v1, p4, 0x4

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    const/4 p3, 0x1

    .line 39
    :cond_2
    and-int/lit8 v1, p4, 0x8

    .line 40
    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const/4 v1, 0x0

    .line 46
    :goto_0
    and-int/lit8 p4, p4, 0x10

    .line 47
    .line 48
    if-eqz p4, :cond_4

    .line 49
    .line 50
    const/4 p4, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_4
    const/4 p4, 0x1

    .line 53
    :goto_1
    const v4, 0x7f0d06d4

    .line 54
    .line 55
    .line 56
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iput v0, p0, Lׅ/oo0;->L:I

    .line 61
    .line 62
    sget-object v4, Lׅ/q20;->x0:Lׅ/pt1;

    .line 63
    .line 64
    iget v4, v4, Lׅ/zf0;->А:I

    .line 65
    .line 66
    neg-int v4, v4

    .line 67
    add-int/2addr v0, v4

    .line 68
    iput v0, p0, Lׅ/oo0;->L:I

    .line 69
    .line 70
    iget-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    const-string v5, "lyricsPageState"

    .line 74
    .line 75
    if-eqz v0, :cond_c

    .line 76
    .line 77
    invoke-virtual {v0}, Lׅ/ik0;->A()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_b

    .line 82
    .line 83
    iget-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 84
    .line 85
    if-eqz v0, :cond_a

    .line 86
    .line 87
    iget-boolean v0, v0, Lׅ/ik0;->B:Z

    .line 88
    .line 89
    if-nez v0, :cond_5

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_5
    invoke-virtual {p0, p1, p3, p4, v1}, Lׅ/oo0;->X0(IZZZ)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-nez p1, :cond_6

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_6
    if-ne p2, v3, :cond_7

    .line 100
    .line 101
    iget-boolean p1, p0, Lׅ/sd;->a:Z

    .line 102
    .line 103
    if-eqz p1, :cond_9

    .line 104
    .line 105
    iget-boolean p1, p0, Lׅ/oo0;->I:Z

    .line 106
    .line 107
    if-nez p1, :cond_9

    .line 108
    .line 109
    iget-boolean p1, p0, Lׅ/oo0;->G:Z

    .line 110
    .line 111
    if-nez p1, :cond_9

    .line 112
    .line 113
    iput-boolean v3, p0, Lׅ/oo0;->G:Z

    .line 114
    .line 115
    iget-object p1, p0, Lׅ/oo0;->u:Landroid/os/Handler;

    .line 116
    .line 117
    iget-object p0, p0, Lׅ/oo0;->U:Lׅ/no0;

    .line 118
    .line 119
    const-wide/16 p2, 0xfa

    .line 120
    .line 121
    invoke-virtual {p1, p0, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_7
    invoke-virtual {p0}, Lׅ/oo0;->Z0()V

    .line 126
    .line 127
    .line 128
    if-nez p2, :cond_9

    .line 129
    .line 130
    iget-object p1, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 131
    .line 132
    if-eqz p1, :cond_8

    .line 133
    .line 134
    iput-boolean v2, p1, Lׅ/ik0;->А:Z

    .line 135
    .line 136
    iget-object p0, p0, Lׅ/oo0;->r:Lׅ/to0;

    .line 137
    .line 138
    if-eqz p0, :cond_9

    .line 139
    .line 140
    invoke-virtual {p0, v2, v2, p3, v1}, Lׅ/to0;->b(ZZZZ)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_8
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw v4

    .line 148
    :cond_9
    :goto_2
    return-void

    .line 149
    :cond_a
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v4

    .line 153
    :cond_b
    :goto_3
    invoke-virtual {p0}, Lׅ/oo0;->Z0()V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_c
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v4
.end method


# virtual methods
.method public final A0(Lׅ/nk0;Lׅ/xk;Lׅ/q62;)Lׅ/q62;
    .locals 10

    .line 1
    check-cast p3, Lׅ/jo0;

    .line 2
    .line 3
    new-instance v0, Lׅ/jo0;

    .line 4
    .line 5
    iget-object v3, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v3, :cond_3

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 11
    .line 12
    invoke-interface {v2}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz p3, :cond_1

    .line 18
    .line 19
    iget-object p3, p3, Lׅ/k0;->a:Lׅ/bx;

    .line 20
    .line 21
    iget-object p3, p3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p3, [Lׅ/s51;

    .line 24
    .line 25
    array-length v5, p3

    .line 26
    const/4 v6, 0x0

    .line 27
    :goto_0
    if-ge v6, v5, :cond_1

    .line 28
    .line 29
    aget-object v7, p3, v6

    .line 30
    .line 31
    if-eqz v7, :cond_0

    .line 32
    .line 33
    iget v8, v7, Lׅ/s51;->В:I

    .line 34
    .line 35
    const/16 v9, -0x67

    .line 36
    .line 37
    if-ne v8, v9, :cond_0

    .line 38
    .line 39
    move-object v1, v7

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    :goto_1
    move-object v5, v1

    .line 45
    sget-object p3, Lׅ/q20;->f0:Lׅ/pt1;

    .line 46
    .line 47
    iget p3, p3, Lׅ/zf0;->А:I

    .line 48
    .line 49
    if-eqz p3, :cond_2

    .line 50
    .line 51
    const/4 v2, 0x1

    .line 52
    const/4 v6, 0x1

    .line 53
    :goto_2
    move-object v2, p1

    .line 54
    move-object v1, p2

    .line 55
    goto :goto_3

    .line 56
    :cond_2
    const/4 v6, 0x0

    .line 57
    goto :goto_2

    .line 58
    :goto_3
    invoke-direct/range {v0 .. v6}, Lׅ/jo0;-><init>(Lׅ/xk;Lׅ/nk0;Lׅ/ik0;Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;I)V

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_3
    const-string p1, "lyricsPageState"

    .line 63
    .line 64
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v1
.end method

.method public final B0(Lׅ/nk0;)Lׅ/z12;
    .locals 3

    .line 1
    new-instance p1, Lׅ/to0;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/g21;->х()Lׅ/qo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 10
    .line 11
    check-cast v1, Lׅ/jo0;

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-direct {p1, v0, v1, v2}, Lׅ/to0;-><init>(Lׅ/qo;Lׅ/jo0;Lׅ/ik0;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lׅ/oo0;->r:Lׅ/to0;

    .line 21
    .line 22
    iput-object p1, v1, Lׅ/jo0;->W:Lׅ/to0;

    .line 23
    .line 24
    new-instance v0, Lׅ/z12;

    .line 25
    .line 26
    invoke-direct {v0, p1}, Lׅ/z12;-><init>(Lׅ/fc;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lׅ/oo0;->r:Lׅ/to0;

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iput-object v0, p1, Lׅ/to0;->w:Lׅ/z12;

    .line 34
    .line 35
    :cond_0
    return-object v0

    .line 36
    :cond_1
    const-string p1, "lyricsPageState"

    .line 37
    .line 38
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    throw p1
.end method

.method public final E0(Lׅ/nk0;)I
    .locals 0

    .line 1
    iget p1, p1, Lׅ/nk0;->R:I

    .line 2
    .line 3
    return p1
.end method

.method public final G0(Lׅ/nk0;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public final bridge synthetic I(Ljava/lang/Object;Lׅ/ld;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    check-cast p2, Lׅ/tc;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/oo0;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final K(Lׅ/sd;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/С;

    .line 2
    .line 3
    return p1
.end method

.method public final K0(Lׅ/ii1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final L0(Lׅ/nk0;Lׅ/tc;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/pd;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/oo0;->V0()Lׅ/ii1;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 9
    .line 10
    invoke-interface {p1}, Lׅ/rg1;->Р()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, p2, Lׅ/tc;->y:I

    .line 15
    .line 16
    iput p1, p2, Lׅ/tc;->у:I

    .line 17
    .line 18
    const p1, 0x7f040063

    .line 19
    .line 20
    .line 21
    iput p1, p2, Lׅ/ld;->А:I

    .line 22
    .line 23
    iget p1, p2, Lׅ/ld;->A:I

    .line 24
    .line 25
    or-int/lit8 p1, p1, 0xf

    .line 26
    .line 27
    iput p1, p2, Lׅ/ld;->A:I

    .line 28
    .line 29
    return-void
.end method

.method public final N0(Lׅ/nk0;Lׅ/kl0;)V
    .locals 0

    .line 1
    check-cast p2, Lׅ/fo0;

    .line 2
    .line 3
    invoke-super {p0, p1, p2}, Lׅ/pd;->N0(Lׅ/nk0;Lׅ/kl0;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0d06d8

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lׅ/pd;->h:I

    .line 10
    .line 11
    iput p1, p0, Lׅ/pd;->d:I

    .line 12
    .line 13
    return-void
.end method

.method public final O(Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lׅ/oo0;->V0()Lׅ/ii1;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1, p1, p2}, Lׅ/sd;->о(Landroid/content/res/Resources;Lׅ/ii1;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final O0(Lׅ/nk0;Lׅ/kl0;IIZ)V
    .locals 0

    .line 1
    check-cast p2, Lׅ/fo0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lׅ/pd;->g:I

    .line 5
    .line 6
    sget p1, Lcom/maxmpz/widget/player/list/LyricsItemView;->G:I

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Lׅ/fo0;->x()Lׅ/yn0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-boolean p1, p1, Lׅ/yn0;->X:Z

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    :goto_0
    invoke-static {p3, p1}, Lׅ/tt0;->k(IZ)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lׅ/pd;->b:I

    .line 25
    .line 26
    iput p1, p0, Lׅ/pd;->d:I

    .line 27
    .line 28
    return-void
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 7

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    new-instance v0, Lׅ/go0;

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    invoke-interface {p1, v6}, Lׅ/g21;->G0(Z)[I

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 19
    .line 20
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 21
    .line 22
    invoke-direct/range {v0 .. v5}, Lׅ/n22;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V

    .line 23
    .line 24
    .line 25
    iget-object p1, v0, Lׅ/md;->O:Lׅ/ld;

    .line 26
    .line 27
    check-cast p1, Lׅ/tc;

    .line 28
    .line 29
    iput v6, p1, Lׅ/ld;->Х:I

    .line 30
    .line 31
    return-object v0
.end method

.method public final bridge synthetic Q0(Lׅ/q62;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/jo0;

    .line 2
    .line 3
    return-void
.end method

.method public final S(Lׅ/ii1;)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/sd;->x:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lׅ/rg1;->q(Lׅ/rg1;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public final S0(Lׅ/fo0;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lׅ/fo0;->B()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Lׅ/fo0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    iget-object p1, p1, Lׅ/fo0;->e:[[I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v1

    .line 13
    invoke-virtual {p0}, Lׅ/sd;->с()Lׅ/rg1;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lׅ/yg1;

    .line 18
    .line 19
    invoke-virtual {v1}, Lׅ/yg1;->A()[I

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget v2, p0, Lׅ/sd;->O:I

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    const/4 v4, 0x3

    .line 27
    if-ge v3, v4, :cond_1

    .line 28
    .line 29
    mul-int/lit8 v4, v3, 0x3

    .line 30
    .line 31
    add-int/lit8 v4, v4, 0x1

    .line 32
    .line 33
    aget v4, v1, v4

    .line 34
    .line 35
    if-ne v4, v2, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v3, -0x1

    .line 42
    :goto_1
    if-eqz p1, :cond_2

    .line 43
    .line 44
    if-ltz v3, :cond_2

    .line 45
    .line 46
    array-length v1, p1

    .line 47
    if-ge v3, v1, :cond_2

    .line 48
    .line 49
    aget-object p1, p1, v3

    .line 50
    .line 51
    array-length v1, p1

    .line 52
    add-int/lit8 v0, v0, -0x1

    .line 53
    .line 54
    if-ne v1, v0, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    monitor-exit v1

    .line 59
    throw p1

    .line 60
    :cond_2
    const/4 p1, 0x0

    .line 61
    :goto_2
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 62
    .line 63
    check-cast v0, Lׅ/jo0;

    .line 64
    .line 65
    iput-object p1, v0, Lׅ/jo0;->Z:[I

    .line 66
    .line 67
    iget-boolean p1, p0, Lׅ/sd;->a:Z

    .line 68
    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0}, Lׅ/oo0;->T0()V

    .line 72
    .line 73
    .line 74
    :cond_3
    return-void
.end method

.method public final T0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/jo0;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/jo0;->Z:[I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget v1, p0, Lׅ/oo0;->m:I

    .line 13
    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    iput v0, p0, Lׅ/oo0;->m:I

    .line 17
    .line 18
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 19
    .line 20
    invoke-interface {v0}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 25
    .line 26
    iget-object v1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 27
    .line 28
    invoke-virtual {v1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/list/ListWidget;->b0(Lׅ/aj0;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final U0()J
    .locals 5

    .line 1
    iget-wide v0, p0, Lׅ/oo0;->N:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 11
    .line 12
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 13
    .line 14
    invoke-static {v0}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Lׅ/oo0;->N:J

    .line 19
    .line 20
    return-wide v0
.end method

.method public final V0()Lׅ/ii1;
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/oo0;->Q:Lׅ/ii1;

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/oo0;->U0()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 10
    .line 11
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 12
    .line 13
    const-string v3, "entity"

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-nez v4, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v4, v3, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 31
    .line 32
    invoke-virtual {v4}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v4, v2}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v2, v0}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    :goto_0
    const-wide/16 v4, -0x2

    .line 57
    .line 58
    const/4 v2, -0x1

    .line 59
    cmp-long v6, v0, v4

    .line 60
    .line 61
    if-nez v6, :cond_2

    .line 62
    .line 63
    invoke-virtual {v3}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v4, v2, v0, v1}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-virtual {v3}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4, v2, v0, v1}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :goto_1
    invoke-virtual {v3, v0}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_3

    .line 99
    .line 100
    new-instance v2, Lׅ/ii1;

    .line 101
    .line 102
    invoke-direct {v2, v1, v0}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    const/4 v2, 0x0

    .line 107
    :goto_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iput-object v2, p0, Lׅ/oo0;->Q:Lׅ/ii1;

    .line 111
    .line 112
    return-object v2

    .line 113
    :cond_4
    return-object v0
.end method

.method public final W()V
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/sd;->W()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/oo0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lׅ/oo0;->E:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/oo0;->D:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/oo0;->T0()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, Lׅ/oo0;->t:J

    .line 27
    .line 28
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 29
    .line 30
    invoke-interface {v0}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-virtual {v1, v2}, Lׅ/vl0;->x(Z)V

    .line 38
    .line 39
    .line 40
    iget-boolean v1, p0, Lׅ/oo0;->S:Z

    .line 41
    .line 42
    const/4 v3, 0x0

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    iget-object v1, p0, Lׅ/sd;->p:Lׅ/x61;

    .line 46
    .line 47
    invoke-interface {v1}, Lׅ/x61;->X()V

    .line 48
    .line 49
    .line 50
    iput-boolean v3, p0, Lׅ/oo0;->S:Z

    .line 51
    .line 52
    :cond_0
    iget-object v1, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 53
    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v1}, Lׅ/ik0;->A()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    const/16 v1, 0x1f

    .line 63
    .line 64
    invoke-static {p0, v3, v3, v3, v1}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 65
    .line 66
    .line 67
    :cond_1
    sget-object v1, Lׅ/q20;->w0:Lׅ/mt1;

    .line 68
    .line 69
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 70
    .line 71
    if-eqz v1, :cond_2

    .line 72
    .line 73
    invoke-interface {v0, v2}, Lׅ/g21;->V0(Z)V

    .line 74
    .line 75
    .line 76
    :cond_2
    return-void

    .line 77
    :cond_3
    const-string v0, "lyricsPageState"

    .line 78
    .line 79
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const/4 v0, 0x0

    .line 83
    throw v0
.end method

.method public final W0(IZZZZZ)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "lyricsPageState"

    .line 5
    .line 6
    if-eqz v0, :cond_8

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/ik0;->A()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 17
    .line 18
    if-eqz v0, :cond_7

    .line 19
    .line 20
    iget-boolean v1, v0, Lׅ/ik0;->B:Z

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    if-ltz p1, :cond_6

    .line 26
    .line 27
    iget v1, v0, Lׅ/ik0;->х:I

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    sub-int/2addr v1, v2

    .line 31
    if-lt p1, v1, :cond_2

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    if-eqz p2, :cond_4

    .line 35
    .line 36
    const/4 p2, -0x1

    .line 37
    if-eq p1, p2, :cond_3

    .line 38
    .line 39
    iput p1, v0, Lׅ/ik0;->A:I

    .line 40
    .line 41
    iput-boolean v2, v0, Lׅ/ik0;->А:Z

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    iput-boolean v3, v0, Lׅ/ik0;->А:Z

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    iput-boolean v3, v0, Lׅ/ik0;->А:Z

    .line 48
    .line 49
    iput p1, v0, Lׅ/ik0;->A:I

    .line 50
    .line 51
    :goto_0
    iget-object p1, p0, Lׅ/oo0;->r:Lׅ/to0;

    .line 52
    .line 53
    if-eqz p1, :cond_5

    .line 54
    .line 55
    invoke-virtual {p1, p3, p4, p5, p6}, Lׅ/to0;->b(ZZZZ)V

    .line 56
    .line 57
    .line 58
    :cond_5
    return v2

    .line 59
    :cond_6
    :goto_1
    return v3

    .line 60
    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v1

    .line 64
    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v1
.end method

.method public final X0(IZZZ)Z
    .locals 14

    .line 1
    move/from16 v6, p2

    .line 2
    .line 3
    move/from16 v7, p4

    .line 4
    .line 5
    const-string v0, "lyricsPageState"

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/oo0;->k:Lׅ/lo0;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 10
    .line 11
    check-cast v2, Lׅ/fo0;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    iget-object v4, v2, Lׅ/fo0;->d:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v4

    .line 19
    :try_start_0
    iget-object v2, v2, Lׅ/fo0;->f:Lׅ/yn0;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v2, v2, Lׅ/yn0;->В:Ljava/util/ArrayList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    move-object v2, v3

    .line 29
    :goto_0
    monitor-exit v4

    .line 30
    goto :goto_2

    .line 31
    :goto_1
    monitor-exit v4

    .line 32
    throw v0

    .line 33
    :cond_1
    move-object v2, v3

    .line 34
    :goto_2
    const/high16 v4, -0x80000000

    .line 35
    .line 36
    const/4 v5, -0x1

    .line 37
    const/4 v8, 0x1

    .line 38
    const/4 v9, 0x0

    .line 39
    if-eqz v2, :cond_a

    .line 40
    .line 41
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v10

    .line 45
    if-nez v10, :cond_2

    .line 46
    .line 47
    goto/16 :goto_6

    .line 48
    .line 49
    :cond_2
    if-ltz p1, :cond_8

    .line 50
    .line 51
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v10

    .line 55
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v11

    .line 59
    new-instance v12, Lׅ/mo0;

    .line 60
    .line 61
    invoke-direct {v12, v10}, Lׅ/mo0;-><init>(Ljava/lang/Integer;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v2, v11, v12}, Lkotlin/collections/CollectionsKt;->binarySearch(Ljava/util/List;ILׅ/mo0;)I

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-ltz v10, :cond_3

    .line 69
    .line 70
    const/4 v12, 0x1

    .line 71
    goto :goto_5

    .line 72
    :cond_3
    if-gez v10, :cond_8

    .line 73
    .line 74
    neg-int v10, v10

    .line 75
    sub-int/2addr v10, v8

    .line 76
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    if-le v10, v11, :cond_4

    .line 81
    .line 82
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    :cond_4
    if-nez v10, :cond_5

    .line 87
    .line 88
    const/4 v10, 0x0

    .line 89
    :goto_3
    const/4 v12, 0x0

    .line 90
    goto :goto_5

    .line 91
    :cond_5
    if-lez v10, :cond_8

    .line 92
    .line 93
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    if-gt v10, v11, :cond_8

    .line 98
    .line 99
    add-int/lit8 v11, v10, -0x1

    .line 100
    .line 101
    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v12

    .line 105
    check-cast v12, Lׅ/ko0;

    .line 106
    .line 107
    iget v12, v12, Lׅ/ko0;->В:I

    .line 108
    .line 109
    sub-int v12, p1, v12

    .line 110
    .line 111
    const/16 v13, 0x2710

    .line 112
    .line 113
    if-gt v12, v13, :cond_6

    .line 114
    .line 115
    const/4 v12, 0x1

    .line 116
    goto :goto_4

    .line 117
    :cond_6
    const/4 v12, 0x0

    .line 118
    :goto_4
    if-nez v12, :cond_7

    .line 119
    .line 120
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 121
    .line 122
    .line 123
    move-result v13

    .line 124
    if-ne v10, v13, :cond_7

    .line 125
    .line 126
    const/4 v10, -0x1

    .line 127
    goto :goto_5

    .line 128
    :cond_7
    move v10, v11

    .line 129
    goto :goto_5

    .line 130
    :cond_8
    const/4 v10, -0x1

    .line 131
    goto :goto_3

    .line 132
    :goto_5
    if-ltz v10, :cond_9

    .line 133
    .line 134
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    if-ge v10, v2, :cond_9

    .line 139
    .line 140
    iput-boolean v12, v1, Lׅ/lo0;->B:Z

    .line 141
    .line 142
    iput v10, v1, Lׅ/lo0;->В:I

    .line 143
    .line 144
    goto :goto_7

    .line 145
    :cond_9
    iput-boolean v9, v1, Lׅ/lo0;->B:Z

    .line 146
    .line 147
    iput v5, v1, Lׅ/lo0;->В:I

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_a
    :goto_6
    iput-boolean v9, v1, Lׅ/lo0;->B:Z

    .line 151
    .line 152
    iput v4, v1, Lׅ/lo0;->В:I

    .line 153
    .line 154
    :goto_7
    iget v2, v1, Lׅ/lo0;->В:I

    .line 155
    .line 156
    if-ne v2, v4, :cond_d

    .line 157
    .line 158
    iget-object v1, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 159
    .line 160
    if-eqz v1, :cond_c

    .line 161
    .line 162
    iput-boolean v9, v1, Lׅ/ik0;->А:Z

    .line 163
    .line 164
    iput v5, v1, Lׅ/ik0;->A:I

    .line 165
    .line 166
    iget-object v0, p0, Lׅ/oo0;->r:Lׅ/to0;

    .line 167
    .line 168
    if-eqz v0, :cond_b

    .line 169
    .line 170
    invoke-virtual {v0, v9, v9, v6, v7}, Lׅ/to0;->b(ZZZZ)V

    .line 171
    .line 172
    .line 173
    :cond_b
    return v9

    .line 174
    :cond_c
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw v3

    .line 178
    :cond_d
    if-ne v2, v5, :cond_10

    .line 179
    .line 180
    iget-object v1, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 181
    .line 182
    if-eqz v1, :cond_f

    .line 183
    .line 184
    iput-boolean v9, v1, Lׅ/ik0;->А:Z

    .line 185
    .line 186
    iget-object v0, p0, Lׅ/oo0;->r:Lׅ/to0;

    .line 187
    .line 188
    if-eqz v0, :cond_e

    .line 189
    .line 190
    xor-int/lit8 v1, p3, 0x1

    .line 191
    .line 192
    invoke-virtual {v0, v1, v9, v6, v7}, Lׅ/to0;->b(ZZZZ)V

    .line 193
    .line 194
    .line 195
    :cond_e
    return v8

    .line 196
    :cond_f
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw v3

    .line 200
    :cond_10
    iget-boolean v3, v1, Lׅ/lo0;->B:Z

    .line 201
    .line 202
    xor-int/lit8 v4, p3, 0x1

    .line 203
    .line 204
    const/4 v5, 0x0

    .line 205
    move-object v1, p0

    .line 206
    invoke-virtual/range {v1 .. v7}, Lׅ/oo0;->W0(IZZZZZ)Z

    .line 207
    .line 208
    .line 209
    return v8
.end method

.method public final Y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "lyricsPageState"

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/ik0;->A()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-boolean v0, v0, Lׅ/ik0;->B:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const/16 v0, 0xd

    .line 23
    .line 24
    invoke-static {p0, v0}, Lׅ/oo0;->Y0(Lׅ/oo0;I)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v1

    .line 32
    :cond_1
    return-void

    .line 33
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v1
.end method

.method public final Z()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/oo0;->Z0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/oo0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lׅ/oo0;->E:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/oo0;->D:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    iput-wide v0, p0, Lׅ/oo0;->t:J

    .line 22
    .line 23
    sget-object v0, Lׅ/q20;->w0:Lׅ/mt1;

    .line 24
    .line 25
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-interface {v0, v1}, Lׅ/g21;->V0(Z)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-super {p0}, Lׅ/sd;->Z()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final Z0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/oo0;->G:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lׅ/oo0;->G:Z

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/oo0;->u:Landroid/os/Handler;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/oo0;->U:Lׅ/no0;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final a0()V
    .locals 12

    .line 1
    iget v0, p0, Lׅ/oo0;->n:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lׅ/oo0;->n:I

    .line 6
    .line 7
    invoke-super {p0}, Lׅ/sd;->a0()V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lׅ/oo0;->n:I

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x2

    .line 14
    if-lt v0, v3, :cond_0

    .line 15
    .line 16
    iput-boolean v1, p0, Lׅ/oo0;->q:Z

    .line 17
    .line 18
    iput v2, p0, Lׅ/oo0;->n:I

    .line 19
    .line 20
    :cond_0
    iput-boolean v2, p0, Lׅ/oo0;->v:Z

    .line 21
    .line 22
    iget-object v0, p0, Lׅ/oo0;->r:Lׅ/to0;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lׅ/k90;->o()V

    .line 27
    .line 28
    .line 29
    const-wide/16 v4, 0x0

    .line 30
    .line 31
    iput-wide v4, v0, Lׅ/to0;->z:J

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const-string v5, "lyricsPageState"

    .line 37
    .line 38
    if-eqz v0, :cond_c

    .line 39
    .line 40
    invoke-virtual {v0}, Lׅ/ik0;->A()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_9

    .line 45
    .line 46
    iget-boolean v0, p0, Lׅ/oo0;->J:Z

    .line 47
    .line 48
    if-nez v0, :cond_9

    .line 49
    .line 50
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 51
    .line 52
    move-object v6, v0

    .line 53
    check-cast v6, Lׅ/jo0;

    .line 54
    .line 55
    iget-object v7, v6, Lׅ/jo0;->Y:Ljava/util/ArrayList;

    .line 56
    .line 57
    if-eqz v7, :cond_2

    .line 58
    .line 59
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    if-eqz v8, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    const/4 v9, 0x0

    .line 71
    :cond_3
    if-ge v9, v8, :cond_4

    .line 72
    .line 73
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    add-int/lit8 v9, v9, 0x1

    .line 78
    .line 79
    check-cast v10, Lׅ/li0;

    .line 80
    .line 81
    instance-of v10, v10, Lׅ/io0;

    .line 82
    .line 83
    if-eqz v10, :cond_3

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_4
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 87
    .line 88
    .line 89
    move-result-wide v7

    .line 90
    iget-wide v9, p0, Lׅ/oo0;->t:J

    .line 91
    .line 92
    sub-long/2addr v7, v9

    .line 93
    const-wide/16 v9, 0x1f4

    .line 94
    .line 95
    cmp-long v11, v7, v9

    .line 96
    .line 97
    if-gez v11, :cond_5

    .line 98
    .line 99
    const-wide/16 v7, 0x320

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_5
    const-wide/16 v7, 0x12c

    .line 103
    .line 104
    :goto_1
    check-cast v0, Lׅ/jo0;

    .line 105
    .line 106
    new-instance v9, Lׅ/io0;

    .line 107
    .line 108
    invoke-direct {v9, v6}, Lׅ/io0;-><init>(Lׅ/jo0;)V

    .line 109
    .line 110
    .line 111
    iget v6, p0, Lׅ/oo0;->s:I

    .line 112
    .line 113
    if-eq v6, v1, :cond_7

    .line 114
    .line 115
    if-eq v6, v3, :cond_6

    .line 116
    .line 117
    const/4 v3, 0x3

    .line 118
    if-eq v6, v3, :cond_7

    .line 119
    .line 120
    const/4 v3, 0x4

    .line 121
    if-eq v6, v3, :cond_6

    .line 122
    .line 123
    sget-object v3, Lׅ/ho0;->B:Lׅ/ho0;

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    sget-object v3, Lׅ/ho0;->A:Lׅ/ho0;

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_7
    sget-object v3, Lׅ/ho0;->X:Lׅ/ho0;

    .line 130
    .line 131
    :goto_2
    iget-boolean v6, v9, Lׅ/io0;->B:Z

    .line 132
    .line 133
    if-nez v6, :cond_8

    .line 134
    .line 135
    iput-wide v7, v9, Lׅ/io0;->А:J

    .line 136
    .line 137
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 138
    .line 139
    .line 140
    move-result-wide v6

    .line 141
    iput-wide v6, v9, Lׅ/io0;->A:J

    .line 142
    .line 143
    iput-object v3, v9, Lׅ/io0;->х:Lׅ/ho0;

    .line 144
    .line 145
    iput-boolean v1, v9, Lׅ/io0;->B:Z

    .line 146
    .line 147
    :cond_8
    iget-object v0, v0, Lׅ/jo0;->Y:Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 156
    .line 157
    invoke-interface {v0}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 162
    .line 163
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 164
    .line 165
    invoke-virtual {v0, v1, v1}, Lׅ/ej0;->р(ZZ)V

    .line 166
    .line 167
    .line 168
    :cond_9
    :goto_3
    iget-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 169
    .line 170
    if-eqz v0, :cond_b

    .line 171
    .line 172
    invoke-virtual {v0}, Lׅ/ik0;->A()Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-eqz v0, :cond_a

    .line 177
    .line 178
    iget-boolean v0, p0, Lׅ/oo0;->J:Z

    .line 179
    .line 180
    xor-int/2addr v0, v1

    .line 181
    const/16 v1, 0xb

    .line 182
    .line 183
    invoke-static {p0, v2, v2, v0, v1}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_a
    invoke-virtual {p0}, Lׅ/oo0;->Z0()V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_b
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    throw v4

    .line 195
    :cond_c
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw v4
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final b0(Lׅ/s51;Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/oo0;->V0()Lׅ/ii1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p1, p2}, Lׅ/pl2;->j(Lׅ/ii1;Lׅ/m22;Lcom/maxmpz/widget/base/FastLayout;)V

    .line 10
    .line 11
    .line 12
    const p1, 0x7f0d023c

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lׅ/pl2;->w(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    const p1, 0x7f0d05d6

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/maxmpz/widget/base/BusActionButton;

    .line 30
    .line 31
    const/16 p2, 0x8

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final c0(Lׅ/kl0;)Z
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    check-cast v0, Lׅ/fo0;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/oo0;->T:Lׅ/no0;

    .line 8
    .line 9
    iget-object v3, v1, Lׅ/oo0;->M:Landroid/os/Handler;

    .line 10
    .line 11
    const-string v4, "lyricsPageState"

    .line 12
    .line 13
    iget-object v5, v1, Lׅ/sd;->р:Lׅ/aj0;

    .line 14
    .line 15
    iget-object v6, v1, Lׅ/sd;->P:Lׅ/md;

    .line 16
    .line 17
    check-cast v6, Lׅ/go0;

    .line 18
    .line 19
    iget-object v7, v6, Lׅ/eh0;->р:Lׅ/kl0;

    .line 20
    .line 21
    check-cast v7, Lׅ/fo0;

    .line 22
    .line 23
    iget-object v8, v0, Lׅ/kl0;->х:Landroid/net/Uri;

    .line 24
    .line 25
    invoke-static {v8}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v8

    .line 29
    iget-object v10, v1, Lׅ/sd;->H:Lׅ/ii1;

    .line 30
    .line 31
    iget-object v10, v10, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 32
    .line 33
    invoke-static {v10}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v10

    .line 37
    const/4 v12, 0x0

    .line 38
    cmp-long v13, v8, v10

    .line 39
    .line 40
    if-eqz v13, :cond_0

    .line 41
    .line 42
    return v12

    .line 43
    :cond_0
    iget v8, v0, Lׅ/fo0;->h:I

    .line 44
    .line 45
    const/4 v9, 0x1

    .line 46
    add-int/2addr v8, v9

    .line 47
    iput v8, v0, Lׅ/fo0;->h:I

    .line 48
    .line 49
    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 50
    .line 51
    .line 52
    iget-object v8, v1, Lׅ/oo0;->l:Lׅ/ik0;

    .line 53
    .line 54
    if-eqz v8, :cond_22

    .line 55
    .line 56
    iget-object v11, v0, Lׅ/fo0;->d:Ljava/lang/Object;

    .line 57
    .line 58
    monitor-enter v11

    .line 59
    :try_start_0
    iget-object v13, v0, Lׅ/fo0;->g:Lׅ/dr;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    monitor-exit v11

    .line 62
    invoke-virtual {v0}, Lׅ/fo0;->B()I

    .line 63
    .line 64
    .line 65
    move-result v11

    .line 66
    invoke-virtual {v0}, Lׅ/fo0;->x()Lׅ/yn0;

    .line 67
    .line 68
    .line 69
    move-result-object v14

    .line 70
    if-eqz v14, :cond_1

    .line 71
    .line 72
    iget-boolean v14, v14, Lׅ/yn0;->X:Z

    .line 73
    .line 74
    :goto_0
    move-object v15, v13

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const/4 v14, 0x1

    .line 77
    goto :goto_0

    .line 78
    :goto_1
    iget-wide v12, v0, Lׅ/fo0;->i:J

    .line 79
    .line 80
    sget-object v16, Lׅ/qo0;->О:Lׅ/qo0;

    .line 81
    .line 82
    invoke-virtual {v15}, Ljava/lang/Enum;->ordinal()I

    .line 83
    .line 84
    .line 85
    move-result v15

    .line 86
    const-wide/16 v17, 0x1388

    .line 87
    .line 88
    const/4 v10, 0x2

    .line 89
    if-eqz v15, :cond_6

    .line 90
    .line 91
    if-eq v15, v9, :cond_5

    .line 92
    .line 93
    if-eq v15, v10, :cond_4

    .line 94
    .line 95
    const/16 v20, 0x2

    .line 96
    .line 97
    const/4 v10, 0x3

    .line 98
    if-ne v15, v10, :cond_3

    .line 99
    .line 100
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 101
    .line 102
    .line 103
    move-result-wide v21

    .line 104
    sub-long v21, v21, v12

    .line 105
    .line 106
    cmp-long v10, v21, v17

    .line 107
    .line 108
    if-gez v10, :cond_2

    .line 109
    .line 110
    new-instance v10, Lׅ/ro0;

    .line 111
    .line 112
    invoke-direct {v10, v12, v13}, Lׅ/ro0;-><init>(J)V

    .line 113
    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_2
    :goto_2
    move-object/from16 v10, v16

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_3
    new-instance v0, Lׅ/zm;

    .line 120
    .line 121
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 122
    .line 123
    .line 124
    throw v0

    .line 125
    :cond_4
    const/16 v20, 0x2

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_5
    const/16 v20, 0x2

    .line 129
    .line 130
    sget-object v16, Lׅ/po0;->O:Lׅ/po0;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_6
    const/16 v20, 0x2

    .line 134
    .line 135
    sget-object v16, Lׅ/po0;->О:Lׅ/po0;

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :goto_3
    iput-object v10, v8, Lׅ/ik0;->Х:Ljava/lang/Object;

    .line 139
    .line 140
    iput v11, v8, Lׅ/ik0;->х:I

    .line 141
    .line 142
    iput-boolean v14, v8, Lׅ/ik0;->B:Z

    .line 143
    .line 144
    instance-of v8, v10, Lׅ/ro0;

    .line 145
    .line 146
    if-eqz v8, :cond_7

    .line 147
    .line 148
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 149
    .line 150
    .line 151
    move-result-wide v11

    .line 152
    check-cast v10, Lׅ/ro0;

    .line 153
    .line 154
    iget-wide v13, v10, Lׅ/ro0;->О:J

    .line 155
    .line 156
    sub-long/2addr v11, v13

    .line 157
    sub-long v11, v17, v11

    .line 158
    .line 159
    const-wide/16 v13, 0x1f4

    .line 160
    .line 161
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->max(JJ)J

    .line 162
    .line 163
    .line 164
    move-result-wide v10

    .line 165
    invoke-virtual {v3, v2, v10, v11}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 166
    .line 167
    .line 168
    :cond_7
    invoke-virtual {v1}, Lׅ/sd;->L()Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-eqz v2, :cond_14

    .line 173
    .line 174
    if-eqz v7, :cond_14

    .line 175
    .line 176
    invoke-virtual {v0}, Lׅ/fo0;->X()Lׅ/dr;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-virtual {v7}, Lׅ/fo0;->X()Lׅ/dr;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    if-eq v2, v3, :cond_8

    .line 185
    .line 186
    const/4 v2, 0x0

    .line 187
    const/4 v11, 0x0

    .line 188
    goto/16 :goto_8

    .line 189
    .line 190
    :cond_8
    iget v2, v6, Lׅ/a61;->x:I

    .line 191
    .line 192
    if-lez v2, :cond_14

    .line 193
    .line 194
    iget-object v2, v7, Lׅ/kl0;->х:Landroid/net/Uri;

    .line 195
    .line 196
    iget-object v3, v0, Lׅ/kl0;->х:Landroid/net/Uri;

    .line 197
    .line 198
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-eqz v2, :cond_14

    .line 203
    .line 204
    iget v2, v1, Lׅ/oo0;->n:I

    .line 205
    .line 206
    and-int/2addr v2, v9

    .line 207
    if-eq v2, v9, :cond_12

    .line 208
    .line 209
    iget-object v2, v6, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 210
    .line 211
    invoke-virtual {v0}, Lׅ/fo0;->А()Landroid/database/Cursor;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    if-nez v2, :cond_9

    .line 216
    .line 217
    if-eqz v3, :cond_12

    .line 218
    .line 219
    :cond_9
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v7

    .line 223
    if-eqz v7, :cond_a

    .line 224
    .line 225
    goto/16 :goto_6

    .line 226
    .line 227
    :cond_a
    if-eqz v2, :cond_12

    .line 228
    .line 229
    if-eqz v3, :cond_12

    .line 230
    .line 231
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 232
    .line 233
    .line 234
    move-result v7

    .line 235
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 236
    .line 237
    .line 238
    move-result v8

    .line 239
    if-ne v7, v8, :cond_12

    .line 240
    .line 241
    invoke-interface {v2}, Landroid/database/Cursor;->getColumnCount()I

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    invoke-interface {v3}, Landroid/database/Cursor;->getColumnCount()I

    .line 246
    .line 247
    .line 248
    move-result v8

    .line 249
    if-ne v7, v8, :cond_12

    .line 250
    .line 251
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 252
    .line 253
    .line 254
    move-result v7

    .line 255
    if-nez v7, :cond_b

    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_b
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    add-int v10, v20, v7

    .line 263
    .line 264
    div-int/lit8 v10, v10, 0x5

    .line 265
    .line 266
    invoke-static {v9, v10}, Ljava/lang/Math;->max(II)I

    .line 267
    .line 268
    .line 269
    move-result v8

    .line 270
    invoke-interface {v3}, Landroid/database/Cursor;->getColumnCount()I

    .line 271
    .line 272
    .line 273
    move-result v10

    .line 274
    const/4 v11, 0x0

    .line 275
    invoke-static {v11, v7}, Lkotlin/text/CharsKt;->у(II)Lkotlin/ranges/IntRange;

    .line 276
    .line 277
    .line 278
    move-result-object v7

    .line 279
    invoke-static {v7, v8}, Lkotlin/text/CharsKt;->x(Lkotlin/ranges/IntRange;I)Lkotlin/ranges/IntProgression;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    invoke-virtual {v7}, Lkotlin/ranges/IntProgression;->getFirst()I

    .line 284
    .line 285
    .line 286
    move-result v8

    .line 287
    invoke-virtual {v7}, Lkotlin/ranges/IntProgression;->getLast()I

    .line 288
    .line 289
    .line 290
    move-result v12

    .line 291
    invoke-virtual {v7}, Lkotlin/ranges/IntProgression;->getStep()I

    .line 292
    .line 293
    .line 294
    move-result v7

    .line 295
    if-lez v7, :cond_c

    .line 296
    .line 297
    if-le v8, v12, :cond_d

    .line 298
    .line 299
    :cond_c
    if-gez v7, :cond_13

    .line 300
    .line 301
    if-gt v12, v8, :cond_13

    .line 302
    .line 303
    :cond_d
    :goto_4
    invoke-interface {v2, v8}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 304
    .line 305
    .line 306
    move-result v13

    .line 307
    if-eqz v13, :cond_15

    .line 308
    .line 309
    invoke-interface {v3, v8}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 310
    .line 311
    .line 312
    move-result v13

    .line 313
    if-nez v13, :cond_e

    .line 314
    .line 315
    goto :goto_7

    .line 316
    :cond_e
    const/4 v13, 0x0

    .line 317
    :goto_5
    if-ge v13, v10, :cond_11

    .line 318
    .line 319
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getType(I)I

    .line 320
    .line 321
    .line 322
    move-result v14

    .line 323
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getType(I)I

    .line 324
    .line 325
    .line 326
    move-result v15

    .line 327
    if-eq v14, v15, :cond_f

    .line 328
    .line 329
    goto :goto_7

    .line 330
    :cond_f
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v14

    .line 334
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v15

    .line 338
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v14

    .line 342
    if-nez v14, :cond_10

    .line 343
    .line 344
    goto :goto_7

    .line 345
    :cond_10
    add-int/lit8 v13, v13, 0x1

    .line 346
    .line 347
    goto :goto_5

    .line 348
    :cond_11
    if-eq v8, v12, :cond_13

    .line 349
    .line 350
    add-int/2addr v8, v7

    .line 351
    goto :goto_4

    .line 352
    :cond_12
    :goto_6
    const/4 v11, 0x0

    .line 353
    :cond_13
    const/4 v2, 0x1

    .line 354
    goto :goto_8

    .line 355
    :cond_14
    const/4 v11, 0x0

    .line 356
    :cond_15
    :goto_7
    const/4 v2, 0x0

    .line 357
    :goto_8
    iput-boolean v2, v1, Lׅ/oo0;->J:Z

    .line 358
    .line 359
    iput-boolean v2, v6, Lׅ/go0;->m:Z

    .line 360
    .line 361
    invoke-virtual {v1, v0}, Lׅ/pd;->M0(Lׅ/kl0;)V

    .line 362
    .line 363
    .line 364
    move-object v12, v5

    .line 365
    check-cast v12, Lׅ/jo0;

    .line 366
    .line 367
    invoke-virtual {v0}, Lׅ/fo0;->x()Lׅ/yn0;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    if-eqz v2, :cond_16

    .line 372
    .line 373
    iget-object v2, v2, Lׅ/yn0;->x:Lׅ/yo0;

    .line 374
    .line 375
    goto :goto_9

    .line 376
    :cond_16
    const/4 v2, 0x0

    .line 377
    :goto_9
    instance-of v2, v2, Lׅ/wo0;

    .line 378
    .line 379
    if-eqz v2, :cond_17

    .line 380
    .line 381
    iget-object v2, v12, Lׅ/p62;->R:Lׅ/s51;

    .line 382
    .line 383
    if-nez v2, :cond_18

    .line 384
    .line 385
    new-instance v2, Lׅ/s51;

    .line 386
    .line 387
    invoke-direct {v2, v9}, Lׅ/s51;-><init>(Z)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v12, v2}, Lׅ/p62;->g0(Lׅ/s51;)V

    .line 391
    .line 392
    .line 393
    goto :goto_a

    .line 394
    :cond_17
    const/4 v2, 0x0

    .line 395
    invoke-virtual {v12, v2}, Lׅ/p62;->g0(Lׅ/s51;)V

    .line 396
    .line 397
    .line 398
    :cond_18
    :goto_a
    invoke-virtual {v1, v0}, Lׅ/oo0;->S0(Lׅ/fo0;)V

    .line 399
    .line 400
    .line 401
    iget-boolean v0, v1, Lׅ/oo0;->J:Z

    .line 402
    .line 403
    if-nez v0, :cond_1a

    .line 404
    .line 405
    invoke-virtual {v12}, Lׅ/aj0;->g()Z

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    if-eqz v0, :cond_19

    .line 410
    .line 411
    const/16 v16, 0x0

    .line 412
    .line 413
    const/16 v17, 0x0

    .line 414
    .line 415
    const/4 v13, 0x0

    .line 416
    const/4 v14, 0x0

    .line 417
    const/4 v15, 0x0

    .line 418
    invoke-virtual/range {v12 .. v17}, Lׅ/aj0;->u(IIIII)V

    .line 419
    .line 420
    .line 421
    goto :goto_b

    .line 422
    :cond_19
    const-wide/16 v2, 0x0

    .line 423
    .line 424
    invoke-virtual {v12, v2, v3, v2, v3}, Lׅ/aj0;->b(DD)V

    .line 425
    .line 426
    .line 427
    :cond_1a
    :goto_b
    iget-object v0, v1, Lׅ/oo0;->l:Lׅ/ik0;

    .line 428
    .line 429
    if-eqz v0, :cond_21

    .line 430
    .line 431
    invoke-virtual {v0}, Lׅ/ik0;->A()Z

    .line 432
    .line 433
    .line 434
    move-result v0

    .line 435
    if-nez v0, :cond_20

    .line 436
    .line 437
    invoke-virtual {v12}, Lׅ/aj0;->g()Z

    .line 438
    .line 439
    .line 440
    move-result v0

    .line 441
    if-eqz v0, :cond_20

    .line 442
    .line 443
    iget-object v0, v12, Lׅ/aj0;->Р:Lׅ/s51;

    .line 444
    .line 445
    if-eqz v0, :cond_20

    .line 446
    .line 447
    iget-object v2, v12, Lׅ/aj0;->B:Lׅ/p9;

    .line 448
    .line 449
    iget v2, v2, Lׅ/p9;->В:I

    .line 450
    .line 451
    invoke-virtual {v0, v2}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 452
    .line 453
    .line 454
    move-result-object v2

    .line 455
    if-eqz v2, :cond_20

    .line 456
    .line 457
    iget-object v3, v1, Lׅ/oo0;->l:Lׅ/ik0;

    .line 458
    .line 459
    if-eqz v3, :cond_1f

    .line 460
    .line 461
    iget-object v3, v3, Lׅ/ik0;->Х:Ljava/lang/Object;

    .line 462
    .line 463
    check-cast v3, Lׅ/ww0;

    .line 464
    .line 465
    instance-of v4, v3, Lׅ/qo0;

    .line 466
    .line 467
    if-eqz v4, :cond_1c

    .line 468
    .line 469
    sget-object v3, Lׅ/p20;->u1:Lׅ/pt1;

    .line 470
    .line 471
    iget v3, v3, Lׅ/zf0;->А:I

    .line 472
    .line 473
    const/4 v4, -0x1

    .line 474
    if-ne v3, v4, :cond_1b

    .line 475
    .line 476
    const v12, 0x7f0d06ab

    .line 477
    .line 478
    .line 479
    goto :goto_c

    .line 480
    :cond_1b
    const v12, 0x7f0d06d7

    .line 481
    .line 482
    .line 483
    goto :goto_c

    .line 484
    :cond_1c
    instance-of v3, v3, Lׅ/ro0;

    .line 485
    .line 486
    if-eqz v3, :cond_1d

    .line 487
    .line 488
    const v12, 0x7f0d062b

    .line 489
    .line 490
    .line 491
    goto :goto_c

    .line 492
    :cond_1d
    const/4 v12, 0x0

    .line 493
    :goto_c
    invoke-virtual {v2, v12}, Lׅ/bj0;->H(I)V

    .line 494
    .line 495
    .line 496
    iget-object v0, v0, Lׅ/s51;->A:Landroid/view/View;

    .line 497
    .line 498
    instance-of v3, v0, Lcom/maxmpz/widget/list/ItemSceneFastLayout;

    .line 499
    .line 500
    if-eqz v3, :cond_1e

    .line 501
    .line 502
    move-object v10, v0

    .line 503
    check-cast v10, Lcom/maxmpz/widget/list/ItemSceneFastLayout;

    .line 504
    .line 505
    goto :goto_d

    .line 506
    :cond_1e
    const/4 v10, 0x0

    .line 507
    :goto_d
    iget-boolean v0, v1, Lׅ/sd;->a:Z

    .line 508
    .line 509
    if-eqz v0, :cond_20

    .line 510
    .line 511
    if-eqz v10, :cond_20

    .line 512
    .line 513
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 514
    .line 515
    .line 516
    move-result v0

    .line 517
    if-nez v0, :cond_20

    .line 518
    .line 519
    iget v0, v2, Lׅ/bj0;->K:I

    .line 520
    .line 521
    and-int/lit16 v0, v0, -0x81

    .line 522
    .line 523
    iput v0, v2, Lׅ/bj0;->K:I

    .line 524
    .line 525
    iget-object v0, v10, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 526
    .line 527
    iget v3, v2, Lׅ/bj0;->х:I

    .line 528
    .line 529
    invoke-virtual {v2}, Lׅ/bj0;->Р()I

    .line 530
    .line 531
    .line 532
    move-result v2

    .line 533
    invoke-virtual {v10}, Landroid/view/View;->getHeight()I

    .line 534
    .line 535
    .line 536
    move-result v4

    .line 537
    const/high16 v5, 0x3f000000    # 0.5f

    .line 538
    .line 539
    invoke-virtual {v0, v3, v5, v2, v4}, Lׅ/rm1;->x(IFII)Z

    .line 540
    .line 541
    .line 542
    return v9

    .line 543
    :cond_1f
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    const/16 v19, 0x0

    .line 547
    .line 548
    throw v19

    .line 549
    :cond_20
    return v9

    .line 550
    :cond_21
    const/16 v19, 0x0

    .line 551
    .line 552
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    throw v19

    .line 556
    :catchall_0
    move-exception v0

    .line 557
    monitor-exit v11

    .line 558
    throw v0

    .line 559
    :cond_22
    const/16 v19, 0x0

    .line 560
    .line 561
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    throw v19
.end method

.method public final d()I
    .locals 1

    .line 1
    const v0, 0x7f0d0140

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final e(I)Landroid/net/Uri;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 2
    .line 3
    const/4 v8, 0x0

    .line 4
    if-gez p1, :cond_0

    .line 5
    .line 6
    const/4 v0, -0x2

    .line 7
    if-ne p1, v0, :cond_5

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/oo0;->E:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const v2, 0x7f0d004e

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p0

    .line 18
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object v8

    .line 22
    :cond_0
    invoke-interface {v0}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 27
    .line 28
    iget-boolean v2, v2, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 29
    .line 30
    if-eqz v2, :cond_5

    .line 31
    .line 32
    iget-object v2, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 33
    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    iget-boolean v2, v2, Lׅ/ik0;->B:Z

    .line 37
    .line 38
    if-eqz v2, :cond_5

    .line 39
    .line 40
    iget-object v2, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 41
    .line 42
    check-cast v2, Lׅ/fo0;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    iget-object v3, v2, Lׅ/fo0;->d:Ljava/lang/Object;

    .line 47
    .line 48
    monitor-enter v3

    .line 49
    :try_start_0
    iget-object v2, v2, Lׅ/fo0;->f:Lׅ/yn0;

    .line 50
    .line 51
    if-eqz v2, :cond_1

    .line 52
    .line 53
    iget-object v2, v2, Lׅ/yn0;->В:Ljava/util/ArrayList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object v2, v8

    .line 59
    :goto_0
    monitor-exit v3

    .line 60
    goto :goto_2

    .line 61
    :goto_1
    monitor-exit v3

    .line 62
    throw v0

    .line 63
    :cond_2
    move-object v2, v8

    .line 64
    :goto_2
    iget-object v3, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 65
    .line 66
    check-cast v3, Lׅ/fo0;

    .line 67
    .line 68
    if-eqz v3, :cond_3

    .line 69
    .line 70
    invoke-virtual {v3}, Lׅ/fo0;->x()Lׅ/yn0;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    goto :goto_3

    .line 75
    :cond_3
    move-object v3, v8

    .line 76
    :goto_3
    if-eqz v2, :cond_5

    .line 77
    .line 78
    if-eqz v3, :cond_5

    .line 79
    .line 80
    iget-boolean v3, v3, Lׅ/yn0;->X:Z

    .line 81
    .line 82
    if-eqz v3, :cond_5

    .line 83
    .line 84
    if-ltz p1, :cond_5

    .line 85
    .line 86
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-ge p1, v3, :cond_5

    .line 91
    .line 92
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, Lׅ/ko0;

    .line 97
    .line 98
    if-eqz v2, :cond_5

    .line 99
    .line 100
    invoke-interface {v0}, Lׅ/g21;->с()Lcom/maxmpz/widget/MsgBus;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget v2, v2, Lׅ/ko0;->В:I

    .line 105
    .line 106
    iget v3, p0, Lׅ/oo0;->L:I

    .line 107
    .line 108
    add-int/2addr v3, v2

    .line 109
    const/4 v5, 0x0

    .line 110
    const v2, 0x7f0d00d3

    .line 111
    .line 112
    .line 113
    const/4 v4, 0x1

    .line 114
    move-object v1, p0

    .line 115
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    const/4 v6, 0x1

    .line 119
    const/4 v7, 0x1

    .line 120
    const/4 v3, 0x1

    .line 121
    const/4 v4, 0x0

    .line 122
    const/4 v5, 0x1

    .line 123
    move v2, p1

    .line 124
    invoke-virtual/range {v1 .. v7}, Lׅ/oo0;->W0(IZZZZZ)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_5

    .line 129
    .line 130
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 131
    .line 132
    return-object v0

    .line 133
    :cond_4
    const-string v0, "lyricsPageState"

    .line 134
    .line 135
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw v8

    .line 139
    :cond_5
    return-object v8
.end method

.method public final f(Z[J)Lcom/maxmpz/audioplayer/rest/library/UriAndIds;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/oo0;->V0()Lׅ/ii1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p2, p1}, Lׅ/sd;->g(Lׅ/ii1;[JZ)Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final g0()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/oo0;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->Р:Lׅ/ez0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/ez0;->В()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lׅ/sd;->Р:Lׅ/ez0;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lׅ/oo0;->q:Z

    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final h0(Lׅ/ez0;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/oo0;->M:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/oo0;->T:Lׅ/no0;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0, p1, p2}, Lׅ/sd;->h0(Lׅ/ez0;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final i()I
    .locals 1

    .line 1
    const v0, 0x7f0d0628

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final i0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oo0;->M:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lׅ/oo0;->R:Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget v1, Lׅ/u62;->B:I

    .line 12
    .line 13
    invoke-interface {v0}, Lׅ/t62;->M0()Lׅ/u62;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const v2, 0x7f040064

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v0, v2}, Lׅ/u62;->А(Landroid/view/View;I)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-super {p0}, Lׅ/sd;->i0()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final l()Landroid/net/Uri;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final l0(ILjava/lang/Object;)V
    .locals 0

    .line 1
    instance-of p2, p2, Lׅ/yg1;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    and-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/ik0;->A()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const-string p1, "lyricsPageState"

    .line 21
    .line 22
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    throw p1

    .line 27
    :cond_1
    invoke-super {p0}, Lׅ/sd;->k0()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final m([I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f04008b

    .line 3
    .line 4
    .line 5
    aput v1, p1, v0

    .line 6
    .line 7
    sget-object v0, Lׅ/q20;->с:Lׅ/pt1;

    .line 8
    .line 9
    iget v0, v0, Lׅ/zf0;->А:I

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const v0, 0x7f0d0299

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const v0, 0x7f0d013c

    .line 18
    .line 19
    .line 20
    :goto_0
    const/4 v1, 0x1

    .line 21
    aput v0, p1, v1

    .line 22
    .line 23
    return v1
.end method

.method public final m0(JILׅ/sd;Z)I
    .locals 0

    .line 1
    instance-of p1, p4, Lׅ/С;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-static {p1}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    check-cast p4, Lׅ/С;

    .line 14
    .line 15
    iget-object p3, p4, Lׅ/sd;->C:Lׅ/m22;

    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p3}, Lׅ/m22;->X()J

    .line 20
    .line 21
    .line 22
    move-result-wide p3

    .line 23
    cmp-long p5, p3, p1

    .line 24
    .line 25
    if-nez p5, :cond_0

    .line 26
    .line 27
    const/4 p1, -0x2

    .line 28
    return p1

    .line 29
    :cond_0
    const/16 p1, -0x44d

    .line 30
    .line 31
    return p1
.end method

.method public final o()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final o0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/jo0;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/k0;->O:Lׅ/xk;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 10
    .line 11
    check-cast v0, Lׅ/fo0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget v0, v0, Lׅ/fo0;->h:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    const/4 v1, 0x1

    .line 20
    if-le v0, v1, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-super {p0}, Lׅ/pd;->o0()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 3

    .line 1
    const p1, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    const/16 p4, 0x1f

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-ne p2, p1, :cond_0

    .line 8
    .line 9
    invoke-static {p0, v0, v0, v0, p4}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const p1, 0x7f0d0097

    .line 14
    .line 15
    .line 16
    if-ne p2, p1, :cond_1

    .line 17
    .line 18
    const/16 p1, 0x1d

    .line 19
    .line 20
    invoke-static {p0, v0, p3, v0, p1}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    const p1, 0x7f0d0098

    .line 25
    .line 26
    .line 27
    if-ne p2, p1, :cond_2

    .line 28
    .line 29
    invoke-static {p0, v0, v0, v0, p4}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    const p1, 0x7f0d0096

    .line 34
    .line 35
    .line 36
    if-ne p2, p1, :cond_3

    .line 37
    .line 38
    invoke-static {p0, v0, v0, v0, p4}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    const p1, 0x7f0d0099

    .line 43
    .line 44
    .line 45
    const/4 v1, 0x7

    .line 46
    if-ne p2, p1, :cond_4

    .line 47
    .line 48
    invoke-static {p0, v0, v0, v0, v1}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_4
    const p1, 0x7f0d0186

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lׅ/oo0;->F:Landroid/app/Activity;

    .line 56
    .line 57
    if-ne p2, p1, :cond_5

    .line 58
    .line 59
    if-ne p5, v2, :cond_a

    .line 60
    .line 61
    invoke-static {p0, v0, v0, v0, p4}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_5
    const p1, 0x7f0d0188

    .line 66
    .line 67
    .line 68
    if-eq p2, p1, :cond_9

    .line 69
    .line 70
    const p1, 0x7f0d0189

    .line 71
    .line 72
    .line 73
    if-ne p2, p1, :cond_6

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_6
    const p1, 0x7f0d00ed

    .line 77
    .line 78
    .line 79
    if-ne p2, p1, :cond_7

    .line 80
    .line 81
    invoke-virtual {p0}, Lׅ/oo0;->Z0()V

    .line 82
    .line 83
    .line 84
    const/4 p1, 0x1

    .line 85
    iput-boolean p1, p0, Lׅ/oo0;->I:Z

    .line 86
    .line 87
    return-void

    .line 88
    :cond_7
    const p1, 0x7f0d00ee

    .line 89
    .line 90
    .line 91
    if-ne p2, p1, :cond_8

    .line 92
    .line 93
    iget-boolean p1, p0, Lׅ/oo0;->I:Z

    .line 94
    .line 95
    if-eqz p1, :cond_a

    .line 96
    .line 97
    const/4 p1, 0x6

    .line 98
    invoke-static {p0, p3, v0, v0, p1}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_8
    const p1, 0x7f0d00ef

    .line 103
    .line 104
    .line 105
    if-ne p2, p1, :cond_a

    .line 106
    .line 107
    iget-boolean p1, p0, Lׅ/oo0;->I:Z

    .line 108
    .line 109
    if-eqz p1, :cond_a

    .line 110
    .line 111
    iput-boolean v0, p0, Lׅ/oo0;->I:Z

    .line 112
    .line 113
    invoke-static {p0, v0, v0, v0, v1}, Lׅ/oo0;->a1(Lׅ/oo0;IIZI)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_9
    :goto_0
    if-ne p5, v2, :cond_a

    .line 118
    .line 119
    invoke-virtual {p0}, Lׅ/oo0;->Z0()V

    .line 120
    .line 121
    .line 122
    :cond_a
    return-void
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/oo0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/oo0;-><init>(Lׅ/oo0;IZ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final p0(Lׅ/ii1;)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lׅ/oo0;->N:J

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lׅ/oo0;->Q:Lׅ/ii1;

    .line 7
    .line 8
    invoke-super {p0, p1}, Lׅ/pd;->p0(Lׅ/ii1;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final r()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/oo0;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public final r0(Lׅ/a61;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget p1, p0, Lׅ/oo0;->n:I

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public final s()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final s0(Lׅ/m22;Z)V
    .locals 8

    .line 1
    iget-object p2, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lׅ/m22;->X()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-wide v2, v0

    .line 15
    :goto_0
    invoke-virtual {p0}, Lׅ/oo0;->U0()J

    .line 16
    .line 17
    .line 18
    move-result-wide v4

    .line 19
    const/4 v6, 0x1

    .line 20
    cmp-long v7, v2, v4

    .line 21
    .line 22
    if-nez v7, :cond_2

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lׅ/m22;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    iget v2, p1, Lׅ/m22;->e:I

    .line 33
    .line 34
    invoke-static {v2}, Lׅ/ww0;->k(I)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    iget p2, p2, Lׅ/m22;->e:I

    .line 43
    .line 44
    invoke-static {p2}, Lׅ/ww0;->k(I)Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-ne p2, v6, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    return-void

    .line 52
    :cond_2
    :goto_1
    iput-boolean v6, p0, Lׅ/oo0;->v:Z

    .line 53
    .line 54
    iget-boolean p2, p0, Lׅ/sd;->a:Z

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    if-eqz p2, :cond_3

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    invoke-virtual {p1}, Lׅ/m22;->х()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    :cond_3
    iput v2, p0, Lׅ/oo0;->s:I

    .line 66
    .line 67
    iget-object p2, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 68
    .line 69
    invoke-virtual {p2}, Lׅ/bf1;->getLyrics()Lׅ/yg1;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    invoke-virtual {p1}, Lׅ/m22;->X()J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    :cond_4
    const/4 v2, -0x1

    .line 80
    invoke-virtual {p2, v2, v0, v1}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    if-eqz p1, :cond_5

    .line 85
    .line 86
    iget-object p1, p1, Lׅ/m22;->j:Landroid/net/Uri;

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const-string v0, "entity"

    .line 93
    .line 94
    invoke-virtual {p2, v0, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 95
    .line 96
    .line 97
    :cond_5
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    new-instance p2, Lׅ/ii1;

    .line 102
    .line 103
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 104
    .line 105
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 106
    .line 107
    invoke-direct {p2, v0, p1}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, p2}, Lׅ/oo0;->p0(Lׅ/ii1;)V

    .line 111
    .line 112
    .line 113
    iget-boolean p1, p0, Lׅ/sd;->a:Z

    .line 114
    .line 115
    if-eqz p1, :cond_6

    .line 116
    .line 117
    invoke-super {p0}, Lׅ/sd;->k0()V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_6
    iput-boolean v6, p0, Lׅ/sd;->y:Z

    .line 122
    .line 123
    return-void
.end method

.method public final u0(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast v0, Lׅ/go0;

    .line 6
    .line 7
    iget v0, v0, Lׅ/a61;->x:I

    .line 8
    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Lׅ/pd;->u0(I)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public final x()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/oo0;->U0()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final y(Lׅ/s51;Landroid/view/View;)Z
    .locals 11

    .line 1
    const-string p1, "package:"

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const v0, 0x7f0d01fd

    .line 8
    .line 9
    .line 10
    if-ne p2, v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/oo0;->U0()J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    cmp-long v2, p1, v0

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 23
    .line 24
    invoke-interface {p1}, Lׅ/g21;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const p2, 0x7f0d0037

    .line 29
    .line 30
    .line 31
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0}, Lׅ/oo0;->V0()Lׅ/ii1;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v5, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 40
    .line 41
    const v2, 0x7f0d0060

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    const/4 v4, 0x0

    .line 46
    move-object v1, p0

    .line 47
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_0
    move-object v1, p0

    .line 53
    goto/16 :goto_2

    .line 54
    .line 55
    :cond_1
    move-object v1, p0

    .line 56
    const v0, 0x7f0d0630

    .line 57
    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    if-ne p2, v0, :cond_6

    .line 61
    .line 62
    iget-object p2, v1, Lׅ/sd;->О:Lׅ/kl0;

    .line 63
    .line 64
    check-cast p2, Lׅ/fo0;

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    if-eqz p2, :cond_2

    .line 68
    .line 69
    invoke-virtual {p2}, Lׅ/fo0;->x()Lׅ/yn0;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    iget-object v3, v3, Lׅ/yn0;->x:Lׅ/yo0;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    move-object v3, v0

    .line 79
    :goto_0
    instance-of v4, v3, Lׅ/wo0;

    .line 80
    .line 81
    if-eqz v4, :cond_5

    .line 82
    .line 83
    check-cast v3, Lׅ/wo0;

    .line 84
    .line 85
    iget-object v3, v3, Lׅ/wo0;->В:Ljava/lang/String;

    .line 86
    .line 87
    if-eqz v3, :cond_5

    .line 88
    .line 89
    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_3

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    iget-object v4, v1, Lׅ/sd;->A:Landroid/content/Context;

    .line 97
    .line 98
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    :try_start_0
    new-instance v6, Landroid/content/Intent;

    .line 103
    .line 104
    const-string v7, "com.maxmpz.audioplayer.ACTION_LYRICS_LINK"

    .line 105
    .line 106
    invoke-direct {v6, v7}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5, v6, v2}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    if-eqz v5, :cond_4

    .line 117
    .line 118
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-nez v5, :cond_4

    .line 123
    .line 124
    iget-object p1, v1, Lׅ/sd;->C:Lׅ/m22;

    .line 125
    .line 126
    if-eqz p1, :cond_5

    .line 127
    .line 128
    invoke-virtual {p1}, Lׅ/m22;->X()J

    .line 129
    .line 130
    .line 131
    move-result-wide v7

    .line 132
    iget-wide v9, p2, Lׅ/fo0;->c:J

    .line 133
    .line 134
    cmp-long p2, v7, v9

    .line 135
    .line 136
    if-nez p2, :cond_5

    .line 137
    .line 138
    new-instance p2, Landroid/os/Bundle;

    .line 139
    .line 140
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 141
    .line 142
    .line 143
    sget-boolean v5, Lׅ/u10;->t:Z

    .line 144
    .line 145
    invoke-static {p1, v0, p2, v2}, Lׅ/vp0;->e(Lׅ/m22;Ljava/lang/String;Landroid/os/Bundle;I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6, p2}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v4, v6}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :catchall_0
    move-exception v0

    .line 156
    move-object p1, v0

    .line 157
    goto :goto_1

    .line 158
    :cond_4
    new-instance p2, Landroid/content/Intent;

    .line 159
    .line 160
    const-string v0, "android.settings.APPLICATION_DETAILS_SETTINGS"

    .line 161
    .line 162
    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p2, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :goto_1
    const-string p2, "pak="

    .line 181
    .line 182
    invoke-virtual {p2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    const-string v0, "LyricsPage"

    .line 187
    .line 188
    invoke-static {v0, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 189
    .line 190
    .line 191
    :cond_5
    :goto_2
    const/4 p1, 0x1

    .line 192
    return p1

    .line 193
    :cond_6
    return v2
.end method

.method public final А()Landroid/net/Uri;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/m22;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/m22;->X()J

    .line 12
    .line 13
    .line 14
    move-result-wide v1

    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    cmp-long v5, v1, v3

    .line 18
    .line 19
    if-eqz v5, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 22
    .line 23
    check-cast v1, Lׅ/fo0;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/m22;->X()J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    iget-wide v4, v1, Lׅ/fo0;->c:J

    .line 32
    .line 33
    cmp-long v1, v2, v4

    .line 34
    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v0, v1}, Lׅ/m22;->В(Z)Landroid/net/Uri$Builder;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_0
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public final К(Lׅ/pd;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.LyricsPage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lׅ/oo0;

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/oo0;->l:Lׅ/ik0;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iput-object p1, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string p1, "lyricsPageState"

    .line 16
    .line 17
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    throw p1
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 7

    .line 1
    new-instance v0, Lׅ/fo0;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 4
    .line 5
    iget-object v1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/oo0;->U0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-object p1, p0, Lׅ/oo0;->R:Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/sd;->P:Lׅ/md;

    .line 16
    .line 17
    check-cast p1, Lׅ/go0;

    .line 18
    .line 19
    iget-object v4, p1, Lׅ/c4;->y:Lׅ/u62;

    .line 20
    .line 21
    const v5, 0x7f040064

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, v5}, Lׅ/u62;->B(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    if-nez v6, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1, v5}, Lׅ/c4;->о(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    invoke-virtual {v4, v6}, Lׅ/u62;->В(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    const-string p1, "null cannot be cast to non-null type com.maxmpz.widget.player.list.LyricsItemView"

    .line 38
    .line 39
    invoke-static {v6, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    move-object p1, v6

    .line 43
    check-cast p1, Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget v4, v4, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 58
    .line 59
    iput v4, p1, Lcom/maxmpz/widget/player/list/LyricsItemView;->F:I

    .line 60
    .line 61
    iput-object p1, p0, Lׅ/oo0;->R:Lcom/maxmpz/widget/player/list/LyricsItemView;

    .line 62
    .line 63
    :cond_1
    move-object v4, p1

    .line 64
    iget-boolean v5, p0, Lׅ/oo0;->v:Z

    .line 65
    .line 66
    invoke-direct/range {v0 .. v5}, Lׅ/fo0;-><init>(Landroid/net/Uri;JLcom/maxmpz/widget/player/list/LyricsItemView;Z)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lׅ/oo0;->V0()Lׅ/ii1;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 74
    .line 75
    iput-object p1, v0, Lׅ/kl0;->К:Landroid/net/Uri;

    .line 76
    .line 77
    invoke-virtual {p0}, Lׅ/oo0;->V0()Lׅ/ii1;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 82
    .line 83
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestFilesBaseBase"

    .line 84
    .line 85
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    check-cast p1, Lׅ/je1;

    .line 89
    .line 90
    invoke-static {p1}, Lׅ/uy1;->A(Lׅ/je1;)[Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    const/4 v1, 0x6

    .line 95
    iput v1, v0, Lׅ/qd;->о:I

    .line 96
    .line 97
    iput v1, v0, Lׅ/qd;->o:I

    .line 98
    .line 99
    invoke-virtual {p0}, Lׅ/sd;->с()Lׅ/rg1;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Lׅ/yg1;

    .line 104
    .line 105
    const-string v2, "folder_files._id"

    .line 106
    .line 107
    aput-object v2, p1, v1

    .line 108
    .line 109
    iput-object p1, v0, Lׅ/kl0;->K:[Ljava/lang/String;

    .line 110
    .line 111
    return-object v0
.end method

.method public final Р(Lׅ/yq;Lׅ/e10;)Lׅ/r8;
    .locals 4

    .line 1
    iget-object v0, p1, Lׅ/yq;->А:Lׅ/e10;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 4
    .line 5
    iget-object p2, p2, Lׅ/e10;->В:Lׅ/gd;

    .line 6
    .line 7
    iget-boolean v1, p0, Lׅ/oo0;->v:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Lׅ/eo0;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Lׅ/nc;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/e10;->В()Lׅ/d10;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iput-object v2, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 21
    .line 22
    new-instance v2, Lׅ/r8;

    .line 23
    .line 24
    const/4 v3, 0x3

    .line 25
    invoke-direct {v2, v3, p0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p2}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Lׅ/do0;

    .line 35
    .line 36
    invoke-direct {v1, p1}, Lׅ/nc;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Lׅ/e10;->А()Lׅ/hd;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 46
    .line 47
    .line 48
    new-instance p1, Lׅ/r8;

    .line 49
    .line 50
    const/4 v0, 0x3

    .line 51
    invoke-direct {p1, v0, p0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, p1}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 58
    .line 59
    .line 60
    return-object p1

    .line 61
    :cond_0
    new-instance v1, Lׅ/eo0;

    .line 62
    .line 63
    invoke-direct {v1, p1}, Lׅ/nc;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Lׅ/e10;->В()Lׅ/d10;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    iput-object v2, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 71
    .line 72
    new-instance v2, Lׅ/do0;

    .line 73
    .line 74
    invoke-direct {v2, p1}, Lׅ/nc;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Lׅ/e10;->А()Lׅ/hd;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, v2, Lׅ/ez0;->X:Lׅ/a10;

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 84
    .line 85
    .line 86
    new-instance p1, Lׅ/r8;

    .line 87
    .line 88
    const/4 v0, 0x3

    .line 89
    invoke-direct {p1, v0, p0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, p1}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, p2}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 96
    .line 97
    .line 98
    return-object p1
.end method

.method public final С()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final bridge synthetic р(Ljava/lang/Object;)Lׅ/x61;
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/oo0;->B0(Lׅ/nk0;)Lׅ/z12;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final у()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/ik0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lׅ/ik0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iput-boolean v1, v0, Lׅ/ik0;->B:Z

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, v0, Lׅ/ik0;->A:I

    .line 11
    .line 12
    sget-object v1, Lׅ/po0;->О:Lׅ/po0;

    .line 13
    .line 14
    iput-object v1, v0, Lׅ/ik0;->Х:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object v0, p0, Lׅ/oo0;->l:Lׅ/ik0;

    .line 17
    .line 18
    invoke-super {p0}, Lׅ/pd;->у()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
