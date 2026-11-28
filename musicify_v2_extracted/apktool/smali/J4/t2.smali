.class public final synthetic LJ4/t2;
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
    iput p2, p0, LJ4/t2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/t2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/t2;->c:Ljava/lang/Object;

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
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, LJ4/t2;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v3, v0, LJ4/t2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget v0, v0, LJ4/t2;->a:I

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;

    .line 14
    .line 15
    iget-object v0, v3, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$u;->z:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 18
    .line 19
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Lcom/apple/android/music/player/i1;->H(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_0
    sget v0, LJ4/k3;->k:I

    .line 26
    .line 27
    check-cast v3, LJ4/k3;

    .line 28
    .line 29
    invoke-virtual {v3}, LJ4/k3;->c()LJ4/o2;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v0, v5, LJ4/o2;->h:Ljava/util/HashMap;

    .line 34
    .line 35
    move-object v8, v2

    .line 36
    check-cast v8, LJ4/q2;

    .line 37
    .line 38
    invoke-virtual {v0, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    iget-object v10, v8, LJ4/q2;->a:LJ4/G2;

    .line 43
    .line 44
    if-eqz v2, :cond_0

    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_0
    new-instance v15, LJ4/o2$b;

    .line 49
    .line 50
    iget-object v12, v5, LJ4/o2;->a:LJ4/k3;

    .line 51
    .line 52
    invoke-direct {v15, v5, v12, v8}, LJ4/o2$b;-><init>(LJ4/o2;LJ4/k3;LJ4/q2;)V

    .line 53
    .line 54
    .line 55
    new-instance v2, Landroid/os/Bundle;

    .line 56
    .line 57
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "androidx.media3.session.MediaNotificationManager"

    .line 61
    .line 62
    invoke-virtual {v2, v4, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 63
    .line 64
    .line 65
    iget-object v13, v10, LJ4/G2;->j:LJ4/w4;

    .line 66
    .line 67
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v4, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 74
    .line 75
    sget v4, LC3/d0;->a:I

    .line 76
    .line 77
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-eqz v4, :cond_1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 85
    .line 86
    .line 87
    :goto_0
    new-instance v14, Landroid/os/Bundle;

    .line 88
    .line 89
    invoke-direct {v14, v2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 90
    .line 91
    .line 92
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    new-instance v6, LJ4/D;

    .line 100
    .line 101
    invoke-direct {v6, v2}, LJ4/D;-><init>(Landroid/os/Looper;)V

    .line 102
    .line 103
    .line 104
    iget-object v4, v13, LJ4/w4;->a:LJ4/w4$a;

    .line 105
    .line 106
    invoke-interface {v4}, LJ4/w4$a;->B()Z

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    if-eqz v4, :cond_2

    .line 111
    .line 112
    new-instance v4, LJ4/e;

    .line 113
    .line 114
    new-instance v7, LF3/j$a;

    .line 115
    .line 116
    invoke-direct {v7, v12}, LF3/j$a;-><init>(Landroid/content/Context;)V

    .line 117
    .line 118
    .line 119
    new-instance v9, LF3/j;

    .line 120
    .line 121
    invoke-direct {v9, v7}, LF3/j;-><init>(LF3/j$a;)V

    .line 122
    .line 123
    .line 124
    invoke-direct {v4, v9}, LJ4/e;-><init>(LC3/g;)V

    .line 125
    .line 126
    .line 127
    :goto_1
    move-object/from16 v18, v4

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_2
    const/4 v4, 0x0

    .line 131
    goto :goto_1

    .line 132
    :goto_2
    new-instance v11, LJ4/B;

    .line 133
    .line 134
    move-object/from16 v16, v2

    .line 135
    .line 136
    move-object/from16 v17, v6

    .line 137
    .line 138
    invoke-direct/range {v11 .. v18}, LJ4/B;-><init>(Landroid/content/Context;LJ4/w4;Landroid/os/Bundle;LJ4/B$a;Landroid/os/Looper;LJ4/D;LJ4/e;)V

    .line 139
    .line 140
    .line 141
    new-instance v4, Landroid/os/Handler;

    .line 142
    .line 143
    invoke-direct {v4, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 144
    .line 145
    .line 146
    new-instance v2, LC3/e;

    .line 147
    .line 148
    invoke-direct {v2, v6, v1, v11}, LC3/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-static {v4, v2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 152
    .line 153
    .line 154
    new-instance v1, LJ4/o2$a;

    .line 155
    .line 156
    invoke-direct {v1, v6}, LJ4/o2$a;-><init>(LJ4/D;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v8, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    new-instance v4, LJ4/h2;

    .line 163
    .line 164
    const/4 v9, 0x0

    .line 165
    move-object v7, v15

    .line 166
    invoke-direct/range {v4 .. v9}, LJ4/h2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 167
    .line 168
    .line 169
    iget-object v0, v5, LJ4/o2;->e:LJ4/e2;

    .line 170
    .line 171
    invoke-virtual {v6, v4, v0}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 172
    .line 173
    .line 174
    :goto_3
    new-instance v0, LJ4/k3$a;

    .line 175
    .line 176
    invoke-direct {v0, v3}, LJ4/k3$a;-><init>(LJ4/k3;)V

    .line 177
    .line 178
    .line 179
    iput-object v0, v10, LJ4/G2;->w:LJ4/k3$a;

    .line 180
    .line 181
    return-void

    .line 182
    :pswitch_1
    check-cast v3, LJ4/G2;

    .line 183
    .line 184
    iget-object v0, v3, LJ4/G2;->g:LJ4/i4;

    .line 185
    .line 186
    const/high16 v1, -0x80000000

    .line 187
    .line 188
    check-cast v2, LJ4/q2$e;

    .line 189
    .line 190
    invoke-virtual {v0, v2, v1}, LJ4/i4;->N3(LJ4/q2$e;I)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    nop

    .line 195
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
