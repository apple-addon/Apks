.class public final synthetic Lla/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LI/c;

.field public final synthetic b:Lz0/D1;

.field public final synthetic c:F

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(LI/c;Lz0/D1;FZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/j;->a:LI/c;

    .line 5
    .line 6
    iput-object p2, p0, Lla/j;->b:Lz0/D1;

    .line 7
    .line 8
    iput p3, p0, Lla/j;->c:F

    .line 9
    .line 10
    iput-boolean p4, p0, Lla/j;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LV0/M;

    .line 2
    .line 3
    const-string v0, "$this$graphicsLayer"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lla/j;->a:LI/c;

    .line 9
    .line 10
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lla/j;->b:Lz0/D1;

    .line 21
    .line 22
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/lang/Number;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 33
    .line 34
    .line 35
    cmpg-float v3, v1, v2

    .line 36
    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v3, 0x0

    .line 42
    :goto_0
    if-eqz v3, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget v2, p0, Lla/j;->c:F

    .line 46
    .line 47
    div-float v2, v1, v2

    .line 48
    .line 49
    :goto_1
    const/high16 v4, 0x3f000000    # 0.5f

    .line 50
    .line 51
    const/4 v5, 0x0

    .line 52
    invoke-static {v4, v5}, LV0/q;->a(FF)J

    .line 53
    .line 54
    .line 55
    move-result-wide v6

    .line 56
    invoke-interface {p1, v6, v7}, LV0/M;->y0(J)V

    .line 57
    .line 58
    .line 59
    const/high16 v4, 0x43340000    # 180.0f

    .line 60
    .line 61
    invoke-static {v2, v4}, LNj/K;->b(FF)F

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    invoke-interface {p1, v6}, LV0/M;->r(F)V

    .line 66
    .line 67
    .line 68
    if-nez v3, :cond_2

    .line 69
    .line 70
    cmpl-float v7, v1, v5

    .line 71
    .line 72
    if-lez v7, :cond_2

    .line 73
    .line 74
    neg-float v1, v1

    .line 75
    const v7, 0x3ecccccd    # 0.4f

    .line 76
    .line 77
    .line 78
    mul-float/2addr v1, v7

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    move v1, v5

    .line 81
    :goto_2
    invoke-interface {p1, v1}, LV0/M;->F(F)V

    .line 82
    .line 83
    .line 84
    cmpl-float v0, v0, v5

    .line 85
    .line 86
    if-gtz v0, :cond_5

    .line 87
    .line 88
    if-nez v3, :cond_5

    .line 89
    .line 90
    cmpg-float v0, v2, v4

    .line 91
    .line 92
    const/high16 v1, 0x3f800000    # 1.0f

    .line 93
    .line 94
    if-gez v0, :cond_3

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    const v0, 0x3983126f    # 2.5E-4f

    .line 98
    .line 99
    .line 100
    invoke-static {v2, v4, v0, v1}, LI6/P;->a(FFFF)F

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    const v0, 0x3f866666    # 1.05f

    .line 105
    .line 106
    .line 107
    cmpl-float v3, v1, v0

    .line 108
    .line 109
    if-lez v3, :cond_4

    .line 110
    .line 111
    move v1, v0

    .line 112
    :cond_4
    :goto_3
    invoke-interface {p1, v1}, LV0/M;->r0(F)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p1, v1}, LV0/M;->f1(F)V

    .line 116
    .line 117
    .line 118
    :cond_5
    iget-boolean p0, p0, Lla/j;->d:Z

    .line 119
    .line 120
    if-eqz p0, :cond_9

    .line 121
    .line 122
    cmpg-float p0, v6, v5

    .line 123
    .line 124
    if-gtz p0, :cond_6

    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_6
    cmpg-float p0, v2, v4

    .line 128
    .line 129
    if-gez p0, :cond_7

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_7
    sub-float/2addr v2, v4

    .line 133
    const/high16 p0, 0x42c80000    # 100.0f

    .line 134
    .line 135
    mul-float/2addr v2, p0

    .line 136
    const v0, 0x3ada740e

    .line 137
    .line 138
    .line 139
    mul-float/2addr v2, v0

    .line 140
    invoke-static {v2, v5, p0}, Lui/j;->g(FFF)F

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    :goto_4
    invoke-interface {p1, v5}, LO1/c;->A1(F)F

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    float-to-int p0, p0

    .line 149
    if-lez p0, :cond_8

    .line 150
    .line 151
    sget-object v0, Lla/I;->e:Ljava/util/concurrent/ConcurrentHashMap;

    .line 152
    .line 153
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    new-instance v1, LBc/a;

    .line 158
    .line 159
    const/16 v2, 0x8

    .line 160
    .line 161
    invoke-direct {v1, v2}, LBc/a;-><init>(I)V

    .line 162
    .line 163
    .line 164
    new-instance v2, Lja/W;

    .line 165
    .line 166
    const/4 v3, 0x1

    .line 167
    invoke-direct {v2, v1, v3}, Lja/W;-><init>(Loi/l;I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, p0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    const-string v0, "computeIfAbsent(...)"

    .line 175
    .line 176
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    check-cast p0, LV0/u;

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_8
    const/4 p0, 0x0

    .line 183
    :goto_5
    invoke-interface {p1, p0}, LV0/M;->L(LV0/b0;)V

    .line 184
    .line 185
    .line 186
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 187
    .line 188
    return-object p0
.end method
