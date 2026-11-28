.class public final synthetic LI3/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI3/y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LI3/y;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LI3/y;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 11
    .line 12
    invoke-static {v2}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;->f(Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast v2, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 17
    .line 18
    iget-object p0, v2, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->w0:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$onCreateView$3;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget-object v2, v2, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->t0:Lea/a;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    iget v2, v2, Lea/a;->n:I

    .line 27
    .line 28
    add-int/2addr v2, v1

    .line 29
    invoke-virtual {p0, v2, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string p0, "adapter"

    .line 34
    .line 35
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    throw p0

    .line 40
    :cond_1
    :goto_0
    return-void

    .line 41
    :pswitch_1
    sget p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 42
    .line 43
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    .line 45
    check-cast v2, LCk/I;

    .line 46
    .line 47
    invoke-virtual {v2, p0}, LCk/I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_2
    check-cast v2, LX3/k;

    .line 52
    .line 53
    iget p0, v2, LX3/k;->o:I

    .line 54
    .line 55
    sub-int/2addr p0, v1

    .line 56
    iput p0, v2, LX3/k;->o:I

    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_3
    check-cast v2, Landroidx/media3/exoplayer/c;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    sget p0, LC3/d0;->a:I

    .line 65
    .line 66
    iget-object p0, v2, Landroidx/media3/exoplayer/c;->e:Landroid/content/Context;

    .line 67
    .line 68
    invoke-static {p0}, LA3/j;->a(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, Landroid/media/AudioManager;->generateAudioSessionId()I

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    const/4 v3, -0x1

    .line 77
    if-eq p0, v3, :cond_2

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move p0, v0

    .line 81
    :goto_1
    iget-object v3, v2, Landroidx/media3/exoplayer/c;->C:LC3/f;

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    iget-object v5, v3, LC3/f;->b:LC3/t;

    .line 91
    .line 92
    invoke-interface {v5}, LC3/t;->getLooper()Landroid/os/Looper;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    if-ne v4, v5, :cond_3

    .line 97
    .line 98
    iget-object v4, v3, LC3/f;->d:Ljava/lang/Object;

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_3
    iget-object v5, v3, LC3/f;->a:LC3/t;

    .line 102
    .line 103
    invoke-interface {v5}, LC3/t;->getLooper()Landroid/os/Looper;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    if-ne v4, v5, :cond_4

    .line 108
    .line 109
    move v4, v1

    .line 110
    goto :goto_2

    .line 111
    :cond_4
    move v4, v0

    .line 112
    :goto_2
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 113
    .line 114
    .line 115
    iget-object v4, v3, LC3/f;->e:Ljava/lang/Object;

    .line 116
    .line 117
    :goto_3
    check-cast v4, Ljava/lang/Integer;

    .line 118
    .line 119
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-eq v4, p0, :cond_6

    .line 124
    .line 125
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    iput-object v4, v3, LC3/f;->e:Ljava/lang/Object;

    .line 130
    .line 131
    new-instance v5, LC3/c;

    .line 132
    .line 133
    invoke-direct {v5, v3, v0, v4}, LC3/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-object v0, v3, LC3/f;->b:LC3/t;

    .line 137
    .line 138
    invoke-interface {v0}, LC3/t;->getLooper()Landroid/os/Looper;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v3}, Ljava/lang/Thread;->isAlive()Z

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    if-nez v3, :cond_5

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_5
    invoke-interface {v0, v5}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 154
    .line 155
    .line 156
    :goto_4
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    const/16 v3, 0xa

    .line 161
    .line 162
    invoke-virtual {v2, v1, v3, v0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    const/4 v0, 0x2

    .line 170
    invoke-virtual {v2, v0, v3, p0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_6
    return-void

    .line 174
    nop

    .line 175
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
