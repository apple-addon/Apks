.class public final Lׅ/za0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/n;
.implements Lׅ/kd0;
.implements Lׅ/sb1;


# static fields
.field public static final A:Lׅ/za0;

.field public static final B:Lׅ/za0;

.field public static final H:Lׅ/za0;

.field public static final K:Lׅ/za0;

.field public static final X:Lׅ/za0;

.field public static final x:Lׅ/za0;

.field public static final y:Lׅ/za0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/za0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/za0;->B:Lׅ/za0;

    .line 7
    .line 8
    new-instance v0, Lׅ/za0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/za0;->A:Lׅ/za0;

    .line 14
    .line 15
    new-instance v0, Lׅ/za0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/za0;->X:Lׅ/za0;

    .line 21
    .line 22
    new-instance v0, Lׅ/za0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/za0;->x:Lׅ/za0;

    .line 28
    .line 29
    new-instance v0, Lׅ/za0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/za0;->y:Lׅ/za0;

    .line 35
    .line 36
    new-instance v0, Lׅ/za0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/za0;->K:Lׅ/za0;

    .line 42
    .line 43
    new-instance v0, Lׅ/za0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/za0;->H:Lׅ/za0;

    .line 49
    .line 50
    return-void
.end method

.method public static final A(F)F
    .locals 3

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    div-float/2addr p0, v0

    .line 4
    const/high16 v0, 0x45160000    # 2400.0f

    .line 5
    .line 6
    const/high16 v1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    cmpl-float v2, p0, v1

    .line 9
    .line 10
    if-ltz v2, :cond_0

    .line 11
    .line 12
    sub-float/2addr p0, v1

    .line 13
    div-float/2addr p0, v1

    .line 14
    mul-float p0, p0, v0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    add-float/2addr p0, v0

    .line 18
    return p0

    .line 19
    :cond_0
    div-float/2addr p0, v1

    .line 20
    mul-float p0, p0, v0

    .line 21
    .line 22
    const/high16 v0, -0x3aea0000    # -2400.0f

    .line 23
    .line 24
    goto :goto_0
.end method

.method public static X(Landroid/content/Context;)Landroid/content/ComponentName;
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->X:Landroid/content/ComponentName;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/ComponentName;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-class v1, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, p0, v1}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->X:Landroid/content/ComponentName;

    .line 21
    .line 22
    :cond_0
    return-object v0
.end method

.method public static x(FFFF)Landroid/graphics/Path;
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2, p3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static final А(ILjava/util/Formatter;)Ljava/lang/String;
    .locals 8

    .line 1
    const/16 v0, 0x251c

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "null cannot be cast to non-null type java.lang.StringBuilder"

    .line 6
    .line 7
    const-string v4, "%.1fK"

    .line 8
    .line 9
    const-string v5, "%.0fK"

    .line 10
    .line 11
    const/high16 v6, 0x447a0000    # 1000.0f

    .line 12
    .line 13
    if-le p0, v0, :cond_1

    .line 14
    .line 15
    int-to-float p0, p0

    .line 16
    const/high16 v0, 0x43fa0000    # 500.0f

    .line 17
    .line 18
    div-float v0, p0, v0

    .line 19
    .line 20
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    const/high16 v7, 0x3f000000    # 0.5f

    .line 26
    .line 27
    mul-float v0, v0, v7

    .line 28
    .line 29
    div-float/2addr p0, v6

    .line 30
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    int-to-float p0, p0

    .line 35
    cmpg-float p0, p0, v0

    .line 36
    .line 37
    if-nez p0, :cond_0

    .line 38
    .line 39
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    new-array v0, v1, [Ljava/lang/Object;

    .line 44
    .line 45
    aput-object p0, v0, v2

    .line 46
    .line 47
    invoke-virtual {p1, v5, v0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    new-array v0, v1, [Ljava/lang/Object;

    .line 61
    .line 62
    aput-object p0, v0, v2

    .line 63
    .line 64
    invoke-virtual {p1, v4, v0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    :goto_0
    invoke-virtual {p1}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast p1, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 82
    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_1
    const/16 v0, 0x3b6

    .line 86
    .line 87
    if-le p0, v0, :cond_3

    .line 88
    .line 89
    int-to-float p0, p0

    .line 90
    const/high16 v0, 0x42c80000    # 100.0f

    .line 91
    .line 92
    div-float v0, p0, v0

    .line 93
    .line 94
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    int-to-float v0, v0

    .line 99
    const v7, 0x3dcccccd    # 0.1f

    .line 100
    .line 101
    .line 102
    mul-float v0, v0, v7

    .line 103
    .line 104
    div-float/2addr p0, v6

    .line 105
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    int-to-float p0, p0

    .line 110
    cmpg-float p0, p0, v0

    .line 111
    .line 112
    if-nez p0, :cond_2

    .line 113
    .line 114
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    new-array v0, v1, [Ljava/lang/Object;

    .line 119
    .line 120
    aput-object p0, v0, v2

    .line 121
    .line 122
    invoke-virtual {p1, v5, v0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    goto :goto_1

    .line 131
    :cond_2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    new-array v0, v1, [Ljava/lang/Object;

    .line 136
    .line 137
    aput-object p0, v0, v2

    .line 138
    .line 139
    invoke-virtual {p1, v4, v0}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-virtual {p0}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    :goto_1
    invoke-virtual {p1}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    check-cast p1, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 157
    .line 158
    .line 159
    return-object p0

    .line 160
    :cond_3
    const/16 p1, 0xc3

    .line 161
    .line 162
    if-le p0, p1, :cond_4

    .line 163
    .line 164
    int-to-float p0, p0

    .line 165
    const/high16 p1, 0x41200000    # 10.0f

    .line 166
    .line 167
    div-float/2addr p0, p1

    .line 168
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    mul-int/lit8 p0, p0, 0xa

    .line 173
    .line 174
    :cond_4
    const/16 p1, 0x5f

    .line 175
    .line 176
    if-le p0, p1, :cond_5

    .line 177
    .line 178
    int-to-float p0, p0

    .line 179
    const/high16 p1, 0x40a00000    # 5.0f

    .line 180
    .line 181
    div-float/2addr p0, p1

    .line 182
    invoke-static {p0}, Lkotlin/math/MathKt;->А(F)I

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    mul-int/lit8 p0, p0, 0x5

    .line 187
    .line 188
    :cond_5
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    return-object p0
.end method

.method public static Х(Z[Lcom/maxmpz/dsp/data/Band;)Lׅ/iq;
    .locals 6

    .line 1
    new-instance v0, Lׅ/iq;

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    const/4 v2, -0x1

    .line 5
    invoke-direct {v0, v1, v2, v2}, Lׅ/iq;-><init>(III)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    array-length v2, p1

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    add-int/2addr v2, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    :goto_0
    new-array v1, v2, [Lcom/maxmpz/dsp/data/Band;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_1
    if-ge v3, v2, :cond_5

    .line 22
    .line 23
    if-eqz v3, :cond_3

    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    if-eq v3, v4, :cond_2

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    add-int/lit8 v4, v3, -0x2

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    move v4, v3

    .line 34
    :goto_2
    aget-object v4, p1, v4

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_2
    iget-object v4, v0, Lׅ/iq;->y:Lcom/maxmpz/dsp/data/Band;

    .line 38
    .line 39
    if-nez p0, :cond_4

    .line 40
    .line 41
    array-length v5, p1

    .line 42
    if-ge v3, v5, :cond_4

    .line 43
    .line 44
    aget-object v5, p1, v3

    .line 45
    .line 46
    iget v5, v5, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 47
    .line 48
    invoke-virtual {v4, v5}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    iget-object v4, v0, Lׅ/iq;->x:Lcom/maxmpz/dsp/data/Band;

    .line 53
    .line 54
    if-nez p0, :cond_4

    .line 55
    .line 56
    array-length v5, p1

    .line 57
    if-ge v3, v5, :cond_4

    .line 58
    .line 59
    aget-object v5, p1, v3

    .line 60
    .line 61
    iget v5, v5, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 62
    .line 63
    invoke-virtual {v4, v5}, Lcom/maxmpz/dsp/data/Band;->у(F)Z

    .line 64
    .line 65
    .line 66
    :cond_4
    :goto_3
    aput-object v4, v1, v3

    .line 67
    .line 68
    add-int/lit8 v3, v3, 0x1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_5
    iput-object v1, v0, Lׅ/iq;->X:[Lcom/maxmpz/dsp/data/Band;

    .line 72
    .line 73
    return-object v0
.end method

.method public static final х(Landroid/content/Context;Landroid/content/ComponentName;Landroid/content/Intent;)Landroid/content/Intent;
    .locals 13

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/player/PowerampAPIReceiver;->X:Landroid/content/ComponentName;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p2, v1}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lׅ/lc;

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    invoke-direct {v2, v3}, Lׅ/lc;-><init>(I)V

    .line 19
    .line 20
    .line 21
    new-instance v4, Lׅ/lc;

    .line 22
    .line 23
    const/4 v5, 0x3

    .line 24
    invoke-direct {v4, v5}, Lׅ/lc;-><init>(I)V

    .line 25
    .line 26
    .line 27
    new-instance v6, Lׅ/lc;

    .line 28
    .line 29
    invoke-direct {v6, v3}, Lׅ/lc;-><init>(I)V

    .line 30
    .line 31
    .line 32
    new-instance v7, Lׅ/lc;

    .line 33
    .line 34
    invoke-direct {v7, v3}, Lׅ/lc;-><init>(I)V

    .line 35
    .line 36
    .line 37
    new-instance v8, Lׅ/lc;

    .line 38
    .line 39
    invoke-direct {v8, v3}, Lׅ/lc;-><init>(I)V

    .line 40
    .line 41
    .line 42
    new-instance v9, Lׅ/lc;

    .line 43
    .line 44
    const/4 v10, 0x4

    .line 45
    invoke-direct {v9, v10}, Lׅ/lc;-><init>(I)V

    .line 46
    .line 47
    .line 48
    new-instance v10, Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    new-instance v11, Lׅ/lc;

    .line 54
    .line 55
    invoke-direct {v11, v5}, Lׅ/lc;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    new-instance v5, Lׅ/cg0;

    .line 62
    .line 63
    const/4 v12, 0x0

    .line 64
    invoke-direct {v5, v1, v12}, Lׅ/cg0;-><init>(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v9, v5}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    new-instance v9, Lׅ/cg0;

    .line 72
    .line 73
    invoke-direct {v9, v1, v3}, Lׅ/cg0;-><init>(Ljava/lang/String;I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {v8, v9}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    instance-of v3, p0, Landroid/app/Application;

    .line 81
    .line 82
    if-nez v3, :cond_0

    .line 83
    .line 84
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    :cond_0
    const-string v3, "RestLibrary"

    .line 89
    .line 90
    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    check-cast p0, Lׅ/bf1;

    .line 95
    .line 96
    if-eqz p0, :cond_1

    .line 97
    .line 98
    iget-object p0, p0, Lׅ/bf1;->B:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    new-instance v3, Lׅ/cg0;

    .line 104
    .line 105
    const/4 v8, 0x1

    .line 106
    invoke-direct {v3, p0, v8}, Lׅ/cg0;-><init>(Ljava/lang/String;I)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v4, v3}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    new-instance v3, Lׅ/lc;

    .line 114
    .line 115
    const/4 v4, 0x6

    .line 116
    invoke-direct {v3, v4}, Lׅ/lc;-><init>(I)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v6, v3}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    new-instance v6, Lׅ/lc;

    .line 124
    .line 125
    invoke-direct {v6, v4}, Lׅ/lc;-><init>(I)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v2, v6}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    new-instance v6, Lׅ/lc;

    .line 133
    .line 134
    const/4 v9, 0x7

    .line 135
    invoke-direct {v6, v9}, Lׅ/lc;-><init>(I)V

    .line 136
    .line 137
    .line 138
    invoke-interface {p0, v6}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    new-instance v6, Lׅ/lc;

    .line 143
    .line 144
    invoke-direct {v6, v4}, Lׅ/lc;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v7, v6}, Lׅ/a71;->В(Lׅ/a71;)Lׅ/z61;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    new-instance v6, Lׅ/dg0;

    .line 152
    .line 153
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 154
    .line 155
    .line 156
    const/4 v7, -0x1

    .line 157
    iput v7, v6, Lׅ/dg0;->В:I

    .line 158
    .line 159
    iput-object v2, v6, Lׅ/dg0;->B:Lׅ/a71;

    .line 160
    .line 161
    iput-object p0, v6, Lׅ/dg0;->А:Lׅ/a71;

    .line 162
    .line 163
    iput-object v3, v6, Lׅ/dg0;->A:Lׅ/a71;

    .line 164
    .line 165
    iput-object v4, v6, Lׅ/dg0;->х:Lׅ/a71;

    .line 166
    .line 167
    iput-object v1, v6, Lׅ/dg0;->Х:Lׅ/a71;

    .line 168
    .line 169
    iput-object v5, v6, Lׅ/dg0;->X:Lׅ/a71;

    .line 170
    .line 171
    iput-object v10, v6, Lׅ/dg0;->x:Ljava/util/HashMap;

    .line 172
    .line 173
    iput-boolean v8, v6, Lׅ/dg0;->y:Z

    .line 174
    .line 175
    iput-object v11, v6, Lׅ/dg0;->у:Lׅ/lc;

    .line 176
    .line 177
    iput-boolean v8, v6, Lׅ/dg0;->К:Z

    .line 178
    .line 179
    iput-boolean v8, v6, Lׅ/dg0;->K:Z

    .line 180
    .line 181
    invoke-virtual {v6, p2}, Lׅ/dg0;->В(Landroid/content/Intent;)Landroid/content/Intent;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-virtual {p0, v0}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 189
    .line 190
    .line 191
    return-object p0

    .line 192
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 193
    .line 194
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 195
    .line 196
    .line 197
    throw p0
.end method


# virtual methods
.method public B(Ljava/lang/String;)Lׅ/vv0;
    .locals 0

    .line 1
    sget-object p1, Lׅ/tv0;->A:Lׅ/tv0;

    .line 2
    .line 3
    return-object p1
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lׅ/rv2;

    .line 2
    .line 3
    check-cast p2, Lׅ/b02;

    .line 4
    .line 5
    sget-object v0, Lׅ/hi2;->h:Lׅ/zm0;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v0, v1, v1, v2, v3}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lׅ/pe2;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1, v0}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v3, v1}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-virtual {p2, p1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public В(Lׅ/q;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p2}, Lׅ/fk1;->c(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Lcom/maxmpz/audioplayer/jni/NativeUtils;->native_file_exists(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x1

    .line 13
    return p1
.end method
