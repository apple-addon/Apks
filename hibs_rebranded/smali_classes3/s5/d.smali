.class public abstract Ls5/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls5/a;


# instance fields
.field public a:Z

.field public b:J

.field public c:J

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Ls5/d;->b:J

    .line 7
    .line 8
    iput-wide v0, p0, Ls5/d;->c:J

    .line 9
    .line 10
    const/16 v0, 0x64

    .line 11
    .line 12
    iput v0, p0, Ls5/d;->d:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(JJF)V
    .locals 15

    .line 1
    move-object v7, p0

    .line 2
    move-wide/from16 v8, p1

    .line 3
    .line 4
    move-wide/from16 v10, p3

    .line 5
    .line 6
    iget-boolean v0, v7, Ls5/d;->a:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v10, v11}, Ls5/d;->d(J)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, v7, Ls5/d;->a:Z

    .line 15
    .line 16
    :cond_0
    const-wide/16 v0, -0x1

    .line 17
    .line 18
    cmp-long v2, v8, v0

    .line 19
    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    cmp-long v2, v10, v0

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    const/high16 v0, -0x40800000    # -1.0f

    .line 27
    .line 28
    cmpl-float v0, p5, v0

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    const/high16 v5, -0x40800000    # -1.0f

    .line 33
    .line 34
    const/high16 v6, -0x40800000    # -1.0f

    .line 35
    .line 36
    const-wide/16 v1, -0x1

    .line 37
    .line 38
    const-wide/16 v3, -0x1

    .line 39
    .line 40
    move-object v0, p0

    .line 41
    invoke-virtual/range {v0 .. v6}, Ls5/d;->b(JJFF)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    iget-wide v2, v7, Ls5/d;->b:J

    .line 50
    .line 51
    sub-long v4, v0, v2

    .line 52
    .line 53
    iget v6, v7, Ls5/d;->d:I

    .line 54
    .line 55
    int-to-long v12, v6

    .line 56
    const/high16 v14, 0x3f800000    # 1.0f

    .line 57
    .line 58
    cmp-long v6, v4, v12

    .line 59
    .line 60
    if-gez v6, :cond_2

    .line 61
    .line 62
    cmp-long v4, v8, v10

    .line 63
    .line 64
    if-eqz v4, :cond_2

    .line 65
    .line 66
    cmpl-float v4, p5, v14

    .line 67
    .line 68
    if-ltz v4, :cond_4

    .line 69
    .line 70
    :cond_2
    sub-long/2addr v0, v2

    .line 71
    const-wide/16 v2, 0x0

    .line 72
    .line 73
    cmp-long v4, v0, v2

    .line 74
    .line 75
    if-nez v4, :cond_3

    .line 76
    .line 77
    const-wide/16 v2, 0x1

    .line 78
    .line 79
    add-long/2addr v0, v2

    .line 80
    :cond_3
    iget-wide v2, v7, Ls5/d;->c:J

    .line 81
    .line 82
    sub-long v2, v8, v2

    .line 83
    .line 84
    div-long/2addr v2, v0

    .line 85
    long-to-float v6, v2

    .line 86
    move-object v0, p0

    .line 87
    move-wide/from16 v1, p1

    .line 88
    .line 89
    move-wide/from16 v3, p3

    .line 90
    .line 91
    move/from16 v5, p5

    .line 92
    .line 93
    invoke-virtual/range {v0 .. v6}, Ls5/d;->b(JJFF)V

    .line 94
    .line 95
    .line 96
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 97
    .line 98
    .line 99
    move-result-wide v0

    .line 100
    iput-wide v0, v7, Ls5/d;->b:J

    .line 101
    .line 102
    iput-wide v8, v7, Ls5/d;->c:J

    .line 103
    .line 104
    :cond_4
    cmp-long v0, v8, v10

    .line 105
    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    cmpl-float v0, p5, v14

    .line 109
    .line 110
    if-ltz v0, :cond_6

    .line 111
    .line 112
    :cond_5
    invoke-virtual {p0}, Ls5/d;->c()V

    .line 113
    .line 114
    .line 115
    :cond_6
    return-void
.end method

.method public abstract b(JJFF)V
.end method

.method public c()V
    .locals 0

    .line 1
    return-void
.end method

.method public d(J)V
    .locals 0

    .line 1
    return-void
.end method
