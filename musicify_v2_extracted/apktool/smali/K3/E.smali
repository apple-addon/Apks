.class public final LK3/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK3/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/E$a;,
        LK3/E$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LK3/N;

.field public final c:LK3/J;

.field public final d:LK3/E$b;

.field public final e:F

.field public f:LC3/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/w<",
            "LK3/i$e;",
            ">;"
        }
    .end annotation
.end field

.field public g:LC3/Q;

.field public h:LK3/a;

.field public i:LK3/c;

.field public j:Landroid/os/Looper;

.field public k:Landroid/content/Context;


# direct methods
.method public constructor <init>(LK3/E$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LK3/E$a;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object v0, p0, LK3/E;->a:Landroid/content/Context;

    .line 7
    .line 8
    iget-object v1, p1, LK3/E$a;->b:LK3/J;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, LK3/E;->c:LK3/J;

    .line 14
    .line 15
    iget-object v1, p1, LK3/E$a;->c:LK3/N;

    .line 16
    .line 17
    iput-object v1, p0, LK3/E;->b:LK3/N;

    .line 18
    .line 19
    iget-object v1, p1, LK3/E$a;->d:LK3/a;

    .line 20
    .line 21
    iput-object v1, p0, LK3/E;->h:LK3/a;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v0, LK3/E$b;

    .line 28
    .line 29
    invoke-direct {v0, p0}, LK3/E$b;-><init>(LK3/E;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iput-object v0, p0, LK3/E;->d:LK3/E$b;

    .line 33
    .line 34
    iget p1, p1, LK3/E$a;->e:F

    .line 35
    .line 36
    iput p1, p0, LK3/E;->e:F

    .line 37
    .line 38
    sget-object p1, LC3/j;->a:LC3/Q;

    .line 39
    .line 40
    iput-object p1, p0, LK3/E;->g:LC3/Q;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a(LK3/i$b;)LK3/i$c;
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, LK3/E;->f(LK3/i$b;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LK3/E;->c:LK3/J;

    .line 5
    .line 6
    iget-object v1, p1, LK3/i$b;->a:Lz3/r;

    .line 7
    .line 8
    iget-object p1, p1, LK3/i$b;->b:Lz3/f;

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, LK3/J;->a(Lz3/r;Lz3/f;)LK3/g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v2, LK3/i$c$a;

    .line 15
    .line 16
    invoke-direct {v2}, LK3/i$c$a;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v3, v1, Lz3/r;->o:Ljava/lang/String;

    .line 20
    .line 21
    const-string v4, "audio/raw"

    .line 22
    .line 23
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x2

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    iget p0, v1, Lz3/r;->I:I

    .line 32
    .line 33
    if-ne p0, v5, :cond_1

    .line 34
    .line 35
    :goto_0
    move v4, v5

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    iget-object p0, p0, LK3/E;->h:LK3/a;

    .line 38
    .line 39
    invoke-virtual {p0, v1, p1}, LK3/a;->c(Lz3/r;Lz3/f;)Landroid/util/Pair;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    :goto_1
    iput v4, v2, LK3/i$c$a;->d:I

    .line 47
    .line 48
    iget-boolean p0, v0, LK3/g;->a:Z

    .line 49
    .line 50
    iput-boolean p0, v2, LK3/i$c$a;->a:Z

    .line 51
    .line 52
    iget-boolean p0, v0, LK3/g;->b:Z

    .line 53
    .line 54
    iput-boolean p0, v2, LK3/i$c$a;->b:Z

    .line 55
    .line 56
    iget-boolean p0, v0, LK3/g;->c:Z

    .line 57
    .line 58
    iput-boolean p0, v2, LK3/i$c$a;->c:Z

    .line 59
    .line 60
    invoke-virtual {v2}, LK3/i$c$a;->a()LK3/i$c;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method public final b(LK3/K;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LK3/E;->g()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LK3/E;->f:LC3/w;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, LC3/w;

    .line 9
    .line 10
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1}, LC3/w;-><init>(Ljava/lang/Thread;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LK3/E;->f:LC3/w;

    .line 18
    .line 19
    :cond_0
    iget-object p0, p0, LK3/E;->f:LC3/w;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, LC3/w;->a(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final c(LK3/i$f;)LK3/x;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/i$d;
        }
    .end annotation

    .line 1
    :try_start_0
    iget v0, p1, LK3/i$f;->h:I
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/16 v2, 0x22

    .line 5
    .line 6
    iget v3, p1, LK3/i$f;->i:I

    .line 7
    .line 8
    if-eq v3, v1, :cond_2

    .line 9
    .line 10
    iget-object v1, p0, LK3/E;->a:Landroid/content/Context;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    :try_start_1
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    if-lt v4, v2, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, LK3/E;->k:Landroid/content/Context;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-static {v0}, LK3/B;->a(Landroid/content/Context;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eq v0, v3, :cond_1

    .line 27
    .line 28
    :cond_0
    invoke-static {v1, v3}, LK3/C;->a(Landroid/content/Context;I)Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, LK3/E;->k:Landroid/content/Context;

    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, LK3/E;->k:Landroid/content/Context;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    move v7, v1

    .line 38
    move-object v1, v0

    .line 39
    move v0, v7

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const/4 v1, 0x0

    .line 42
    :goto_0
    new-instance v3, Landroid/media/AudioFormat$Builder;

    .line 43
    .line 44
    invoke-direct {v3}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 45
    .line 46
    .line 47
    iget v4, p1, LK3/i$f;->b:I

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    iget v4, p1, LK3/i$f;->c:I

    .line 54
    .line 55
    invoke-virtual {v3, v4}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    iget v4, p1, LK3/i$f;->a:I

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v3}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iget-object v4, p1, LK3/i$f;->g:Lz3/f;

    .line 70
    .line 71
    iget-boolean v5, p1, LK3/i$f;->d:Z

    .line 72
    .line 73
    const/4 v6, 0x1

    .line 74
    if-eqz v5, :cond_3

    .line 75
    .line 76
    new-instance v4, Landroid/media/AudioAttributes$Builder;

    .line 77
    .line 78
    invoke-direct {v4}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 79
    .line 80
    .line 81
    const/4 v5, 0x3

    .line 82
    invoke-virtual {v4, v5}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    const/16 v5, 0x10

    .line 87
    .line 88
    invoke-virtual {v4, v5}, Landroid/media/AudioAttributes$Builder;->setFlags(I)Landroid/media/AudioAttributes$Builder;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {v4, v6}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-virtual {v4}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    invoke-virtual {v4}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    :goto_1
    new-instance v5, Landroid/media/AudioTrack$Builder;

    .line 106
    .line 107
    invoke-direct {v5}, Landroid/media/AudioTrack$Builder;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v5, v4}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-virtual {v4, v3}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v3, v6}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iget v4, p1, LK3/i$f;->f:I

    .line 123
    .line 124
    invoke-virtual {v3, v4}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v3, v0}, Landroid/media/AudioTrack$Builder;->setSessionId(I)Landroid/media/AudioTrack$Builder;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 133
    .line 134
    iget-boolean v4, p1, LK3/i$f;->e:Z

    .line 135
    .line 136
    invoke-virtual {v0, v4}, Landroid/media/AudioTrack$Builder;->setOffloadedPlayback(Z)Landroid/media/AudioTrack$Builder;

    .line 137
    .line 138
    .line 139
    if-lt v3, v2, :cond_4

    .line 140
    .line 141
    if-eqz v1, :cond_4

    .line 142
    .line 143
    invoke-static {v0, v1}, LK3/D;->b(Landroid/media/AudioTrack$Builder;Landroid/content/Context;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    invoke-virtual {v0}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    .line 147
    .line 148
    .line 149
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 150
    invoke-virtual {v1}, Landroid/media/AudioTrack;->getState()I

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-ne v0, v6, :cond_5

    .line 155
    .line 156
    new-instance v0, LK3/x;

    .line 157
    .line 158
    iget-object v5, p0, LK3/E;->g:LC3/Q;

    .line 159
    .line 160
    iget-object v3, p0, LK3/E;->d:LK3/E$b;

    .line 161
    .line 162
    iget v4, p0, LK3/E;->e:F

    .line 163
    .line 164
    move-object v2, p1

    .line 165
    invoke-direct/range {v0 .. v5}, LK3/x;-><init>(Landroid/media/AudioTrack;LK3/i$f;LK3/x$a;FLC3/Q;)V

    .line 166
    .line 167
    .line 168
    return-object v0

    .line 169
    :cond_5
    :try_start_2
    invoke-virtual {v1}, Landroid/media/AudioTrack;->release()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 170
    .line 171
    .line 172
    :catch_0
    new-instance p0, LK3/i$d;

    .line 173
    .line 174
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 175
    .line 176
    .line 177
    throw p0

    .line 178
    :catch_1
    move-exception v0

    .line 179
    move-object p0, v0

    .line 180
    new-instance p1, LK3/i$d;

    .line 181
    .line 182
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 183
    .line 184
    .line 185
    throw p1
.end method

.method public final d(LK3/i$b;)LK3/i$f;
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LK3/i$a;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p1}, LK3/E;->f(LK3/i$b;)V

    .line 6
    .line 7
    .line 8
    iget-object v2, v1, LK3/i$b;->a:Lz3/r;

    .line 9
    .line 10
    iget-object v3, v2, Lz3/r;->o:Ljava/lang/String;

    .line 11
    .line 12
    const-string v4, "audio/raw"

    .line 13
    .line 14
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v5, -0x1

    .line 19
    const/4 v6, 0x1

    .line 20
    iget-object v8, v1, LK3/i$b;->b:Lz3/f;

    .line 21
    .line 22
    iget-object v9, v2, Lz3/r;->o:Ljava/lang/String;

    .line 23
    .line 24
    iget v10, v2, Lz3/r;->G:I

    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    iget v3, v2, Lz3/r;->I:I

    .line 29
    .line 30
    invoke-static {v3}, LC3/d0;->I(I)Z

    .line 31
    .line 32
    .line 33
    move-result v11

    .line 34
    invoke-static {v11}, LF3/m;->n(Z)V

    .line 35
    .line 36
    .line 37
    invoke-static {v10}, LC3/d0;->r(I)I

    .line 38
    .line 39
    .line 40
    move-result v11

    .line 41
    invoke-static {v3}, LC3/d0;->s(I)I

    .line 42
    .line 43
    .line 44
    move-result v12

    .line 45
    mul-int/2addr v12, v10

    .line 46
    const/4 v10, 0x0

    .line 47
    const/4 v13, 0x0

    .line 48
    :goto_0
    const/4 v14, 0x0

    .line 49
    goto :goto_2

    .line 50
    :cond_0
    iget-boolean v3, v1, LK3/i$b;->d:Z

    .line 51
    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    iget-object v11, v0, LK3/E;->c:LK3/J;

    .line 55
    .line 56
    invoke-virtual {v11, v2, v8}, LK3/J;->a(Lz3/r;Lz3/f;)LK3/g;

    .line 57
    .line 58
    .line 59
    move-result-object v11

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    sget-object v11, LK3/g;->d:LK3/g;

    .line 62
    .line 63
    :goto_1
    if-eqz v3, :cond_2

    .line 64
    .line 65
    iget-boolean v3, v11, LK3/g;->a:Z

    .line 66
    .line 67
    if-eqz v3, :cond_2

    .line 68
    .line 69
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iget-object v3, v2, Lz3/r;->k:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v9, v3}, Lz3/A;->c(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    invoke-static {v10}, LC3/d0;->r(I)I

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    iget-boolean v11, v11, LK3/g;->b:Z

    .line 83
    .line 84
    move v12, v11

    .line 85
    move v11, v10

    .line 86
    move v10, v12

    .line 87
    move v12, v5

    .line 88
    move v13, v6

    .line 89
    move v14, v13

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    iget-object v3, v0, LK3/E;->h:LK3/a;

    .line 92
    .line 93
    invoke-virtual {v3, v2, v8}, LK3/a;->c(Lz3/r;Lz3/f;)Landroid/util/Pair;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-eqz v3, :cond_11

    .line 98
    .line 99
    iget-object v10, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v10, Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v3, Ljava/lang/Integer;

    .line 110
    .line 111
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    move v12, v5

    .line 116
    move v3, v10

    .line 117
    const/4 v10, 0x0

    .line 118
    const/4 v13, 0x2

    .line 119
    goto :goto_0

    .line 120
    :goto_2
    const-string v15, "audio/vnd.dts.hd;profile=lbr"

    .line 121
    .line 122
    invoke-static {v9, v15}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v9

    .line 126
    iget v15, v2, Lz3/r;->j:I

    .line 127
    .line 128
    if-eqz v9, :cond_3

    .line 129
    .line 130
    if-ne v15, v5, :cond_3

    .line 131
    .line 132
    const v15, 0xbb800

    .line 133
    .line 134
    .line 135
    :cond_3
    iget v2, v2, Lz3/r;->H:I

    .line 136
    .line 137
    iget v9, v1, LK3/i$b;->h:I

    .line 138
    .line 139
    if-eq v9, v5, :cond_4

    .line 140
    .line 141
    move/from16 v18, v6

    .line 142
    .line 143
    goto/16 :goto_c

    .line 144
    .line 145
    :cond_4
    invoke-static {v2, v11, v3}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    const/4 v7, -0x2

    .line 150
    if-eq v9, v7, :cond_5

    .line 151
    .line 152
    move v7, v6

    .line 153
    goto :goto_3

    .line 154
    :cond_5
    const/4 v7, 0x0

    .line 155
    :goto_3
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 156
    .line 157
    .line 158
    if-eq v12, v5, :cond_6

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_6
    move v12, v6

    .line 162
    :goto_4
    if-eqz v14, :cond_7

    .line 163
    .line 164
    iget v7, v0, LK3/E;->e:F

    .line 165
    .line 166
    float-to-double v4, v7

    .line 167
    goto :goto_5

    .line 168
    :cond_7
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 169
    .line 170
    :goto_5
    iget-object v0, v0, LK3/E;->b:LK3/N;

    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    const-wide/32 v16, 0xf4240

    .line 176
    .line 177
    .line 178
    if-eqz v13, :cond_f

    .line 179
    .line 180
    if-eq v13, v6, :cond_d

    .line 181
    .line 182
    move/from16 v18, v6

    .line 183
    .line 184
    const/4 v6, 0x2

    .line 185
    if-ne v13, v6, :cond_c

    .line 186
    .line 187
    const/4 v6, 0x5

    .line 188
    const/16 v0, 0x8

    .line 189
    .line 190
    if-ne v3, v6, :cond_8

    .line 191
    .line 192
    const v6, 0x7a120

    .line 193
    .line 194
    .line 195
    :goto_6
    const/4 v7, -0x1

    .line 196
    goto :goto_7

    .line 197
    :cond_8
    if-ne v3, v0, :cond_9

    .line 198
    .line 199
    const v6, 0xf4240

    .line 200
    .line 201
    .line 202
    goto :goto_6

    .line 203
    :cond_9
    const v6, 0x3d090

    .line 204
    .line 205
    .line 206
    goto :goto_6

    .line 207
    :goto_7
    if-eq v15, v7, :cond_a

    .line 208
    .line 209
    sget-object v7, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    .line 210
    .line 211
    invoke-static {v15, v0}, LWf/b;->b(II)I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    goto :goto_9

    .line 216
    :cond_a
    invoke-static {v3}, LZ3/q;->b(I)I

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    const v7, -0x7fffffff

    .line 221
    .line 222
    .line 223
    if-eq v0, v7, :cond_b

    .line 224
    .line 225
    move/from16 v7, v18

    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_b
    const/4 v7, 0x0

    .line 229
    :goto_8
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 230
    .line 231
    .line 232
    :goto_9
    int-to-long v6, v6

    .line 233
    move-wide/from16 v19, v4

    .line 234
    .line 235
    int-to-long v4, v0

    .line 236
    mul-long/2addr v6, v4

    .line 237
    div-long v6, v6, v16

    .line 238
    .line 239
    invoke-static {v6, v7}, LYf/b;->i1(J)I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    goto :goto_b

    .line 244
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 245
    .line 246
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 247
    .line 248
    .line 249
    throw v0

    .line 250
    :cond_d
    move-wide/from16 v19, v4

    .line 251
    .line 252
    move/from16 v18, v6

    .line 253
    .line 254
    invoke-static {v3}, LZ3/q;->b(I)I

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    const v7, -0x7fffffff

    .line 259
    .line 260
    .line 261
    if-eq v0, v7, :cond_e

    .line 262
    .line 263
    move/from16 v4, v18

    .line 264
    .line 265
    goto :goto_a

    .line 266
    :cond_e
    const/4 v4, 0x0

    .line 267
    :goto_a
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 268
    .line 269
    .line 270
    const v4, 0x2faf080

    .line 271
    .line 272
    .line 273
    int-to-long v4, v4

    .line 274
    int-to-long v6, v0

    .line 275
    mul-long/2addr v4, v6

    .line 276
    div-long v4, v4, v16

    .line 277
    .line 278
    invoke-static {v4, v5}, LYf/b;->i1(J)I

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    goto :goto_b

    .line 283
    :cond_f
    move-wide/from16 v19, v4

    .line 284
    .line 285
    move/from16 v18, v6

    .line 286
    .line 287
    mul-int/lit8 v0, v9, 0x4

    .line 288
    .line 289
    const v4, 0x3d090

    .line 290
    .line 291
    .line 292
    int-to-long v4, v4

    .line 293
    int-to-long v6, v2

    .line 294
    mul-long/2addr v4, v6

    .line 295
    move-wide/from16 v21, v4

    .line 296
    .line 297
    int-to-long v4, v12

    .line 298
    mul-long v21, v21, v4

    .line 299
    .line 300
    div-long v21, v21, v16

    .line 301
    .line 302
    invoke-static/range {v21 .. v22}, LYf/b;->i1(J)I

    .line 303
    .line 304
    .line 305
    move-result v15

    .line 306
    move-wide/from16 v21, v4

    .line 307
    .line 308
    const v4, 0xb71b0

    .line 309
    .line 310
    .line 311
    int-to-long v4, v4

    .line 312
    mul-long/2addr v4, v6

    .line 313
    mul-long v4, v4, v21

    .line 314
    .line 315
    div-long v4, v4, v16

    .line 316
    .line 317
    invoke-static {v4, v5}, LYf/b;->i1(J)I

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    invoke-static {v0, v15, v4}, LC3/d0;->j(III)I

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    :goto_b
    int-to-double v4, v0

    .line 326
    mul-double v4, v4, v19

    .line 327
    .line 328
    double-to-int v0, v4

    .line 329
    invoke-static {v9, v0}, Ljava/lang/Math;->max(II)I

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    add-int/2addr v0, v12

    .line 334
    add-int/lit8 v0, v0, -0x1

    .line 335
    .line 336
    div-int/2addr v0, v12

    .line 337
    mul-int v9, v0, v12

    .line 338
    .line 339
    :goto_c
    new-instance v0, LK3/i$f$a;

    .line 340
    .line 341
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 342
    .line 343
    .line 344
    sget-object v4, Lz3/f;->i:Lz3/f;

    .line 345
    .line 346
    const/4 v7, -0x1

    .line 347
    iput v7, v0, LK3/i$f$a;->i:I

    .line 348
    .line 349
    iput v2, v0, LK3/i$f$a;->b:I

    .line 350
    .line 351
    iput v11, v0, LK3/i$f$a;->c:I

    .line 352
    .line 353
    iput v3, v0, LK3/i$f$a;->a:I

    .line 354
    .line 355
    iput v9, v0, LK3/i$f$a;->f:I

    .line 356
    .line 357
    iget v2, v1, LK3/i$b;->e:I

    .line 358
    .line 359
    iput v2, v0, LK3/i$f$a;->h:I

    .line 360
    .line 361
    iput-object v8, v0, LK3/i$f$a;->g:Lz3/f;

    .line 362
    .line 363
    move/from16 v2, v18

    .line 364
    .line 365
    if-ne v13, v2, :cond_10

    .line 366
    .line 367
    move v6, v2

    .line 368
    goto :goto_d

    .line 369
    :cond_10
    const/4 v6, 0x0

    .line 370
    :goto_d
    iput-boolean v6, v0, LK3/i$f$a;->e:Z

    .line 371
    .line 372
    iget-boolean v2, v1, LK3/i$b;->g:Z

    .line 373
    .line 374
    iput-boolean v2, v0, LK3/i$f$a;->d:Z

    .line 375
    .line 376
    iput-boolean v14, v0, LK3/i$f$a;->j:Z

    .line 377
    .line 378
    iput-boolean v10, v0, LK3/i$f$a;->k:Z

    .line 379
    .line 380
    iget v1, v1, LK3/i$b;->f:I

    .line 381
    .line 382
    iput v1, v0, LK3/i$f$a;->i:I

    .line 383
    .line 384
    new-instance v1, LK3/i$f;

    .line 385
    .line 386
    invoke-direct {v1, v0}, LK3/i$f;-><init>(LK3/i$f$a;)V

    .line 387
    .line 388
    .line 389
    return-object v1

    .line 390
    :cond_11
    new-instance v0, LK3/i$a;

    .line 391
    .line 392
    new-instance v1, Ljava/lang/StringBuilder;

    .line 393
    .line 394
    const-string v3, "Unable to configure passthrough for: "

    .line 395
    .line 396
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 407
    .line 408
    .line 409
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    throw v0
.end method

.method public final e(LC3/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK3/E;->g:LC3/Q;

    .line 2
    .line 3
    return-void
.end method

.method public final f(LK3/i$b;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, LK3/E;->g()V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, LK3/E;->i:LK3/c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "android.media.action.HDMI_AUDIO_PLUG"

    .line 9
    .line 10
    iget-object v4, p1, LK3/i$b;->c:Landroid/media/AudioDeviceInfo;

    .line 11
    .line 12
    iget-object p1, p1, LK3/i$b;->b:Lz3/f;

    .line 13
    .line 14
    if-nez v1, :cond_3

    .line 15
    .line 16
    iget-object v5, p0, LK3/E;->a:Landroid/content/Context;

    .line 17
    .line 18
    if-eqz v5, :cond_3

    .line 19
    .line 20
    new-instance v1, LK3/c;

    .line 21
    .line 22
    new-instance v6, LJ4/j1;

    .line 23
    .line 24
    invoke-direct {v6, p0}, LJ4/j1;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v1, v5, v6, p1, v4}, LK3/c;-><init>(Landroid/content/Context;LJ4/j1;Lz3/f;Landroid/media/AudioDeviceInfo;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, LK3/E;->i:LK3/c;

    .line 31
    .line 32
    iget-boolean p1, v1, LK3/c;->k:Z

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    iget-object p1, v1, LK3/c;->h:LK3/a;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 p1, 0x1

    .line 43
    iput-boolean p1, v1, LK3/c;->k:Z

    .line 44
    .line 45
    iget-object p1, v1, LK3/c;->f:LK3/c$b;

    .line 46
    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object v4, p1, LK3/c$b;->a:Landroid/content/ContentResolver;

    .line 50
    .line 51
    iget-object v5, p1, LK3/c$b;->b:Landroid/net/Uri;

    .line 52
    .line 53
    invoke-virtual {v4, v5, v0, p1}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object p1, v1, LK3/c;->a:Landroid/content/Context;

    .line 57
    .line 58
    invoke-static {p1}, LA3/j;->a(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    iget-object v5, v1, LK3/c;->c:Landroid/os/Handler;

    .line 63
    .line 64
    iget-object v6, v1, LK3/c;->d:LK3/c$a;

    .line 65
    .line 66
    invoke-virtual {v4, v6, v5}, Landroid/media/AudioManager;->registerAudioDeviceCallback(Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    .line 67
    .line 68
    .line 69
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 70
    .line 71
    const/16 v6, 0x20

    .line 72
    .line 73
    if-lt v4, v6, :cond_2

    .line 74
    .line 75
    iget-object v4, v1, LK3/c;->g:LW3/j;

    .line 76
    .line 77
    if-nez v4, :cond_2

    .line 78
    .line 79
    invoke-static {p1}, LC3/d0;->L(Landroid/content/Context;)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    new-instance v6, LW3/j;

    .line 84
    .line 85
    new-instance v7, LK3/b;

    .line 86
    .line 87
    invoke-direct {v7, v1, v0}, LK3/b;-><init>(Ljava/lang/Object;I)V

    .line 88
    .line 89
    .line 90
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-direct {v6, p1, v7, v0}, LW3/j;-><init>(Landroid/content/Context;Ljava/lang/Runnable;Ljava/lang/Boolean;)V

    .line 95
    .line 96
    .line 97
    iput-object v6, v1, LK3/c;->g:LW3/j;

    .line 98
    .line 99
    :cond_2
    new-instance v0, Landroid/content/IntentFilter;

    .line 100
    .line 101
    invoke-direct {v0, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object v3, v1, LK3/c;->e:LK3/c$c;

    .line 105
    .line 106
    invoke-virtual {p1, v3, v0, v2, v5}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v1}, LK3/c;->a()LUf/l0;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    iget-object v3, v1, LK3/c;->j:Lz3/f;

    .line 115
    .line 116
    iget-object v4, v1, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 117
    .line 118
    invoke-static {p1, v0, v3, v4, v2}, LK3/a;->b(Landroid/content/Context;Landroid/content/Intent;Lz3/f;Landroid/media/AudioDeviceInfo;LUf/l0;)LK3/a;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, v1, LK3/c;->h:LK3/a;

    .line 123
    .line 124
    :goto_0
    iput-object p1, p0, LK3/E;->h:LK3/a;

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_3
    if-eqz v1, :cond_7

    .line 128
    .line 129
    if-eqz v4, :cond_5

    .line 130
    .line 131
    iget-object v0, v1, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 132
    .line 133
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_4

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    iput-object v4, v1, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 141
    .line 142
    iget-object v0, v1, LK3/c;->j:Lz3/f;

    .line 143
    .line 144
    invoke-virtual {v1}, LK3/c;->a()LUf/l0;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    sget-object v6, LK3/a;->e:LUf/l0;

    .line 149
    .line 150
    new-instance v6, Landroid/content/IntentFilter;

    .line 151
    .line 152
    invoke-direct {v6, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    iget-object v7, v1, LK3/c;->a:Landroid/content/Context;

    .line 156
    .line 157
    invoke-virtual {v7, v2, v6}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    invoke-static {v7, v6, v0, v4, v5}, LK3/a;->b(Landroid/content/Context;Landroid/content/Intent;Lz3/f;Landroid/media/AudioDeviceInfo;LUf/l0;)LK3/a;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v1, v0}, LK3/c;->b(LK3/a;)V

    .line 166
    .line 167
    .line 168
    :cond_5
    :goto_1
    iget-object v0, p0, LK3/E;->i:LK3/c;

    .line 169
    .line 170
    iget-object v1, v0, LK3/c;->j:Lz3/f;

    .line 171
    .line 172
    invoke-static {p1, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    if-eqz v1, :cond_6

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_6
    iput-object p1, v0, LK3/c;->j:Lz3/f;

    .line 180
    .line 181
    iget-object v1, v0, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 182
    .line 183
    invoke-virtual {v0}, LK3/c;->a()LUf/l0;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    sget-object v5, LK3/a;->e:LUf/l0;

    .line 188
    .line 189
    new-instance v5, Landroid/content/IntentFilter;

    .line 190
    .line 191
    invoke-direct {v5, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object v3, v0, LK3/c;->a:Landroid/content/Context;

    .line 195
    .line 196
    invoke-virtual {v3, v2, v5}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-static {v3, v2, p1, v1, v4}, LK3/a;->b(Landroid/content/Context;Landroid/content/Intent;Lz3/f;Landroid/media/AudioDeviceInfo;LUf/l0;)LK3/a;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {v0, p1}, LK3/c;->b(LK3/a;)V

    .line 205
    .line 206
    .line 207
    :cond_7
    :goto_2
    iget-object p0, p0, LK3/E;->h:LK3/a;

    .line 208
    .line 209
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    return-void
.end method

.method public final g()V
    .locals 4

    .line 1
    iget-object v0, p0, LK3/E;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LK3/E;->j:Landroid/os/Looper;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-ne v1, v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v2, 0x0

    .line 18
    goto :goto_1

    .line 19
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 20
    :goto_1
    const-string v3, "null"

    .line 21
    .line 22
    if-nez v1, :cond_3

    .line 23
    .line 24
    move-object v1, v3

    .line 25
    goto :goto_2

    .line 26
    :cond_3
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :goto_2
    if-nez v0, :cond_4

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_4
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    :goto_3
    if-eqz v2, :cond_5

    .line 46
    .line 47
    iput-object v0, p0, LK3/E;->j:Landroid/os/Looper;

    .line 48
    .line 49
    return-void

    .line 50
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-string v1, "AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s"

    .line 57
    .line 58
    invoke-static {v1, v0}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0
.end method

.method public final release()V
    .locals 5

    .line 1
    iget-object v0, p0, LK3/E;->f:LC3/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LC3/w;->d()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, LK3/E;->i:LK3/c;

    .line 9
    .line 10
    if-eqz p0, :cond_6

    .line 11
    .line 12
    iget-boolean v0, p0, LK3/c;->k:Z

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, LK3/c;->h:LK3/a;

    .line 19
    .line 20
    iget-object v1, p0, LK3/c;->a:Landroid/content/Context;

    .line 21
    .line 22
    invoke-static {v1}, LA3/j;->a(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v3, p0, LK3/c;->d:LK3/c$a;

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->unregisterAudioDeviceCallback(Landroid/media/AudioDeviceCallback;)V

    .line 29
    .line 30
    .line 31
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 32
    .line 33
    const/16 v3, 0x20

    .line 34
    .line 35
    if-lt v2, v3, :cond_4

    .line 36
    .line 37
    iget-object v2, p0, LK3/c;->g:LW3/j;

    .line 38
    .line 39
    if-eqz v2, :cond_4

    .line 40
    .line 41
    iget-object v3, v2, LW3/j;->a:Landroid/media/Spatializer;

    .line 42
    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    iget-object v4, v2, LW3/j;->d:LW3/j$a;

    .line 46
    .line 47
    if-eqz v4, :cond_3

    .line 48
    .line 49
    iget-object v2, v2, LW3/j;->c:Landroid/os/Handler;

    .line 50
    .line 51
    if-nez v2, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-static {v3, v4}, LW3/g;->a(Landroid/media/Spatializer;LW3/j$a;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    :goto_0
    iput-object v0, p0, LK3/c;->g:LW3/j;

    .line 61
    .line 62
    :cond_4
    iget-object v0, p0, LK3/c;->e:LK3/c$c;

    .line 63
    .line 64
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, LK3/c;->f:LK3/c$b;

    .line 68
    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    iget-object v1, v0, LK3/c$b;->a:Landroid/content/ContentResolver;

    .line 72
    .line 73
    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 74
    .line 75
    .line 76
    :cond_5
    const/4 v0, 0x0

    .line 77
    iput-boolean v0, p0, LK3/c;->k:Z

    .line 78
    .line 79
    :cond_6
    :goto_1
    return-void
.end method
