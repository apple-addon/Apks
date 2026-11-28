.class public final LEi/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJd/b;
.implements Lle/n;


# static fields
.field public static final synthetic a:LEi/N;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LEi/N;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LEi/N;->a:LEi/N;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(LU0/d;JJJJ)LU0/e;
    .locals 13

    .line 1
    new-instance v0, LU0/e;

    .line 2
    .line 3
    iget v3, p0, LU0/d;->c:F

    .line 4
    .line 5
    iget v4, p0, LU0/d;->d:F

    .line 6
    .line 7
    iget v1, p0, LU0/d;->a:F

    .line 8
    .line 9
    iget v2, p0, LU0/d;->b:F

    .line 10
    .line 11
    move-wide v5, p1

    .line 12
    move-wide/from16 v7, p3

    .line 13
    .line 14
    move-wide/from16 v9, p5

    .line 15
    .line 16
    move-wide/from16 v11, p7

    .line 17
    .line 18
    invoke-direct/range {v0 .. v12}, LU0/e;-><init>(FFFFJJJJ)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static final b(FFFFJ)LU0/e;
    .locals 17

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long v1, p4, v0

    .line 4
    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-wide v2, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long v4, p4, v2

    .line 16
    .line 17
    long-to-int v4, v4

    .line 18
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    int-to-long v5, v1

    .line 27
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-long v7, v1

    .line 32
    shl-long v0, v5, v0

    .line 33
    .line 34
    and-long/2addr v2, v7

    .line 35
    or-long v9, v0, v2

    .line 36
    .line 37
    new-instance v4, LU0/e;

    .line 38
    .line 39
    move-wide v11, v9

    .line 40
    move-wide v13, v9

    .line 41
    move-wide v15, v9

    .line 42
    move/from16 v5, p0

    .line 43
    .line 44
    move/from16 v6, p1

    .line 45
    .line 46
    move/from16 v7, p2

    .line 47
    .line 48
    move/from16 v8, p3

    .line 49
    .line 50
    invoke-direct/range {v4 .. v16}, LU0/e;-><init>(FFFFJJJJ)V

    .line 51
    .line 52
    .line 53
    return-object v4
.end method

.method public static final c(LEi/J;Ldj/c;Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p0, LEi/O;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast p0, LEi/O;

    .line 16
    .line 17
    invoke-interface {p0, p1, p2}, LEi/O;->c(Ldj/c;Ljava/util/ArrayList;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-interface {p0, p1}, LEi/J;->b(Ldj/c;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ljava/util/Collection;

    .line 26
    .line 27
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static final d(Ljava/util/concurrent/Executor;)LNj/C;
    .locals 1

    .line 1
    instance-of v0, p0, LNj/X;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LNj/X;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v0, v0, LNj/X;->a:LNj/C;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    return-object v0

    .line 18
    :cond_2
    :goto_1
    new-instance v0, LNj/j0;

    .line 19
    .line 20
    invoke-direct {v0, p0}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public static final e(LEi/J;Ldj/c;)Z
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p0, LEi/O;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast p0, LEi/O;

    .line 16
    .line 17
    invoke-interface {p0, p1}, LEi/O;->a(Ldj/c;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    invoke-static {p0, p1}, LEi/N;->g(LEi/J;Ldj/c;)Ljava/util/ArrayList;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
.end method

.method public static final f(LU0/e;)Z
    .locals 6

    .line 1
    iget-wide v0, p0, LU0/e;->e:J

    .line 2
    .line 3
    const/16 v2, 0x20

    .line 4
    .line 5
    ushr-long v2, v0, v2

    .line 6
    .line 7
    const-wide v4, 0xffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    and-long/2addr v4, v0

    .line 13
    cmp-long v2, v2, v4

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    iget-wide v2, p0, LU0/e;->f:J

    .line 18
    .line 19
    cmp-long v2, v0, v2

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    iget-wide v2, p0, LU0/e;->g:J

    .line 24
    .line 25
    cmp-long v2, v0, v2

    .line 26
    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    iget-wide v2, p0, LU0/e;->h:J

    .line 30
    .line 31
    cmp-long p0, v0, v2

    .line 32
    .line 33
    if-nez p0, :cond_0

    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    return p0

    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    return p0
.end method

.method public static final g(LEi/J;Ldj/c;)Ljava/util/ArrayList;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1, v0}, LEi/N;->c(LEi/J;Ldj/c;Ljava/util/ArrayList;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public static final h(Landroid/view/View;Le/C;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a0b60

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final i(I)Landroid/graphics/BlendMode;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Landroid/graphics/BlendMode;->CLEAR:Landroid/graphics/BlendMode;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const/16 v0, 0x1b

    .line 7
    .line 8
    if-ne p0, v0, :cond_1

    .line 9
    .line 10
    sget-object p0, Landroid/graphics/BlendMode;->COLOR:Landroid/graphics/BlendMode;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_1
    const/16 v0, 0x13

    .line 14
    .line 15
    if-ne p0, v0, :cond_2

    .line 16
    .line 17
    sget-object p0, Landroid/graphics/BlendMode;->COLOR_BURN:Landroid/graphics/BlendMode;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_2
    const/16 v0, 0x12

    .line 21
    .line 22
    if-ne p0, v0, :cond_3

    .line 23
    .line 24
    sget-object p0, Landroid/graphics/BlendMode;->COLOR_DODGE:Landroid/graphics/BlendMode;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_3
    const/16 v0, 0x10

    .line 28
    .line 29
    if-ne p0, v0, :cond_4

    .line 30
    .line 31
    sget-object p0, Landroid/graphics/BlendMode;->DARKEN:Landroid/graphics/BlendMode;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_4
    const/16 v0, 0x16

    .line 35
    .line 36
    if-ne p0, v0, :cond_5

    .line 37
    .line 38
    sget-object p0, Landroid/graphics/BlendMode;->DIFFERENCE:Landroid/graphics/BlendMode;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_5
    const/4 v0, 0x2

    .line 42
    if-ne p0, v0, :cond_6

    .line 43
    .line 44
    sget-object p0, Landroid/graphics/BlendMode;->DST:Landroid/graphics/BlendMode;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_6
    const/16 v0, 0xa

    .line 48
    .line 49
    if-ne p0, v0, :cond_7

    .line 50
    .line 51
    sget-object p0, Landroid/graphics/BlendMode;->DST_ATOP:Landroid/graphics/BlendMode;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_7
    const/4 v0, 0x6

    .line 55
    if-ne p0, v0, :cond_8

    .line 56
    .line 57
    sget-object p0, Landroid/graphics/BlendMode;->DST_IN:Landroid/graphics/BlendMode;

    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_8
    const/16 v0, 0x8

    .line 61
    .line 62
    if-ne p0, v0, :cond_9

    .line 63
    .line 64
    sget-object p0, Landroid/graphics/BlendMode;->DST_OUT:Landroid/graphics/BlendMode;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_9
    const/4 v0, 0x4

    .line 68
    if-ne p0, v0, :cond_a

    .line 69
    .line 70
    sget-object p0, Landroid/graphics/BlendMode;->DST_OVER:Landroid/graphics/BlendMode;

    .line 71
    .line 72
    return-object p0

    .line 73
    :cond_a
    const/16 v0, 0x17

    .line 74
    .line 75
    if-ne p0, v0, :cond_b

    .line 76
    .line 77
    sget-object p0, Landroid/graphics/BlendMode;->EXCLUSION:Landroid/graphics/BlendMode;

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_b
    const/16 v0, 0x14

    .line 81
    .line 82
    if-ne p0, v0, :cond_c

    .line 83
    .line 84
    sget-object p0, Landroid/graphics/BlendMode;->HARD_LIGHT:Landroid/graphics/BlendMode;

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_c
    const/16 v0, 0x19

    .line 88
    .line 89
    if-ne p0, v0, :cond_d

    .line 90
    .line 91
    sget-object p0, Landroid/graphics/BlendMode;->HUE:Landroid/graphics/BlendMode;

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_d
    const/16 v0, 0x11

    .line 95
    .line 96
    if-ne p0, v0, :cond_e

    .line 97
    .line 98
    sget-object p0, Landroid/graphics/BlendMode;->LIGHTEN:Landroid/graphics/BlendMode;

    .line 99
    .line 100
    return-object p0

    .line 101
    :cond_e
    const/16 v0, 0x1c

    .line 102
    .line 103
    if-ne p0, v0, :cond_f

    .line 104
    .line 105
    sget-object p0, Landroid/graphics/BlendMode;->LUMINOSITY:Landroid/graphics/BlendMode;

    .line 106
    .line 107
    return-object p0

    .line 108
    :cond_f
    const/16 v0, 0xd

    .line 109
    .line 110
    if-ne p0, v0, :cond_10

    .line 111
    .line 112
    sget-object p0, Landroid/graphics/BlendMode;->MODULATE:Landroid/graphics/BlendMode;

    .line 113
    .line 114
    return-object p0

    .line 115
    :cond_10
    const/16 v0, 0x18

    .line 116
    .line 117
    if-ne p0, v0, :cond_11

    .line 118
    .line 119
    sget-object p0, Landroid/graphics/BlendMode;->MULTIPLY:Landroid/graphics/BlendMode;

    .line 120
    .line 121
    return-object p0

    .line 122
    :cond_11
    const/16 v0, 0xf

    .line 123
    .line 124
    if-ne p0, v0, :cond_12

    .line 125
    .line 126
    sget-object p0, Landroid/graphics/BlendMode;->OVERLAY:Landroid/graphics/BlendMode;

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_12
    const/16 v0, 0x1a

    .line 130
    .line 131
    if-ne p0, v0, :cond_13

    .line 132
    .line 133
    sget-object p0, Landroid/graphics/BlendMode;->SATURATION:Landroid/graphics/BlendMode;

    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_13
    const/16 v0, 0xe

    .line 137
    .line 138
    if-ne p0, v0, :cond_14

    .line 139
    .line 140
    sget-object p0, Landroid/graphics/BlendMode;->SCREEN:Landroid/graphics/BlendMode;

    .line 141
    .line 142
    return-object p0

    .line 143
    :cond_14
    const/16 v0, 0x15

    .line 144
    .line 145
    if-ne p0, v0, :cond_15

    .line 146
    .line 147
    sget-object p0, Landroid/graphics/BlendMode;->SOFT_LIGHT:Landroid/graphics/BlendMode;

    .line 148
    .line 149
    return-object p0

    .line 150
    :cond_15
    const/4 v0, 0x1

    .line 151
    if-ne p0, v0, :cond_16

    .line 152
    .line 153
    sget-object p0, Landroid/graphics/BlendMode;->SRC:Landroid/graphics/BlendMode;

    .line 154
    .line 155
    return-object p0

    .line 156
    :cond_16
    const/16 v0, 0x9

    .line 157
    .line 158
    if-ne p0, v0, :cond_17

    .line 159
    .line 160
    sget-object p0, Landroid/graphics/BlendMode;->SRC_ATOP:Landroid/graphics/BlendMode;

    .line 161
    .line 162
    return-object p0

    .line 163
    :cond_17
    const/4 v0, 0x5

    .line 164
    if-ne p0, v0, :cond_18

    .line 165
    .line 166
    sget-object p0, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    .line 167
    .line 168
    return-object p0

    .line 169
    :cond_18
    const/4 v0, 0x7

    .line 170
    if-ne p0, v0, :cond_19

    .line 171
    .line 172
    sget-object p0, Landroid/graphics/BlendMode;->SRC_OUT:Landroid/graphics/BlendMode;

    .line 173
    .line 174
    return-object p0

    .line 175
    :cond_19
    const/4 v0, 0x3

    .line 176
    if-ne p0, v0, :cond_1a

    .line 177
    .line 178
    sget-object p0, Landroid/graphics/BlendMode;->SRC_OVER:Landroid/graphics/BlendMode;

    .line 179
    .line 180
    return-object p0

    .line 181
    :cond_1a
    sget-object p0, Landroid/graphics/BlendMode;->SRC_IN:Landroid/graphics/BlendMode;

    .line 182
    .line 183
    return-object p0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, LVe/l;

    .line 2
    .line 3
    check-cast p1, Lge/K;

    .line 4
    .line 5
    sget-object p0, Lbe/Q;->H:Lge/b;

    .line 6
    .line 7
    invoke-virtual {p1}, Lne/b;->z()Landroid/os/IInterface;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lge/j;

    .line 12
    .line 13
    invoke-static {}, Lcom/google/android/gms/internal/cast/s2;->a()Lke/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/a;->s()Landroid/os/Parcel;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/cast/c0;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 22
    .line 23
    .line 24
    const/16 p1, 0x13

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/cast/a;->M3(Landroid/os/Parcel;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {p2, p0}, LVe/l;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 15

    .line 1
    new-instance p0, LB3/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v1, LEd/e;->DEFAULT:LEd/e;

    .line 12
    .line 13
    sget-object v7, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 14
    .line 15
    const-string v8, "Null flags"

    .line 16
    .line 17
    if-eqz v7, :cond_4

    .line 18
    .line 19
    new-instance v2, LNd/c;

    .line 20
    .line 21
    const-wide/16 v3, 0x7530

    .line 22
    .line 23
    const-wide/32 v5, 0x5265c00

    .line 24
    .line 25
    .line 26
    invoke-direct/range {v2 .. v7}, LNd/c;-><init>(JJLjava/util/Set;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    sget-object v1, LEd/e;->HIGHEST:LEd/e;

    .line 33
    .line 34
    if-eqz v7, :cond_3

    .line 35
    .line 36
    new-instance v2, LNd/c;

    .line 37
    .line 38
    const-wide/16 v3, 0x3e8

    .line 39
    .line 40
    const-wide/32 v5, 0x5265c00

    .line 41
    .line 42
    .line 43
    invoke-direct/range {v2 .. v7}, LNd/c;-><init>(JJLjava/util/Set;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    sget-object v1, LEd/e;->VERY_LOW:LEd/e;

    .line 50
    .line 51
    if-eqz v7, :cond_2

    .line 52
    .line 53
    sget-object v2, LNd/e$b;->DEVICE_IDLE:LNd/e$b;

    .line 54
    .line 55
    filled-new-array {v2}, [LNd/e$b;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    new-instance v3, Ljava/util/HashSet;

    .line 60
    .line 61
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-direct {v3, v2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 69
    .line 70
    .line 71
    move-result-object v14

    .line 72
    if-eqz v14, :cond_1

    .line 73
    .line 74
    new-instance v9, LNd/c;

    .line 75
    .line 76
    const-wide/32 v10, 0x5265c00

    .line 77
    .line 78
    .line 79
    const-wide/32 v12, 0x5265c00

    .line 80
    .line 81
    .line 82
    invoke-direct/range {v9 .. v14}, LNd/c;-><init>(JJLjava/util/Set;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-static {}, LEd/e;->values()[LEd/e;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    array-length v2, v2

    .line 101
    if-lt v1, v2, :cond_0

    .line 102
    .line 103
    new-instance v1, Ljava/util/HashMap;

    .line 104
    .line 105
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 106
    .line 107
    .line 108
    new-instance v1, LNd/b;

    .line 109
    .line 110
    invoke-direct {v1, p0, v0}, LNd/b;-><init>(LQd/a;Ljava/util/HashMap;)V

    .line 111
    .line 112
    .line 113
    return-object v1

    .line 114
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 115
    .line 116
    const-string v0, "Not all priorities have been configured"

    .line 117
    .line 118
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p0

    .line 122
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 123
    .line 124
    invoke-direct {p0, v8}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p0

    .line 128
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 129
    .line 130
    invoke-direct {p0, v8}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p0

    .line 134
    :cond_3
    new-instance p0, Ljava/lang/NullPointerException;

    .line 135
    .line 136
    invoke-direct {p0, v8}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0

    .line 140
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    .line 141
    .line 142
    invoke-direct {p0, v8}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p0
.end method
