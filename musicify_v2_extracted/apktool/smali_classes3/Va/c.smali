.class public final synthetic LVa/c;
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
    iput p3, p0, LVa/c;->a:F

    .line 5
    .line 6
    iput-wide p1, p0, LVa/c;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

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
    const/4 v0, 0x2

    .line 9
    int-to-float v0, v0

    .line 10
    iget v1, p0, LVa/c;->a:F

    .line 11
    .line 12
    div-float/2addr v1, v0

    .line 13
    const v0, 0x3ecccccd    # 0.4f

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-wide v2, LV0/y;->h:J

    .line 21
    .line 22
    new-instance v4, LV0/y;

    .line 23
    .line 24
    invoke-direct {v4, v2, v3}, LV0/y;-><init>(J)V

    .line 25
    .line 26
    .line 27
    new-instance v5, Lkotlin/Pair;

    .line 28
    .line 29
    invoke-direct {v5, v0, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const v0, 0x3f19999a    # 0.6f

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const v4, 0x3c8f5c29    # 0.0175f

    .line 40
    .line 41
    .line 42
    iget-wide v6, p0, LVa/c;->b:J

    .line 43
    .line 44
    invoke-static {v6, v7, v4}, LV0/y;->b(JF)J

    .line 45
    .line 46
    .line 47
    move-result-wide v8

    .line 48
    new-instance p0, LV0/y;

    .line 49
    .line 50
    invoke-direct {p0, v8, v9}, LV0/y;-><init>(J)V

    .line 51
    .line 52
    .line 53
    move-wide v7, v6

    .line 54
    new-instance v6, Lkotlin/Pair;

    .line 55
    .line 56
    invoke-direct {v6, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const p0, 0x3f333334    # 0.70000005f

    .line 60
    .line 61
    .line 62
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    const v0, 0x3d0f5c29    # 0.035f

    .line 67
    .line 68
    .line 69
    invoke-static {v7, v8, v0}, LV0/y;->b(JF)J

    .line 70
    .line 71
    .line 72
    move-result-wide v9

    .line 73
    new-instance v0, LV0/y;

    .line 74
    .line 75
    invoke-direct {v0, v9, v10}, LV0/y;-><init>(J)V

    .line 76
    .line 77
    .line 78
    move-wide v8, v7

    .line 79
    new-instance v7, Lkotlin/Pair;

    .line 80
    .line 81
    invoke-direct {v7, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const p0, 0x3f3d70a4    # 0.74f

    .line 85
    .line 86
    .line 87
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    const v0, 0x3d8f5c29    # 0.07f

    .line 92
    .line 93
    .line 94
    invoke-static {v8, v9, v0}, LV0/y;->b(JF)J

    .line 95
    .line 96
    .line 97
    move-result-wide v10

    .line 98
    new-instance v0, LV0/y;

    .line 99
    .line 100
    invoke-direct {v0, v10, v11}, LV0/y;-><init>(J)V

    .line 101
    .line 102
    .line 103
    move-wide v9, v8

    .line 104
    new-instance v8, Lkotlin/Pair;

    .line 105
    .line 106
    invoke-direct {v8, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    const p0, 0x3f4ccccd    # 0.8f

    .line 110
    .line 111
    .line 112
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    const v0, 0x3e6eeeef

    .line 117
    .line 118
    .line 119
    invoke-static {v9, v10, v0}, LV0/y;->b(JF)J

    .line 120
    .line 121
    .line 122
    move-result-wide v11

    .line 123
    new-instance v0, LV0/y;

    .line 124
    .line 125
    invoke-direct {v0, v11, v12}, LV0/y;-><init>(J)V

    .line 126
    .line 127
    .line 128
    move-wide v10, v9

    .line 129
    new-instance v9, Lkotlin/Pair;

    .line 130
    .line 131
    invoke-direct {v9, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    const p0, 0x3f51eb85    # 0.82f

    .line 135
    .line 136
    .line 137
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    const v0, 0x3d4ccccd    # 0.05f

    .line 142
    .line 143
    .line 144
    invoke-static {v10, v11, v0}, LV0/y;->b(JF)J

    .line 145
    .line 146
    .line 147
    move-result-wide v10

    .line 148
    new-instance v0, LV0/y;

    .line 149
    .line 150
    invoke-direct {v0, v10, v11}, LV0/y;-><init>(J)V

    .line 151
    .line 152
    .line 153
    new-instance v10, Lkotlin/Pair;

    .line 154
    .line 155
    invoke-direct {v10, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    const/high16 p0, 0x3f800000    # 1.0f

    .line 159
    .line 160
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    new-instance v0, LV0/y;

    .line 165
    .line 166
    invoke-direct {v0, v2, v3}, LV0/y;-><init>(J)V

    .line 167
    .line 168
    .line 169
    new-instance v11, Lkotlin/Pair;

    .line 170
    .line 171
    invoke-direct {v11, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    filled-new-array/range {v5 .. v11}, [Lkotlin/Pair;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    const-wide/16 v2, 0x0

    .line 179
    .line 180
    const/16 v0, 0xa

    .line 181
    .line 182
    invoke-static {p0, v2, v3, v1, v0}, LV0/v$a;->f([Lkotlin/Pair;JFI)LV0/Z;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    new-instance v0, LVa/e;

    .line 187
    .line 188
    invoke-direct {v0, p0, v1}, LVa/e;-><init>(LV0/Z;F)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, v0}, LS0/f;->d(Loi/l;)Llh/f;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    return-object p0
.end method
