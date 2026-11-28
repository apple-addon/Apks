.class public abstract La1/l;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LV0/U;

.field public b:LV0/k;

.field public c:LV0/r;

.field public d:J

.field public e:J

.field public f:J

.field public g:LO1/n;

.field public h:F


# direct methods
.method public constructor <init>(LV0/U;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La1/l;->a:LV0/U;

    .line 5
    .line 6
    sget p1, LV0/y;->j:I

    .line 7
    .line 8
    sget-wide v0, LV0/y;->i:J

    .line 9
    .line 10
    iput-wide v0, p0, La1/l;->d:J

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    iput-wide v0, p0, La1/l;->e:J

    .line 15
    .line 16
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    iput-wide v0, p0, La1/l;->f:J

    .line 22
    .line 23
    sget-object p1, LO1/n;->Ltr:LO1/n;

    .line 24
    .line 25
    iput-object p1, p0, La1/l;->g:LO1/n;

    .line 26
    .line 27
    const/high16 p1, 0x3f800000    # 1.0f

    .line 28
    .line 29
    iput p1, p0, La1/l;->h:F

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public abstract a(LX0/e;JJLV0/k;)V
.end method

.method public final b(LX0/e;LV0/z;JJFI)V
    .locals 10

    .line 1
    move-wide v4, p5

    .line 2
    iget-object v1, p0, La1/l;->a:LV0/U;

    .line 3
    .line 4
    instance-of v6, v1, LV0/U$a;

    .line 5
    .line 6
    const/4 v7, 0x0

    .line 7
    const-wide/16 v8, 0x0

    .line 8
    .line 9
    if-eqz v6, :cond_0

    .line 10
    .line 11
    check-cast v1, LV0/U$a;

    .line 12
    .line 13
    iget-object v1, v1, LV0/U$a;->a:LV0/k;

    .line 14
    .line 15
    iput-object v1, p0, La1/l;->b:LV0/k;

    .line 16
    .line 17
    iput-wide v8, p0, La1/l;->e:J

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of v6, v1, LV0/U$c;

    .line 21
    .line 22
    if-eqz v6, :cond_2

    .line 23
    .line 24
    check-cast v1, LV0/U$c;

    .line 25
    .line 26
    iget-object v6, v1, LV0/U$c;->a:LU0/e;

    .line 27
    .line 28
    invoke-static {v6}, LEi/N;->f(LU0/e;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_1

    .line 33
    .line 34
    iput-object v7, p0, La1/l;->b:LV0/k;

    .line 35
    .line 36
    iget-object v1, v1, LV0/U$c;->a:LU0/e;

    .line 37
    .line 38
    iget-wide v8, v1, LU0/e;->e:J

    .line 39
    .line 40
    iput-wide v8, p0, La1/l;->e:J

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object v1, v1, LV0/U$c;->b:LV0/k;

    .line 44
    .line 45
    iput-object v1, p0, La1/l;->b:LV0/k;

    .line 46
    .line 47
    iput-wide v8, p0, La1/l;->e:J

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    instance-of v1, v1, LV0/U$b;

    .line 51
    .line 52
    if-eqz v1, :cond_9

    .line 53
    .line 54
    iput-object v7, p0, La1/l;->b:LV0/k;

    .line 55
    .line 56
    iput-wide v8, p0, La1/l;->e:J

    .line 57
    .line 58
    :goto_0
    if-eqz p2, :cond_3

    .line 59
    .line 60
    move-object v7, p2

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    const-wide/16 v8, 0x10

    .line 63
    .line 64
    cmp-long v1, v4, v8

    .line 65
    .line 66
    if-eqz v1, :cond_6

    .line 67
    .line 68
    iget-object v1, p0, La1/l;->c:LV0/r;

    .line 69
    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    iget-wide v6, p0, La1/l;->d:J

    .line 73
    .line 74
    invoke-static {v6, v7, v4, v5}, LV0/y;->c(JJ)Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-nez v6, :cond_5

    .line 79
    .line 80
    :cond_4
    new-instance v1, LV0/r;

    .line 81
    .line 82
    const/4 v6, 0x5

    .line 83
    invoke-direct {v1, v4, v5, v6}, LV0/r;-><init>(JI)V

    .line 84
    .line 85
    .line 86
    iput-wide v4, p0, La1/l;->d:J

    .line 87
    .line 88
    iput-object v1, p0, La1/l;->c:LV0/r;

    .line 89
    .line 90
    :cond_5
    move-object v7, v1

    .line 91
    :cond_6
    :goto_1
    iget-wide v4, p0, La1/l;->f:J

    .line 92
    .line 93
    const-wide v8, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    cmp-long v1, v4, v8

    .line 99
    .line 100
    if-nez v1, :cond_7

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_7
    invoke-static {v4, v5, p3, p4}, LU0/f;->a(JJ)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_8

    .line 108
    .line 109
    iget-object v1, p0, La1/l;->g:LO1/n;

    .line 110
    .line 111
    invoke-interface {p1}, LX0/e;->getLayoutDirection()LO1/n;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    if-ne v1, v4, :cond_8

    .line 116
    .line 117
    iget v1, p0, La1/l;->h:F

    .line 118
    .line 119
    invoke-interface {p1}, LO1/c;->getDensity()F

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    cmpg-float v1, v1, v4

    .line 124
    .line 125
    if-nez v1, :cond_8

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_8
    :goto_2
    iget-wide v4, p0, La1/l;->e:J

    .line 129
    .line 130
    iget-object v6, p0, La1/l;->b:LV0/k;

    .line 131
    .line 132
    move-object v0, p0

    .line 133
    move-object v1, p1

    .line 134
    move-wide v2, p3

    .line 135
    invoke-virtual/range {v0 .. v6}, La1/l;->a(LX0/e;JJLV0/k;)V

    .line 136
    .line 137
    .line 138
    iput-wide p3, p0, La1/l;->f:J

    .line 139
    .line 140
    invoke-interface {p1}, LX0/e;->getLayoutDirection()LO1/n;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    iput-object v1, p0, La1/l;->g:LO1/n;

    .line 145
    .line 146
    invoke-interface {p1}, LO1/c;->getDensity()F

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    iput v1, p0, La1/l;->h:F

    .line 151
    .line 152
    :goto_3
    iget-wide v2, p0, La1/l;->e:J

    .line 153
    .line 154
    iget-object v4, p0, La1/l;->b:LV0/k;

    .line 155
    .line 156
    move-object v0, p0

    .line 157
    move-object v1, p1

    .line 158
    move/from16 v5, p7

    .line 159
    .line 160
    move-object v6, v7

    .line 161
    move/from16 v7, p8

    .line 162
    .line 163
    invoke-virtual/range {v0 .. v7}, La1/l;->c(LX0/e;JLV0/k;FLV0/z;I)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_9
    new-instance v0, Lai/n;

    .line 168
    .line 169
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 170
    .line 171
    .line 172
    throw v0
.end method

.method public abstract c(LX0/e;JLV0/k;FLV0/z;I)V
.end method
