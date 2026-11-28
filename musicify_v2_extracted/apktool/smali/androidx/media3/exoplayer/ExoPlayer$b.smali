.class public final Landroidx/media3/exoplayer/ExoPlayer$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/ExoPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final D:I

.field public static final E:Z


# instance fields
.field public A:Z

.field public final B:Ljava/lang/String;

.field public final C:Z

.field public final a:Landroid/content/Context;

.field public final b:LC3/Q;

.field public final c:LI3/m;

.field public d:LTf/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTf/r<",
            "LR3/v$a;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LI3/o;

.field public final f:LI3/p;

.field public final g:LI3/q;

.field public final h:LH4/a;

.field public final i:Landroid/os/Looper;

.field public final j:I

.field public final k:Lz3/f;

.field public final l:I

.field public final m:Z

.field public final n:LI3/A0;

.field public final o:LI3/z0;

.field public final p:J

.field public final q:J

.field public final r:J

.field public final s:LI3/g;

.field public final t:J

.field public final u:J

.field public final v:I

.field public final w:I

.field public final x:I

.field public final y:I

.field public final z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LC3/d0;->a:I

    .line 2
    .line 3
    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0}, LFi/i;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "emulator"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    const-string v1, "emu64a"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    const-string v1, "emu64x"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    const-string v1, "generic"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/16 v0, 0x2710

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_0
    const/16 v0, 0x7530

    .line 46
    .line 47
    :goto_1
    sput v0, Landroidx/media3/exoplayer/ExoPlayer$b;->D:I

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    sput-boolean v0, Landroidx/media3/exoplayer/ExoPlayer$b;->E:Z

    .line 51
    .line 52
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    new-instance v0, LI3/m;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LI3/m;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LI3/n;

    .line 7
    .line 8
    invoke-direct {v1, p1}, LI3/n;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, LI3/o;

    .line 12
    .line 13
    invoke-direct {v2, p1}, LI3/o;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    new-instance v3, LI3/p;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v4, LI3/q;

    .line 22
    .line 23
    invoke-direct {v4, p1}, LI3/q;-><init>(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    new-instance v5, LH4/a;

    .line 27
    .line 28
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->a:Landroid/content/Context;

    .line 38
    .line 39
    iput-object v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->c:LI3/m;

    .line 40
    .line 41
    iput-object v1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->d:LTf/r;

    .line 42
    .line 43
    iput-object v2, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->e:LI3/o;

    .line 44
    .line 45
    iput-object v3, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->f:LI3/p;

    .line 46
    .line 47
    iput-object v4, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->g:LI3/q;

    .line 48
    .line 49
    iput-object v5, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->h:LH4/a;

    .line 50
    .line 51
    sget p1, LC3/d0;->a:I

    .line 52
    .line 53
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->i:Landroid/os/Looper;

    .line 65
    .line 66
    sget-object p1, Lz3/f;->i:Lz3/f;

    .line 67
    .line 68
    iput-object p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->k:Lz3/f;

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    iput p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->l:I

    .line 72
    .line 73
    iput-boolean p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->m:Z

    .line 74
    .line 75
    sget-object v0, LI3/A0;->d:LI3/A0;

    .line 76
    .line 77
    iput-object v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->n:LI3/A0;

    .line 78
    .line 79
    const-wide/16 v0, 0x1388

    .line 80
    .line 81
    iput-wide v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->p:J

    .line 82
    .line 83
    const-wide/16 v0, 0x3a98

    .line 84
    .line 85
    iput-wide v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->q:J

    .line 86
    .line 87
    const-wide/16 v0, 0xbb8

    .line 88
    .line 89
    iput-wide v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->r:J

    .line 90
    .line 91
    sget-object v0, LI3/z0;->b:LI3/z0;

    .line 92
    .line 93
    iput-object v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->o:LI3/z0;

    .line 94
    .line 95
    const-wide/16 v0, 0x14

    .line 96
    .line 97
    invoke-static {v0, v1}, LC3/d0;->N(J)J

    .line 98
    .line 99
    .line 100
    move-result-wide v0

    .line 101
    const-wide/16 v2, 0x1f4

    .line 102
    .line 103
    invoke-static {v2, v3}, LC3/d0;->N(J)J

    .line 104
    .line 105
    .line 106
    move-result-wide v4

    .line 107
    new-instance v6, LI3/g;

    .line 108
    .line 109
    invoke-direct {v6, v0, v1, v4, v5}, LI3/g;-><init>(JJ)V

    .line 110
    .line 111
    .line 112
    iput-object v6, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->s:LI3/g;

    .line 113
    .line 114
    sget-object v0, LC3/j;->a:LC3/Q;

    .line 115
    .line 116
    iput-object v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->b:LC3/Q;

    .line 117
    .line 118
    iput-wide v2, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->t:J

    .line 119
    .line 120
    const-wide/16 v0, 0x7d0

    .line 121
    .line 122
    iput-wide v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->u:J

    .line 123
    .line 124
    const v0, 0x927c0

    .line 125
    .line 126
    .line 127
    iput v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->v:I

    .line 128
    .line 129
    sget-boolean v1, Landroidx/media3/exoplayer/ExoPlayer$b;->E:Z

    .line 130
    .line 131
    const v2, 0x7fffffff

    .line 132
    .line 133
    .line 134
    if-eqz v1, :cond_1

    .line 135
    .line 136
    sget v3, Landroidx/media3/exoplayer/ExoPlayer$b;->D:I

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_1
    move v3, v2

    .line 140
    :goto_1
    iput v3, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->w:I

    .line 141
    .line 142
    if-eqz v1, :cond_2

    .line 143
    .line 144
    const v2, 0xea60

    .line 145
    .line 146
    .line 147
    :cond_2
    iput v2, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->x:I

    .line 148
    .line 149
    iput v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->y:I

    .line 150
    .line 151
    iput-boolean p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->z:Z

    .line 152
    .line 153
    const-string v0, ""

    .line 154
    .line 155
    iput-object v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->B:Ljava/lang/String;

    .line 156
    .line 157
    const/16 v0, -0x3e8

    .line 158
    .line 159
    iput v0, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->j:I

    .line 160
    .line 161
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 162
    .line 163
    const/16 v1, 0x23

    .line 164
    .line 165
    if-lt v0, v1, :cond_3

    .line 166
    .line 167
    new-instance v0, LI3/j$b;

    .line 168
    .line 169
    :cond_3
    iput-boolean p1, p0, Landroidx/media3/exoplayer/ExoPlayer$b;->C:Z

    .line 170
    .line 171
    return-void
.end method
