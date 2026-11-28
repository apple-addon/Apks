.class public final LR3/d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/J;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LR3/J;

.field public b:Z

.field public final synthetic c:LR3/d;


# direct methods
.method public constructor <init>(LR3/d;LR3/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/d$a;->c:LR3/d;

    .line 5
    .line 6
    iput-object p2, p0, LR3/d$a;->a:LR3/J;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LI3/b0;LH3/f;I)I
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, LR3/d$a;->c:LR3/d;

    .line 8
    .line 9
    invoke-virtual {v3}, LR3/d;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    const/4 v5, -0x3

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    return v5

    .line 17
    :cond_0
    iget-object v4, v0, LR3/d$a;->a:LR3/J;

    .line 18
    .line 19
    const/4 v6, -0x5

    .line 20
    iget-boolean v7, v0, LR3/d$a;->b:Z

    .line 21
    .line 22
    const/4 v8, 0x4

    .line 23
    const/4 v9, -0x4

    .line 24
    if-eqz v7, :cond_1

    .line 25
    .line 26
    iput v8, v2, LH3/a;->a:I

    .line 27
    .line 28
    return v9

    .line 29
    :cond_1
    invoke-virtual {v3}, LR3/d;->getBufferedPositionUs()J

    .line 30
    .line 31
    .line 32
    move-result-wide v10

    .line 33
    move/from16 v7, p3

    .line 34
    .line 35
    invoke-interface {v4, v1, v2, v7}, LR3/J;->a(LI3/b0;LH3/f;I)I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    iget-wide v12, v3, LR3/d;->e:J

    .line 40
    .line 41
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    cmp-long v7, v12, v14

    .line 47
    .line 48
    if-eqz v7, :cond_2

    .line 49
    .line 50
    if-eq v4, v5, :cond_2

    .line 51
    .line 52
    iput-wide v14, v3, LR3/d;->e:J

    .line 53
    .line 54
    :cond_2
    if-ne v4, v6, :cond_7

    .line 55
    .line 56
    iget-wide v4, v3, LR3/d;->f:J

    .line 57
    .line 58
    iget-wide v2, v3, LR3/d;->g:J

    .line 59
    .line 60
    iget-object v0, v1, LI3/b0;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lz3/r;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    iget v7, v0, Lz3/r;->K:I

    .line 68
    .line 69
    iget v8, v0, Lz3/r;->J:I

    .line 70
    .line 71
    if-nez v8, :cond_3

    .line 72
    .line 73
    if-eqz v7, :cond_6

    .line 74
    .line 75
    :cond_3
    const-wide/16 v9, 0x0

    .line 76
    .line 77
    cmp-long v4, v4, v9

    .line 78
    .line 79
    const/4 v5, 0x0

    .line 80
    if-eqz v4, :cond_4

    .line 81
    .line 82
    move v8, v5

    .line 83
    :cond_4
    const-wide/high16 v9, -0x8000000000000000L

    .line 84
    .line 85
    cmp-long v2, v2, v9

    .line 86
    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    move v7, v5

    .line 90
    :cond_5
    invoke-virtual {v0}, Lz3/r;->a()Lz3/r$a;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput v8, v0, Lz3/r$a;->I:I

    .line 95
    .line 96
    iput v7, v0, Lz3/r$a;->J:I

    .line 97
    .line 98
    new-instance v2, Lz3/r;

    .line 99
    .line 100
    invoke-direct {v2, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 101
    .line 102
    .line 103
    iput-object v2, v1, LI3/b0;->b:Ljava/lang/Object;

    .line 104
    .line 105
    :cond_6
    return v6

    .line 106
    :cond_7
    iget-wide v6, v3, LR3/d;->g:J

    .line 107
    .line 108
    const-wide/high16 v12, -0x8000000000000000L

    .line 109
    .line 110
    cmp-long v1, v6, v12

    .line 111
    .line 112
    if-eqz v1, :cond_a

    .line 113
    .line 114
    if-ne v4, v9, :cond_8

    .line 115
    .line 116
    iget-wide v14, v2, LH3/f;->f:J

    .line 117
    .line 118
    cmp-long v1, v14, v6

    .line 119
    .line 120
    if-gez v1, :cond_9

    .line 121
    .line 122
    :cond_8
    if-ne v4, v5, :cond_a

    .line 123
    .line 124
    cmp-long v1, v10, v12

    .line 125
    .line 126
    if-nez v1, :cond_a

    .line 127
    .line 128
    iget-boolean v1, v2, LH3/f;->e:Z

    .line 129
    .line 130
    if-nez v1, :cond_a

    .line 131
    .line 132
    :cond_9
    invoke-virtual {v2}, LH3/f;->g()V

    .line 133
    .line 134
    .line 135
    iput v8, v2, LH3/a;->a:I

    .line 136
    .line 137
    const/4 v1, 0x1

    .line 138
    iput-boolean v1, v0, LR3/d$a;->b:Z

    .line 139
    .line 140
    return v9

    .line 141
    :cond_a
    return v4
.end method

.method public final isReady()Z
    .locals 1

    .line 1
    iget-object v0, p0, LR3/d$a;->c:LR3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LR3/d;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LR3/d$a;->a:LR3/J;

    .line 10
    .line 11
    invoke-interface {p0}, LR3/J;->isReady()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final maybeThrowError()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR3/d$a;->a:LR3/J;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/J;->maybeThrowError()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final skipData(J)I
    .locals 1

    .line 1
    iget-object v0, p0, LR3/d$a;->c:LR3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LR3/d;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, -0x3

    .line 10
    return p0

    .line 11
    :cond_0
    iget-object p0, p0, LR3/d$a;->a:LR3/J;

    .line 12
    .line 13
    invoke-interface {p0, p1, p2}, LR3/J;->skipData(J)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method
