.class public final synthetic LK/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LV0/i0;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:LX0/j;


# direct methods
.method public synthetic constructor <init>(ZLV0/i0;JFFJJLX0/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LK/G;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LK/G;->b:LV0/i0;

    .line 7
    .line 8
    iput-wide p3, p0, LK/G;->c:J

    .line 9
    .line 10
    iput p5, p0, LK/G;->d:F

    .line 11
    .line 12
    iput p6, p0, LK/G;->e:F

    .line 13
    .line 14
    iput-wide p7, p0, LK/G;->f:J

    .line 15
    .line 16
    iput-wide p9, p0, LK/G;->g:J

    .line 17
    .line 18
    iput-object p11, p0, LK/G;->h:LX0/j;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LX0/c;

    .line 6
    .line 7
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 8
    .line 9
    .line 10
    iget-boolean v2, v0, LK/G;->a:Z

    .line 11
    .line 12
    move-object v3, v1

    .line 13
    iget-object v1, v0, LK/G;->b:LV0/i0;

    .line 14
    .line 15
    iget-wide v6, v0, LK/G;->c:J

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v10, 0x0

    .line 20
    const/4 v11, 0x0

    .line 21
    move-object v0, v3

    .line 22
    const-wide/16 v2, 0x0

    .line 23
    .line 24
    const-wide/16 v4, 0x0

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    const/16 v12, 0xf6

    .line 29
    .line 30
    invoke-static/range {v0 .. v12}, LX0/e;->O1(LX0/e;LV0/v;JJJFLX0/f;LV0/z;II)V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_1

    .line 34
    .line 35
    :cond_0
    const/16 v2, 0x20

    .line 36
    .line 37
    shr-long v4, v6, v2

    .line 38
    .line 39
    long-to-int v4, v4

    .line 40
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    iget v5, v0, LK/G;->d:F

    .line 45
    .line 46
    cmpg-float v4, v4, v5

    .line 47
    .line 48
    if-gez v4, :cond_1

    .line 49
    .line 50
    invoke-interface {v3}, LX0/e;->c()J

    .line 51
    .line 52
    .line 53
    move-result-wide v4

    .line 54
    shr-long/2addr v4, v2

    .line 55
    long-to-int v2, v4

    .line 56
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    iget v9, v0, LK/G;->e:F

    .line 61
    .line 62
    sub-float v11, v2, v9

    .line 63
    .line 64
    invoke-interface {v3}, LX0/e;->c()J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    const-wide v12, 0xffffffffL

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    and-long/2addr v4, v12

    .line 74
    long-to-int v0, v4

    .line 75
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    sub-float v12, v0, v9

    .line 80
    .line 81
    invoke-interface {v3}, LX0/e;->E1()LX0/a$b;

    .line 82
    .line 83
    .line 84
    move-result-object v14

    .line 85
    invoke-virtual {v14}, LX0/a$b;->d()J

    .line 86
    .line 87
    .line 88
    move-result-wide v4

    .line 89
    invoke-virtual {v14}, LX0/a$b;->a()LV0/x;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-interface {v0}, LV0/x;->save()V

    .line 94
    .line 95
    .line 96
    :try_start_0
    iget-object v8, v14, LX0/a$b;->a:LX0/b;

    .line 97
    .line 98
    const/4 v13, 0x0

    .line 99
    move v10, v9

    .line 100
    invoke-virtual/range {v8 .. v13}, LX0/b;->g(FFFFI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 101
    .line 102
    .line 103
    move-object v0, v3

    .line 104
    const-wide/16 v2, 0x0

    .line 105
    .line 106
    move-wide v8, v4

    .line 107
    const-wide/16 v4, 0x0

    .line 108
    .line 109
    move-wide v9, v8

    .line 110
    const/4 v8, 0x0

    .line 111
    move-wide v10, v9

    .line 112
    const/4 v9, 0x0

    .line 113
    move-wide v11, v10

    .line 114
    const/4 v10, 0x0

    .line 115
    move-wide v12, v11

    .line 116
    const/4 v11, 0x0

    .line 117
    move-wide v15, v12

    .line 118
    const/16 v12, 0xf6

    .line 119
    .line 120
    move-wide/from16 v17, v15

    .line 121
    .line 122
    :try_start_1
    invoke-static/range {v0 .. v12}, LX0/e;->O1(LX0/e;LV0/v;JJJFLX0/f;LV0/z;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 123
    .line 124
    .line 125
    move-wide/from16 v8, v17

    .line 126
    .line 127
    invoke-static {v14, v8, v9}, LH/a;->i(LX0/a$b;J)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :catchall_0
    move-exception v0

    .line 132
    move-wide/from16 v8, v17

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :catchall_1
    move-exception v0

    .line 136
    move-wide v8, v4

    .line 137
    :goto_0
    invoke-static {v14, v8, v9}, LH/a;->i(LX0/a$b;J)V

    .line 138
    .line 139
    .line 140
    throw v0

    .line 141
    :cond_1
    invoke-static {v6, v7, v5}, LK/E;->b(JF)J

    .line 142
    .line 143
    .line 144
    move-result-wide v6

    .line 145
    iget-object v9, v0, LK/G;->h:LX0/j;

    .line 146
    .line 147
    const/4 v10, 0x0

    .line 148
    const/4 v11, 0x0

    .line 149
    move-object v4, v3

    .line 150
    iget-wide v2, v0, LK/G;->f:J

    .line 151
    .line 152
    iget-wide v12, v0, LK/G;->g:J

    .line 153
    .line 154
    const/4 v8, 0x0

    .line 155
    move-object v0, v4

    .line 156
    move-wide v4, v12

    .line 157
    const/16 v12, 0xd0

    .line 158
    .line 159
    invoke-static/range {v0 .. v12}, LX0/e;->O1(LX0/e;LV0/v;JJJFLX0/f;LV0/z;II)V

    .line 160
    .line 161
    .line 162
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object v0
.end method
