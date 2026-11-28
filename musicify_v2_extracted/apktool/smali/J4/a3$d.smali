.class public final LJ4/a3$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/q2$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/a3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field public a:Lz3/y;

.field public b:Ljava/lang/String;

.field public c:Landroid/net/Uri;

.field public d:J

.field public final synthetic e:LJ4/a3;


# direct methods
.method public constructor <init>(LJ4/a3;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 5
    .line 6
    sget-object p1, Lz3/y;->L:Lz3/y;

    .line 7
    .line 8
    iput-object p1, p0, LJ4/a3$d;->a:Lz3/y;

    .line 9
    .line 10
    const-string p1, ""

    .line 11
    .line 12
    iput-object p1, p0, LJ4/a3$d;->b:Ljava/lang/String;

    .line 13
    .line 14
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    iput-wide v0, p0, LJ4/a3$d;->d:J

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 0

    .line 1
    return-void
.end method

.method public final a(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "LJ4/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 2
    .line 3
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 4
    .line 5
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final b(ILJ4/u4;ZZI)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 5
    .line 6
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 7
    .line 8
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final e(ILJ4/r4;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-virtual {p3}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p2, LJ4/r4;->c:Landroid/os/Bundle;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    move-object p3, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    new-instance p1, Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p3}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    move-object p3, p1

    .line 27
    :goto_0
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 28
    .line 29
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object p1, p2, LJ4/r4;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-nez p2, :cond_2

    .line 41
    .line 42
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 43
    .line 44
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 45
    .line 46
    invoke-virtual {p0, p1, p3}, Landroid/media/session/MediaSession;->sendSessionEvent(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    const-string p1, "event cannot be null or empty"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0
.end method

.method public final f(ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    const-string p1, "EXO_SPEED"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    invoke-static {p1}, LF3/m;->n(Z)V

    .line 10
    .line 11
    .line 12
    const-string p1, "androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID"

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    xor-int/lit8 p1, p1, 0x1

    .line 19
    .line 20
    invoke-static {p1}, LF3/m;->n(Z)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-direct {p1, p2}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 29
    .line 30
    iput-object p1, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 31
    .line 32
    iget-object p1, p0, LJ4/a3;->w:LUf/E;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    invoke-virtual {p0}, LJ4/a3;->L()V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object p1, p0, LJ4/a3;->u:Landroid/os/Bundle;

    .line 44
    .line 45
    iget-object p2, p0, LJ4/a3;->l:LK4/A;

    .line 46
    .line 47
    iget-object p2, p2, LK4/A;->a:LK4/A$f;

    .line 48
    .line 49
    iget-object p2, p2, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 50
    .line 51
    invoke-virtual {p2, p1}, Landroid/media/session/MediaSession;->setExtras(Landroid/os/Bundle;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 55
    .line 56
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final h(ILz3/F$a;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 5
    .line 6
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 7
    .line 8
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 9
    .line 10
    const/16 p2, 0x14

    .line 11
    .line 12
    invoke-virtual {p1, p2}, LJ4/n4;->h(I)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    const/4 p2, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p2, 0x0

    .line 21
    :goto_0
    iget v0, p0, LJ4/a3;->s:I

    .line 22
    .line 23
    if-eq v0, p2, :cond_1

    .line 24
    .line 25
    iput p2, p0, LJ4/a3;->s:I

    .line 26
    .line 27
    iget-object v0, p0, LJ4/a3;->l:LK4/A;

    .line 28
    .line 29
    iget-object v0, v0, LK4/A;->a:LK4/A$f;

    .line 30
    .line 31
    or-int/lit8 p2, p2, 0x3

    .line 32
    .line 33
    iget-object v0, v0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 34
    .line 35
    invoke-virtual {v0, p2}, Landroid/media/session/MediaSession;->setFlags(I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final l()V
    .locals 15

    .line 1
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/a3;->f:LJ4/G2;

    .line 4
    .line 5
    iget-object v7, v0, LJ4/G2;->t:LJ4/n4;

    .line 6
    .line 7
    invoke-virtual {v7}, LJ4/n4;->Q()Lz3/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Lz3/o;->a:I

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    move-object v9, v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {v7}, LJ4/n4;->L()Lz3/F$a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/16 v1, 0x1a

    .line 23
    .line 24
    const/16 v2, 0x22

    .line 25
    .line 26
    filled-new-array {v1, v2}, [I

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v2, v0, Lz3/F$a;->a:Lz3/q;

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Lz3/q;->a([I)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x0

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    const/16 v1, 0x19

    .line 40
    .line 41
    const/16 v3, 0x21

    .line 42
    .line 43
    filled-new-array {v1, v3}, [I

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v0, v0, Lz3/F$a;->a:Lz3/q;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lz3/q;->a([I)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    const/4 v0, 0x2

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/4 v0, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    move v0, v2

    .line 60
    :goto_0
    new-instance v6, Landroid/os/Handler;

    .line 61
    .line 62
    iget-object v1, v7, Lz3/s;->a:Lz3/F;

    .line 63
    .line 64
    invoke-interface {v1}, Lz3/F;->getApplicationLooper()Landroid/os/Looper;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {v6, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 69
    .line 70
    .line 71
    const/16 v1, 0x17

    .line 72
    .line 73
    invoke-virtual {v7, v1}, LJ4/n4;->h(I)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    invoke-virtual {v7}, LJ4/n4;->J()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    :cond_3
    move v4, v2

    .line 84
    invoke-virtual {v7}, LJ4/n4;->Q()Lz3/o;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    move-object v2, v1

    .line 89
    new-instance v1, LJ4/f3;

    .line 90
    .line 91
    iget v3, v2, Lz3/o;->c:I

    .line 92
    .line 93
    iget-object v5, v2, Lz3/o;->d:Ljava/lang/String;

    .line 94
    .line 95
    move v2, v0

    .line 96
    invoke-direct/range {v1 .. v7}, LJ4/f3;-><init>(IIILjava/lang/String;Landroid/os/Handler;LJ4/n4;)V

    .line 97
    .line 98
    .line 99
    move-object v9, v1

    .line 100
    :goto_1
    iput-object v9, p0, LJ4/a3;->o:LJ4/f3;

    .line 101
    .line 102
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 103
    .line 104
    if-nez v9, :cond_5

    .line 105
    .line 106
    const/16 v0, 0x15

    .line 107
    .line 108
    invoke-virtual {v7, v0}, LJ4/n4;->h(I)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_4

    .line 113
    .line 114
    invoke-virtual {v7}, LJ4/n4;->getAudioAttributes()Lz3/f;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    sget-object v0, Lz3/f;->i:Lz3/f;

    .line 120
    .line 121
    :goto_2
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 122
    .line 123
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 124
    .line 125
    invoke-virtual {v0}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {p0, v0}, Landroid/media/session/MediaSession;->setPlaybackToLocal(Landroid/media/AudioAttributes;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_5
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 134
    .line 135
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    iget-object v0, v9, LK4/F;->e:LK4/E;

    .line 139
    .line 140
    if-nez v0, :cond_6

    .line 141
    .line 142
    new-instance v8, LK4/E;

    .line 143
    .line 144
    iget v12, v9, LK4/F;->d:I

    .line 145
    .line 146
    iget v11, v9, LK4/F;->b:I

    .line 147
    .line 148
    iget-object v13, v9, LK4/F;->c:Ljava/lang/String;

    .line 149
    .line 150
    iget v10, v9, LK4/F;->a:I

    .line 151
    .line 152
    const/4 v14, 0x0

    .line 153
    invoke-direct/range {v8 .. v14}, LK4/E;-><init>(Ljava/lang/Object;IIILjava/lang/String;I)V

    .line 154
    .line 155
    .line 156
    iput-object v8, v9, LK4/F;->e:LK4/E;

    .line 157
    .line 158
    :cond_6
    iget-object v0, v9, LK4/F;->e:LK4/E;

    .line 159
    .line 160
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 161
    .line 162
    invoke-virtual {p0, v0}, Landroid/media/session/MediaSession;->setPlaybackToRemote(Landroid/media/VolumeProvider;)V

    .line 163
    .line 164
    .line 165
    return-void
.end method

.method public final m(Lz3/w;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LJ4/a3$d;->u()V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LJ4/a3;->l:LK4/A;

    .line 12
    .line 13
    iget-object p1, p1, LK4/A;->a:LK4/A$f;

    .line 14
    .line 15
    iget-object p1, p1, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setRatingType(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, LJ4/a3;->l:LK4/A;

    .line 23
    .line 24
    iget-object p1, p1, Lz3/w;->d:Lz3/y;

    .line 25
    .line 26
    iget-object p1, p1, Lz3/y;->i:Lz3/G;

    .line 27
    .line 28
    invoke-static {p1}, LJ4/t;->w(Lz3/G;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget-object v0, v0, LK4/A;->a:LK4/A$f;

    .line 33
    .line 34
    iget-object v0, v0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroid/media/session/MediaSession;->setRatingType(I)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 40
    .line 41
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 42
    .line 43
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final n()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LJ4/a3$d;->u()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final o(ILJ4/n4;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LJ4/n4;->n0()Lz3/M;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LJ4/a3$d;->s(Lz3/M;)V

    .line 6
    .line 7
    .line 8
    const/16 p1, 0x12

    .line 9
    .line 10
    invoke-virtual {p2, p1}, LJ4/n4;->h(I)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, LJ4/n4;->X()Lz3/y;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object p1, Lz3/y;->L:Lz3/y;

    .line 22
    .line 23
    :goto_0
    invoke-virtual {p0, p1}, LJ4/a3$d;->p(Lz3/y;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2}, LJ4/n4;->o0()Lz3/y;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, LJ4/a3$d;->n()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, LJ4/n4;->getShuffleModeEnabled()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, p1}, LJ4/a3$d;->r(Z)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, LJ4/n4;->getRepeatMode()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0, p1}, LJ4/a3$d;->q(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2}, LJ4/n4;->Q()Lz3/o;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, LJ4/a3$d;->l()V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    const/16 v0, 0x14

    .line 58
    .line 59
    invoke-virtual {p2, v0}, LJ4/n4;->h(I)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    const/4 v0, 0x4

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    const/4 v0, 0x0

    .line 68
    :goto_1
    iget v1, p1, LJ4/a3;->s:I

    .line 69
    .line 70
    if-eq v1, v0, :cond_2

    .line 71
    .line 72
    iput v0, p1, LJ4/a3;->s:I

    .line 73
    .line 74
    iget-object p1, p1, LJ4/a3;->l:LK4/A;

    .line 75
    .line 76
    iget-object p1, p1, LK4/A;->a:LK4/A$f;

    .line 77
    .line 78
    or-int/lit8 v0, v0, 0x3

    .line 79
    .line 80
    iget-object p1, p1, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setFlags(I)V

    .line 83
    .line 84
    .line 85
    :cond_2
    invoke-virtual {p2}, LJ4/n4;->m0()Lz3/w;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p0, p1}, LJ4/a3$d;->m(Lz3/w;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public final p(Lz3/y;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 5
    .line 6
    iget-object v0, p0, LJ4/a3;->l:LK4/A;

    .line 7
    .line 8
    iget-object v0, v0, LK4/A;->b:LK4/x;

    .line 9
    .line 10
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 11
    .line 12
    iget-object v0, v0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/media/session/MediaController;->getQueueTitle()Ljava/lang/CharSequence;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object p1, p1, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 19
    .line 20
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, LJ4/a3;->f:LJ4/G2;

    .line 27
    .line 28
    iget-object v0, v0, LJ4/G2;->t:LJ4/n4;

    .line 29
    .line 30
    iget-object v1, p0, LJ4/a3;->y:Lz3/F$a;

    .line 31
    .line 32
    const/16 v2, 0x11

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Lz3/F$a;->a(I)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, LJ4/n4;->L()Lz3/F$a;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0, v2}, Lz3/F$a;->a(I)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 p1, 0x0

    .line 52
    :goto_0
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 53
    .line 54
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 55
    .line 56
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Landroid/media/session/MediaSession;->setQueueTitle(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method

.method public final q(I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 4
    .line 5
    invoke-static {p1}, LJ4/t;->p(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 10
    .line 11
    iget v0, p0, LK4/A$d;->j:I

    .line 12
    .line 13
    if-eq v0, p1, :cond_1

    .line 14
    .line 15
    iput p1, p0, LK4/A$d;->j:I

    .line 16
    .line 17
    iget-object v0, p0, LK4/A$d;->d:Ljava/lang/Object;

    .line 18
    .line 19
    monitor-enter v0

    .line 20
    :try_start_0
    iget-object v1, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/os/RemoteCallbackList;->beginBroadcast()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    add-int/lit8 v1, v1, -0x1

    .line 27
    .line 28
    :goto_0
    if-ltz v1, :cond_0

    .line 29
    .line 30
    iget-object v2, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Landroid/os/RemoteCallbackList;->getBroadcastItem(I)Landroid/os/IInterface;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, LK4/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    :try_start_1
    invoke-interface {v2, p1}, LK4/a;->onRepeatModeChanged(I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_2

    .line 44
    :catch_0
    move-exception v2

    .line 45
    :try_start_2
    const-string v3, "Dead object in setRepeatMode."

    .line 46
    .line 47
    invoke-static {v3, v2}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :goto_1
    add-int/lit8 v1, v1, -0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object p0, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/os/RemoteCallbackList;->finishBroadcast()V

    .line 56
    .line 57
    .line 58
    monitor-exit v0

    .line 59
    goto :goto_3

    .line 60
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    throw p0

    .line 62
    :cond_1
    :goto_3
    return-void
.end method

.method public final r(Z)V
    .locals 4

    .line 1
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 4
    .line 5
    sget-object v0, LJ4/t;->a:LUf/L;

    .line 6
    .line 7
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 8
    .line 9
    iget v0, p0, LK4/A$d;->k:I

    .line 10
    .line 11
    if-eq v0, p1, :cond_1

    .line 12
    .line 13
    iput p1, p0, LK4/A$d;->k:I

    .line 14
    .line 15
    iget-object v0, p0, LK4/A$d;->d:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    iget-object v1, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/os/RemoteCallbackList;->beginBroadcast()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    add-int/lit8 v1, v1, -0x1

    .line 25
    .line 26
    :goto_0
    if-ltz v1, :cond_0

    .line 27
    .line 28
    iget-object v2, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Landroid/os/RemoteCallbackList;->getBroadcastItem(I)Landroid/os/IInterface;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, LK4/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    :try_start_1
    invoke-interface {v2, p1}, LK4/a;->l1(I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    goto :goto_2

    .line 42
    :catch_0
    move-exception v2

    .line 43
    :try_start_2
    const-string v3, "Dead object in setShuffleMode."

    .line 44
    .line 45
    invoke-static {v3, v2}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    add-int/lit8 v1, v1, -0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object p0, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/os/RemoteCallbackList;->finishBroadcast()V

    .line 54
    .line 55
    .line 56
    monitor-exit v0

    .line 57
    goto :goto_3

    .line 58
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 59
    throw p0

    .line 60
    :cond_1
    :goto_3
    return-void
.end method

.method public final s(Lz3/M;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, LJ4/a3$d;->v(Lz3/M;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LJ4/a3$d;->u()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final t()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final u()V
    .locals 11

    .line 1
    iget-object v1, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 2
    .line 3
    iget-object v0, v1, LJ4/a3;->f:LJ4/G2;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/G2;->t:LJ4/n4;

    .line 6
    .line 7
    invoke-virtual {v0}, LJ4/n4;->m0()Lz3/w;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0}, LJ4/n4;->o0()Lz3/y;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/16 v4, 0x10

    .line 16
    .line 17
    invoke-virtual {v0, v4}, LJ4/n4;->h(I)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, LJ4/n4;->l0()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v0, v4}, LJ4/n4;->h(I)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, LJ4/n4;->getDuration()J

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    :cond_1
    :goto_0
    if-eqz v2, :cond_2

    .line 46
    .line 47
    iget-object v0, v2, Lz3/w;->a:Ljava/lang/String;

    .line 48
    .line 49
    :goto_1
    move-object v4, v0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const-string v0, ""

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :goto_2
    const/4 v10, 0x0

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    iget-object v0, v2, Lz3/w;->f:Lz3/w$h;

    .line 58
    .line 59
    iget-object v0, v0, Lz3/w$h;->a:Landroid/net/Uri;

    .line 60
    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    move-object v5, v0

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    move-object v5, v10

    .line 66
    :goto_3
    iget-object v0, p0, LJ4/a3$d;->a:Lz3/y;

    .line 67
    .line 68
    invoke-static {v0, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    iget-object v0, p0, LJ4/a3$d;->b:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v0, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    iget-object v0, p0, LJ4/a3$d;->c:Landroid/net/Uri;

    .line 83
    .line 84
    invoke-static {v0, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    iget-wide v8, p0, LJ4/a3$d;->d:J

    .line 91
    .line 92
    cmp-long v0, v8, v6

    .line 93
    .line 94
    if-nez v0, :cond_4

    .line 95
    .line 96
    return-void

    .line 97
    :cond_4
    iput-object v4, p0, LJ4/a3$d;->b:Ljava/lang/String;

    .line 98
    .line 99
    iput-object v5, p0, LJ4/a3$d;->c:Landroid/net/Uri;

    .line 100
    .line 101
    iput-object v3, p0, LJ4/a3$d;->a:Lz3/y;

    .line 102
    .line 103
    iput-wide v6, p0, LJ4/a3$d;->d:J

    .line 104
    .line 105
    iget-object v0, v1, LJ4/a3;->f:LJ4/G2;

    .line 106
    .line 107
    iget-object v2, v0, LJ4/G2;->m:LC3/g;

    .line 108
    .line 109
    invoke-interface {v2, v3}, LC3/g;->a(Lz3/y;)LZf/q;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    if-eqz v2, :cond_5

    .line 114
    .line 115
    iput-object v10, v1, LJ4/a3;->r:LJ4/a3$d$a;

    .line 116
    .line 117
    invoke-interface {v2}, Ljava/util/concurrent/Future;->isDone()Z

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    if-eqz v8, :cond_6

    .line 122
    .line 123
    :try_start_0
    invoke-static {v2}, LZf/m;->i1(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    check-cast p0, Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 128
    .line 129
    move-object v8, p0

    .line 130
    goto :goto_5

    .line 131
    :catch_0
    move-exception v0

    .line 132
    move-object p0, v0

    .line 133
    new-instance v0, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string v2, "Failed to load bitmap: "

    .line 136
    .line 137
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    :cond_5
    move-wide v8, v6

    .line 155
    move-object v7, v5

    .line 156
    move-object v5, v3

    .line 157
    goto :goto_4

    .line 158
    :cond_6
    move-wide v8, v6

    .line 159
    move-object v7, v5

    .line 160
    move-object v5, v3

    .line 161
    new-instance v3, LJ4/a3$d$a;

    .line 162
    .line 163
    move-object v6, v4

    .line 164
    move-object v4, p0

    .line 165
    invoke-direct/range {v3 .. v9}, LJ4/a3$d$a;-><init>(LJ4/a3$d;Lz3/y;Ljava/lang/String;Landroid/net/Uri;J)V

    .line 166
    .line 167
    .line 168
    move-object v4, v6

    .line 169
    iput-object v3, v1, LJ4/a3;->r:LJ4/a3$d$a;

    .line 170
    .line 171
    iget-object p0, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 172
    .line 173
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    new-instance v0, LK3/A;

    .line 177
    .line 178
    invoke-direct {v0, p0}, LK3/A;-><init>(Landroid/os/Handler;)V

    .line 179
    .line 180
    .line 181
    new-instance p0, LZf/m$a;

    .line 182
    .line 183
    invoke-direct {p0, v2, v3}, LZf/m$a;-><init>(LZf/q;LZf/l;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v2, p0, v0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 187
    .line 188
    .line 189
    :goto_4
    move-object v3, v5

    .line 190
    move-object v5, v7

    .line 191
    move-wide v6, v8

    .line 192
    move-object v8, v10

    .line 193
    :goto_5
    invoke-static/range {v3 .. v8}, LJ4/t;->n(Lz3/y;Ljava/lang/String;Landroid/net/Uri;JLandroid/graphics/Bitmap;)LK4/z;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    iget-object v0, v1, LJ4/a3;->l:LK4/A;

    .line 198
    .line 199
    invoke-static {v0, p0}, LJ4/a3;->C(LK4/A;LK4/z;)V

    .line 200
    .line 201
    .line 202
    return-void
.end method

.method public final v(Lz3/M;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 3
    .line 4
    iget-object v2, v1, LJ4/a3;->f:LJ4/G2;

    .line 5
    .line 6
    iget-object v2, v2, LJ4/G2;->t:LJ4/n4;

    .line 7
    .line 8
    iget-object v3, v1, LJ4/a3;->y:Lz3/F$a;

    .line 9
    .line 10
    const/16 v4, 0x11

    .line 11
    .line 12
    invoke-virtual {v3, v4}, Lz3/F$a;->a(I)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v5, 0x0

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, LJ4/n4;->L()Lz3/F$a;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2, v4}, Lz3/F$a;->a(I)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    move v2, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v2, v5

    .line 32
    :goto_0
    const/4 v3, 0x0

    .line 33
    if-eqz v2, :cond_5

    .line 34
    .line 35
    invoke-virtual {p1}, Lz3/M;->p()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    goto :goto_4

    .line 42
    :cond_1
    sget-object v2, LJ4/t;->a:LUf/L;

    .line 43
    .line 44
    new-instance v2, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v4, Lz3/M$d;

    .line 50
    .line 51
    invoke-direct {v4}, Lz3/M$d;-><init>()V

    .line 52
    .line 53
    .line 54
    move v6, v5

    .line 55
    :goto_1
    invoke-virtual {p1}, Lz3/M;->o()I

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-ge v6, v7, :cond_2

    .line 60
    .line 61
    const-wide/16 v7, 0x0

    .line 62
    .line 63
    invoke-virtual {p1, v6, v4, v7, v8}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    iget-object v7, v7, Lz3/M$d;->c:Lz3/w;

    .line 68
    .line 69
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    add-int/2addr v6, v0

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    new-instance p1, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    new-instance v4, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 80
    .line 81
    invoke-direct {v4, v5}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 82
    .line 83
    .line 84
    new-instance v6, LJ4/h3;

    .line 85
    .line 86
    invoke-direct {v6, p0, v4, v2, p1}, LJ4/h3;-><init>(LJ4/a3$d;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 87
    .line 88
    .line 89
    :goto_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-ge v5, p0, :cond_4

    .line 94
    .line 95
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Lz3/w;

    .line 100
    .line 101
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 102
    .line 103
    iget-object p0, p0, Lz3/y;->k:[B

    .line 104
    .line 105
    if-nez p0, :cond_3

    .line 106
    .line 107
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, LJ4/h3;->run()V

    .line 111
    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_3
    iget-object v4, v1, LJ4/a3;->f:LJ4/G2;

    .line 115
    .line 116
    iget-object v7, v4, LJ4/G2;->m:LC3/g;

    .line 117
    .line 118
    invoke-interface {v7, p0}, LC3/g;->c([B)LZf/q;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    iget-object v4, v4, LJ4/G2;->l:Landroid/os/Handler;

    .line 126
    .line 127
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    new-instance v7, LK3/A;

    .line 131
    .line 132
    invoke-direct {v7, v4}, LK3/A;-><init>(Landroid/os/Handler;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {p0, v6, v7}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 136
    .line 137
    .line 138
    :goto_3
    add-int/2addr v5, v0

    .line 139
    goto :goto_2

    .line 140
    :cond_4
    return-void

    .line 141
    :cond_5
    :goto_4
    iget-object p0, v1, LJ4/a3;->l:LK4/A;

    .line 142
    .line 143
    invoke-static {p0, v3}, LJ4/a3;->B(LK4/A;Ljava/util/ArrayList;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method
