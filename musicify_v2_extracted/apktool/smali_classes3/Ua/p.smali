.class public final synthetic LUa/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/X;

.field public final synthetic b:I

.field public final synthetic c:LI/c;

.field public final synthetic d:LI/c;

.field public final synthetic e:F

.field public final synthetic f:LV0/v;

.field public final synthetic g:LV0/v;

.field public final synthetic h:LV0/v;

.field public final synthetic j:LX0/j;


# direct methods
.method public synthetic constructor <init>(LV0/X;ILI/c;LI/c;FLV0/v;LV0/v;LV0/v;LX0/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/p;->a:LV0/X;

    .line 5
    .line 6
    iput p2, p0, LUa/p;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LUa/p;->c:LI/c;

    .line 9
    .line 10
    iput-object p4, p0, LUa/p;->d:LI/c;

    .line 11
    .line 12
    iput p5, p0, LUa/p;->e:F

    .line 13
    .line 14
    iput-object p6, p0, LUa/p;->f:LV0/v;

    .line 15
    .line 16
    iput-object p7, p0, LUa/p;->g:LV0/v;

    .line 17
    .line 18
    iput-object p8, p0, LUa/p;->h:LV0/v;

    .line 19
    .line 20
    iput-object p9, p0, LUa/p;->j:LX0/j;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/c;

    .line 3
    .line 4
    const-string p1, "$this$onDrawWithContent"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0}, LX0/e;->c()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iget-object p1, p0, LUa/p;->c:LI/c;

    .line 14
    .line 15
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iget-object v3, p0, LUa/p;->d:LI/c;

    .line 26
    .line 27
    invoke-virtual {v3}, LI/c;->d()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/lang/Number;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    iget-object v11, p0, LUa/p;->a:LV0/X;

    .line 38
    .line 39
    const-string v4, "path"

    .line 40
    .line 41
    invoke-static {v11, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v4, p0, LUa/p;->b:I

    .line 45
    .line 46
    int-to-float v4, v4

    .line 47
    const v5, 0x40490fdb    # (float)Math.PI

    .line 48
    .line 49
    .line 50
    mul-float/2addr v4, v5

    .line 51
    const/16 v5, 0x20

    .line 52
    .line 53
    shr-long v5, v1, v5

    .line 54
    .line 55
    long-to-int v5, v5

    .line 56
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    const/16 v7, 0x1e

    .line 61
    .line 62
    int-to-float v8, v7

    .line 63
    div-float/2addr v6, v8

    .line 64
    invoke-interface {v11}, LV0/X;->reset()V

    .line 65
    .line 66
    .line 67
    float-to-double v8, v3

    .line 68
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    .line 69
    .line 70
    .line 71
    move-result-wide v8

    .line 72
    double-to-float v8, v8

    .line 73
    mul-float/2addr v8, p1

    .line 74
    iget v9, p0, LUa/p;->e:F

    .line 75
    .line 76
    add-float/2addr v8, v9

    .line 77
    const-wide v12, 0xffffffffL

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    and-long/2addr v1, v12

    .line 83
    long-to-int v1, v1

    .line 84
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    invoke-static {v8, v2}, Ljava/lang/Math;->min(FF)F

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    const/4 v8, 0x0

    .line 93
    invoke-static {v8, v2}, Ljava/lang/Math;->max(FF)F

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    invoke-interface {v11, v8, v2}, LV0/X;->J(FF)V

    .line 98
    .line 99
    .line 100
    const/4 v2, 0x1

    .line 101
    :goto_0
    int-to-float v10, v2

    .line 102
    mul-float/2addr v10, v6

    .line 103
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 104
    .line 105
    .line 106
    move-result v12

    .line 107
    div-float v12, v10, v12

    .line 108
    .line 109
    mul-float/2addr v12, v4

    .line 110
    add-float/2addr v12, v3

    .line 111
    float-to-double v12, v12

    .line 112
    invoke-static {v12, v13}, Ljava/lang/Math;->sin(D)D

    .line 113
    .line 114
    .line 115
    move-result-wide v12

    .line 116
    double-to-float v12, v12

    .line 117
    mul-float/2addr v12, p1

    .line 118
    add-float/2addr v12, v9

    .line 119
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 120
    .line 121
    .line 122
    move-result v13

    .line 123
    invoke-static {v12, v13}, Ljava/lang/Math;->min(FF)F

    .line 124
    .line 125
    .line 126
    move-result v12

    .line 127
    invoke-static {v8, v12}, Ljava/lang/Math;->max(FF)F

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    invoke-interface {v11, v10, v12}, LV0/X;->M(FF)V

    .line 132
    .line 133
    .line 134
    if-eq v2, v7, :cond_0

    .line 135
    .line 136
    add-int/lit8 v2, v2, 0x1

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_0
    const/4 v8, 0x0

    .line 140
    const/4 v9, 0x0

    .line 141
    iget-object v1, p0, LUa/p;->f:LV0/v;

    .line 142
    .line 143
    const-wide/16 v2, 0x0

    .line 144
    .line 145
    const-wide/16 v4, 0x0

    .line 146
    .line 147
    const/4 v6, 0x0

    .line 148
    const/4 v7, 0x0

    .line 149
    const/16 v10, 0x7e

    .line 150
    .line 151
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 152
    .line 153
    .line 154
    const/4 v9, 0x3

    .line 155
    iget-object v1, p0, LUa/p;->g:LV0/v;

    .line 156
    .line 157
    const v6, 0x3f4ccccd    # 0.8f

    .line 158
    .line 159
    .line 160
    const/16 v10, 0x36

    .line 161
    .line 162
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 163
    .line 164
    .line 165
    iget-object v4, p0, LUa/p;->j:LX0/j;

    .line 166
    .line 167
    const/4 v5, 0x0

    .line 168
    const/16 v6, 0xe

    .line 169
    .line 170
    iget-object v2, p0, LUa/p;->h:LV0/v;

    .line 171
    .line 172
    const v3, 0x3f4ccccd    # 0.8f

    .line 173
    .line 174
    .line 175
    const/16 v7, 0x10

    .line 176
    .line 177
    move-object v1, v11

    .line 178
    invoke-static/range {v0 .. v7}, LX0/e;->A(LX0/e;LV0/X;LV0/v;FLX0/f;LV0/z;II)V

    .line 179
    .line 180
    .line 181
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0
.end method
