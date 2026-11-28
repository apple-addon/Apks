.class public final synthetic LSb/g3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lw0/M4;

.field public final synthetic c:J

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(FLw0/M4;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/g3;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LSb/g3;->b:Lw0/M4;

    .line 7
    .line 8
    iput-wide p3, p0, LSb/g3;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, LSb/g3;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/e;

    .line 3
    .line 4
    const-string p1, "$this$Canvas"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LSb/g3;->b:Lw0/M4;

    .line 10
    .line 11
    invoke-virtual {p1}, Lw0/M4;->c()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-interface {v0}, LX0/e;->getLayoutDirection()LO1/n;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, LO1/n;->Rtl:LO1/n;

    .line 20
    .line 21
    if-ne v1, v2, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    invoke-interface {v0}, LX0/e;->t()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    const-wide v10, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v2, v10

    .line 36
    long-to-int v2, v2

    .line 37
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/4 v12, 0x0

    .line 42
    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    int-to-long v3, v3

    .line 47
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    int-to-long v5, v2

    .line 52
    const/16 v13, 0x20

    .line 53
    .line 54
    shl-long v2, v3, v13

    .line 55
    .line 56
    and-long v4, v5, v10

    .line 57
    .line 58
    or-long/2addr v2, v4

    .line 59
    invoke-interface {v0}, LX0/e;->c()J

    .line 60
    .line 61
    .line 62
    move-result-wide v4

    .line 63
    shr-long/2addr v4, v13

    .line 64
    long-to-int v4, v4

    .line 65
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    invoke-interface {v0}, LX0/e;->t()J

    .line 70
    .line 71
    .line 72
    move-result-wide v5

    .line 73
    and-long/2addr v5, v10

    .line 74
    long-to-int v5, v5

    .line 75
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    int-to-long v6, v4

    .line 84
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    int-to-long v4, v4

    .line 89
    shl-long/2addr v6, v13

    .line 90
    and-long/2addr v4, v10

    .line 91
    or-long/2addr v4, v6

    .line 92
    move-wide v7, v4

    .line 93
    move-wide v5, v2

    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    move-wide v3, v7

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    move-wide v3, v5

    .line 99
    :goto_1
    if-eqz v1, :cond_2

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_2
    move-wide v5, v7

    .line 103
    :goto_2
    iget v1, p0, LSb/g3;->a:F

    .line 104
    .line 105
    invoke-interface {v0, v1}, LO1/c;->A1(F)F

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    const/4 v8, 0x1

    .line 110
    const/16 v9, 0x1e0

    .line 111
    .line 112
    iget-wide v1, p0, LSb/g3;->c:J

    .line 113
    .line 114
    invoke-static/range {v0 .. v9}, LX0/e;->T0(LX0/e;JJJFII)V

    .line 115
    .line 116
    .line 117
    shr-long v1, v3, v13

    .line 118
    .line 119
    long-to-int v1, v1

    .line 120
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    shr-long v3, v5, v13

    .line 125
    .line 126
    long-to-int v3, v3

    .line 127
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    sub-float/2addr v4, v5

    .line 136
    mul-float/2addr v4, p1

    .line 137
    add-float/2addr v4, v2

    .line 138
    invoke-interface {v0}, LX0/e;->t()J

    .line 139
    .line 140
    .line 141
    move-result-wide v5

    .line 142
    and-long/2addr v5, v10

    .line 143
    long-to-int p1, v5

    .line 144
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    int-to-long v4, v2

    .line 153
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    int-to-long v8, p1

    .line 158
    shl-long/2addr v4, v13

    .line 159
    and-long/2addr v8, v10

    .line 160
    or-long v5, v4, v8

    .line 161
    .line 162
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    sub-float/2addr v2, v1

    .line 175
    mul-float/2addr v2, v12

    .line 176
    add-float/2addr v2, p1

    .line 177
    invoke-interface {v0}, LX0/e;->t()J

    .line 178
    .line 179
    .line 180
    move-result-wide v3

    .line 181
    and-long/2addr v3, v10

    .line 182
    long-to-int p1, v3

    .line 183
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    int-to-long v1, v1

    .line 192
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    int-to-long v3, p1

    .line 197
    shl-long/2addr v1, v13

    .line 198
    and-long/2addr v3, v10

    .line 199
    or-long/2addr v3, v1

    .line 200
    const/4 v8, 0x1

    .line 201
    const/16 v9, 0x1e0

    .line 202
    .line 203
    iget-wide v1, p0, LSb/g3;->d:J

    .line 204
    .line 205
    invoke-static/range {v0 .. v9}, LX0/e;->T0(LX0/e;JJJFII)V

    .line 206
    .line 207
    .line 208
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0
.end method
