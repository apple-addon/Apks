.class public final Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lׅ/s9;


# static fields
.field public static final N:[Ljava/lang/String;


# instance fields
.field public D:Z

.field public E:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

.field public F:I

.field public G:Landroid/content/res/ColorStateList;

.field public volatile I:Z

.field public volatile J:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

.field public final L:Landroid/os/CancellationSignal;

.field public final M:Landroid/view/LayoutInflater;

.field public t:J

.field public u:Ljava/lang/String;

.field public v:I

.field public w:Lcom/maxmpz/widget/base/DialogBehavior;

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .line 1
    const-string v17, "Tbc"

    .line 2
    .line 3
    const-string v18, "Tbr"

    .line 4
    .line 5
    const-string v1, "L"

    .line 6
    .line 7
    const-string v2, "R"

    .line 8
    .line 9
    const-string v3, "C"

    .line 10
    .line 11
    const-string v4, "LFE"

    .line 12
    .line 13
    const-string v5, "Lb"

    .line 14
    .line 15
    const-string v6, "Rb"

    .line 16
    .line 17
    const-string v7, "Lc"

    .line 18
    .line 19
    const-string v8, "Rc"

    .line 20
    .line 21
    const-string v9, "Cb"

    .line 22
    .line 23
    const-string v10, "Ls"

    .line 24
    .line 25
    const-string v11, "Rs"

    .line 26
    .line 27
    const-string v12, "Tc"

    .line 28
    .line 29
    const-string v13, "Tfl"

    .line 30
    .line 31
    const-string v14, "Tfc"

    .line 32
    .line 33
    const-string v15, "Tfr"

    .line 34
    .line 35
    const-string v16, "Tbl"

    .line 36
    .line 37
    filled-new-array/range {v1 .. v18}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->N:[Ljava/lang/String;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, -0x1

    .line 5
    iput p2, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->v:I

    .line 6
    .line 7
    new-instance p2, Landroid/os/CancellationSignal;

    .line 8
    .line 9
    invoke-direct {p2}, Landroid/os/CancellationSignal;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->L:Landroid/os/CancellationSignal;

    .line 13
    .line 14
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    .line 19
    .line 20
    return-void
.end method

.method public static A1(DI)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p0, "-"

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-wide/high16 v0, -0x10000000000000L    # Double.NEGATIVE_INFINITY

    .line 11
    .line 12
    cmpg-double v2, p0, v0

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    const-string p0, "-\u221e"

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    const-wide/high16 v0, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 20
    .line 21
    cmpg-double v2, p0, v0

    .line 22
    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    const-string p0, "\u221e"

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_2
    const/4 v0, 0x0

    .line 29
    const/4 v1, 0x1

    .line 30
    if-nez p2, :cond_3

    .line 31
    .line 32
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-array p1, v1, [Ljava/lang/Object;

    .line 37
    .line 38
    aput-object p0, p1, v0

    .line 39
    .line 40
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string p1, "%.0f"

    .line 45
    .line 46
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_3
    if-ne p2, v1, :cond_4

    .line 52
    .line 53
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-array p1, v1, [Ljava/lang/Object;

    .line 58
    .line 59
    aput-object p0, p1, v0

    .line 60
    .line 61
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const-string p1, "%.1f"

    .line 66
    .line 67
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_4
    const/4 v2, -0x1

    .line 73
    if-ne p2, v2, :cond_5

    .line 74
    .line 75
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    new-array p1, v1, [Ljava/lang/Object;

    .line 80
    .line 81
    aput-object p0, p1, v0

    .line 82
    .line 83
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    const-string p1, "%+.1f"

    .line 88
    .line 89
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_5
    const/4 v2, 0x2

    .line 95
    if-ne p2, v2, :cond_6

    .line 96
    .line 97
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    new-array p1, v1, [Ljava/lang/Object;

    .line 102
    .line 103
    aput-object p0, p1, v0

    .line 104
    .line 105
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    const-string p1, "%.2f"

    .line 110
    .line 111
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0

    .line 116
    :cond_6
    invoke-static {p0, p1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    new-array p1, v1, [Ljava/lang/Object;

    .line 121
    .line 122
    aput-object p0, p1, v0

    .line 123
    .line 124
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    const-string p1, "%+.2f"

    .line 129
    .line 130
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method

.method public static B1(D)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    cmpg-double v2, p0, v0

    .line 10
    .line 11
    if-gez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    .line 15
    .line 16
    mul-double p0, p0, v0

    .line 17
    .line 18
    invoke-static {p0, p1}, Lkotlin/math/MathKt;->A(D)J

    .line 19
    .line 20
    .line 21
    move-result-wide p0

    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const/16 v1, 0xa

    .line 28
    .line 29
    int-to-long v1, v1

    .line 30
    div-long v3, p0, v1

    .line 31
    .line 32
    long-to-int v4, v3

    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-static {v0, v4, v3}, Lcom/maxmpz/utils/Utils;->х(Ljava/lang/StringBuilder;IZ)V

    .line 35
    .line 36
    .line 37
    const/16 v3, 0x2e

    .line 38
    .line 39
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    rem-long/2addr p0, v1

    .line 43
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    :goto_0
    const-string p0, "-"

    .line 52
    .line 53
    return-object p0
.end method


# virtual methods
.method public final C1(I)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->w:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget v1, v0, Lcom/maxmpz/widget/base/DialogBehavior;->f:I

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->D:Z

    .line 27
    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    const v2, 0x7f0800c2

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const v2, 0x7f0800c1

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 v3, 0x1

    .line 42
    new-array v3, v3, [Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    aput-object p1, v3, v4

    .line 46
    .line 47
    invoke-virtual {v1, v2, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/DialogBehavior;->C(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public final D1(I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_8

    .line 8
    .line 9
    :cond_0
    iget-object v2, v1, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->у:[D

    .line 10
    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    goto/16 :goto_8

    .line 14
    .line 15
    :cond_1
    iget-object v1, v1, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->К:[B

    .line 16
    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    goto/16 :goto_8

    .line 20
    .line 21
    :cond_2
    const/16 v3, 0x12

    .line 22
    .line 23
    aget-wide v3, v2, v3

    .line 24
    .line 25
    double-to-int v8, v3

    .line 26
    const v3, 0x7f0d07e4

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;

    .line 34
    .line 35
    if-eqz v3, :cond_b

    .line 36
    .line 37
    if-lez v8, :cond_b

    .line 38
    .line 39
    mul-int v5, p1, v8

    .line 40
    .line 41
    mul-int/lit16 v5, v5, 0x200

    .line 42
    .line 43
    const/16 v6, 0x13

    .line 44
    .line 45
    aget-wide v13, v2, v6

    .line 46
    .line 47
    const/16 v6, 0x14

    .line 48
    .line 49
    aget-wide v6, v2, v6

    .line 50
    .line 51
    if-lez v8, :cond_b

    .line 52
    .line 53
    mul-int/lit16 v2, v8, 0x200

    .line 54
    .line 55
    add-int v9, v5, v2

    .line 56
    .line 57
    array-length v10, v1

    .line 58
    if-le v9, v10, :cond_3

    .line 59
    .line 60
    goto :goto_5

    .line 61
    :cond_3
    iget-object v9, v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->y:[I

    .line 62
    .line 63
    if-eqz v9, :cond_4

    .line 64
    .line 65
    array-length v10, v9

    .line 66
    if-eq v10, v2, :cond_5

    .line 67
    .line 68
    :cond_4
    new-array v9, v2, [I

    .line 69
    .line 70
    iput-object v9, v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->y:[I

    .line 71
    .line 72
    :cond_5
    iget-object v2, v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->B:[I

    .line 73
    .line 74
    const/4 v10, 0x0

    .line 75
    :goto_0
    const/16 v12, 0x200

    .line 76
    .line 77
    if-ge v10, v8, :cond_7

    .line 78
    .line 79
    mul-int/lit16 v11, v10, 0x200

    .line 80
    .line 81
    add-int/2addr v11, v5

    .line 82
    const/16 v15, 0x1ff

    .line 83
    .line 84
    mul-int v15, v15, v8

    .line 85
    .line 86
    add-int/2addr v15, v10

    .line 87
    const/4 v4, 0x0

    .line 88
    :goto_1
    if-ge v4, v12, :cond_6

    .line 89
    .line 90
    add-int v16, v11, v4

    .line 91
    .line 92
    aget-byte v12, v1, v16

    .line 93
    .line 94
    and-int/lit16 v12, v12, 0xff

    .line 95
    .line 96
    aget v12, v2, v12

    .line 97
    .line 98
    aput v12, v9, v15

    .line 99
    .line 100
    sub-int/2addr v15, v8

    .line 101
    add-int/lit8 v4, v4, 0x1

    .line 102
    .line 103
    const/16 v12, 0x200

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_6
    add-int/lit8 v10, v10, 0x1

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_7
    iget-object v1, v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->x:Landroid/graphics/Bitmap;

    .line 110
    .line 111
    if-eqz v1, :cond_9

    .line 112
    .line 113
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-eq v2, v8, :cond_8

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_8
    const/16 v12, 0x200

    .line 121
    .line 122
    :goto_2
    move-object v5, v1

    .line 123
    move-wide v1, v6

    .line 124
    move-object v6, v9

    .line 125
    goto :goto_4

    .line 126
    :cond_9
    :goto_3
    if-eqz v1, :cond_a

    .line 127
    .line 128
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 129
    .line 130
    .line 131
    :cond_a
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 132
    .line 133
    const/16 v12, 0x200

    .line 134
    .line 135
    invoke-static {v8, v12, v1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    iput-object v1, v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->x:Landroid/graphics/Bitmap;

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :goto_4
    const/4 v9, 0x0

    .line 143
    const/4 v10, 0x0

    .line 144
    const/4 v7, 0x0

    .line 145
    move v11, v8

    .line 146
    invoke-virtual/range {v5 .. v12}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 147
    .line 148
    .line 149
    iput-wide v13, v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->K:D

    .line 150
    .line 151
    iput-wide v1, v3, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->H:D

    .line 152
    .line 153
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/widget/SpectrogramView;->В()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    .line 157
    .line 158
    .line 159
    :cond_b
    :goto_5
    const v1, 0x7f0d043e

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 167
    .line 168
    if-nez v1, :cond_c

    .line 169
    .line 170
    goto :goto_8

    .line 171
    :cond_c
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    const/4 v4, 0x0

    .line 176
    :goto_6
    if-ge v4, v2, :cond_e

    .line 177
    .line 178
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-virtual {v3}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object v6

    .line 190
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    if-eqz v5, :cond_d

    .line 195
    .line 196
    const/high16 v5, 0x3f800000    # 1.0f

    .line 197
    .line 198
    goto :goto_7

    .line 199
    :cond_d
    const/high16 v5, 0x3f000000    # 0.5f

    .line 200
    .line 201
    :goto_7
    invoke-virtual {v3, v5}, Landroid/view/View;->setAlpha(F)V

    .line 202
    .line 203
    .line 204
    add-int/lit8 v4, v4, 0x1

    .line 205
    .line 206
    goto :goto_6

    .line 207
    :cond_e
    :goto_8
    return-void
.end method

.method public final E1(Landroid/view/View;IIILjava/lang/CharSequence;)V
    .locals 4

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    check-cast p2, Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(I)V

    .line 11
    .line 12
    .line 13
    const v0, 0x7f0800ab

    .line 14
    .line 15
    .line 16
    if-ne p4, v0, :cond_1

    .line 17
    .line 18
    const p4, 0x7f080090

    .line 19
    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :cond_1
    const v0, 0x7f080071

    .line 24
    .line 25
    .line 26
    if-ne p4, v0, :cond_2

    .line 27
    .line 28
    const p4, 0x7f080087

    .line 29
    .line 30
    .line 31
    goto/16 :goto_0

    .line 32
    .line 33
    :cond_2
    const v0, 0x7f0809e1

    .line 34
    .line 35
    .line 36
    if-ne p4, v0, :cond_3

    .line 37
    .line 38
    const p4, 0x7f080096

    .line 39
    .line 40
    .line 41
    goto/16 :goto_0

    .line 42
    .line 43
    :cond_3
    const v0, 0x7f0800b8

    .line 44
    .line 45
    .line 46
    if-ne p4, v0, :cond_4

    .line 47
    .line 48
    const p4, 0x7f080095

    .line 49
    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :cond_4
    const v0, 0x7f08011f

    .line 54
    .line 55
    .line 56
    if-ne p4, v0, :cond_5

    .line 57
    .line 58
    const p4, 0x7f080084

    .line 59
    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_5
    const v0, 0x7f0800a9

    .line 64
    .line 65
    .line 66
    if-ne p4, v0, :cond_6

    .line 67
    .line 68
    const p4, 0x7f08008f

    .line 69
    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :cond_6
    const v0, 0x7f080a42

    .line 74
    .line 75
    .line 76
    if-ne p4, v0, :cond_7

    .line 77
    .line 78
    const p4, 0x7f080098

    .line 79
    .line 80
    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :cond_7
    const v0, 0x7f0800ba

    .line 84
    .line 85
    .line 86
    if-ne p4, v0, :cond_8

    .line 87
    .line 88
    const p4, 0x7f080097

    .line 89
    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :cond_8
    const v0, 0x7f0800bd

    .line 94
    .line 95
    .line 96
    if-ne p4, v0, :cond_9

    .line 97
    .line 98
    const p4, 0x7f08009a

    .line 99
    .line 100
    .line 101
    goto/16 :goto_0

    .line 102
    .line 103
    :cond_9
    const v0, 0x7f0800af

    .line 104
    .line 105
    .line 106
    if-ne p4, v0, :cond_a

    .line 107
    .line 108
    const p4, 0x7f080091

    .line 109
    .line 110
    .line 111
    goto/16 :goto_0

    .line 112
    .line 113
    :cond_a
    const v0, 0x7f0800bc

    .line 114
    .line 115
    .line 116
    if-ne p4, v0, :cond_b

    .line 117
    .line 118
    const p4, 0x7f080099

    .line 119
    .line 120
    .line 121
    goto/16 :goto_0

    .line 122
    .line 123
    :cond_b
    const v0, 0x7f080076

    .line 124
    .line 125
    .line 126
    if-ne p4, v0, :cond_c

    .line 127
    .line 128
    const p4, 0x7f080088

    .line 129
    .line 130
    .line 131
    goto/16 :goto_0

    .line 132
    .line 133
    :cond_c
    const v0, 0x7f0800b5

    .line 134
    .line 135
    .line 136
    if-ne p4, v0, :cond_d

    .line 137
    .line 138
    const p4, 0x7f080094

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_d
    const v0, 0x7f080078

    .line 143
    .line 144
    .line 145
    if-ne p4, v0, :cond_e

    .line 146
    .line 147
    const p4, 0x7f080089

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_e
    const v0, 0x7f0800b0

    .line 152
    .line 153
    .line 154
    if-ne p4, v0, :cond_f

    .line 155
    .line 156
    const p4, 0x7f080092

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_f
    const v0, 0x7f080070

    .line 161
    .line 162
    .line 163
    if-ne p4, v0, :cond_10

    .line 164
    .line 165
    const p4, 0x7f080086

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_10
    const v0, 0x7f0800a3

    .line 170
    .line 171
    .line 172
    if-ne p4, v0, :cond_11

    .line 173
    .line 174
    const p4, 0x7f08008b

    .line 175
    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_11
    const v0, 0x7f0800a4

    .line 179
    .line 180
    .line 181
    if-ne p4, v0, :cond_12

    .line 182
    .line 183
    const p4, 0x7f08008c

    .line 184
    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_12
    const v0, 0x7f0800b1

    .line 188
    .line 189
    .line 190
    if-ne p4, v0, :cond_13

    .line 191
    .line 192
    const p4, 0x7f080093

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_13
    const v0, 0x7f0800a7

    .line 197
    .line 198
    .line 199
    if-ne p4, v0, :cond_14

    .line 200
    .line 201
    const p4, 0x7f08008d

    .line 202
    .line 203
    .line 204
    goto :goto_0

    .line 205
    :cond_14
    const v0, 0x7f0800a8

    .line 206
    .line 207
    .line 208
    if-ne p4, v0, :cond_15

    .line 209
    .line 210
    const p4, 0x7f08008e

    .line 211
    .line 212
    .line 213
    goto :goto_0

    .line 214
    :cond_15
    const v0, 0x7f080083

    .line 215
    .line 216
    .line 217
    if-ne p4, v0, :cond_16

    .line 218
    .line 219
    const p4, 0x7f08008a

    .line 220
    .line 221
    .line 222
    goto :goto_0

    .line 223
    :cond_16
    const v0, 0x7f08006d

    .line 224
    .line 225
    .line 226
    if-ne p4, v0, :cond_17

    .line 227
    .line 228
    const p4, 0x7f080085

    .line 229
    .line 230
    .line 231
    goto :goto_0

    .line 232
    :cond_17
    const/4 p4, 0x0

    .line 233
    :goto_0
    if-eqz p4, :cond_1c

    .line 234
    .line 235
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F:I

    .line 240
    .line 241
    if-nez v1, :cond_18

    .line 242
    .line 243
    const v1, 0x7f010aac

    .line 244
    .line 245
    .line 246
    invoke-static {p0, v1}, Lׅ/h0;->C(Landroid/view/View;I)I

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    iput v1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F:I

    .line 251
    .line 252
    const v1, 0x7f010460

    .line 253
    .line 254
    .line 255
    invoke-static {v0, v1}, Lׅ/h0;->о(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->G:Landroid/content/res/ColorStateList;

    .line 260
    .line 261
    :cond_18
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F:I

    .line 262
    .line 263
    const/4 v2, 0x0

    .line 264
    if-eqz v1, :cond_19

    .line 265
    .line 266
    const/4 v3, -0x1

    .line 267
    if-eq v1, v3, :cond_19

    .line 268
    .line 269
    :try_start_0
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 270
    .line 271
    .line 272
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 273
    goto :goto_1

    .line 274
    :catchall_0
    sget v0, Lkotlin/text/HexFormat;->В:I

    .line 275
    .line 276
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    invoke-static {v1, v0}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    const-string v1, "BAD drawable=0x"

    .line 285
    .line 286
    const-string v3, "AUtils"

    .line 287
    .line 288
    invoke-static {v1, v0, v3}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    :cond_19
    move-object v0, v2

    .line 292
    :goto_1
    if-eqz v0, :cond_1a

    .line 293
    .line 294
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    goto :goto_2

    .line 299
    :cond_1a
    move-object v0, v2

    .line 300
    :goto_2
    if-eqz v0, :cond_1b

    .line 301
    .line 302
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->G:Landroid/content/res/ColorStateList;

    .line 303
    .line 304
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 305
    .line 306
    .line 307
    :cond_1b
    invoke-virtual {p2, v2, v2, v0, v2}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 308
    .line 309
    .line 310
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 311
    .line 312
    .line 313
    move-result-object p4

    .line 314
    invoke-virtual {p2, p4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 318
    .line 319
    .line 320
    :cond_1c
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    check-cast p1, Landroid/widget/TextView;

    .line 325
    .line 326
    invoke-virtual {p1, p5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 327
    .line 328
    .line 329
    return-void
.end method

.method public final F1(IDI)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p2, p3}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "-"

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p2, p3, p4}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->A1(DI)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const/4 p3, 0x1

    .line 19
    new-array p3, p3, [Ljava/lang/Object;

    .line 20
    .line 21
    const/4 p4, 0x0

    .line 22
    aput-object p2, p3, p4

    .line 23
    .line 24
    invoke-virtual {v0, p1, p3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final G1(IDID)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2, p3}, Ljava/lang/Double;->isInfinite(D)Z

    .line 6
    .line 7
    .line 8
    move-result p4

    .line 9
    if-nez p4, :cond_1

    .line 10
    .line 11
    invoke-static {p2, p3}, Ljava/lang/Double;->isNaN(D)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    invoke-static {p5, p6}, Ljava/lang/Double;->isNaN(D)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-static {p5, p6}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->B1(D)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    const/4 p4, 0x1

    .line 33
    new-array p4, p4, [Ljava/lang/Object;

    .line 34
    .line 35
    const/4 p5, 0x0

    .line 36
    aput-object p3, p4, p5

    .line 37
    .line 38
    const p3, 0x7f080067

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p3, p4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string p3, "\n"

    .line 46
    .line 47
    invoke-static {p1, p3, p2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :cond_1
    :goto_0
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->w:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 13
    .line 14
    iget-object v6, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->u:Ljava/lang/String;

    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->z:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    if-nez v6, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->z:Z

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-wide v4, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->t:J

    .line 35
    .line 36
    new-instance v0, Ljava/lang/Thread;

    .line 37
    .line 38
    new-instance v1, Lׅ/u9;

    .line 39
    .line 40
    move-object v2, p0

    .line 41
    invoke-direct/range {v1 .. v6}, Lׅ/u9;-><init>(Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;Landroid/content/Context;JLjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v2, "AudioAnalysis"

    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0d0490

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eq v0, v1, :cond_7

    .line 11
    .line 12
    const v1, 0x7f0d0233

    .line 13
    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    goto/16 :goto_3

    .line 18
    .line 19
    :cond_0
    const v1, 0x7f0d0398

    .line 20
    .line 21
    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    const v1, 0x7f0d0424

    .line 25
    .line 26
    .line 27
    if-eq v0, v1, :cond_2

    .line 28
    .line 29
    const v1, 0x7f0d0480

    .line 30
    .line 31
    .line 32
    if-ne v0, v1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    instance-of v0, p1, Ljava/lang/Integer;

    .line 40
    .line 41
    if-eqz v0, :cond_a

    .line 42
    .line 43
    check-cast p1, Ljava/lang/Number;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->D1(I)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    instance-of v0, p1, Ljava/lang/Integer;

    .line 58
    .line 59
    if-nez v0, :cond_3

    .line 60
    .line 61
    goto/16 :goto_5

    .line 62
    .line 63
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    instance-of v1, v0, Lׅ/m81;

    .line 72
    .line 73
    if-eqz v1, :cond_4

    .line 74
    .line 75
    check-cast v0, Lׅ/m81;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    const/4 v0, 0x0

    .line 79
    :goto_1
    if-nez v0, :cond_5

    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    const v4, 0x7f08008a

    .line 87
    .line 88
    .line 89
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_6

    .line 98
    .line 99
    check-cast p1, Ljava/lang/Number;

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    const v4, 0x7f080075

    .line 106
    .line 107
    .line 108
    const-wide/high16 v5, -0x4010000000000000L    # -1.0

    .line 109
    .line 110
    invoke-virtual {p0, v4, v5, v6, v3}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->F1(IDI)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    new-array v2, v2, [Ljava/lang/Object;

    .line 115
    .line 116
    aput-object v4, v2, v3

    .line 117
    .line 118
    invoke-virtual {v1, p1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    goto :goto_2

    .line 123
    :cond_6
    check-cast p1, Ljava/lang/Number;

    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    :goto_2
    new-instance v1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 134
    .line 135
    invoke-direct {v1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    const/16 v0, 0x2710

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setAutoDismissDelay(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_7
    :goto_3
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    .line 153
    .line 154
    if-eqz p1, :cond_8

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_8
    iput-boolean v2, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    .line 158
    .line 159
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->J:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    .line 160
    .line 161
    if-eqz p1, :cond_9

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->B()V

    .line 164
    .line 165
    .line 166
    :cond_9
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->L:Landroid/os/CancellationSignal;

    .line 167
    .line 168
    invoke-virtual {p1}, Landroid/os/CancellationSignal;->cancel()V

    .line 169
    .line 170
    .line 171
    :goto_4
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->w:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 172
    .line 173
    if-eqz p1, :cond_a

    .line 174
    .line 175
    invoke-virtual {p1, v3, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 176
    .line 177
    .line 178
    :cond_a
    :goto_5
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->I:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->J:Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/decoder/AudioAnalysis;->B()V

    .line 14
    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->L:Landroid/os/CancellationSignal;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final u1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;)V
    .locals 9

    .line 1
    const v0, 0x7f040048

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    .line 6
    .line 7
    invoke-virtual {v2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    const v5, 0x7f0d0398

    .line 12
    .line 13
    .line 14
    const v6, 0x7f0d045a

    .line 15
    .line 16
    .line 17
    move-object v3, p0

    .line 18
    move v7, p2

    .line 19
    move-object v8, p3

    .line 20
    invoke-virtual/range {v3 .. v8}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E1(Landroid/view/View;IIILjava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    const v5, 0x7f0d0424

    .line 24
    .line 25
    .line 26
    const v6, 0x7f0d0478

    .line 27
    .line 28
    .line 29
    move v7, p4

    .line 30
    move-object v8, p5

    .line 31
    invoke-virtual/range {v3 .. v8}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E1(Landroid/view/View;IIILjava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final v1(Lcom/maxmpz/widget/base/FastLayout;ILjava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/String;)V
    .locals 8

    .line 1
    const v0, 0x7f04004d

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    .line 6
    .line 7
    invoke-virtual {v3, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const v4, 0x7f0d0398

    .line 12
    .line 13
    .line 14
    const v5, 0x7f0d045a

    .line 15
    .line 16
    .line 17
    move-object v2, p0

    .line 18
    move v6, p2

    .line 19
    move-object v7, p3

    .line 20
    invoke-virtual/range {v2 .. v7}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E1(Landroid/view/View;IIILjava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    const v4, 0x7f0d0424

    .line 24
    .line 25
    .line 26
    const v5, 0x7f0d0478

    .line 27
    .line 28
    .line 29
    move v6, p4

    .line 30
    move-object v7, p5

    .line 31
    invoke-virtual/range {v2 .. v7}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E1(Landroid/view/View;IIILjava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    const v4, 0x7f0d0480

    .line 35
    .line 36
    .line 37
    const v5, 0x7f0d048a

    .line 38
    .line 39
    .line 40
    move v6, p6

    .line 41
    move-object v7, p7

    .line 42
    invoke-virtual/range {v2 .. v7}, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->E1(Landroid/view/View;IIILjava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final w1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;I)V
    .locals 3

    .line 1
    const v0, 0x7f040049

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    .line 6
    .line 7
    invoke-virtual {v2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "null cannot be cast to non-null type android.widget.TextView"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v0, Landroid/widget/TextView;

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final x1(Lcom/maxmpz/widget/base/FastLayout;Ljava/lang/String;)V
    .locals 3

    .line 1
    const v0, 0x7f04004e

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->M:Landroid/view/LayoutInflater;

    .line 6
    .line 7
    invoke-virtual {v2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f0d045a

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroid/widget/TextView;

    .line 19
    .line 20
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final y1(IJ)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, p1, :cond_0

    .line 4
    .line 5
    const-wide/16 v2, 0x1

    .line 6
    .line 7
    sub-long v2, p2, v2

    .line 8
    .line 9
    and-long/2addr p2, v2

    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {p2, p3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/16 p3, 0x12

    .line 18
    .line 19
    if-ge p2, p3, :cond_1

    .line 20
    .line 21
    sget-object p1, Lcom/maxmpz/audioplayer/widget/AudioAnalysisLayout;->N:[Ljava/lang/String;

    .line 22
    .line 23
    aget-object p1, p1, p2

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const/4 p3, 0x1

    .line 31
    add-int/2addr p1, p3

    .line 32
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-array p3, p3, [Ljava/lang/Object;

    .line 37
    .line 38
    aput-object p1, p3, v0

    .line 39
    .line 40
    const p1, 0x7f08006a

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, p1, p3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public final z1(D)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    cmpg-double v2, p1, v0

    .line 10
    .line 11
    if-gtz v2, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const-wide v0, 0x408f400000000000L    # 1000.0

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    div-double/2addr p1, v0

    .line 20
    invoke-static {p1, p2}, Ljava/lang/Math;->rint(D)D

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    cmpg-double v4, p1, v0

    .line 27
    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    double-to-long p1, p1

    .line 31
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-array p2, v3, [Ljava/lang/Object;

    .line 41
    .line 42
    aput-object p1, p2, v2

    .line 43
    .line 44
    invoke-static {p2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string p2, "%.1f"

    .line 49
    .line 50
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    new-array v0, v3, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object p1, v0, v2

    .line 61
    .line 62
    const p1, 0x7f08009e

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1

    .line 70
    :cond_2
    :goto_1
    const-string p1, "-"

    .line 71
    .line 72
    return-object p1
.end method
