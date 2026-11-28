.class public Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;
.super Lcom/auris/audioplayer/widgetpackcommon/В;
.source "_"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "RtlHardcoded"
    }
.end annotation


# static fields
.field public static final c:Lׅ/py;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/py;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-direct {v0, v2, v1}, Lׅ/py;-><init>(IZ)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->c:Lׅ/py;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/widgetpackcommon/В;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x17

    .line 5
    .line 6
    iput v0, p0, Lcom/auris/audioplayer/widgetpackcommon/В;->y:I

    .line 7
    .line 8
    return-void
.end method

.method public static k(Landroid/widget/RemoteViews;Lׅ/da2;ZZ)V
    .locals 0

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    iget p1, p1, Lׅ/da2;->o:I

    .line 4
    .line 5
    if-lez p1, :cond_1

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    const p1, 0x7f020604

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const p1, 0x7f020603

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    if-eqz p3, :cond_2

    .line 18
    .line 19
    const p1, 0x7f020601

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    const p1, 0x7f020600

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_3
    const p1, 0x7f020677

    .line 28
    .line 29
    .line 30
    :goto_0
    const p2, 0x7f0d033d

    .line 31
    .line 32
    .line 33
    const-string p3, "setBackgroundResource"

    .line 34
    .line 35
    invoke-virtual {p0, p2, p3, p1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static n(IZ)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const p0, 0x7f0205ec

    .line 8
    .line 9
    .line 10
    return p0

    .line 11
    :pswitch_0
    const p0, 0x7f0205f2

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_1
    const p0, 0x7f0205f1

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_2
    const p0, 0x7f0205f0

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_3
    const p0, 0x7f0205ef

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_4
    const p0, 0x7f0205ee

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :pswitch_5
    const p0, 0x7f0205ed

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :goto_0
    :pswitch_6
    const p0, 0x7f0205f4

    .line 36
    .line 37
    .line 38
    return p0

    .line 39
    :pswitch_7
    const p0, 0x7f0205f3

    .line 40
    .line 41
    .line 42
    return p0

    .line 43
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static q(IZ)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const p0, 0x7f0205fb

    .line 5
    .line 6
    .line 7
    return p0

    .line 8
    :pswitch_0
    const p0, 0x7f0205fa

    .line 9
    .line 10
    .line 11
    return p0

    .line 12
    :pswitch_1
    const p0, 0x7f0205f9

    .line 13
    .line 14
    .line 15
    return p0

    .line 16
    :pswitch_2
    const p0, 0x7f0205f8

    .line 17
    .line 18
    .line 19
    return p0

    .line 20
    :pswitch_3
    const p0, 0x7f0205f7

    .line 21
    .line 22
    .line 23
    return p0

    .line 24
    :pswitch_4
    const p0, 0x7f0205f6

    .line 25
    .line 26
    .line 27
    return p0

    .line 28
    :pswitch_5
    const p0, 0x7f0205fd

    .line 29
    .line 30
    .line 31
    return p0

    .line 32
    :pswitch_6
    if-eqz p1, :cond_0

    .line 33
    .line 34
    :pswitch_7
    const p0, 0x7f0205fe

    .line 35
    .line 36
    .line 37
    return p0

    .line 38
    :cond_0
    const p0, 0x7f0205f5

    .line 39
    .line 40
    .line 41
    return p0

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_7
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static s(Lׅ/da2;IIZ)I
    .locals 0

    .line 1
    if-lez p1, :cond_2

    .line 2
    .line 3
    iget p0, p0, Lׅ/da2;->р:I

    .line 4
    .line 5
    if-gtz p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    packed-switch p2, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    const p0, 0x7f020631

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_0
    const p0, 0x7f020630

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_1
    const p0, 0x7f02062f

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_2
    const p0, 0x7f02062e

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_3
    const p0, 0x7f02062d

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :pswitch_4
    const p0, 0x7f02062c

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_5
    const p0, 0x7f020632

    .line 36
    .line 37
    .line 38
    return p0

    .line 39
    :pswitch_6
    if-eqz p3, :cond_1

    .line 40
    .line 41
    :pswitch_7
    const p0, 0x7f020633

    .line 42
    .line 43
    .line 44
    return p0

    .line 45
    :cond_1
    const p0, 0x7f02062b

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_2
    :goto_0
    const p0, 0x7f020677

    .line 50
    .line 51
    .line 52
    return p0

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_7
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static t(Lׅ/da2;IIZ)I
    .locals 0

    .line 1
    if-lez p1, :cond_2

    .line 2
    .line 3
    iget p0, p0, Lׅ/da2;->р:I

    .line 4
    .line 5
    if-gtz p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    packed-switch p2, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    const p0, 0x7f020627

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_0
    const p0, 0x7f020626

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_1
    const p0, 0x7f020625

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_2
    const p0, 0x7f020624

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_3
    const p0, 0x7f020623

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :pswitch_4
    const p0, 0x7f020622

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_5
    const p0, 0x7f020628

    .line 36
    .line 37
    .line 38
    return p0

    .line 39
    :pswitch_6
    if-eqz p3, :cond_1

    .line 40
    .line 41
    :pswitch_7
    const p0, 0x7f020629

    .line 42
    .line 43
    .line 44
    return p0

    .line 45
    :cond_1
    const p0, 0x7f020621

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_2
    :goto_0
    const p0, 0x7f020677

    .line 50
    .line 51
    .line 52
    return p0

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_7
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static u(Lׅ/da2;IIZ)I
    .locals 0

    .line 1
    if-lez p1, :cond_2

    .line 2
    .line 3
    iget p0, p0, Lׅ/da2;->р:I

    .line 4
    .line 5
    if-gtz p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    packed-switch p2, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    const p0, 0x7f02063c

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_0
    const p0, 0x7f02063b

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_1
    const p0, 0x7f02063a

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_2
    const p0, 0x7f020638

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_3
    const p0, 0x7f020637

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :pswitch_4
    const p0, 0x7f020636

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_5
    const p0, 0x7f02063d

    .line 36
    .line 37
    .line 38
    return p0

    .line 39
    :pswitch_6
    if-eqz p3, :cond_1

    .line 40
    .line 41
    :pswitch_7
    const p0, 0x7f02063e

    .line 42
    .line 43
    .line 44
    return p0

    .line 45
    :cond_1
    const p0, 0x7f020635

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_2
    :goto_0
    const p0, 0x7f020677

    .line 50
    .line 51
    .line 52
    return p0

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_7
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static v(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/da2;Z)V
    .locals 9

    .line 1
    iget v0, p2, Lׅ/da2;->b:I

    .line 2
    .line 3
    const v1, 0x7f02061a

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-eq v0, v3, :cond_3

    .line 9
    .line 10
    const/4 v4, 0x2

    .line 11
    const v5, 0x7f0205ff

    .line 12
    .line 13
    .line 14
    if-eq v0, v4, :cond_2

    .line 15
    .line 16
    const/4 v4, 0x3

    .line 17
    if-eq v0, v4, :cond_1

    .line 18
    .line 19
    const/4 v4, 0x4

    .line 20
    if-eq v0, v4, :cond_0

    .line 21
    .line 22
    const p0, 0x7f0205ff

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    const v1, 0x7f0205ff

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const v0, 0x7f0b046b

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :cond_1
    move v0, v2

    .line 38
    const p0, 0x7f02061a

    .line 39
    .line 40
    .line 41
    :goto_0
    const v1, 0x7f0205ff

    .line 42
    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const v1, 0x7f0205e3

    .line 47
    .line 48
    .line 49
    const p0, 0x7f0205e3

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const p0, 0x7f02061a

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    const/4 v2, 0x1

    .line 59
    const v5, 0x7f02061a

    .line 60
    .line 61
    .line 62
    :goto_1
    const v3, 0x7f0d0346

    .line 63
    .line 64
    .line 65
    const v4, 0x7f0d0343

    .line 66
    .line 67
    .line 68
    const-string v6, "setBackgroundResource"

    .line 69
    .line 70
    if-eqz p3, :cond_4

    .line 71
    .line 72
    invoke-virtual {p1, v4, v6, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v3, v6, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    :cond_4
    const v1, 0x7f0d0344

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1, v6, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 82
    .line 83
    .line 84
    const v7, 0x7f0d02cb

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v7, v6, p0}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    const p0, 0x7f0d0345

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p0, v6, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 94
    .line 95
    .line 96
    sget-boolean v5, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 97
    .line 98
    if-eqz v5, :cond_9

    .line 99
    .line 100
    if-eqz v2, :cond_9

    .line 101
    .line 102
    iget v2, p2, Lׅ/da2;->e:I

    .line 103
    .line 104
    iget v6, p2, Lׅ/da2;->d:I

    .line 105
    .line 106
    const-string v8, "setBackgroundTintList"

    .line 107
    .line 108
    if-eqz v2, :cond_6

    .line 109
    .line 110
    if-eqz p3, :cond_5

    .line 111
    .line 112
    invoke-virtual {p1, v4, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    iget v6, p2, Lׅ/da2;->e:I

    .line 116
    .line 117
    invoke-virtual {p1, v3, v8, v6}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    :cond_5
    invoke-virtual {p1, v1, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v7, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, p0, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;I)V

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_6
    const/high16 v2, -0x1000000

    .line 131
    .line 132
    or-int/2addr v2, v6

    .line 133
    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    if-eqz p3, :cond_7

    .line 138
    .line 139
    invoke-virtual {p1, v4, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v3, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 143
    .line 144
    .line 145
    :cond_7
    invoke-virtual {p1, v1, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, v7, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, p0, v8, v2}, Landroid/widget/RemoteViews;->setColorStateList(ILjava/lang/String;Landroid/content/res/ColorStateList;)V

    .line 152
    .line 153
    .line 154
    :goto_2
    iget p2, p2, Lׅ/da2;->Р:I

    .line 155
    .line 156
    invoke-static {p2}, Landroid/graphics/Color;->alpha(I)I

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    int-to-float p2, p2

    .line 161
    const/high16 v2, 0x437f0000    # 255.0f

    .line 162
    .line 163
    div-float/2addr p2, v2

    .line 164
    const-string v2, "setAlpha"

    .line 165
    .line 166
    if-eqz p3, :cond_8

    .line 167
    .line 168
    invoke-virtual {p1, v4, v2, p2}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v3, v2, p2}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 172
    .line 173
    .line 174
    :cond_8
    invoke-virtual {p1, v1, v2, p2}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, v7, v2, p2}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, p0, v2, p2}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 181
    .line 182
    .line 183
    :cond_9
    if-eqz v5, :cond_a

    .line 184
    .line 185
    const-string p0, "setElevation"

    .line 186
    .line 187
    int-to-float p2, v0

    .line 188
    invoke-virtual {p1, v7, p0, p2}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 189
    .line 190
    .line 191
    :cond_a
    return-void
.end method

.method public static w(Lׅ/da2;Landroid/widget/RemoteViews;I)V
    .locals 2

    .line 1
    iget p0, p0, Lׅ/da2;->o:I

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move p2, p0

    .line 7
    :goto_0
    sget-boolean p0, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 8
    .line 9
    const v0, 0x7f0d0338

    .line 10
    .line 11
    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    const-string p0, "setBackgroundResource"

    .line 15
    .line 16
    const v1, 0x7f0205d2

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0, p0, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    invoke-static {p2, p0}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    int-to-float p2, p2

    .line 28
    invoke-virtual {p1, v0, p2, p0}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-static {p2}, Lcom/auris/audioplayer/widgetpackcommon/В;->H(I)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-virtual {p1, v0, p0}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 37
    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final A(Lׅ/da2;)Z
    .locals 1

    .line 1
    iget p1, p1, Lׅ/da2;->X:I

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x7

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    sget-boolean p1, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    :cond_0
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_1
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public C(Lׅ/da2;)I
    .locals 0

    .line 1
    const p1, 0x7f04022e

    .line 2
    .line 3
    .line 4
    return p1
.end method

.method public K(Lׅ/ga2;Lׅ/da2;)I
    .locals 2

    .line 1
    iget v0, p2, Lׅ/da2;->X:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    const p1, 0x7f040237

    .line 7
    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    invoke-static {p1, p2}, Lcom/auris/audioplayer/widgetpackcommon/В;->h(Lׅ/ga2;Lׅ/da2;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    const p2, 0x7f040231

    .line 17
    .line 18
    .line 19
    const v0, 0x7f040232

    .line 20
    .line 21
    .line 22
    const v1, 0x7f040230

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v1, p2, v0}, Lcom/auris/audioplayer/widgetpackcommon/В;->b(Lׅ/ga2;III)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_1
    const p1, 0x7f040224

    .line 31
    .line 32
    .line 33
    return p1
.end method

.method public c()Lׅ/da2;
    .locals 1

    .line 1
    new-instance v0, Lׅ/aa2;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/da2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public d(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p3

    .line 4
    .line 5
    move-object/from16 v4, p4

    .line 6
    .line 7
    iget v1, v3, Lׅ/da2;->A:I

    .line 8
    .line 9
    and-int/lit16 v1, v1, 0x1000

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    iget v5, v3, Lׅ/da2;->X:I

    .line 18
    .line 19
    const/4 v6, 0x7

    .line 20
    const v7, 0x7f0d0334

    .line 21
    .line 22
    .line 23
    const/16 v8, 0x8

    .line 24
    .line 25
    if-ne v5, v6, :cond_1

    .line 26
    .line 27
    const v5, 0x7f0d0336

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4, v5}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4, v7, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4, v5, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const v5, 0x7f0d0349

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4, v5}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, v5, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 47
    .line 48
    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-virtual {v4, v7, v8}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-virtual {v4, v7, v2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 56
    .line 57
    .line 58
    :goto_1
    iget v5, v3, Lׅ/da2;->x:I

    .line 59
    .line 60
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    iget v6, v3, Lׅ/da2;->x:I

    .line 65
    .line 66
    invoke-static {v6}, Landroid/graphics/Color;->red(I)I

    .line 67
    .line 68
    .line 69
    iget v6, v3, Lׅ/da2;->x:I

    .line 70
    .line 71
    invoke-static {v6}, Landroid/graphics/Color;->green(I)I

    .line 72
    .line 73
    .line 74
    iget v6, v3, Lׅ/da2;->x:I

    .line 75
    .line 76
    invoke-static {v6}, Landroid/graphics/Color;->blue(I)I

    .line 77
    .line 78
    .line 79
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    iget v6, v3, Lׅ/da2;->A:I

    .line 84
    .line 85
    and-int/lit16 v6, v6, 0x200

    .line 86
    .line 87
    if-eqz v6, :cond_3

    .line 88
    .line 89
    const/4 v12, 0x1

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    const/4 v12, 0x0

    .line 92
    :goto_2
    invoke-static/range {p2 .. p3}, Lcom/auris/audioplayer/widgetpackcommon/В;->h(Lׅ/ga2;Lׅ/da2;)Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    invoke-virtual {v0, v3, v11}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->r(Lׅ/da2;Landroid/content/res/Resources;)I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-eqz v1, :cond_4

    .line 101
    .line 102
    const/4 v8, 0x0

    .line 103
    goto :goto_3

    .line 104
    :cond_4
    const v8, 0x7f0b0412

    .line 105
    .line 106
    .line 107
    invoke-virtual {v11, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    :goto_3
    sget-boolean v13, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 112
    .line 113
    if-eqz v13, :cond_5

    .line 114
    .line 115
    iget v9, v3, Lׅ/da2;->р:I

    .line 116
    .line 117
    if-lez v9, :cond_5

    .line 118
    .line 119
    const v9, 0x7f0b045d

    .line 120
    .line 121
    .line 122
    invoke-virtual {v11, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 123
    .line 124
    .line 125
    move-result v9

    .line 126
    move v14, v9

    .line 127
    goto :goto_4

    .line 128
    :cond_5
    const/4 v14, 0x0

    .line 129
    :goto_4
    iget v9, v3, Lׅ/da2;->X:I

    .line 130
    .line 131
    const-string v10, "setBackgroundResource"

    .line 132
    .line 133
    const-string v15, "setAlpha"

    .line 134
    .line 135
    const v2, 0x7f0d033a

    .line 136
    .line 137
    .line 138
    move/from16 v16, v5

    .line 139
    .line 140
    const v5, 0x7f0d0338

    .line 141
    .line 142
    .line 143
    packed-switch v9, :pswitch_data_0

    .line 144
    .line 145
    .line 146
    if-eqz v13, :cond_6

    .line 147
    .line 148
    const/4 v6, 0x0

    .line 149
    invoke-virtual {v4, v5, v10, v6}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 150
    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_6
    const v6, 0x7f020677

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4, v5, v6}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v4, v2, v6}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 160
    .line 161
    .line 162
    :goto_5
    const/4 v2, 0x0

    .line 163
    const/4 v5, 0x0

    .line 164
    :goto_6
    const v9, 0x7f0d0338

    .line 165
    .line 166
    .line 167
    const/4 v10, 0x0

    .line 168
    :goto_7
    const/4 v14, 0x0

    .line 169
    const/4 v15, 0x0

    .line 170
    goto/16 :goto_10

    .line 171
    .line 172
    :pswitch_0
    if-eqz v13, :cond_7

    .line 173
    .line 174
    const v1, 0x7f0205f5

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4, v5, v10, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 178
    .line 179
    .line 180
    iget v1, v3, Lׅ/da2;->o:I

    .line 181
    .line 182
    const/4 v2, 0x1

    .line 183
    invoke-static {v1, v2}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    int-to-float v1, v1

    .line 188
    invoke-virtual {v4, v5, v1, v2}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 189
    .line 190
    .line 191
    const/4 v8, 0x0

    .line 192
    const/4 v9, 0x0

    .line 193
    const v1, 0x7f0d0338

    .line 194
    .line 195
    .line 196
    const v5, 0x7f0d0349

    .line 197
    .line 198
    .line 199
    const/4 v6, 0x0

    .line 200
    const/4 v7, 0x0

    .line 201
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 202
    .line 203
    .line 204
    goto :goto_8

    .line 205
    :cond_7
    const v1, 0x7f0d0338

    .line 206
    .line 207
    .line 208
    const/4 v6, 0x0

    .line 209
    invoke-static {v6, v6}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->q(IZ)I

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    invoke-virtual {v4, v1, v5}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 214
    .line 215
    .line 216
    move/from16 v5, v16

    .line 217
    .line 218
    invoke-static {v3, v5, v6, v6}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->t(Lׅ/da2;IIZ)I

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    invoke-virtual {v4, v2, v5}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 223
    .line 224
    .line 225
    iget v5, v3, Lׅ/da2;->р:I

    .line 226
    .line 227
    if-lez v5, :cond_8

    .line 228
    .line 229
    invoke-virtual {v4, v2, v15, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 230
    .line 231
    .line 232
    const v2, 0x7f0b046c

    .line 233
    .line 234
    .line 235
    invoke-virtual {v11, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 236
    .line 237
    .line 238
    move-result v6

    .line 239
    const v5, 0x7f0d0349

    .line 240
    .line 241
    .line 242
    move v7, v6

    .line 243
    move v8, v6

    .line 244
    move v9, v6

    .line 245
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 246
    .line 247
    .line 248
    move-object/from16 v4, p4

    .line 249
    .line 250
    goto :goto_8

    .line 251
    :cond_8
    const/4 v8, 0x0

    .line 252
    const/4 v9, 0x0

    .line 253
    const v5, 0x7f0d0349

    .line 254
    .line 255
    .line 256
    const/4 v6, 0x0

    .line 257
    const/4 v7, 0x0

    .line 258
    move-object/from16 v4, p4

    .line 259
    .line 260
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 261
    .line 262
    .line 263
    :goto_8
    move v5, v14

    .line 264
    const/4 v1, 0x1

    .line 265
    const/4 v2, 0x1

    .line 266
    goto :goto_6

    .line 267
    :pswitch_1
    move/from16 v5, v16

    .line 268
    .line 269
    const v9, 0x7f0d0338

    .line 270
    .line 271
    .line 272
    if-eqz v13, :cond_9

    .line 273
    .line 274
    const v2, 0x7f0205ec

    .line 275
    .line 276
    .line 277
    invoke-virtual {v4, v9, v10, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 278
    .line 279
    .line 280
    iget v2, v3, Lׅ/da2;->o:I

    .line 281
    .line 282
    const/4 v5, 0x1

    .line 283
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    int-to-float v2, v2

    .line 288
    invoke-virtual {v4, v9, v2, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 289
    .line 290
    .line 291
    goto :goto_9

    .line 292
    :cond_9
    iget v2, v3, Lׅ/da2;->o:I

    .line 293
    .line 294
    const/4 v10, 0x0

    .line 295
    invoke-static {v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->n(IZ)I

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    invoke-virtual {v4, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 300
    .line 301
    .line 302
    iget v2, v3, Lׅ/da2;->o:I

    .line 303
    .line 304
    invoke-static {v3, v5, v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->s(Lׅ/da2;IIZ)I

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    const v10, 0x7f0d033a

    .line 309
    .line 310
    .line 311
    invoke-virtual {v4, v10, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 312
    .line 313
    .line 314
    if-lez v5, :cond_a

    .line 315
    .line 316
    iget v2, v3, Lׅ/da2;->р:I

    .line 317
    .line 318
    if-lez v2, :cond_a

    .line 319
    .line 320
    invoke-virtual {v4, v10, v15, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 321
    .line 322
    .line 323
    :cond_a
    :goto_9
    if-nez v6, :cond_14

    .line 324
    .line 325
    iget v2, v3, Lׅ/da2;->x:I

    .line 326
    .line 327
    if-nez v2, :cond_14

    .line 328
    .line 329
    :goto_a
    move v10, v7

    .line 330
    move v5, v14

    .line 331
    const/4 v2, 0x1

    .line 332
    goto/16 :goto_7

    .line 333
    .line 334
    :pswitch_2
    move/from16 v5, v16

    .line 335
    .line 336
    const v9, 0x7f0d0338

    .line 337
    .line 338
    .line 339
    if-eqz v13, :cond_b

    .line 340
    .line 341
    const v2, 0x7f0205f5

    .line 342
    .line 343
    .line 344
    invoke-virtual {v4, v9, v10, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 345
    .line 346
    .line 347
    iget v2, v3, Lׅ/da2;->o:I

    .line 348
    .line 349
    const/4 v5, 0x1

    .line 350
    invoke-static {v2, v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    int-to-float v2, v2

    .line 355
    invoke-virtual {v4, v9, v2, v5}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 356
    .line 357
    .line 358
    goto :goto_b

    .line 359
    :cond_b
    iget v2, v3, Lׅ/da2;->o:I

    .line 360
    .line 361
    const/4 v10, 0x0

    .line 362
    invoke-static {v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->q(IZ)I

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    invoke-virtual {v4, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 367
    .line 368
    .line 369
    iget v2, v3, Lׅ/da2;->o:I

    .line 370
    .line 371
    invoke-static {v3, v5, v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->u(Lׅ/da2;IIZ)I

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    const v10, 0x7f0d033a

    .line 376
    .line 377
    .line 378
    invoke-virtual {v4, v10, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 379
    .line 380
    .line 381
    if-lez v5, :cond_c

    .line 382
    .line 383
    iget v2, v3, Lׅ/da2;->р:I

    .line 384
    .line 385
    if-lez v2, :cond_c

    .line 386
    .line 387
    invoke-virtual {v4, v10, v15, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 388
    .line 389
    .line 390
    :cond_c
    :goto_b
    if-nez v6, :cond_14

    .line 391
    .line 392
    iget v2, v3, Lׅ/da2;->x:I

    .line 393
    .line 394
    if-nez v2, :cond_14

    .line 395
    .line 396
    goto :goto_a

    .line 397
    :pswitch_3
    move/from16 v5, v16

    .line 398
    .line 399
    const v9, 0x7f0d0338

    .line 400
    .line 401
    .line 402
    if-eqz v13, :cond_d

    .line 403
    .line 404
    const v2, 0x7f0205ec

    .line 405
    .line 406
    .line 407
    invoke-virtual {v4, v9, v10, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 408
    .line 409
    .line 410
    iget v2, v3, Lׅ/da2;->o:I

    .line 411
    .line 412
    const/4 v10, 0x1

    .line 413
    invoke-static {v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 414
    .line 415
    .line 416
    move-result v2

    .line 417
    int-to-float v2, v2

    .line 418
    invoke-virtual {v4, v9, v2, v10}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 419
    .line 420
    .line 421
    goto :goto_c

    .line 422
    :cond_d
    const/4 v10, 0x1

    .line 423
    iget v2, v3, Lׅ/da2;->o:I

    .line 424
    .line 425
    invoke-static {v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->n(IZ)I

    .line 426
    .line 427
    .line 428
    move-result v2

    .line 429
    invoke-virtual {v4, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 430
    .line 431
    .line 432
    iget v2, v3, Lׅ/da2;->o:I

    .line 433
    .line 434
    invoke-static {v3, v5, v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->s(Lׅ/da2;IIZ)I

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    const v10, 0x7f0d033a

    .line 439
    .line 440
    .line 441
    invoke-virtual {v4, v10, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 442
    .line 443
    .line 444
    if-lez v5, :cond_e

    .line 445
    .line 446
    iget v2, v3, Lׅ/da2;->р:I

    .line 447
    .line 448
    if-lez v2, :cond_e

    .line 449
    .line 450
    invoke-virtual {v4, v10, v15, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 451
    .line 452
    .line 453
    :cond_e
    :goto_c
    if-nez v6, :cond_14

    .line 454
    .line 455
    iget v2, v3, Lׅ/da2;->x:I

    .line 456
    .line 457
    if-nez v2, :cond_14

    .line 458
    .line 459
    goto/16 :goto_a

    .line 460
    .line 461
    :pswitch_4
    move/from16 v5, v16

    .line 462
    .line 463
    const v9, 0x7f0d0338

    .line 464
    .line 465
    .line 466
    if-eqz v13, :cond_10

    .line 467
    .line 468
    iget v2, v3, Lׅ/da2;->o:I

    .line 469
    .line 470
    if-nez v2, :cond_f

    .line 471
    .line 472
    const/4 v2, 0x1

    .line 473
    iput v2, v3, Lׅ/da2;->o:I

    .line 474
    .line 475
    :goto_d
    const v5, 0x7f0205f5

    .line 476
    .line 477
    .line 478
    goto :goto_e

    .line 479
    :cond_f
    const/4 v2, 0x1

    .line 480
    goto :goto_d

    .line 481
    :goto_e
    invoke-virtual {v4, v9, v10, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 482
    .line 483
    .line 484
    iget v5, v3, Lׅ/da2;->o:I

    .line 485
    .line 486
    invoke-static {v5, v2}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 487
    .line 488
    .line 489
    move-result v5

    .line 490
    int-to-float v5, v5

    .line 491
    invoke-virtual {v4, v9, v5, v2}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 492
    .line 493
    .line 494
    goto :goto_f

    .line 495
    :cond_10
    const/4 v2, 0x1

    .line 496
    iget v10, v3, Lׅ/da2;->o:I

    .line 497
    .line 498
    invoke-static {v10, v2}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->q(IZ)I

    .line 499
    .line 500
    .line 501
    move-result v10

    .line 502
    invoke-virtual {v4, v9, v10}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 503
    .line 504
    .line 505
    iget v10, v3, Lׅ/da2;->o:I

    .line 506
    .line 507
    invoke-static {v3, v5, v10, v2}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->u(Lׅ/da2;IIZ)I

    .line 508
    .line 509
    .line 510
    move-result v10

    .line 511
    const v2, 0x7f0d033a

    .line 512
    .line 513
    .line 514
    invoke-virtual {v4, v2, v10}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 515
    .line 516
    .line 517
    if-lez v5, :cond_11

    .line 518
    .line 519
    iget v5, v3, Lׅ/da2;->р:I

    .line 520
    .line 521
    if-lez v5, :cond_11

    .line 522
    .line 523
    invoke-virtual {v4, v2, v15, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 524
    .line 525
    .line 526
    :cond_11
    :goto_f
    if-nez v6, :cond_14

    .line 527
    .line 528
    iget v2, v3, Lׅ/da2;->x:I

    .line 529
    .line 530
    if-nez v2, :cond_14

    .line 531
    .line 532
    goto/16 :goto_a

    .line 533
    .line 534
    :pswitch_5
    move/from16 v5, v16

    .line 535
    .line 536
    const v9, 0x7f0d0338

    .line 537
    .line 538
    .line 539
    const/4 v10, 0x0

    .line 540
    invoke-static {v3, v4, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->w(Lׅ/da2;Landroid/widget/RemoteViews;I)V

    .line 541
    .line 542
    .line 543
    if-nez v13, :cond_12

    .line 544
    .line 545
    iget v2, v3, Lׅ/da2;->o:I

    .line 546
    .line 547
    invoke-static {v3, v5, v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->t(Lׅ/da2;IIZ)I

    .line 548
    .line 549
    .line 550
    move-result v2

    .line 551
    const v10, 0x7f0d033a

    .line 552
    .line 553
    .line 554
    invoke-virtual {v4, v10, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 555
    .line 556
    .line 557
    if-lez v5, :cond_12

    .line 558
    .line 559
    iget v2, v3, Lׅ/da2;->р:I

    .line 560
    .line 561
    if-lez v2, :cond_12

    .line 562
    .line 563
    invoke-virtual {v4, v10, v15, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 564
    .line 565
    .line 566
    :cond_12
    iget v2, v3, Lׅ/da2;->р:I

    .line 567
    .line 568
    if-nez v2, :cond_14

    .line 569
    .line 570
    if-nez v6, :cond_14

    .line 571
    .line 572
    goto/16 :goto_a

    .line 573
    .line 574
    :pswitch_6
    move/from16 v5, v16

    .line 575
    .line 576
    const v9, 0x7f0d0338

    .line 577
    .line 578
    .line 579
    const/4 v2, 0x2

    .line 580
    invoke-static {v3, v4, v2}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->w(Lׅ/da2;Landroid/widget/RemoteViews;I)V

    .line 581
    .line 582
    .line 583
    if-nez v13, :cond_13

    .line 584
    .line 585
    iget v2, v3, Lׅ/da2;->o:I

    .line 586
    .line 587
    const/4 v10, 0x1

    .line 588
    invoke-static {v3, v5, v2, v10}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->t(Lׅ/da2;IIZ)I

    .line 589
    .line 590
    .line 591
    move-result v2

    .line 592
    const v10, 0x7f0d033a

    .line 593
    .line 594
    .line 595
    invoke-virtual {v4, v10, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 596
    .line 597
    .line 598
    if-lez v5, :cond_13

    .line 599
    .line 600
    iget v2, v3, Lׅ/da2;->р:I

    .line 601
    .line 602
    if-lez v2, :cond_13

    .line 603
    .line 604
    invoke-virtual {v4, v10, v15, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 605
    .line 606
    .line 607
    :cond_13
    if-nez v6, :cond_14

    .line 608
    .line 609
    iget v2, v3, Lׅ/da2;->x:I

    .line 610
    .line 611
    const/high16 v5, -0x1000000

    .line 612
    .line 613
    and-int/2addr v2, v5

    .line 614
    if-nez v2, :cond_14

    .line 615
    .line 616
    goto/16 :goto_a

    .line 617
    .line 618
    :cond_14
    move v10, v7

    .line 619
    move v15, v8

    .line 620
    move v5, v14

    .line 621
    const/4 v2, 0x1

    .line 622
    move v14, v15

    .line 623
    :goto_10
    if-eqz v13, :cond_15

    .line 624
    .line 625
    iget v6, v3, Lׅ/da2;->р:I

    .line 626
    .line 627
    const-string v7, "setElevation"

    .line 628
    .line 629
    if-lez v6, :cond_16

    .line 630
    .line 631
    int-to-float v6, v5

    .line 632
    invoke-virtual {v4, v9, v7, v6}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 633
    .line 634
    .line 635
    :cond_15
    :goto_11
    const/4 v6, 0x1

    .line 636
    goto :goto_12

    .line 637
    :cond_16
    const/4 v6, 0x0

    .line 638
    invoke-virtual {v4, v9, v7, v6}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 639
    .line 640
    .line 641
    goto :goto_11

    .line 642
    :goto_12
    invoke-static {v4, v3, v12, v6}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->k(Landroid/widget/RemoteViews;Lׅ/da2;ZZ)V

    .line 643
    .line 644
    .line 645
    invoke-virtual {v0, v11, v4, v3, v12}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->l(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/da2;Z)V

    .line 646
    .line 647
    .line 648
    if-eqz v13, :cond_18

    .line 649
    .line 650
    if-eqz v2, :cond_17

    .line 651
    .line 652
    if-lez v5, :cond_17

    .line 653
    .line 654
    invoke-static {v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->р(I)I

    .line 655
    .line 656
    .line 657
    move-result v6

    .line 658
    int-to-float v7, v5

    .line 659
    const v8, 0x3f4ccccd    # 0.8f

    .line 660
    .line 661
    .line 662
    mul-float v7, v7, v8

    .line 663
    .line 664
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 665
    .line 666
    .line 667
    move-result v7

    .line 668
    invoke-static {v5}, Lcom/auris/audioplayer/widgetpackcommon/В;->P(I)I

    .line 669
    .line 670
    .line 671
    move-result v5

    .line 672
    move v9, v5

    .line 673
    const v8, 0x7f0d0338

    .line 674
    .line 675
    .line 676
    const/high16 v5, 0x1020000

    .line 677
    .line 678
    const v12, 0x7f0d0338

    .line 679
    .line 680
    .line 681
    move v8, v6

    .line 682
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 683
    .line 684
    .line 685
    move-object/from16 v4, p4

    .line 686
    .line 687
    goto :goto_14

    .line 688
    :cond_17
    const v12, 0x7f0d0338

    .line 689
    .line 690
    .line 691
    const/4 v8, 0x0

    .line 692
    const/4 v9, 0x0

    .line 693
    const/high16 v5, 0x1020000

    .line 694
    .line 695
    const/4 v6, 0x0

    .line 696
    const/4 v7, 0x0

    .line 697
    move-object/from16 v4, p4

    .line 698
    .line 699
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 700
    .line 701
    .line 702
    goto :goto_14

    .line 703
    :cond_18
    const v12, 0x7f0d0338

    .line 704
    .line 705
    .line 706
    if-eqz v2, :cond_19

    .line 707
    .line 708
    iget v4, v3, Lׅ/da2;->р:I

    .line 709
    .line 710
    if-lez v4, :cond_19

    .line 711
    .line 712
    const v4, 0x7f0b046c

    .line 713
    .line 714
    .line 715
    invoke-virtual {v11, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 716
    .line 717
    .line 718
    move-result v4

    .line 719
    move v6, v4

    .line 720
    goto :goto_13

    .line 721
    :cond_19
    const/4 v6, 0x0

    .line 722
    :goto_13
    const v5, 0x7f0d0338

    .line 723
    .line 724
    .line 725
    move v7, v6

    .line 726
    move v8, v6

    .line 727
    move v9, v6

    .line 728
    move-object/from16 v4, p4

    .line 729
    .line 730
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 731
    .line 732
    .line 733
    :goto_14
    const/4 v9, 0x1

    .line 734
    if-eqz v2, :cond_1a

    .line 735
    .line 736
    invoke-static {v12, v3, v4, v9}, Lcom/auris/audioplayer/widgetpackcommon/В;->e(ILׅ/da2;Landroid/widget/RemoteViews;Z)V

    .line 737
    .line 738
    .line 739
    :cond_1a
    move v7, v10

    .line 740
    move v8, v1

    .line 741
    move-object v2, v4

    .line 742
    move v6, v10

    .line 743
    move v5, v14

    .line 744
    move v4, v15

    .line 745
    move-object/from16 v1, p1

    .line 746
    .line 747
    invoke-virtual/range {v0 .. v8}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->m(Landroid/content/Context;Landroid/widget/RemoteViews;Lׅ/da2;IIIIZ)V

    .line 748
    .line 749
    .line 750
    move-object v4, v2

    .line 751
    invoke-virtual {v11}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 752
    .line 753
    .line 754
    invoke-static {v11, v4, v3, v9}, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->v(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/da2;Z)V

    .line 755
    .line 756
    .line 757
    return-void

    .line 758
    nop

    .line 759
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 2

    .line 1
    iget v0, p1, Lׅ/da2;->a:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    iget v0, p1, Lׅ/da2;->A:I

    .line 7
    .line 8
    and-int/lit16 v0, v0, 0x1000

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget p1, p1, Lׅ/da2;->X:I

    .line 13
    .line 14
    const/4 v0, 0x7

    .line 15
    if-ge p1, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x2

    .line 21
    if-eq v0, p1, :cond_3

    .line 22
    .line 23
    if-eq v0, v1, :cond_2

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    const/4 v1, 0x5

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    const/16 v1, 0x11

    .line 29
    .line 30
    :goto_0
    const p1, 0x7f0d0335

    .line 31
    .line 32
    .line 33
    const-string v0, "setGravity"

    .line 34
    .line 35
    invoke-virtual {p2, p1, v0, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    const p1, 0x7f0d034a

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p1, v0, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    const p1, 0x7f0d06c1

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1, v0, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public g(Landroid/content/Context;Lׅ/da2;Landroid/widget/RemoteViews;)I
    .locals 2

    .line 1
    iget p1, p2, Lׅ/da2;->X:I

    .line 2
    .line 3
    const/4 p2, 0x7

    .line 4
    const v0, 0x7f0d0336

    .line 5
    .line 6
    .line 7
    const v1, 0x7f0d0349

    .line 8
    .line 9
    .line 10
    if-lt p1, p2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const v0, 0x7f0d0349

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0d0336

    .line 17
    .line 18
    .line 19
    :goto_0
    invoke-virtual {p3, v0}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 20
    .line 21
    .line 22
    const/16 p1, 0x8

    .line 23
    .line 24
    invoke-virtual {p3, v0, p1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 25
    .line 26
    .line 27
    return v1
.end method

.method public final i(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;ILׅ/bg;II)Landroid/widget/RemoteViews;
    .locals 9

    .line 1
    iget v0, p3, Lׅ/da2;->X:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget v0, p3, Lׅ/da2;->A:I

    .line 7
    .line 8
    and-int/lit16 v0, v0, 0x1000

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const v8, 0x7f0d0334

    .line 13
    .line 14
    .line 15
    move-object v0, p0

    .line 16
    move-object v1, p1

    .line 17
    move-object v2, p2

    .line 18
    move-object v3, p3

    .line 19
    move-object v4, p4

    .line 20
    move v5, p5

    .line 21
    move-object v6, p6

    .line 22
    move/from16 v7, p7

    .line 23
    .line 24
    invoke-super/range {v0 .. v8}, Lcom/auris/audioplayer/widgetpackcommon/В;->i(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;ILׅ/bg;II)Landroid/widget/RemoteViews;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const v0, 0x7f0d0334

    .line 30
    .line 31
    .line 32
    const/16 v1, 0x8

    .line 33
    .line 34
    invoke-virtual {p4, v0, v1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget v0, p3, Lׅ/da2;->A:I

    .line 39
    .line 40
    and-int/lit16 v0, v0, 0x1000

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const/4 v8, 0x0

    .line 45
    move-object v0, p0

    .line 46
    move-object v1, p1

    .line 47
    move-object v2, p2

    .line 48
    move-object v3, p3

    .line 49
    move-object v4, p4

    .line 50
    move v5, p5

    .line 51
    move-object v6, p6

    .line 52
    move/from16 v7, p7

    .line 53
    .line 54
    invoke-super/range {v0 .. v8}, Lcom/auris/audioplayer/widgetpackcommon/В;->i(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;ILׅ/bg;II)Landroid/widget/RemoteViews;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const/4 v0, 0x4

    .line 60
    invoke-virtual {p4, p5, v0}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 61
    .line 62
    .line 63
    :goto_0
    const/4 v1, 0x0

    .line 64
    :goto_1
    sget-boolean v0, Lcom/auris/audioplayer/widgetpackcommon/В;->о:Z

    .line 65
    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iget v0, p3, Lׅ/da2;->C:I

    .line 69
    .line 70
    const/4 v2, 0x1

    .line 71
    invoke-static {v0, v2}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    int-to-float v0, v0

    .line 76
    const v3, 0x7f0d01de

    .line 77
    .line 78
    .line 79
    invoke-virtual {p4, v3, v0, v2}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 80
    .line 81
    .line 82
    :cond_3
    return-object v1
.end method

.method public l(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/da2;Z)V
    .locals 7

    .line 1
    const v0, 0x7f0b0444

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    if-eqz p4, :cond_0

    .line 9
    .line 10
    const/4 p4, 0x4

    .line 11
    invoke-virtual {p3, p4}, Lׅ/da2;->х(I)Z

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    const p3, 0x7f0b0445

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    const v2, 0x7f0d033d

    .line 25
    .line 26
    .line 27
    move v5, v3

    .line 28
    move v6, v4

    .line 29
    move-object v1, p2

    .line 30
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    move-object v1, p2

    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const v2, 0x7f0d033d

    .line 38
    .line 39
    .line 40
    move v5, v3

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public m(Landroid/content/Context;Landroid/widget/RemoteViews;Lׅ/da2;IIIIZ)V
    .locals 13

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    const v2, 0x7f0d0336

    .line 4
    .line 5
    .line 6
    move/from16 v4, p4

    .line 7
    .line 8
    move/from16 v6, p4

    .line 9
    .line 10
    move-object v1, p2

    .line 11
    move/from16 v3, p4

    .line 12
    .line 13
    move/from16 v5, p5

    .line 14
    .line 15
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 16
    .line 17
    .line 18
    const/4 v11, 0x0

    .line 19
    const/4 v12, 0x0

    .line 20
    const v8, 0x7f0d0335

    .line 21
    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    move-object v7, p2

    .line 26
    invoke-virtual/range {v7 .. v12}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 38
    .line 39
    iget v1, v0, Lׅ/da2;->С:F

    .line 40
    .line 41
    mul-float v1, v1, p1

    .line 42
    .line 43
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int v1, v1, p6

    .line 48
    .line 49
    if-eqz p8, :cond_0

    .line 50
    .line 51
    move v2, v1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move/from16 v2, p7

    .line 54
    .line 55
    :goto_0
    iget v3, v0, Lׅ/da2;->c:F

    .line 56
    .line 57
    mul-float v3, v3, p1

    .line 58
    .line 59
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    iget v0, v0, Lׅ/da2;->с:F

    .line 64
    .line 65
    mul-float v0, v0, p1

    .line 66
    .line 67
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    const v0, 0x7f0d0237

    .line 72
    .line 73
    .line 74
    move/from16 p8, p1

    .line 75
    .line 76
    move-object/from16 p3, p2

    .line 77
    .line 78
    move/from16 p5, v1

    .line 79
    .line 80
    move/from16 p7, v2

    .line 81
    .line 82
    move/from16 p6, v3

    .line 83
    .line 84
    const p4, 0x7f0d0237

    .line 85
    .line 86
    .line 87
    invoke-virtual/range {p3 .. p8}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public p(ILandroid/content/res/Resources;)I
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const p1, 0x7f0b043d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :pswitch_1
    const p1, 0x7f0b043a

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :pswitch_2
    const p1, 0x7f0b0439

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :pswitch_3
    const p1, 0x7f0b0442

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :pswitch_4
    const p1, 0x7f0b0441

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    return p1

    .line 44
    :pswitch_5
    const p1, 0x7f0b0440

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    return p1

    .line 52
    :pswitch_6
    const p1, 0x7f0b043f

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :pswitch_7
    const p1, 0x7f0b043e

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :pswitch_8
    const p1, 0x7f0b043c

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    return p1

    .line 76
    :pswitch_9
    const p1, 0x7f0b043b

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    return p1

    .line 84
    :pswitch_a
    const p1, 0x7f0b0438

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    return p1

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public r(Lׅ/da2;Landroid/content/res/Resources;)I
    .locals 0

    .line 1
    iget p1, p1, Lׅ/da2;->o:I

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-static {p1, p2}, Lcom/auris/audioplayer/widgetpackcommon/В;->Р(IZ)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    int-to-float p1, p1

    .line 9
    const/high16 p2, 0x3f800000    # 1.0f

    .line 10
    .line 11
    mul-float p1, p1, p2

    .line 12
    .line 13
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public Н()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Configure;

    .line 2
    .line 3
    return-object v0
.end method

.method public О()Lׅ/py;
    .locals 1

    .line 1
    sget-object v0, Lcom/auris/audioplayer/widgetpackcommon/Widget4x2Provider;->c:Lׅ/py;

    .line 2
    .line 3
    return-object v0
.end method

.method public final у(Landroid/content/Context;Lׅ/ga2;Lׅ/da2;Landroid/widget/RemoteViews;)V
    .locals 1

    .line 1
    iget v0, p3, Lׅ/da2;->A:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x1000

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget p3, p3, Lׅ/da2;->X:I

    .line 8
    .line 9
    const/4 v0, 0x7

    .line 10
    if-ge p3, v0, :cond_0

    .line 11
    .line 12
    const/high16 p3, 0x1020000

    .line 13
    .line 14
    invoke-virtual {p0, p1, p4, p3}, Lcom/auris/audioplayer/widgetpackcommon/В;->X(Landroid/content/Context;Landroid/widget/RemoteViews;I)V

    .line 15
    .line 16
    .line 17
    iget p2, p2, Lׅ/ga2;->В:I

    .line 18
    .line 19
    invoke-static {p1, p4}, Lcom/auris/audioplayer/widgetpackcommon/В;->x(Landroid/content/Context;Landroid/widget/RemoteViews;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    const p2, 0x7f0d0335

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, p4, p2}, Lcom/auris/audioplayer/widgetpackcommon/В;->X(Landroid/content/Context;Landroid/widget/RemoteViews;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
