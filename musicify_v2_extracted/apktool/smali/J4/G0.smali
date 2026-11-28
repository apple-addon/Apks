.class public final synthetic LJ4/G0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/z1$a;
.implements LJ4/G2$e;
.implements LJ4/i4$b;
.implements Lcom/airbnb/epoxy/i0;
.implements LDh/e;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/G0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LJ4/n4;LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LC3/o;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, LJ4/G0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/shows/ShowsViewModel;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->b(Lcom/apple/android/music/shows/ShowsViewModel;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 17
    .line 18
    iget-object p0, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lcom/apple/android/music/settings/fragment/e;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, p1, v1}, LKa/c;->t(Lcom/apple/android/medialibrary/results/l;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->u1()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public c(LJ4/q2$d;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-interface {p1, p2, p0}, LJ4/q2$d;->f(ILandroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f(LJ4/e1;)V
    .locals 14

    .line 1
    iget-object p0, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/m;

    .line 4
    .line 5
    iget-object v0, p1, LJ4/e1;->D:LJ4/r;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string p0, "Cannot be notified about the connection result many times. Probably a bug or malicious app."

    .line 10
    .line 11
    invoke-static {p0}, LC3/x;->d(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, LJ4/B;->release()V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, LJ4/m;->c:LJ4/r;

    .line 24
    .line 25
    iput-object v0, p1, LJ4/e1;->D:LJ4/r;

    .line 26
    .line 27
    iget-object v1, p0, LJ4/m;->j:LJ4/m4;

    .line 28
    .line 29
    iput-object v1, p1, LJ4/e1;->q:LJ4/m4;

    .line 30
    .line 31
    iget-object v1, p0, LJ4/m;->d:Landroid/app/PendingIntent;

    .line 32
    .line 33
    iput-object v1, p1, LJ4/e1;->r:Landroid/app/PendingIntent;

    .line 34
    .line 35
    iget-object v1, p0, LJ4/m;->e:LJ4/s4;

    .line 36
    .line 37
    iput-object v1, p1, LJ4/e1;->w:LJ4/s4;

    .line 38
    .line 39
    iget-object v1, p0, LJ4/m;->f:Lz3/F$a;

    .line 40
    .line 41
    iput-object v1, p1, LJ4/e1;->x:Lz3/F$a;

    .line 42
    .line 43
    iget-object v2, p0, LJ4/m;->g:Lz3/F$a;

    .line 44
    .line 45
    iput-object v2, p1, LJ4/e1;->y:Lz3/F$a;

    .line 46
    .line 47
    invoke-virtual {p1, v1, v2}, LJ4/e1;->e(Lz3/F$a;Lz3/F$a;)Lz3/F$a;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iput-object v1, p1, LJ4/e1;->z:Lz3/F$a;

    .line 52
    .line 53
    iget-object v2, p0, LJ4/m;->k:LUf/E;

    .line 54
    .line 55
    iput-object v2, p1, LJ4/e1;->s:LUf/E;

    .line 56
    .line 57
    iget-object v3, p0, LJ4/m;->l:LUf/E;

    .line 58
    .line 59
    iput-object v3, p1, LJ4/e1;->t:LUf/E;

    .line 60
    .line 61
    iget-object v4, p1, LJ4/e1;->w:LJ4/s4;

    .line 62
    .line 63
    iget-object v5, p0, LJ4/m;->i:Landroid/os/Bundle;

    .line 64
    .line 65
    invoke-static {v3, v2, v4, v1, v5}, LJ4/e1;->L0(Ljava/util/List;Ljava/util/List;LJ4/s4;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    iput-object v6, p1, LJ4/e1;->u:LUf/l0;

    .line 70
    .line 71
    iget-object v7, p1, LJ4/e1;->s:LUf/E;

    .line 72
    .line 73
    iget-object v9, p1, LJ4/e1;->w:LJ4/s4;

    .line 74
    .line 75
    iget-object v10, p1, LJ4/e1;->z:Lz3/F$a;

    .line 76
    .line 77
    iget v11, p0, LJ4/m;->b:I

    .line 78
    .line 79
    iget-object v8, p0, LJ4/m;->i:Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-static/range {v6 .. v11}, LJ4/e1;->K0(LUf/l0;Ljava/util/List;Landroid/os/Bundle;LJ4/s4;Lz3/F$a;I)LUf/l0;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iput-object v1, p1, LJ4/e1;->v:LUf/l0;

    .line 86
    .line 87
    new-instance v1, LUf/G$a;

    .line 88
    .line 89
    const/4 v2, 0x4

    .line 90
    invoke-direct {v1, v2}, LUf/G$a;-><init>(I)V

    .line 91
    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    move v3, v2

    .line 95
    :goto_0
    iget-object v4, p0, LJ4/m;->n:LUf/l0;

    .line 96
    .line 97
    iget v6, v4, LUf/l0;->d:I

    .line 98
    .line 99
    if-ge v3, v6, :cond_2

    .line 100
    .line 101
    invoke-virtual {v4, v3}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    check-cast v4, LJ4/f;

    .line 106
    .line 107
    iget-object v6, v4, LJ4/f;->a:LJ4/r4;

    .line 108
    .line 109
    if-eqz v6, :cond_1

    .line 110
    .line 111
    iget v7, v6, LJ4/r4;->a:I

    .line 112
    .line 113
    if-nez v7, :cond_1

    .line 114
    .line 115
    iget-object v6, v6, LJ4/r4;->b:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v1, v6, v4}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 118
    .line 119
    .line 120
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_2
    const/4 v3, 0x1

    .line 124
    invoke-virtual {v1, v3}, LUf/G$a;->a(Z)LUf/m0;

    .line 125
    .line 126
    .line 127
    iget-object v1, p1, LJ4/e1;->e:LJ4/w4;

    .line 128
    .line 129
    iget-object v3, p0, LJ4/m;->m:Landroid/media/session/MediaSession$Token;

    .line 130
    .line 131
    if-nez v3, :cond_3

    .line 132
    .line 133
    iget-object v3, v1, LJ4/w4;->a:LJ4/w4$a;

    .line 134
    .line 135
    invoke-interface {v3}, LJ4/w4$a;->C()Landroid/media/session/MediaSession$Token;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    :cond_3
    move-object v13, v3

    .line 140
    if-eqz v13, :cond_4

    .line 141
    .line 142
    new-instance v3, Landroid/media/session/MediaController;

    .line 143
    .line 144
    iget-object v4, p1, LJ4/e1;->d:Landroid/content/Context;

    .line 145
    .line 146
    invoke-direct {v3, v4, v13}, Landroid/media/session/MediaController;-><init>(Landroid/content/Context;Landroid/media/session/MediaSession$Token;)V

    .line 147
    .line 148
    .line 149
    iput-object v3, p1, LJ4/e1;->E:Landroid/media/session/MediaController;

    .line 150
    .line 151
    :cond_4
    :try_start_0
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    iget-object v3, p1, LJ4/e1;->g:LJ4/g0;

    .line 156
    .line 157
    invoke-interface {v0, v3, v2}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    .line 159
    .line 160
    new-instance v6, LJ4/w4;

    .line 161
    .line 162
    iget-object v0, v1, LJ4/w4;->a:LJ4/w4$a;

    .line 163
    .line 164
    invoke-interface {v0}, LJ4/w4$a;->getUid()I

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    iget-object v0, v1, LJ4/w4;->a:LJ4/w4$a;

    .line 169
    .line 170
    invoke-interface {v0}, LJ4/w4$a;->v()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    iget v8, p0, LJ4/m;->a:I

    .line 175
    .line 176
    iget v9, p0, LJ4/m;->b:I

    .line 177
    .line 178
    iget-object v11, p0, LJ4/m;->c:LJ4/r;

    .line 179
    .line 180
    iget-object v12, p0, LJ4/m;->h:Landroid/os/Bundle;

    .line 181
    .line 182
    invoke-direct/range {v6 .. v13}, LJ4/w4;-><init>(IIILjava/lang/String;LJ4/r;Landroid/os/Bundle;Landroid/media/session/MediaSession$Token;)V

    .line 183
    .line 184
    .line 185
    iput-object v6, p1, LJ4/e1;->n:LJ4/w4;

    .line 186
    .line 187
    iput-object v5, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 188
    .line 189
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    invoke-virtual {p0}, LJ4/B;->m0()V

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :catch_0
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-virtual {p0}, LJ4/B;->release()V

    .line 202
    .line 203
    .line 204
    :goto_1
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/c0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/room/MultiRoomEpoxyController;->a(Lcom/apple/android/music/room/MultiRoomEpoxyController;Lcom/apple/android/music/c0;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-boolean p0, p0, LJ4/m4;->x:Z

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onIsPlayingChanged(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/k1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/G0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->i(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
