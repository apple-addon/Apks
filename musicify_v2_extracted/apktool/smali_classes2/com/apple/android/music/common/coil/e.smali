.class public final Lcom/apple/android/music/common/coil/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld6/i;


# static fields
.field public static final a:Lcom/apple/android/music/common/coil/e;

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/coil/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/coil/e;->a:Lcom/apple/android/music/common/coil/e;

    .line 7
    .line 8
    const/16 v0, 0x32

    .line 9
    .line 10
    sput v0, Lcom/apple/android/music/common/coil/e;->b:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Ld6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object p0, p1, Ld6/k;->d:Li6/g;

    .line 2
    .line 3
    iget-object v0, p0, Li6/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v1, p1, Ld6/k;->e:Lj6/g;

    .line 6
    .line 7
    iget-object v2, v1, Lj6/g;->a:Lj6/a;

    .line 8
    .line 9
    instance-of v3, v2, Lj6/a$a;

    .line 10
    .line 11
    const/4 v4, -0x1

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    check-cast v2, Lj6/a$a;

    .line 15
    .line 16
    iget v2, v2, Lj6/a$a;->a:I

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v4

    .line 20
    :goto_0
    iget-object v1, v1, Lj6/g;->b:Lj6/a;

    .line 21
    .line 22
    instance-of v3, v1, Lj6/a$a;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    check-cast v1, Lj6/a$a;

    .line 27
    .line 28
    iget v4, v1, Lj6/a$a;->a:I

    .line 29
    .line 30
    :cond_1
    iget-object v1, p0, Li6/g;->y:Li6/l;

    .line 31
    .line 32
    iget-object v1, v1, Li6/l;->a:Ljava/util/Map;

    .line 33
    .line 34
    const-string v3, "coil_aspect_ratio"

    .line 35
    .line 36
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Li6/l$b;

    .line 41
    .line 42
    const/4 v3, 0x0

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iget-object v1, v1, Li6/l$b;->a:Ljava/lang/Object;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object v1, v3

    .line 49
    :goto_1
    check-cast v1, Ljava/lang/Float;

    .line 50
    .line 51
    iget-object v5, p0, Li6/g;->y:Li6/l;

    .line 52
    .line 53
    iget-object v5, v5, Li6/l;->a:Ljava/util/Map;

    .line 54
    .line 55
    const-string v6, "coil_file_format"

    .line 56
    .line 57
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Li6/l$b;

    .line 62
    .line 63
    if-eqz v5, :cond_3

    .line 64
    .line 65
    iget-object v5, v5, Li6/l$b;->a:Ljava/lang/Object;

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    move-object v5, v3

    .line 69
    :goto_2
    check-cast v5, Ljava/lang/String;

    .line 70
    .line 71
    iget-object v6, p0, Li6/g;->y:Li6/l;

    .line 72
    .line 73
    iget-object v6, v6, Li6/l;->a:Ljava/util/Map;

    .line 74
    .line 75
    const-string v7, "coil_crop_code"

    .line 76
    .line 77
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    check-cast v6, Li6/l$b;

    .line 82
    .line 83
    if-eqz v6, :cond_4

    .line 84
    .line 85
    iget-object v3, v6, Li6/l$b;->a:Ljava/lang/Object;

    .line 86
    .line 87
    :cond_4
    check-cast v3, Ljava/lang/String;

    .line 88
    .line 89
    if-lez v2, :cond_9

    .line 90
    .line 91
    if-lez v4, :cond_9

    .line 92
    .line 93
    instance-of v6, v0, Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v6, :cond_9

    .line 96
    .line 97
    check-cast v0, Ljava/lang/String;

    .line 98
    .line 99
    if-eqz v1, :cond_5

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    goto :goto_3

    .line 106
    :cond_5
    int-to-float v1, v2

    .line 107
    int-to-float v4, v4

    .line 108
    div-float/2addr v1, v4

    .line 109
    :goto_3
    sget v4, Lcom/apple/android/music/common/coil/e;->b:I

    .line 110
    .line 111
    rem-int v6, v2, v4

    .line 112
    .line 113
    if-eqz v6, :cond_6

    .line 114
    .line 115
    int-to-float v2, v2

    .line 116
    int-to-float v6, v4

    .line 117
    div-float/2addr v2, v6

    .line 118
    float-to-double v6, v2

    .line 119
    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    .line 120
    .line 121
    .line 122
    move-result-wide v6

    .line 123
    double-to-float v2, v6

    .line 124
    float-to-int v2, v2

    .line 125
    mul-int/2addr v2, v4

    .line 126
    :cond_6
    int-to-float v4, v2

    .line 127
    div-float/2addr v4, v1

    .line 128
    float-to-int v1, v4

    .line 129
    if-nez v5, :cond_7

    .line 130
    .line 131
    sget-object v4, Lcom/apple/android/music/common/coil/a;->JPG:Lcom/apple/android/music/common/coil/a;

    .line 132
    .line 133
    invoke-virtual {v4}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    :cond_7
    const-string v4, "{f}"

    .line 138
    .line 139
    invoke-static {v0, v4, v5}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    const-string v5, "{w}"

    .line 148
    .line 149
    invoke-static {v0, v5, v4}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    const-string v5, "{h}"

    .line 158
    .line 159
    invoke-static {v0, v5, v4}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    const-string v4, "{p3}"

    .line 164
    .line 165
    const-string v5, ""

    .line 166
    .line 167
    invoke-static {v0, v4, v5}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    if-nez v3, :cond_8

    .line 172
    .line 173
    move-object v3, v5

    .line 174
    :cond_8
    const-string v4, "{c}"

    .line 175
    .line 176
    invoke-static {v0, v4, v3}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    const-string v3, "/"

    .line 181
    .line 182
    const-string v4, "x"

    .line 183
    .line 184
    const-string v5, "bb"

    .line 185
    .line 186
    invoke-static {v3, v2, v4, v1, v5}, LB3/b;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    const-string v2, "/0x0bb"

    .line 191
    .line 192
    invoke-static {v0, v2, v1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {p0}, Li6/g;->a(Li6/g;)Li6/g$a;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    iput-object v0, p0, Li6/g$a;->c:Ljava/lang/Object;

    .line 201
    .line 202
    invoke-virtual {p0}, Li6/g$a;->a()Li6/g;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    check-cast p2, Lgi/c;

    .line 207
    .line 208
    invoke-virtual {p1, p0, p2}, Ld6/k;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    return-object p0

    .line 213
    :cond_9
    check-cast p2, Lgi/c;

    .line 214
    .line 215
    invoke-virtual {p1, p0, p2}, Ld6/k;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    return-object p0
.end method
