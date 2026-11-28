.class public final LC3/O$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC3/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final a:I

.field public b:Ljava/lang/Object;

.field public c:I

.field public d:I

.field public e:J

.field public f:Z

.field public g:J

.field public final synthetic h:LC3/O;


# direct methods
.method public constructor <init>(LC3/O;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/O$c;->h:LC3/O;

    .line 5
    .line 6
    iput p2, p0, LC3/O$c;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 14

    .line 1
    iget-object v0, p0, LC3/O$c;->h:LC3/O;

    .line 2
    .line 3
    iget-object v1, v0, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Lz3/h;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    iget-object v3, v0, LC3/O;->f:LC3/t;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iget-boolean v0, p0, LC3/O$c;->f:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {v3, v2}, LC3/t;->removeMessages(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, LC3/O$c;->f:Z

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v1, v0, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {v4}, Lz3/M;->p()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-virtual {v1}, Landroidx/media3/exoplayer/c;->getCurrentPeriodIndex()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    invoke-virtual {v4, v5}, Lz3/M;->l(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    :goto_0
    invoke-virtual {v1}, Landroidx/media3/exoplayer/c;->getCurrentAdGroupIndex()I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    invoke-virtual {v1}, Landroidx/media3/exoplayer/c;->getCurrentAdIndexInAdGroup()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    invoke-virtual {v1}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 56
    .line 57
    .line 58
    move-result-wide v8

    .line 59
    if-eqz v5, :cond_3

    .line 60
    .line 61
    const/4 v1, -0x1

    .line 62
    if-ne v6, v1, :cond_3

    .line 63
    .line 64
    iget-object v1, v0, LC3/O;->e:Lz3/M$b;

    .line 65
    .line 66
    invoke-virtual {v4, v5, v1}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-wide v10, v1, Lz3/M$b;->e:J

    .line 71
    .line 72
    invoke-static {v10, v11}, LC3/d0;->e0(J)J

    .line 73
    .line 74
    .line 75
    move-result-wide v10

    .line 76
    sub-long/2addr v8, v10

    .line 77
    :cond_3
    iget-object v1, v0, LC3/O;->d:LC3/Q;

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 83
    .line 84
    .line 85
    move-result-wide v10

    .line 86
    iget-boolean v1, p0, LC3/O$c;->f:Z

    .line 87
    .line 88
    iget v4, p0, LC3/O$c;->a:I

    .line 89
    .line 90
    if-eqz v1, :cond_5

    .line 91
    .line 92
    iget-object v1, p0, LC3/O$c;->b:Ljava/lang/Object;

    .line 93
    .line 94
    invoke-static {v5, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_5

    .line 99
    .line 100
    iget v1, p0, LC3/O$c;->c:I

    .line 101
    .line 102
    if-ne v6, v1, :cond_5

    .line 103
    .line 104
    iget v1, p0, LC3/O$c;->d:I

    .line 105
    .line 106
    if-ne v7, v1, :cond_5

    .line 107
    .line 108
    iget-wide v12, p0, LC3/O$c;->e:J

    .line 109
    .line 110
    cmp-long v1, v8, v12

    .line 111
    .line 112
    if-nez v1, :cond_5

    .line 113
    .line 114
    iget-wide v5, p0, LC3/O$c;->g:J

    .line 115
    .line 116
    sub-long/2addr v10, v5

    .line 117
    int-to-long v5, v4

    .line 118
    cmp-long p0, v10, v5

    .line 119
    .line 120
    if-ltz p0, :cond_4

    .line 121
    .line 122
    new-instance p0, LC3/P;

    .line 123
    .line 124
    invoke-direct {p0, v2, v4}, LC3/P;-><init>(II)V

    .line 125
    .line 126
    .line 127
    iget-object v0, v0, LC3/O;->c:LC3/O$a;

    .line 128
    .line 129
    check-cast v0, Landroidx/media3/exoplayer/c$b;

    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    new-instance v1, LI3/k;

    .line 135
    .line 136
    const/16 v3, 0x3eb

    .line 137
    .line 138
    invoke-direct {v1, v2, p0, v3}, LI3/k;-><init>(ILjava/lang/Exception;I)V

    .line 139
    .line 140
    .line 141
    iget-object p0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 142
    .line 143
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/c;->H0(LI3/k;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    return-void

    .line 147
    :cond_5
    const/4 v0, 0x1

    .line 148
    iput-boolean v0, p0, LC3/O$c;->f:Z

    .line 149
    .line 150
    iput-wide v10, p0, LC3/O$c;->g:J

    .line 151
    .line 152
    iput-object v5, p0, LC3/O$c;->b:Ljava/lang/Object;

    .line 153
    .line 154
    iput v6, p0, LC3/O$c;->c:I

    .line 155
    .line 156
    iput v7, p0, LC3/O$c;->d:I

    .line 157
    .line 158
    iput-wide v8, p0, LC3/O$c;->e:J

    .line 159
    .line 160
    invoke-interface {v3, v2}, LC3/t;->removeMessages(I)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v3, v2, v4}, LC3/t;->a(II)Z

    .line 164
    .line 165
    .line 166
    return-void
.end method
