.class public final LW8/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LW8/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LW8/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LW8/e;->a:LW8/e;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Lz0/n;)LW8/a;
    .locals 5

    .line 1
    const v0, 0x22a907ab

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/content/res/Configuration;

    .line 14
    .line 15
    iget v0, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 16
    .line 17
    int-to-float v0, v0

    .line 18
    const/4 v1, 0x0

    .line 19
    int-to-float v2, v1

    .line 20
    const/16 v3, 0x168

    .line 21
    .line 22
    int-to-float v3, v3

    .line 23
    invoke-static {v0, v2}, LO1/f;->a(FF)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v4, 0x1

    .line 28
    if-ltz v2, :cond_0

    .line 29
    .line 30
    invoke-static {v0, v3}, LO1/f;->a(FF)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-gez v2, :cond_0

    .line 35
    .line 36
    move v2, v4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v2, v1

    .line 39
    :goto_0
    if-eqz v2, :cond_1

    .line 40
    .line 41
    sget-object v1, LW8/a;->CLASS_1:LW8/a;

    .line 42
    .line 43
    goto/16 :goto_4

    .line 44
    .line 45
    :cond_1
    const/16 v2, 0x258

    .line 46
    .line 47
    int-to-float v2, v2

    .line 48
    invoke-static {v0, v3}, LO1/f;->a(FF)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-ltz v3, :cond_2

    .line 53
    .line 54
    invoke-static {v0, v2}, LO1/f;->a(FF)I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-gez v3, :cond_2

    .line 59
    .line 60
    move v3, v4

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    move v3, v1

    .line 63
    :goto_1
    if-eqz v3, :cond_3

    .line 64
    .line 65
    sget-object v1, LW8/a;->CLASS_2:LW8/a;

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_3
    const/16 v3, 0x2d7

    .line 69
    .line 70
    int-to-float v3, v3

    .line 71
    invoke-static {v0, v2}, LO1/f;->a(FF)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-ltz v2, :cond_4

    .line 76
    .line 77
    invoke-static {v0, v3}, LO1/f;->a(FF)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-gez v2, :cond_4

    .line 82
    .line 83
    move v2, v4

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    move v2, v1

    .line 86
    :goto_2
    if-eqz v2, :cond_5

    .line 87
    .line 88
    sget-object v1, LW8/a;->CLASS_3:LW8/a;

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_5
    const/16 v2, 0x3d6

    .line 92
    .line 93
    int-to-float v2, v2

    .line 94
    invoke-static {v0, v3}, LO1/f;->a(FF)I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-ltz v3, :cond_6

    .line 99
    .line 100
    invoke-static {v0, v2}, LO1/f;->a(FF)I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-gez v3, :cond_6

    .line 105
    .line 106
    move v3, v4

    .line 107
    goto :goto_3

    .line 108
    :cond_6
    move v3, v1

    .line 109
    :goto_3
    if-eqz v3, :cond_7

    .line 110
    .line 111
    sget-object v1, LW8/a;->CLASS_4:LW8/a;

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_7
    const/16 v3, 0x4ab

    .line 115
    .line 116
    int-to-float v3, v3

    .line 117
    invoke-static {v0, v2}, LO1/f;->a(FF)I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-ltz v2, :cond_8

    .line 122
    .line 123
    invoke-static {v0, v3}, LO1/f;->a(FF)I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-gez v2, :cond_8

    .line 128
    .line 129
    move v1, v4

    .line 130
    :cond_8
    if-eqz v1, :cond_9

    .line 131
    .line 132
    sget-object v1, LW8/a;->CLASS_5:LW8/a;

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_9
    sget-object v1, LW8/a;->CLASS_6:LW8/a;

    .line 136
    .line 137
    :goto_4
    invoke-static {v0}, LO1/f;->g(F)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    invoke-interface {p0}, Lz0/n;->J()V

    .line 144
    .line 145
    .line 146
    return-object v1
.end method

.method public static b(LW8/c;LW8/d;ZLz0/n;II)F
    .locals 7

    .line 1
    const v0, -0x1f775ee9

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 p5, p5, 0x4

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p5, :cond_0

    .line 11
    .line 12
    move p2, v0

    .line 13
    :cond_0
    sget-object p5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 14
    .line 15
    invoke-interface {p3, p5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p5

    .line 19
    check-cast p5, Landroid/content/res/Configuration;

    .line 20
    .line 21
    iget p5, p5, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 22
    .line 23
    int-to-float p5, p5

    .line 24
    sget-object v1, LW8/d;->Swiping:LW8/d;

    .line 25
    .line 26
    if-ne p1, v1, :cond_2

    .line 27
    .line 28
    const v1, -0x2b661bea

    .line 29
    .line 30
    .line 31
    invoke-interface {p3, v1}, Lz0/n;->P(I)V

    .line 32
    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    int-to-float p2, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    sget-object p2, LRb/n;->c:Lz0/E1;

    .line 39
    .line 40
    invoke-interface {p3, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Lbc/l;

    .line 45
    .line 46
    iget p2, p2, Lbc/l;->e:F

    .line 47
    .line 48
    :goto_0
    invoke-interface {p3}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    const p2, -0x2b638a41

    .line 53
    .line 54
    .line 55
    invoke-interface {p3, p2}, Lz0/n;->P(I)V

    .line 56
    .line 57
    .line 58
    sget-object p2, LRb/n;->c:Lz0/E1;

    .line 59
    .line 60
    invoke-interface {p3, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Lbc/l;

    .line 65
    .line 66
    iget p2, p2, Lbc/l;->c:F

    .line 67
    .line 68
    invoke-interface {p3}, Lz0/n;->J()V

    .line 69
    .line 70
    .line 71
    :goto_1
    sget-object v1, LW8/c;->full:LW8/c;

    .line 72
    .line 73
    if-ne p0, v1, :cond_3

    .line 74
    .line 75
    const v2, -0x2b61a755

    .line 76
    .line 77
    .line 78
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 79
    .line 80
    .line 81
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 82
    .line 83
    invoke-interface {p3, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Lbc/l;

    .line 88
    .line 89
    iget v2, v2, Lbc/l;->b:F

    .line 90
    .line 91
    sub-float/2addr v2, p2

    .line 92
    invoke-interface {p3}, Lz0/n;->J()V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    const v2, -0x2b6054c1

    .line 97
    .line 98
    .line 99
    invoke-interface {p3, v2}, Lz0/n;->P(I)V

    .line 100
    .line 101
    .line 102
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 103
    .line 104
    invoke-interface {p3, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    check-cast v2, Lbc/l;

    .line 109
    .line 110
    iget v2, v2, Lbc/l;->f:F

    .line 111
    .line 112
    invoke-interface {p3}, Lz0/n;->J()V

    .line 113
    .line 114
    .line 115
    :goto_2
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 116
    .line 117
    invoke-interface {p3, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    check-cast v4, Lbc/l;

    .line 122
    .line 123
    iget v4, v4, Lbc/l;->b:F

    .line 124
    .line 125
    const v5, -0x2ab0723c

    .line 126
    .line 127
    .line 128
    invoke-interface {p3, v5}, Lz0/n;->P(I)V

    .line 129
    .line 130
    .line 131
    sget-object v5, LW8/d;->Stacked:LW8/d;

    .line 132
    .line 133
    if-ne p1, v5, :cond_4

    .line 134
    .line 135
    invoke-interface {p3, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    check-cast v2, Lbc/l;

    .line 140
    .line 141
    iget v2, v2, Lbc/l;->b:F

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_4
    add-float/2addr v2, p2

    .line 145
    :goto_3
    invoke-interface {p3}, Lz0/n;->J()V

    .line 146
    .line 147
    .line 148
    sget-object v6, LW8/c;->edgeToEdge:LW8/c;

    .line 149
    .line 150
    if-ne p0, v6, :cond_5

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_5
    invoke-interface {p3, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    check-cast v3, Lbc/l;

    .line 158
    .line 159
    iget-object v3, v3, Lbc/l;->a:Loi/q;

    .line 160
    .line 161
    and-int/lit8 p4, p4, 0xe

    .line 162
    .line 163
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object p4

    .line 167
    invoke-interface {v3, p0, p3, p4}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p4

    .line 171
    check-cast p4, LW8/b;

    .line 172
    .line 173
    const/4 v3, 0x1

    .line 174
    if-eq p0, v1, :cond_6

    .line 175
    .line 176
    sget-object v6, LW8/c;->fullWidth:LW8/c;

    .line 177
    .line 178
    if-ne p0, v6, :cond_7

    .line 179
    .line 180
    :cond_6
    move v0, v3

    .line 181
    :cond_7
    const/high16 v6, 0x3f800000    # 1.0f

    .line 182
    .line 183
    if-eqz v0, :cond_8

    .line 184
    .line 185
    move v0, v6

    .line 186
    goto :goto_4

    .line 187
    :cond_8
    if-ne p1, v5, :cond_9

    .line 188
    .line 189
    iget v0, p4, LW8/b;->c:F

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_9
    iget v0, p4, LW8/b;->a:F

    .line 193
    .line 194
    :goto_4
    if-eq p1, v5, :cond_b

    .line 195
    .line 196
    if-eq p0, v1, :cond_b

    .line 197
    .line 198
    sget-object p1, LW8/c;->fullWidth:LW8/c;

    .line 199
    .line 200
    if-ne p0, p1, :cond_a

    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_a
    iget v6, p4, LW8/b;->b:F

    .line 204
    .line 205
    :cond_b
    :goto_5
    sub-float/2addr p5, v4

    .line 206
    sub-float/2addr p5, v2

    .line 207
    int-to-float p0, v3

    .line 208
    sub-float p0, v0, p0

    .line 209
    .line 210
    mul-float/2addr p0, p2

    .line 211
    sub-float/2addr p5, p0

    .line 212
    mul-float/2addr p5, v6

    .line 213
    div-float/2addr p5, v0

    .line 214
    :goto_6
    invoke-interface {p3}, Lz0/n;->J()V

    .line 215
    .line 216
    .line 217
    return p5
.end method

.method public static c(LW8/c;Lz0/n;I)I
    .locals 2

    .line 1
    const v0, -0x78093ddd

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lbc/l;

    .line 14
    .line 15
    iget-object v0, v0, Lbc/l;->a:Loi/q;

    .line 16
    .line 17
    and-int/lit8 p2, p2, 0xe

    .line 18
    .line 19
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-interface {v0, p0, p1, p2}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, LW8/b;

    .line 28
    .line 29
    iget p2, p0, LW8/b;->a:F

    .line 30
    .line 31
    iget p0, p0, LW8/b;->b:F

    .line 32
    .line 33
    div-float/2addr p2, p0

    .line 34
    float-to-double v0, p2

    .line 35
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    double-to-float p0, v0

    .line 40
    float-to-int p0, p0

    .line 41
    invoke-interface {p1}, Lz0/n;->J()V

    .line 42
    .line 43
    .line 44
    return p0
.end method
