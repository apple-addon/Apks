.class public Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;
.super Lcom/maxmpz/audioplayer/widgetpackcommon/В;
.source "_"


# static fields
.field public static final С:Lׅ/y3;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/y3;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v2, v1}, Lׅ/y3;-><init>(BI)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->С:Lׅ/y3;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x17

    .line 5
    .line 6
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->x:I

    .line 7
    .line 8
    return-void
.end method

.method public static D(Lׅ/s92;Landroid/widget/RemoteViews;I)V
    .locals 2

    .line 1
    iget p0, p0, Lׅ/s92;->o:I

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
    sget-boolean p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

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
    const v1, 0x7f0205dd

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0, p0, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    invoke-static {p2, p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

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
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->K(I)I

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

.method public static r(IZ)I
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
    const p0, 0x7f0205f7

    .line 8
    .line 9
    .line 10
    return p0

    .line 11
    :pswitch_0
    const p0, 0x7f0205fe

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_1
    const p0, 0x7f0205fd

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_2
    const p0, 0x7f0205fb

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_3
    const p0, 0x7f0205fa

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_4
    const p0, 0x7f0205f9

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :pswitch_5
    const p0, 0x7f0205f8

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :goto_0
    :pswitch_6
    const p0, 0x7f020600

    .line 36
    .line 37
    .line 38
    return p0

    .line 39
    :pswitch_7
    const p0, 0x7f0205ff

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

.method public static s(IZ)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const p0, 0x7f020607

    .line 5
    .line 6
    .line 7
    return p0

    .line 8
    :pswitch_0
    const p0, 0x7f020606

    .line 9
    .line 10
    .line 11
    return p0

    .line 12
    :pswitch_1
    const p0, 0x7f020605

    .line 13
    .line 14
    .line 15
    return p0

    .line 16
    :pswitch_2
    const p0, 0x7f020604

    .line 17
    .line 18
    .line 19
    return p0

    .line 20
    :pswitch_3
    const p0, 0x7f020603

    .line 21
    .line 22
    .line 23
    return p0

    .line 24
    :pswitch_4
    const p0, 0x7f020602

    .line 25
    .line 26
    .line 27
    return p0

    .line 28
    :pswitch_5
    const p0, 0x7f020608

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
    const p0, 0x7f020609

    .line 35
    .line 36
    .line 37
    return p0

    .line 38
    :cond_0
    const p0, 0x7f020601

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

.method public static u(Lׅ/s92;IIZ)I
    .locals 0

    .line 1
    if-lez p1, :cond_2

    .line 2
    .line 3
    iget p0, p0, Lׅ/s92;->р:I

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
    const p0, 0x7f02063d

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_0
    const p0, 0x7f02063c

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_1
    const p0, 0x7f02063b

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_2
    const p0, 0x7f02063a

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_3
    const p0, 0x7f020638

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :pswitch_4
    const p0, 0x7f020637

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_5
    const p0, 0x7f02063e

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
    const p0, 0x7f02063f

    .line 42
    .line 43
    .line 44
    return p0

    .line 45
    :cond_1
    const p0, 0x7f020636

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_2
    :goto_0
    const p0, 0x7f020685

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

.method public static v(Lׅ/s92;IIZ)I
    .locals 0

    .line 1
    if-lez p1, :cond_2

    .line 2
    .line 3
    iget p0, p0, Lׅ/s92;->р:I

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
    const p0, 0x7f020632

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_0
    const p0, 0x7f020631

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_1
    const p0, 0x7f020630

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_2
    const p0, 0x7f02062f

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_3
    const p0, 0x7f02062e

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :pswitch_4
    const p0, 0x7f02062d

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_5
    const p0, 0x7f020633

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
    const p0, 0x7f020634

    .line 42
    .line 43
    .line 44
    return p0

    .line 45
    :cond_1
    const p0, 0x7f02062c

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_2
    :goto_0
    const p0, 0x7f020685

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

.method public static w(Lׅ/s92;IIZ)I
    .locals 0

    .line 1
    if-lez p1, :cond_2

    .line 2
    .line 3
    iget p0, p0, Lׅ/s92;->р:I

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
    const p0, 0x7f02066a

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :pswitch_0
    const p0, 0x7f020666

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_1
    const p0, 0x7f020645

    .line 20
    .line 21
    .line 22
    return p0

    .line 23
    :pswitch_2
    const p0, 0x7f020644

    .line 24
    .line 25
    .line 26
    return p0

    .line 27
    :pswitch_3
    const p0, 0x7f020643

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :pswitch_4
    const p0, 0x7f020642

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :pswitch_5
    const p0, 0x7f02066c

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
    const p0, 0x7f02066d

    .line 42
    .line 43
    .line 44
    return p0

    .line 45
    :cond_1
    const p0, 0x7f020641

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_2
    :goto_0
    const p0, 0x7f020685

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

.method public static z(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/s92;Z)V
    .locals 9

    .line 1
    iget v0, p2, Lׅ/s92;->b:I

    .line 2
    .line 3
    const v1, 0x7f020625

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
    const v5, 0x7f02060a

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
    const p0, 0x7f02060a

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    const v1, 0x7f02060a

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const v0, 0x7f0b0475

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
    const p0, 0x7f020625

    .line 39
    .line 40
    .line 41
    :goto_0
    const v1, 0x7f02060a

    .line 42
    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    const v1, 0x7f0205ee

    .line 47
    .line 48
    .line 49
    const p0, 0x7f0205ee

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const p0, 0x7f020625

    .line 55
    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    const/4 v2, 0x1

    .line 59
    const v5, 0x7f020625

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
    sget-boolean v5, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 97
    .line 98
    if-eqz v5, :cond_9

    .line 99
    .line 100
    if-eqz v2, :cond_9

    .line 101
    .line 102
    iget v2, p2, Lׅ/s92;->e:I

    .line 103
    .line 104
    iget v6, p2, Lׅ/s92;->d:I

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
    iget v6, p2, Lׅ/s92;->e:I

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
    iget p2, p2, Lׅ/s92;->Р:I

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


# virtual methods
.method public C(Lׅ/s92;)I
    .locals 0

    .line 1
    const p1, 0x7f040235

    .line 2
    .line 3
    .line 4
    return p1
.end method

.method public P(ILandroid/content/res/Resources;)I
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const p1, 0x7f0b0447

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
    const p1, 0x7f0b0444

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
    const p1, 0x7f0b0443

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
    const p1, 0x7f0b044c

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
    const p1, 0x7f0b044b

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
    const p1, 0x7f0b044a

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
    const p1, 0x7f0b0449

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
    const p1, 0x7f0b0448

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
    const p1, 0x7f0b0446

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
    const p1, 0x7f0b0445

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
    const p1, 0x7f0b0442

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

.method public g(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)V
    .locals 19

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
    iget v1, v3, Lׅ/s92;->A:I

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
    iget v5, v3, Lׅ/s92;->X:I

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
    iget v5, v3, Lׅ/s92;->x:I

    .line 59
    .line 60
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    iget v6, v3, Lׅ/s92;->x:I

    .line 65
    .line 66
    invoke-static {v6}, Landroid/graphics/Color;->red(I)I

    .line 67
    .line 68
    .line 69
    iget v6, v3, Lׅ/s92;->x:I

    .line 70
    .line 71
    invoke-static {v6}, Landroid/graphics/Color;->green(I)I

    .line 72
    .line 73
    .line 74
    iget v6, v3, Lׅ/s92;->x:I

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
    iget v6, v3, Lׅ/s92;->A:I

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
    invoke-static/range {p2 .. p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->k(Lׅ/v92;Lׅ/s92;)Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    invoke-virtual {v0, v3, v11}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->t(Lׅ/s92;Landroid/content/res/Resources;)I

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
    const v8, 0x7f0b0415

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
    sget-boolean v13, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 112
    .line 113
    if-eqz v13, :cond_5

    .line 114
    .line 115
    iget v9, v3, Lׅ/s92;->р:I

    .line 116
    .line 117
    if-lez v9, :cond_5

    .line 118
    .line 119
    const v9, 0x7f0b0467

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
    iget v9, v3, Lׅ/s92;->X:I

    .line 130
    .line 131
    move/from16 v16, v5

    .line 132
    .line 133
    const-string v5, "setBackgroundResource"

    .line 134
    .line 135
    const-string v10, "setAlpha"

    .line 136
    .line 137
    const v15, 0x7f0d033a

    .line 138
    .line 139
    .line 140
    move/from16 v18, v6

    .line 141
    .line 142
    const v6, 0x7f0d0338

    .line 143
    .line 144
    .line 145
    packed-switch v9, :pswitch_data_0

    .line 146
    .line 147
    .line 148
    if-eqz v13, :cond_6

    .line 149
    .line 150
    invoke-virtual {v4, v6, v5, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 151
    .line 152
    .line 153
    const v7, 0x7f020685

    .line 154
    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_6
    const v7, 0x7f020685

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v6, v7}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4, v15, v7}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 164
    .line 165
    .line 166
    :goto_5
    const/4 v6, 0x0

    .line 167
    const v9, 0x7f0d0338

    .line 168
    .line 169
    .line 170
    const/4 v10, 0x0

    .line 171
    const/4 v14, 0x0

    .line 172
    const/4 v15, 0x0

    .line 173
    const v17, 0x7f020685

    .line 174
    .line 175
    .line 176
    goto/16 :goto_d

    .line 177
    .line 178
    :pswitch_0
    const v7, 0x7f020685

    .line 179
    .line 180
    .line 181
    if-eqz v13, :cond_7

    .line 182
    .line 183
    const v1, 0x7f020601

    .line 184
    .line 185
    .line 186
    invoke-virtual {v4, v6, v5, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 187
    .line 188
    .line 189
    iget v1, v3, Lׅ/s92;->o:I

    .line 190
    .line 191
    const/4 v8, 0x1

    .line 192
    invoke-static {v1, v8}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    int-to-float v1, v1

    .line 197
    invoke-virtual {v4, v6, v1, v8}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 198
    .line 199
    .line 200
    const/4 v8, 0x0

    .line 201
    const/4 v9, 0x0

    .line 202
    move-object v1, v5

    .line 203
    const v5, 0x7f0d0349

    .line 204
    .line 205
    .line 206
    const v10, 0x7f0d0338

    .line 207
    .line 208
    .line 209
    const/4 v6, 0x0

    .line 210
    const v17, 0x7f020685

    .line 211
    .line 212
    .line 213
    const/4 v7, 0x0

    .line 214
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 215
    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_7
    move-object v1, v5

    .line 219
    const v5, 0x7f0d0338

    .line 220
    .line 221
    .line 222
    const v17, 0x7f020685

    .line 223
    .line 224
    .line 225
    invoke-static {v2, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->s(IZ)I

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    invoke-virtual {v4, v5, v6}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 230
    .line 231
    .line 232
    move/from16 v6, v16

    .line 233
    .line 234
    invoke-static {v3, v6, v2, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->v(Lׅ/s92;IIZ)I

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    invoke-virtual {v4, v15, v6}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 239
    .line 240
    .line 241
    iget v6, v3, Lׅ/s92;->р:I

    .line 242
    .line 243
    if-lez v6, :cond_8

    .line 244
    .line 245
    invoke-virtual {v4, v15, v10, v6}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 246
    .line 247
    .line 248
    const v6, 0x7f0b0476

    .line 249
    .line 250
    .line 251
    invoke-virtual {v11, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 252
    .line 253
    .line 254
    move-result v7

    .line 255
    const v10, 0x7f0d0338

    .line 256
    .line 257
    .line 258
    const v5, 0x7f0d0349

    .line 259
    .line 260
    .line 261
    move v6, v7

    .line 262
    move v8, v6

    .line 263
    move v9, v6

    .line 264
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 265
    .line 266
    .line 267
    move-object/from16 v4, p4

    .line 268
    .line 269
    goto :goto_6

    .line 270
    :cond_8
    const v10, 0x7f0d0338

    .line 271
    .line 272
    .line 273
    const/4 v8, 0x0

    .line 274
    const/4 v9, 0x0

    .line 275
    const v5, 0x7f0d0349

    .line 276
    .line 277
    .line 278
    const/4 v6, 0x0

    .line 279
    const/4 v7, 0x0

    .line 280
    move-object/from16 v4, p4

    .line 281
    .line 282
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 283
    .line 284
    .line 285
    :goto_6
    move-object v5, v1

    .line 286
    move v6, v14

    .line 287
    const/4 v1, 0x1

    .line 288
    const v9, 0x7f0d0338

    .line 289
    .line 290
    .line 291
    :goto_7
    const/4 v10, 0x0

    .line 292
    const/4 v14, 0x1

    .line 293
    const/4 v15, 0x0

    .line 294
    goto/16 :goto_d

    .line 295
    .line 296
    :pswitch_1
    move/from16 v6, v16

    .line 297
    .line 298
    const v9, 0x7f0d0338

    .line 299
    .line 300
    .line 301
    const v17, 0x7f020685

    .line 302
    .line 303
    .line 304
    if-eqz v13, :cond_9

    .line 305
    .line 306
    const v15, 0x7f0205f7

    .line 307
    .line 308
    .line 309
    invoke-virtual {v4, v9, v5, v15}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 310
    .line 311
    .line 312
    iget v6, v3, Lׅ/s92;->o:I

    .line 313
    .line 314
    const/4 v10, 0x1

    .line 315
    invoke-static {v6, v10}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

    .line 316
    .line 317
    .line 318
    move-result v6

    .line 319
    int-to-float v6, v6

    .line 320
    invoke-virtual {v4, v9, v6, v10}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 321
    .line 322
    .line 323
    goto :goto_8

    .line 324
    :cond_9
    iget v15, v3, Lׅ/s92;->o:I

    .line 325
    .line 326
    invoke-static {v15, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->r(IZ)I

    .line 327
    .line 328
    .line 329
    move-result v15

    .line 330
    invoke-virtual {v4, v9, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 331
    .line 332
    .line 333
    iget v15, v3, Lׅ/s92;->o:I

    .line 334
    .line 335
    invoke-static {v3, v6, v15, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->u(Lׅ/s92;IIZ)I

    .line 336
    .line 337
    .line 338
    move-result v15

    .line 339
    const v2, 0x7f0d033a

    .line 340
    .line 341
    .line 342
    invoke-virtual {v4, v2, v15}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 343
    .line 344
    .line 345
    if-lez v6, :cond_a

    .line 346
    .line 347
    iget v6, v3, Lׅ/s92;->р:I

    .line 348
    .line 349
    if-lez v6, :cond_a

    .line 350
    .line 351
    invoke-virtual {v4, v2, v10, v6}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 352
    .line 353
    .line 354
    :cond_a
    :goto_8
    if-nez v18, :cond_14

    .line 355
    .line 356
    iget v2, v3, Lׅ/s92;->x:I

    .line 357
    .line 358
    if-nez v2, :cond_14

    .line 359
    .line 360
    :goto_9
    move v2, v7

    .line 361
    move v6, v14

    .line 362
    goto :goto_7

    .line 363
    :pswitch_2
    move/from16 v6, v16

    .line 364
    .line 365
    const v9, 0x7f0d0338

    .line 366
    .line 367
    .line 368
    const v17, 0x7f020685

    .line 369
    .line 370
    .line 371
    if-eqz v13, :cond_b

    .line 372
    .line 373
    const v2, 0x7f020601

    .line 374
    .line 375
    .line 376
    invoke-virtual {v4, v9, v5, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 377
    .line 378
    .line 379
    iget v2, v3, Lׅ/s92;->o:I

    .line 380
    .line 381
    const/4 v10, 0x1

    .line 382
    invoke-static {v2, v10}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    int-to-float v2, v2

    .line 387
    invoke-virtual {v4, v9, v2, v10}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 388
    .line 389
    .line 390
    goto :goto_a

    .line 391
    :cond_b
    iget v2, v3, Lׅ/s92;->o:I

    .line 392
    .line 393
    const/4 v15, 0x0

    .line 394
    invoke-static {v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->s(IZ)I

    .line 395
    .line 396
    .line 397
    move-result v2

    .line 398
    invoke-virtual {v4, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 399
    .line 400
    .line 401
    iget v2, v3, Lׅ/s92;->o:I

    .line 402
    .line 403
    invoke-static {v3, v6, v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->w(Lׅ/s92;IIZ)I

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    const v15, 0x7f0d033a

    .line 408
    .line 409
    .line 410
    invoke-virtual {v4, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 411
    .line 412
    .line 413
    if-lez v6, :cond_c

    .line 414
    .line 415
    iget v2, v3, Lׅ/s92;->р:I

    .line 416
    .line 417
    if-lez v2, :cond_c

    .line 418
    .line 419
    invoke-virtual {v4, v15, v10, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 420
    .line 421
    .line 422
    :cond_c
    :goto_a
    if-nez v18, :cond_14

    .line 423
    .line 424
    iget v2, v3, Lׅ/s92;->x:I

    .line 425
    .line 426
    if-nez v2, :cond_14

    .line 427
    .line 428
    goto :goto_9

    .line 429
    :pswitch_3
    move/from16 v6, v16

    .line 430
    .line 431
    const v9, 0x7f0d0338

    .line 432
    .line 433
    .line 434
    const v17, 0x7f020685

    .line 435
    .line 436
    .line 437
    if-eqz v13, :cond_d

    .line 438
    .line 439
    const v15, 0x7f0205f7

    .line 440
    .line 441
    .line 442
    invoke-virtual {v4, v9, v5, v15}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 443
    .line 444
    .line 445
    iget v2, v3, Lׅ/s92;->o:I

    .line 446
    .line 447
    const/4 v15, 0x1

    .line 448
    invoke-static {v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    int-to-float v2, v2

    .line 453
    invoke-virtual {v4, v9, v2, v15}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 454
    .line 455
    .line 456
    goto :goto_b

    .line 457
    :cond_d
    const/4 v15, 0x1

    .line 458
    iget v2, v3, Lׅ/s92;->o:I

    .line 459
    .line 460
    invoke-static {v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->r(IZ)I

    .line 461
    .line 462
    .line 463
    move-result v2

    .line 464
    invoke-virtual {v4, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 465
    .line 466
    .line 467
    iget v2, v3, Lׅ/s92;->o:I

    .line 468
    .line 469
    invoke-static {v3, v6, v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->u(Lׅ/s92;IIZ)I

    .line 470
    .line 471
    .line 472
    move-result v2

    .line 473
    const v15, 0x7f0d033a

    .line 474
    .line 475
    .line 476
    invoke-virtual {v4, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 477
    .line 478
    .line 479
    if-lez v6, :cond_e

    .line 480
    .line 481
    iget v2, v3, Lׅ/s92;->р:I

    .line 482
    .line 483
    if-lez v2, :cond_e

    .line 484
    .line 485
    invoke-virtual {v4, v15, v10, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 486
    .line 487
    .line 488
    :cond_e
    :goto_b
    if-nez v18, :cond_14

    .line 489
    .line 490
    iget v2, v3, Lׅ/s92;->x:I

    .line 491
    .line 492
    if-nez v2, :cond_14

    .line 493
    .line 494
    goto/16 :goto_9

    .line 495
    .line 496
    :pswitch_4
    move/from16 v6, v16

    .line 497
    .line 498
    const v9, 0x7f0d0338

    .line 499
    .line 500
    .line 501
    const v17, 0x7f020685

    .line 502
    .line 503
    .line 504
    if-eqz v13, :cond_10

    .line 505
    .line 506
    iget v2, v3, Lׅ/s92;->o:I

    .line 507
    .line 508
    const/4 v15, 0x1

    .line 509
    if-nez v2, :cond_f

    .line 510
    .line 511
    iput v15, v3, Lׅ/s92;->o:I

    .line 512
    .line 513
    :cond_f
    const v2, 0x7f020601

    .line 514
    .line 515
    .line 516
    invoke-virtual {v4, v9, v5, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 517
    .line 518
    .line 519
    iget v2, v3, Lׅ/s92;->o:I

    .line 520
    .line 521
    invoke-static {v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

    .line 522
    .line 523
    .line 524
    move-result v2

    .line 525
    int-to-float v2, v2

    .line 526
    invoke-virtual {v4, v9, v2, v15}, Landroid/widget/RemoteViews;->setViewOutlinePreferredRadius(IFI)V

    .line 527
    .line 528
    .line 529
    goto :goto_c

    .line 530
    :cond_10
    const/4 v15, 0x1

    .line 531
    iget v2, v3, Lׅ/s92;->o:I

    .line 532
    .line 533
    invoke-static {v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->s(IZ)I

    .line 534
    .line 535
    .line 536
    move-result v2

    .line 537
    invoke-virtual {v4, v9, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 538
    .line 539
    .line 540
    iget v2, v3, Lׅ/s92;->o:I

    .line 541
    .line 542
    invoke-static {v3, v6, v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->w(Lׅ/s92;IIZ)I

    .line 543
    .line 544
    .line 545
    move-result v2

    .line 546
    const v15, 0x7f0d033a

    .line 547
    .line 548
    .line 549
    invoke-virtual {v4, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 550
    .line 551
    .line 552
    if-lez v6, :cond_11

    .line 553
    .line 554
    iget v2, v3, Lׅ/s92;->р:I

    .line 555
    .line 556
    if-lez v2, :cond_11

    .line 557
    .line 558
    invoke-virtual {v4, v15, v10, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 559
    .line 560
    .line 561
    :cond_11
    :goto_c
    if-nez v18, :cond_14

    .line 562
    .line 563
    iget v2, v3, Lׅ/s92;->x:I

    .line 564
    .line 565
    if-nez v2, :cond_14

    .line 566
    .line 567
    goto/16 :goto_9

    .line 568
    .line 569
    :pswitch_5
    move/from16 v6, v16

    .line 570
    .line 571
    const v9, 0x7f0d0338

    .line 572
    .line 573
    .line 574
    const/4 v15, 0x0

    .line 575
    const v17, 0x7f020685

    .line 576
    .line 577
    .line 578
    invoke-static {v3, v4, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->D(Lׅ/s92;Landroid/widget/RemoteViews;I)V

    .line 579
    .line 580
    .line 581
    if-nez v13, :cond_12

    .line 582
    .line 583
    iget v2, v3, Lׅ/s92;->o:I

    .line 584
    .line 585
    invoke-static {v3, v6, v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->v(Lׅ/s92;IIZ)I

    .line 586
    .line 587
    .line 588
    move-result v2

    .line 589
    const v15, 0x7f0d033a

    .line 590
    .line 591
    .line 592
    invoke-virtual {v4, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 593
    .line 594
    .line 595
    if-lez v6, :cond_12

    .line 596
    .line 597
    iget v2, v3, Lׅ/s92;->р:I

    .line 598
    .line 599
    if-lez v2, :cond_12

    .line 600
    .line 601
    invoke-virtual {v4, v15, v10, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 602
    .line 603
    .line 604
    :cond_12
    iget v2, v3, Lׅ/s92;->р:I

    .line 605
    .line 606
    if-nez v2, :cond_14

    .line 607
    .line 608
    if-nez v18, :cond_14

    .line 609
    .line 610
    goto/16 :goto_9

    .line 611
    .line 612
    :pswitch_6
    move/from16 v6, v16

    .line 613
    .line 614
    const v9, 0x7f0d0338

    .line 615
    .line 616
    .line 617
    const v17, 0x7f020685

    .line 618
    .line 619
    .line 620
    const/4 v2, 0x2

    .line 621
    invoke-static {v3, v4, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->D(Lׅ/s92;Landroid/widget/RemoteViews;I)V

    .line 622
    .line 623
    .line 624
    if-nez v13, :cond_13

    .line 625
    .line 626
    iget v2, v3, Lׅ/s92;->o:I

    .line 627
    .line 628
    const/4 v15, 0x1

    .line 629
    invoke-static {v3, v6, v2, v15}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->v(Lׅ/s92;IIZ)I

    .line 630
    .line 631
    .line 632
    move-result v2

    .line 633
    const v15, 0x7f0d033a

    .line 634
    .line 635
    .line 636
    invoke-virtual {v4, v15, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 637
    .line 638
    .line 639
    if-lez v6, :cond_13

    .line 640
    .line 641
    iget v2, v3, Lׅ/s92;->р:I

    .line 642
    .line 643
    if-lez v2, :cond_13

    .line 644
    .line 645
    invoke-virtual {v4, v15, v10, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 646
    .line 647
    .line 648
    :cond_13
    if-nez v18, :cond_14

    .line 649
    .line 650
    iget v2, v3, Lׅ/s92;->x:I

    .line 651
    .line 652
    const/high16 v6, -0x1000000

    .line 653
    .line 654
    and-int/2addr v2, v6

    .line 655
    if-nez v2, :cond_14

    .line 656
    .line 657
    goto/16 :goto_9

    .line 658
    .line 659
    :cond_14
    move v2, v7

    .line 660
    move v10, v8

    .line 661
    move v15, v10

    .line 662
    move v6, v14

    .line 663
    const/4 v14, 0x1

    .line 664
    :goto_d
    if-eqz v13, :cond_16

    .line 665
    .line 666
    iget v7, v3, Lׅ/s92;->р:I

    .line 667
    .line 668
    const-string v8, "setElevation"

    .line 669
    .line 670
    if-lez v7, :cond_15

    .line 671
    .line 672
    int-to-float v7, v6

    .line 673
    invoke-virtual {v4, v9, v8, v7}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 674
    .line 675
    .line 676
    goto :goto_e

    .line 677
    :cond_15
    const/4 v7, 0x0

    .line 678
    invoke-virtual {v4, v9, v8, v7}, Landroid/widget/RemoteViews;->setFloat(ILjava/lang/String;F)V

    .line 679
    .line 680
    .line 681
    :cond_16
    :goto_e
    if-eqz v12, :cond_18

    .line 682
    .line 683
    iget v7, v3, Lׅ/s92;->o:I

    .line 684
    .line 685
    if-lez v7, :cond_17

    .line 686
    .line 687
    const v7, 0x7f02060f

    .line 688
    .line 689
    .line 690
    goto :goto_f

    .line 691
    :cond_17
    const v7, 0x7f02060c

    .line 692
    .line 693
    .line 694
    goto :goto_f

    .line 695
    :cond_18
    const v7, 0x7f020685

    .line 696
    .line 697
    .line 698
    :goto_f
    const v8, 0x7f0d033d

    .line 699
    .line 700
    .line 701
    invoke-virtual {v4, v8, v5, v7}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 702
    .line 703
    .line 704
    invoke-virtual {v0, v11, v4, v3, v12}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->n(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/s92;Z)V

    .line 705
    .line 706
    .line 707
    if-eqz v13, :cond_1a

    .line 708
    .line 709
    if-eqz v14, :cond_19

    .line 710
    .line 711
    if-lez v6, :cond_19

    .line 712
    .line 713
    invoke-static {v6}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Р(I)I

    .line 714
    .line 715
    .line 716
    move-result v5

    .line 717
    int-to-float v7, v6

    .line 718
    const v8, 0x3f4ccccd    # 0.8f

    .line 719
    .line 720
    .line 721
    mul-float v7, v7, v8

    .line 722
    .line 723
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 724
    .line 725
    .line 726
    move-result v7

    .line 727
    invoke-static {v6}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->H(I)I

    .line 728
    .line 729
    .line 730
    move-result v6

    .line 731
    move v9, v6

    .line 732
    const v8, 0x7f0d0338

    .line 733
    .line 734
    .line 735
    move v6, v5

    .line 736
    const/high16 v5, 0x1020000

    .line 737
    .line 738
    const v12, 0x7f0d0338

    .line 739
    .line 740
    .line 741
    move v8, v6

    .line 742
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 743
    .line 744
    .line 745
    move-object/from16 v4, p4

    .line 746
    .line 747
    goto :goto_11

    .line 748
    :cond_19
    const v12, 0x7f0d0338

    .line 749
    .line 750
    .line 751
    const/4 v8, 0x0

    .line 752
    const/4 v9, 0x0

    .line 753
    const/high16 v5, 0x1020000

    .line 754
    .line 755
    const/4 v6, 0x0

    .line 756
    const/4 v7, 0x0

    .line 757
    move-object/from16 v4, p4

    .line 758
    .line 759
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 760
    .line 761
    .line 762
    goto :goto_11

    .line 763
    :cond_1a
    const v12, 0x7f0d0338

    .line 764
    .line 765
    .line 766
    if-eqz v14, :cond_1b

    .line 767
    .line 768
    iget v4, v3, Lׅ/s92;->р:I

    .line 769
    .line 770
    if-lez v4, :cond_1b

    .line 771
    .line 772
    const v6, 0x7f0b0476

    .line 773
    .line 774
    .line 775
    invoke-virtual {v11, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 776
    .line 777
    .line 778
    move-result v4

    .line 779
    move v6, v4

    .line 780
    goto :goto_10

    .line 781
    :cond_1b
    const/4 v6, 0x0

    .line 782
    :goto_10
    const v5, 0x7f0d0338

    .line 783
    .line 784
    .line 785
    move v7, v6

    .line 786
    move v8, v6

    .line 787
    move v9, v6

    .line 788
    move-object/from16 v4, p4

    .line 789
    .line 790
    invoke-virtual/range {v4 .. v9}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 791
    .line 792
    .line 793
    :goto_11
    const/4 v9, 0x1

    .line 794
    if-eqz v14, :cond_1c

    .line 795
    .line 796
    invoke-static {v12, v3, v4, v9}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->h(ILׅ/s92;Landroid/widget/RemoteViews;Z)V

    .line 797
    .line 798
    .line 799
    :cond_1c
    move v7, v2

    .line 800
    move v8, v1

    .line 801
    move v6, v2

    .line 802
    move-object v2, v4

    .line 803
    move v5, v10

    .line 804
    move v4, v15

    .line 805
    move-object/from16 v1, p1

    .line 806
    .line 807
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->q(Landroid/content/Context;Landroid/widget/RemoteViews;Lׅ/s92;IIIIZ)V

    .line 808
    .line 809
    .line 810
    move-object v4, v2

    .line 811
    invoke-virtual {v11}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 812
    .line 813
    .line 814
    invoke-static {v11, v4, v3, v9}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->z(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/s92;Z)V

    .line 815
    .line 816
    .line 817
    return-void

    .line 818
    nop

    .line 819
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

.method public i(Lׅ/s92;Landroid/widget/RemoteViews;)V
    .locals 2

    .line 1
    iget v0, p1, Lׅ/s92;->a:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    iget v0, p1, Lׅ/s92;->A:I

    .line 7
    .line 8
    and-int/lit16 v0, v0, 0x1000

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget p1, p1, Lׅ/s92;->X:I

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

.method public j(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;)I
    .locals 1

    .line 1
    iget p1, p3, Lׅ/s92;->X:I

    .line 2
    .line 3
    const/4 p2, 0x7

    .line 4
    const p3, 0x7f0d0336

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0d0349

    .line 8
    .line 9
    .line 10
    if-lt p1, p2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const p3, 0x7f0d0349

    .line 14
    .line 15
    .line 16
    const v0, 0x7f0d0336

    .line 17
    .line 18
    .line 19
    :goto_0
    invoke-virtual {p4, p3}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 20
    .line 21
    .line 22
    const/16 p1, 0x8

    .line 23
    .line 24
    invoke-virtual {p4, p3, p1}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 25
    .line 26
    .line 27
    return v0
.end method

.method public final l(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;ILׅ/cg;II)Landroid/widget/RemoteViews;
    .locals 9

    .line 1
    iget v0, p3, Lׅ/s92;->X:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget v0, p3, Lׅ/s92;->A:I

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
    invoke-super/range {v0 .. v8}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->l(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;ILׅ/cg;II)Landroid/widget/RemoteViews;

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
    iget v0, p3, Lׅ/s92;->A:I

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
    invoke-super/range {v0 .. v8}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->l(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;ILׅ/cg;II)Landroid/widget/RemoteViews;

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
    sget-boolean v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 65
    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iget v0, p3, Lׅ/s92;->C:I

    .line 69
    .line 70
    const/4 v2, 0x1

    .line 71
    invoke-static {v0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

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

.method public n(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/s92;Z)V
    .locals 7

    .line 1
    const v0, 0x7f0b044e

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
    invoke-virtual {p3, p4}, Lׅ/s92;->х(I)Z

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    const p3, 0x7f0b044f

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

.method public q(Landroid/content/Context;Landroid/widget/RemoteViews;Lׅ/s92;IIIIZ)V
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
    iget v1, v0, Lׅ/s92;->С:F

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
    iget v3, v0, Lׅ/s92;->c:F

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
    iget v0, v0, Lׅ/s92;->с:F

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

.method public t(Lׅ/s92;Landroid/content/res/Resources;)I
    .locals 0

    .line 1
    iget p1, p1, Lׅ/s92;->o:I

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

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

.method public final x(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;Z)V
    .locals 1

    .line 1
    iget v0, p3, Lׅ/s92;->A:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x1000

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget p3, p3, Lׅ/s92;->X:I

    .line 8
    .line 9
    const/4 v0, 0x7

    .line 10
    if-ge p3, v0, :cond_1

    .line 11
    .line 12
    const/high16 p3, 0x1020000

    .line 13
    .line 14
    if-eqz p5, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p4, p3, v0}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 18
    .line 19
    .line 20
    const p3, 0x7f0d0336

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p0, p1, p4, p3, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->х(Landroid/content/Context;Landroid/widget/RemoteViews;IZ)V

    .line 25
    .line 26
    .line 27
    const p3, 0x7f0d0334

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1, p4, p3, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->х(Landroid/content/Context;Landroid/widget/RemoteViews;IZ)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p0, p1, p4, p3, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->х(Landroid/content/Context;Landroid/widget/RemoteViews;IZ)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget p2, p2, Lׅ/v92;->В:I

    .line 39
    .line 40
    invoke-static {p1, p4, p5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Х(Landroid/content/Context;Landroid/widget/RemoteViews;Z)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    const p2, 0x7f0d0335

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p1, p4, p2, p5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->х(Landroid/content/Context;Landroid/widget/RemoteViews;IZ)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final А(Lׅ/s92;)Z
    .locals 1

    .line 1
    iget p1, p1, Lׅ/s92;->X:I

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
    sget-boolean p1, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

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

.method public К()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Configure;

    .line 2
    .line 3
    return-object v0
.end method

.method public р()Lׅ/y3;
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;->С:Lׅ/y3;

    .line 2
    .line 3
    return-object v0
.end method

.method public с()Lׅ/s92;
    .locals 1

    .line 1
    new-instance v0, Lׅ/p92;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/s92;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public у(Lׅ/v92;Lׅ/s92;)I
    .locals 2

    .line 1
    iget v0, p2, Lׅ/s92;->X:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    const p1, 0x7f04023e

    .line 7
    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->k(Lׅ/v92;Lׅ/s92;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    const p2, 0x7f040238

    .line 17
    .line 18
    .line 19
    const v0, 0x7f040239

    .line 20
    .line 21
    .line 22
    const v1, 0x7f040237

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v1, p2, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->f(Lׅ/v92;III)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_1
    const p1, 0x7f04022b

    .line 31
    .line 32
    .line 33
    return p1
.end method
