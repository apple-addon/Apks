.class public final synthetic Lv7/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(JF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lv7/l;->a:F

    .line 5
    .line 6
    iput-wide p1, p0, Lv7/l;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, LS0/f;

    .line 2
    .line 3
    const-string v0, "$this$drawWithCache"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LS0/f;->getDensity()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget v1, p0, Lv7/l;->a:F

    .line 13
    .line 14
    mul-float/2addr v0, v1

    .line 15
    iget-object v1, p1, LS0/f;->a:LS0/b;

    .line 16
    .line 17
    invoke-interface {v1}, LS0/b;->c()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    const-wide v3, 0xffffffffL

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    and-long/2addr v1, v3

    .line 27
    long-to-int v1, v1

    .line 28
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    cmpl-float v2, v0, v1

    .line 33
    .line 34
    if-lez v2, :cond_0

    .line 35
    .line 36
    move v0, v1

    .line 37
    :cond_0
    const/16 v1, 0x14

    .line 38
    .line 39
    new-array v2, v1, [Lkotlin/Pair;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    :goto_0
    if-ge v5, v1, :cond_1

    .line 43
    .line 44
    int-to-float v6, v5

    .line 45
    int-to-float v7, v1

    .line 46
    const/high16 v8, 0x3f800000    # 1.0f

    .line 47
    .line 48
    sub-float/2addr v7, v8

    .line 49
    div-float/2addr v6, v7

    .line 50
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    iget-wide v8, p0, Lv7/l;->b:J

    .line 55
    .line 56
    invoke-static {v8, v9}, LV0/y;->d(J)F

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    sget-object v11, Lv7/p;->a:Landroid/view/animation/PathInterpolator;

    .line 61
    .line 62
    invoke-virtual {v11, v6}, Landroid/view/animation/PathInterpolator;->getInterpolation(F)F

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    mul-float/2addr v6, v10

    .line 67
    invoke-static {v8, v9, v6}, LV0/y;->b(JF)J

    .line 68
    .line 69
    .line 70
    move-result-wide v8

    .line 71
    new-instance v6, LV0/y;

    .line 72
    .line 73
    invoke-direct {v6, v8, v9}, LV0/y;-><init>(J)V

    .line 74
    .line 75
    .line 76
    new-instance v8, Lkotlin/Pair;

    .line 77
    .line 78
    invoke-direct {v8, v7, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    aput-object v8, v2, v5

    .line 82
    .line 83
    add-int/lit8 v5, v5, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    check-cast p0, [Lkotlin/Pair;

    .line 91
    .line 92
    iget-object v1, p1, LS0/f;->a:LS0/b;

    .line 93
    .line 94
    invoke-interface {v1}, LS0/b;->c()J

    .line 95
    .line 96
    .line 97
    move-result-wide v1

    .line 98
    and-long/2addr v1, v3

    .line 99
    long-to-int v1, v1

    .line 100
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    sub-float/2addr v1, v0

    .line 105
    iget-object v2, p1, LS0/f;->a:LS0/b;

    .line 106
    .line 107
    invoke-interface {v2}, LS0/b;->c()J

    .line 108
    .line 109
    .line 110
    move-result-wide v5

    .line 111
    and-long/2addr v5, v3

    .line 112
    long-to-int v2, v5

    .line 113
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    const/16 v5, 0x8

    .line 118
    .line 119
    invoke-static {p0, v1, v2, v5}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    iget-object p0, p1, LS0/f;->a:LS0/b;

    .line 124
    .line 125
    invoke-interface {p0}, LS0/b;->c()J

    .line 126
    .line 127
    .line 128
    move-result-wide v1

    .line 129
    and-long/2addr v1, v3

    .line 130
    long-to-int p0, v1

    .line 131
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    sub-float/2addr p0, v0

    .line 136
    const/4 v1, 0x0

    .line 137
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    int-to-long v1, v1

    .line 142
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    int-to-long v5, p0

    .line 147
    const/16 p0, 0x20

    .line 148
    .line 149
    shl-long/2addr v1, p0

    .line 150
    and-long/2addr v5, v3

    .line 151
    or-long v8, v1, v5

    .line 152
    .line 153
    iget-object v1, p1, LS0/f;->a:LS0/b;

    .line 154
    .line 155
    invoke-interface {v1}, LS0/b;->c()J

    .line 156
    .line 157
    .line 158
    move-result-wide v1

    .line 159
    shr-long/2addr v1, p0

    .line 160
    long-to-int v1, v1

    .line 161
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    int-to-long v1, v1

    .line 170
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    int-to-long v5, v0

    .line 175
    shl-long v0, v1, p0

    .line 176
    .line 177
    and-long v2, v5, v3

    .line 178
    .line 179
    or-long v10, v0, v2

    .line 180
    .line 181
    new-instance v6, Lv7/e;

    .line 182
    .line 183
    invoke-direct/range {v6 .. v11}, Lv7/e;-><init>(LV0/S;JJ)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v6}, LS0/f;->b(Loi/l;)Llh/f;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    return-object p0
.end method
