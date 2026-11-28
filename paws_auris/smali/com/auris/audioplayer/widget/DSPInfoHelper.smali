.class public Lcom/auris/audioplayer/widget/DSPInfoHelper;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lׅ/oy;

.field public final B:Lׅ/xd0;

.field public final C:Landroid/content/res/ColorStateList;

.field public final H:Landroid/widget/TextView;

.field public K:Lcom/auris/widget/StateBus;

.field public final O:I

.field public final P:I

.field public X:Lcom/auris/widget/MsgBus;

.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public f:Z

.field public final g:Landroid/content/Context;

.field public final h:Landroid/content/res/Resources;

.field public final i:Lcom/auris/widget/base/DialogBehavior;

.field public final j:I

.field public final k:Ljava/lang/String;

.field public final l:Ljava/lang/String;

.field public final m:I

.field public n:I

.field public o:I

.field public final p:I

.field public q:Landroid/view/ViewTreeObserver;

.field public r:Lׅ/eq;

.field public x:Lcom/auris/widget/MsgBus;

.field public y:Lcom/auris/widget/StateBus;

.field public final О:I

.field public Р:Z

.field public final С:I

.field public о:Lׅ/xr;

.field public final р:I

.field public final с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/widget/TextView;)V
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/oy;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    const-class v2, Lׅ/yr;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, v3, v1, v2}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A:Lׅ/oy;

    .line 15
    .line 16
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X:Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->x:Lcom/auris/widget/MsgBus;

    .line 21
    .line 22
    sget-object v0, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    .line 27
    .line 28
    const/high16 v0, -0x80000000

    .line 29
    .line 30
    iput v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->n:I

    .line 31
    .line 32
    iput-object p3, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 33
    .line 34
    new-instance v0, Lׅ/xd0;

    .line 35
    .line 36
    new-instance v1, Lׅ/О;

    .line 37
    .line 38
    const/4 v2, 0x7

    .line 39
    invoke-direct {v1, v2, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v0, v1}, Lׅ/xd0;-><init>(Lׅ/О;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->B:Lׅ/xd0;

    .line 46
    .line 47
    sget-object v0, Lׅ/wa1;->o:[I

    .line 48
    .line 49
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    const/4 v0, 0x3

    .line 54
    const v1, 0x7f0e0167

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iput v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->P:I

    .line 62
    .line 63
    const v0, 0x7f0e0166

    .line 64
    .line 65
    .line 66
    const/4 v1, 0x2

    .line 67
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iput v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->р:I

    .line 72
    .line 73
    const v0, 0x7f0e0164

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, v3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    iput v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->p:I

    .line 81
    .line 82
    const v0, 0x7f0e0165

    .line 83
    .line 84
    .line 85
    const/4 v2, 0x1

    .line 86
    invoke-virtual {p2, v2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iput v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->О:I

    .line 91
    .line 92
    const/4 v0, 0x4

    .line 93
    const v4, 0x7f0e0168

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, v0, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    iput v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->O:I

    .line 101
    .line 102
    const/16 v0, 0xd

    .line 103
    .line 104
    const/4 v4, -0x1

    .line 105
    invoke-virtual {p2, v0, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iput v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->o:I

    .line 110
    .line 111
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 112
    .line 113
    const/16 v4, 0x17

    .line 114
    .line 115
    const/4 v5, 0x5

    .line 116
    if-lt v0, v4, :cond_0

    .line 117
    .line 118
    invoke-virtual {p2, v5}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    goto :goto_0

    .line 123
    :cond_0
    invoke-static {v5, p1, p2}, Lׅ/b02;->Н(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    :goto_0
    iput-object p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->C:Landroid/content/res/ColorStateList;

    .line 128
    .line 129
    const/4 p1, 0x6

    .line 130
    const/16 v0, 0x20

    .line 131
    .line 132
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    iput p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->С:I

    .line 137
    .line 138
    const/4 p1, 0x7

    .line 139
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    iput p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->c:I

    .line 144
    .line 145
    const/16 p1, 0x8

    .line 146
    .line 147
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    iput v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->с:I

    .line 152
    .line 153
    const/16 v0, 0xa

    .line 154
    .line 155
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    iput p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->a:I

    .line 160
    .line 161
    const/16 p1, 0x9

    .line 162
    .line 163
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    iput p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->b:I

    .line 168
    .line 169
    const/16 p1, 0xb

    .line 170
    .line 171
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    iput p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->d:I

    .line 176
    .line 177
    const/16 p1, 0xc

    .line 178
    .line 179
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    iput p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->e:I

    .line 184
    .line 185
    const/16 p1, 0xf

    .line 186
    .line 187
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    iput p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->j:I

    .line 192
    .line 193
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    iput-object p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 201
    .line 202
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    iput-object p2, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    .line 207
    .line 208
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 209
    .line 210
    .line 211
    move-result-object p3

    .line 212
    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    .line 213
    .line 214
    const/high16 v0, 0x3f000000    # 0.5f

    .line 215
    .line 216
    mul-float p3, p3, v0

    .line 217
    .line 218
    add-float/2addr p3, v0

    .line 219
    float-to-int p3, p3

    .line 220
    iput p3, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->m:I

    .line 221
    .line 222
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 223
    .line 224
    .line 225
    invoke-static {p1}, Lcom/auris/widget/base/DialogBehavior;->K(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    iput-object p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->i:Lcom/auris/widget/base/DialogBehavior;

    .line 230
    .line 231
    if-eqz p1, :cond_1

    .line 232
    .line 233
    iput-boolean v2, p1, Lcom/auris/widget/base/DialogBehavior;->h:Z

    .line 234
    .line 235
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 236
    .line 237
    const-string p3, " "

    .line 238
    .line 239
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    const v0, 0x7f0802d1

    .line 243
    .line 244
    .line 245
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    iput-object p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->k:Ljava/lang/String;

    .line 257
    .line 258
    new-instance p1, Ljava/lang/StringBuilder;

    .line 259
    .line 260
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    const p3, 0x7f080377

    .line 264
    .line 265
    .line 266
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    iput-object p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->l:Ljava/lang/String;

    .line 278
    .line 279
    return-void
.end method

.method public static X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p1, ""

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p0, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/16 v1, 0x21

    .line 18
    .line 19
    invoke-virtual {p0, p2, v0, p1, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 20
    .line 21
    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    new-instance p2, Lׅ/m02;

    .line 29
    .line 30
    invoke-direct {p2, p3}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p2, v0, p1, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public static x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "uniqName"

    .line 18
    .line 19
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p1, "device"

    .line 23
    .line 24
    invoke-virtual {p0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p1, "profileName"

    .line 28
    .line 29
    invoke-virtual {p0, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public static y(Ljava/lang/String;Lׅ/p41;)Landroid/os/Bundle;
    .locals 2

    .line 1
    iget-object p1, p1, Lׅ/p41;->Н:Lׅ/t01;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/t01;->В:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 6
    .line 7
    iget v1, p1, Lׅ/t01;->B:I

    .line 8
    .line 9
    invoke-static {v1}, Lׅ/su0;->y(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object p1, p1, Lׅ/t01;->А:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p0, v0, v1, p1}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static у(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "open_path"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "no_backstack"

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method


# virtual methods
.method public final A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 8
    .line 9
    iget v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->p:I

    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, p2, v0, p3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    const-string p2, "\n"

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/4 p3, 0x0

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final H(Landroid/text/SpannableStringBuilder;Lcom/auris/audioplayer/plugin/NativePluginManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLׅ/p41;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p9

    move-object/from16 v5, p12

    move-object/from16 v6, p13

    .line 1
    iget v7, v4, Lׅ/p41;->y:I

    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v8

    .line 2
    const-string v9, "audio_outputs2"

    invoke-static {v9}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v9

    const v10, 0x7f0804e6

    invoke-virtual {v0, v1, v10, v9}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 3
    iget-object v9, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v10, 0x7f0d00b5

    invoke-interface {v9, v10}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v9

    .line 4
    iget-object v10, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v11, 0x7f0d00b6

    invoke-interface {v10, v11}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v10

    .line 5
    const-string v13, "?"

    const-string v14, "profileName"

    const-string v15, "device"

    const/16 v16, 0x1

    const/16 v17, 0x0

    iget-object v12, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    const-string v11, "\n"

    move/from16 v18, v7

    if-eqz v9, :cond_3

    move-object/from16 v7, p2

    invoke-virtual {v7, v10}, Lcom/auris/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/ah0;

    move-result-object v7

    if-eqz v7, :cond_3

    .line 6
    invoke-static {v2}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_0

    .line 7
    const-string v10, "audio_output_device_opts"

    invoke-static {v10}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v10

    .line 8
    invoke-virtual {v10, v15, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-virtual {v10, v14, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v10, 0x0

    .line 10
    :goto_0
    invoke-virtual {v0, v1, v9, v10}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 11
    invoke-static {v3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_1

    .line 12
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const v9, 0x7f08042f

    .line 13
    invoke-virtual {v12, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v9

    move-object/from16 p2, v9

    const/4 v10, 0x2

    .line 14
    new-array v9, v10, [Ljava/lang/Object;

    aput-object p2, v9, v17

    aput-object v3, v9, v16

    invoke-static {v6, v9}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 15
    :cond_1
    instance-of v9, v7, Lcom/auris/audioplayer/output/cc/CcPluginService;

    if-eqz v9, :cond_2

    .line 16
    move-object v9, v7

    check-cast v9, Lcom/auris/audioplayer/output/cc/CcPluginService;

    .line 17
    const-string v9, "Direct PCM Streaming"

    invoke-static {v9}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_2

    .line 18
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 19
    invoke-virtual {v1, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 20
    :cond_2
    invoke-virtual {v7}, Lׅ/ah0;->А()I

    move-result v9

    invoke-virtual {v7}, Lׅ/ah0;->х()Z

    move-result v7

    invoke-virtual {v0, v8, v9, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    goto :goto_1

    :cond_3
    const/4 v7, 0x0

    .line 21
    invoke-virtual {v0, v8, v7, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    .line 22
    invoke-virtual {v1, v13}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 23
    :goto_1
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 24
    iget-object v7, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v8, 0x7f0d00b7

    invoke-interface {v7, v8}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    if-eqz v7, :cond_4

    .line 25
    invoke-virtual {v0, v1, v7, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 26
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_4
    move/from16 v7, p10

    .line 27
    invoke-virtual {v0, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v1, v7, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 28
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 29
    iget-object v7, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    packed-switch v18, :pswitch_data_0

    .line 30
    iget v8, v4, Lׅ/p41;->X:I

    invoke-static {v8}, Lׅ/cy0;->р(I)I

    move-result v8

    .line 31
    invoke-static/range {v18 .. v18}, Lׅ/cy0;->р(I)I

    move-result v9

    .line 32
    invoke-static {v8, v9}, Lׅ/uh;->h0(II)Z

    move-result v10

    if-eqz v10, :cond_5

    if-nez p8, :cond_5

    .line 33
    invoke-virtual {v0, v1, v5, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V

    .line 34
    const-string v10, " \u2794 "

    invoke-virtual {v1, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 35
    :cond_5
    invoke-virtual {v0, v1, v5, v9}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V

    .line 36
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-le v8, v9, :cond_6

    .line 37
    iget-object v5, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v8, 0x7f0d0127

    invoke-interface {v5, v8}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v5

    if-lez v5, :cond_6

    .line 38
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v9, 0x7f0f0040

    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v8

    .line 39
    array-length v9, v8

    if-ge v5, v9, :cond_6

    const v9, 0x7f080514

    .line 40
    invoke-virtual {v12, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v9

    .line 41
    invoke-virtual {v1, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v9

    const-string v10, ": "

    invoke-virtual {v9, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 42
    aget-object v5, v8, v5

    const-string v8, "audio_resampler#dither"

    invoke-static {v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v8

    invoke-virtual {v0, v1, v5, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 43
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_2

    .line 44
    :pswitch_0
    invoke-static/range {v18 .. v18}, Lׅ/cy0;->р(I)I

    move-result v8

    invoke-virtual {v0, v1, v5, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V

    .line 45
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 46
    const-string v5, "-"

    move-object/from16 v8, p11

    move/from16 v9, v18

    invoke-static {v9, v5, v8, v13}, Lׅ/cy0;->C(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    invoke-virtual {v0, v1, v5, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 47
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_6
    :goto_2
    const-wide/32 v8, 0x1000000

    and-long v8, p6, v8

    const-wide/16 v18, 0x0

    cmp-long v5, v8, v18

    if-eqz v5, :cond_7

    const v8, 0x7f0808ba

    .line 48
    invoke-virtual {v12, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 49
    const-string v9, "audio_output_device_opts#set_codec_sr"

    invoke-static {v9, v4}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Lׅ/p41;)Landroid/os/Bundle;

    move-result-object v4

    invoke-virtual {v0, v1, v8, v4}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 50
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_7
    const v4, 0x7f080219

    .line 51
    invoke-virtual {v12, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 52
    invoke-virtual {v0, v1, v4}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 53
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-wide/16 v8, 0x10

    and-long v8, p6, v8

    cmp-long v10, v8, v18

    if-eqz v10, :cond_8

    .line 54
    const-string v8, "ALWAYS_UNITY_GAIN"

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    goto :goto_3

    :cond_8
    const/4 v8, 0x0

    :goto_3
    const-wide/32 v9, 0x800000

    and-long v9, p6, v9

    .line 55
    const-string v13, " "

    cmp-long v20, v9, v18

    if-eqz v20, :cond_a

    if-eqz v8, :cond_9

    .line 56
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    :cond_9
    const-string v8, "FOLLOW_SR"

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_a
    if-eqz v5, :cond_c

    if-eqz v8, :cond_b

    .line 58
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    :cond_b
    const-string v5, "SET_CODEC_SR"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_c
    const-wide/16 v9, 0x20

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_e

    if-eqz v8, :cond_d

    .line 60
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    :cond_d
    const-string v5, "NO_HEADROOM_GAIN"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_e
    const-wide/16 v9, 0x40

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_10

    if-eqz v8, :cond_f

    .line 62
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    :cond_f
    const-string v5, "NO_EQU"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_10
    const-wide/16 v9, 0x80

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_12

    if-eqz v8, :cond_11

    .line 64
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    :cond_11
    const-string v5, "FLT_EXTENDED_DYN_RANGE"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_12
    const-wide/16 v9, 0x100

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_14

    if-eqz v8, :cond_13

    .line 66
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    :cond_13
    const-string v5, "PAUSE_FAST_VOLUME"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_14
    const-wide/16 v9, 0x200

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_16

    if-eqz v8, :cond_15

    .line 68
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    :cond_15
    const-string v5, "SEEK_FAST_VOLUME"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_16
    const-wide/16 v9, 0x400

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_18

    if-eqz v8, :cond_17

    .line 70
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    :cond_17
    const-string v5, "TRACK_CHANGE_FAST_VOLUME"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_18
    const-wide/16 v9, 0x8

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_1a

    if-eqz v8, :cond_19

    .line 72
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    :cond_19
    const-string v5, "RAW"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_1a
    const-wide/16 v9, 0x4

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_1c

    if-eqz v8, :cond_1b

    .line 74
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    :cond_1b
    const-string v5, "PREFER_NO_FLUSH"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_1c
    const-wide/16 v9, 0x800

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_1e

    if-eqz v8, :cond_1d

    .line 76
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    :cond_1d
    const-string v5, "NEEDS_VOLUME_PROVIDER"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_1e
    const-wide/16 v9, 0x4000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_20

    if-eqz v8, :cond_1f

    .line 78
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    :cond_1f
    const-string v5, "TRACK_PLAYBACK"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_20
    const-wide/32 v9, 0x200000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_22

    if-eqz v8, :cond_21

    .line 80
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    :cond_21
    const-string v5, "USE_STREAM3"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_22
    const-wide/32 v9, 0x100000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_24

    if-eqz v8, :cond_23

    .line 82
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    :cond_23
    const-string v5, "NO_AUDIO_FOCUS"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_24
    const-wide/32 v9, 0x8000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_26

    if-eqz v8, :cond_25

    .line 84
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    :cond_25
    const-string v5, "NEEDS_VOL_UI"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_26
    const-wide/32 v9, 0x2000000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_28

    if-eqz v8, :cond_27

    .line 86
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    :cond_27
    const-string v5, "PIPELINE64"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_28
    const-wide/32 v9, 0x8000000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_2a

    if-eqz v8, :cond_29

    .line 88
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    :cond_29
    const-string v5, "PERFECTBITPERFECT"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_2a
    const-wide/32 v9, 0x4000000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_2c

    if-eqz v8, :cond_2b

    .line 90
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    :cond_2b
    const-string v5, "DSD_REMASTER"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_2c
    const-wide/32 v9, 0x20000000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_2e

    if-eqz v8, :cond_2d

    .line 92
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    :cond_2d
    const-string v5, "PREFER_BASE_RATE"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_2e
    const-wide/32 v9, 0x10000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_30

    if-eqz v8, :cond_2f

    .line 94
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    :cond_2f
    const-string v5, "ALLOW_DSD_DOP"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_30
    const-wide/32 v9, 0x20000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_32

    if-eqz v8, :cond_31

    .line 96
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    :cond_31
    const-string v5, "PREFER_DSD_RAW"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_32
    const-wide/16 v9, 0x2

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_34

    if-eqz v8, :cond_33

    .line 98
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    :cond_33
    const-string v5, "WARMUP"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_34
    const-wide/32 v9, 0x40000000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_36

    if-eqz v8, :cond_35

    .line 100
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    :cond_35
    const-string v5, "PCM_DSD_EXTRA_WARMUP"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v8, 0x1

    :cond_36
    const-wide/32 v9, 0x10000000

    and-long v9, p6, v9

    cmp-long v5, v9, v18

    if-eqz v5, :cond_38

    if-eqz v8, :cond_37

    .line 102
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    :cond_37
    const-string v5, "TARGET_ALT_SR_QUIRK"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    :cond_38
    iget v5, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->O:I

    invoke-static {v7, v5}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    move-result-object v5

    const/4 v8, 0x0

    invoke-static {v1, v4, v5, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 105
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const v4, 0x7f0802e1

    .line 106
    invoke-virtual {v12, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 107
    invoke-virtual {v0, v1, v4}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 108
    iget-object v4, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v5, 0x7f0d00ba

    invoke-interface {v4, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v4

    const v5, 0x7f080186

    if-lez v4, :cond_39

    .line 109
    invoke-virtual {v12, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    .line 110
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v4, v7}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x0

    invoke-virtual {v0, v1, v4, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_4

    :cond_39
    const/4 v8, 0x0

    .line 111
    const-string v4, "~"

    invoke-virtual {v1, v4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 112
    :goto_4
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 113
    iget-object v4, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v7, 0x7f0d06d2

    invoke-interface {v4, v7}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v4

    if-lez v4, :cond_3b

    .line 114
    invoke-static/range {p3 .. p3}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_3a

    invoke-static {v2}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_3a

    .line 115
    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 116
    const-string v8, "open_path"

    const-string v9, "audio_output_device_opts#vis_latency_ms"

    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    const-string v8, "no_backstack"

    const/4 v9, 0x1

    invoke-virtual {v7, v8, v9}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 118
    const-string v8, "uniqName"

    move-object/from16 v9, p3

    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    invoke-virtual {v7, v15, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    invoke-virtual {v7, v14, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :cond_3a
    move-object v7, v8

    :goto_5
    const v2, 0x7f080794

    .line 121
    invoke-virtual {v12, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 122
    invoke-virtual {v12, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 123
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v4, v3}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v10, 0x2

    new-array v4, v10, [Ljava/lang/Object;

    const/16 v17, 0x0

    aput-object v2, v4, v17

    const/16 v16, 0x1

    aput-object v3, v4, v16

    .line 124
    invoke-static {v6, v4}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 125
    invoke-virtual {v0, v1, v2, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 126
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 127
    :cond_3b
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final K(I)Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->l:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->k:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-static {p1, v2, v3, v0, v1}, Lׅ/u31;->р(ILjava/lang/String;ZZLjava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final P()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Н()Lcom/auris/widget/base/FastLayout;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    instance-of v1, v0, Lׅ/p71;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    check-cast v0, Lׅ/p71;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const-class v1, Lcom/auris/widget/base/ScrollingBehavior;

    .line 17
    .line 18
    const v2, 0x7f0d03b6

    .line 19
    .line 20
    .line 21
    invoke-static {v1, v0, v2}, Lׅ/qq0;->С(Ljava/lang/Class;Landroid/view/View;I)Lׅ/kg;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auris/widget/base/ScrollingBehavior;

    .line 26
    .line 27
    :goto_0
    if-eqz v0, :cond_2

    .line 28
    .line 29
    new-instance v1, Lׅ/Н;

    .line 30
    .line 31
    const/16 v2, 0x13

    .line 32
    .line 33
    invoke-direct {v1, v2, v0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const-wide/16 v2, 0x190

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 41
    .line 42
    .line 43
    :cond_2
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0092

    .line 2
    .line 3
    .line 4
    const p3, 0x7f0d0096

    .line 5
    .line 6
    .line 7
    if-eq p2, p1, :cond_1

    .line 8
    .line 9
    const p1, 0x7f0d008e

    .line 10
    .line 11
    .line 12
    if-eq p2, p1, :cond_1

    .line 13
    .line 14
    if-eq p2, p3, :cond_1

    .line 15
    .line 16
    const p1, 0x7f0d02c8

    .line 17
    .line 18
    .line 19
    if-eq p2, p1, :cond_1

    .line 20
    .line 21
    const p1, 0x7f0d04f1

    .line 22
    .line 23
    .line 24
    if-eq p2, p1, :cond_1

    .line 25
    .line 26
    const p1, 0x7f0d00f1

    .line 27
    .line 28
    .line 29
    if-ne p2, p1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void

    .line 33
    :cond_1
    :goto_0
    if-ne p2, p3, :cond_2

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    :goto_1
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->О(Z)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final p()Landroid/text/SpannableStringBuilder;
    .locals 57

    move-object/from16 v1, p0

    .line 1
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "__NativePluginManager"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/auris/audioplayer/plugin/NativePluginManager;

    .line 2
    iget-object v2, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A:Lׅ/oy;

    invoke-virtual {v2}, Lׅ/oy;->clear()V

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 4
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 5
    new-instance v2, Landroid/text/SpannableStringBuilder;

    invoke-direct {v2}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 6
    iget-object v4, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    const v5, 0x7f0803b6

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v14

    .line 7
    iget-object v5, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v6, 0x7f0d00a0

    invoke-interface {v5, v6}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    move-result v5

    if-eqz v5, :cond_60

    .line 8
    iget-object v5, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v6, 0x7f0d038a

    invoke-interface {v5, v6}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lׅ/p41;

    if-nez v5, :cond_0

    .line 9
    sget-object v5, Lׅ/p41;->О:Lׅ/p41;

    :cond_0
    move-object v10, v5

    .line 10
    iget-object v5, v10, Lׅ/p41;->Н:Lׅ/t01;

    iget-wide v6, v10, Lׅ/p41;->р:J

    iget-boolean v8, v5, Lׅ/t01;->х:Z

    const-string v9, "\n"

    const/4 v11, 0x0

    const/4 v12, 0x0

    if-eqz v8, :cond_2

    .line 11
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v8

    const v13, 0x7f02028c

    invoke-virtual {v1, v8, v13, v12}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    move-result-object v8

    if-eqz v8, :cond_1

    .line 12
    iput-boolean v12, v8, Lׅ/wr;->А:Z

    :cond_1
    const v8, 0x7f080481

    .line 13
    invoke-virtual {v1, v2, v8, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    const v8, 0x7f08099e

    .line 14
    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 15
    invoke-virtual {v2, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 16
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 17
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 18
    :cond_2
    iget-object v8, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v13, 0x7f0d00a2

    invoke-interface {v8, v13}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lׅ/z22;

    const v13, 0x7f0800b7

    .line 19
    invoke-virtual {v4, v13}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v13

    .line 20
    const-string v11, " "

    invoke-static {v11, v13}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v18, v0

    .line 21
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    move-wide/from16 v19, v6

    const v6, 0x7f0d00ae

    invoke-interface {v0, v6}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v0

    .line 22
    iget-object v6, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v7, 0x7f0d00b2

    invoke-interface {v6, v7}, Lcom/auris/widget/StateBus;->getLongState(I)J

    move-result-wide v6

    move-wide/from16 v21, v6

    .line 23
    iget-object v6, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v7, 0x7f0d00bb

    invoke-interface {v6, v7}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v6

    .line 24
    const-string v7, ""

    if-eqz v6, :cond_3

    :goto_0
    move-object/from16 v23, v14

    goto :goto_1

    :cond_3
    move-object v6, v7

    goto :goto_0

    .line 25
    :goto_1
    iget-object v14, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    move-object/from16 v24, v5

    const v5, 0x7f0d00bb

    invoke-interface {v14, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v14

    .line 26
    iget-object v5, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    move/from16 v25, v14

    const v14, 0x7f0d00b6

    invoke-interface {v5, v14}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    move-object v5, v7

    .line 27
    :goto_2
    iget-object v14, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    move-object/from16 v26, v15

    const v15, 0x7f0d0784

    invoke-interface {v14, v15}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v14

    .line 28
    iget-object v15, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    move-object/from16 v27, v7

    const v7, 0x7f0d0796

    invoke-interface {v15, v7}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v7

    .line 29
    iget-object v15, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    move/from16 v28, v7

    const v7, 0x7f0d04ff

    invoke-interface {v15, v7}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v15

    .line 30
    iget-object v7, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    move/from16 v29, v15

    const v15, 0x7f0d04fe

    invoke-interface {v7, v15}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v7

    const-wide/32 v30, 0x4000000

    and-long v30, v21, v30

    const-wide/16 v32, 0x0

    cmp-long v34, v30, v32

    if-eqz v34, :cond_5

    const/16 v30, 0x1

    goto :goto_3

    :cond_5
    const/16 v30, 0x0

    .line 31
    :goto_3
    iget-object v15, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    move/from16 v34, v7

    if-nez v8, :cond_6

    goto :goto_4

    :cond_6
    iget-object v7, v8, Lׅ/z22;->W:Lׅ/ci1;

    move-object/from16 v36, v7

    .line 32
    invoke-interface/range {v36 .. v36}, Lׅ/lf1;->r()I

    move-result v7

    invoke-static {v15, v7}, Lcom/auris/utils/AUtils;->E(Landroid/content/Context;I)I

    move-result v7

    if-nez v7, :cond_7

    :goto_4
    move/from16 v38, v0

    move-object/from16 v37, v15

    goto :goto_7

    :cond_7
    move-object/from16 v37, v15

    .line 33
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v15

    .line 34
    invoke-virtual {v8}, Lׅ/z22;->P()Z

    move-result v38

    if-eqz v38, :cond_9

    move/from16 v38, v0

    const/4 v0, 0x0

    .line 35
    invoke-virtual {v1, v15, v7, v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    const v0, 0x7f0802f3

    const/4 v7, 0x0

    .line 36
    invoke-virtual {v1, v2, v0, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 37
    invoke-interface/range {v36 .. v36}, Lׅ/lf1;->F0()I

    move-result v0

    .line 38
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 39
    invoke-virtual {v1, v2, v0, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 40
    const-string v0, " - "

    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 41
    invoke-virtual {v8}, Lׅ/z22;->Х()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_8
    :goto_5
    const/16 v0, 0xa

    goto :goto_6

    :cond_9
    move/from16 v38, v0

    const/4 v0, 0x0

    .line 42
    invoke-virtual {v8}, Lׅ/z22;->p()Z

    move-result v16

    if-eqz v16, :cond_8

    const/4 v0, 0x0

    .line 43
    invoke-virtual {v1, v15, v7, v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    const v0, 0x7f0807c5

    const/4 v7, 0x0

    .line 44
    invoke-virtual {v1, v2, v0, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 45
    iget-object v0, v8, Lׅ/z22;->у:Ljava/lang/String;

    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_5

    .line 46
    :goto_6
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 47
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 48
    :goto_7
    const-string v0, "no_backstack"

    const-string v15, "open_path"

    if-nez v8, :cond_a

    move-object/from16 v36, v5

    move-object/from16 v40, v6

    goto/16 :goto_15

    .line 49
    :cond_a
    iget v7, v8, Lׅ/z22;->G:I

    move-object/from16 v36, v5

    const/4 v5, -0x1

    if-ne v7, v5, :cond_b

    .line 50
    iget v7, v8, Lׅ/z22;->d:I

    .line 51
    :cond_b
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    .line 52
    sget-object v39, Lׅ/l50;->Р:Lׅ/cc0;

    invoke-virtual/range {v39 .. v39}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v39, v7

    invoke-static/range {v39 .. v39}, Lׅ/cc0;->А(I)Lׅ/l50;

    move-result-object v7

    if-eqz v7, :cond_c

    .line 53
    iget v7, v7, Lׅ/l50;->A:I

    :goto_8
    move-object/from16 v40, v6

    goto :goto_9

    :cond_c
    const/4 v7, 0x0

    goto :goto_8

    .line 54
    :goto_9
    invoke-static/range {v39 .. v39}, Lׅ/cc0;->А(I)Lׅ/l50;

    move-result-object v6

    if-eqz v6, :cond_d

    .line 55
    iget-boolean v6, v6, Lׅ/l50;->X:Z

    goto :goto_a

    :cond_d
    const/4 v6, 0x0

    .line 56
    :goto_a
    invoke-virtual {v1, v5, v7, v6}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    const v5, 0x7f080978

    const/4 v7, 0x0

    .line 57
    invoke-virtual {v1, v2, v5, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 58
    iget-object v5, v8, Lׅ/z22;->F:Ljava/lang/String;

    if-eqz v5, :cond_14

    const/4 v7, 0x0

    const/16 v39, 0x0

    const/16 v41, 0x0

    .line 59
    :goto_b
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v6

    if-ge v7, v6, :cond_13

    if-nez v39, :cond_f

    .line 60
    invoke-virtual {v5, v7}, Ljava/lang/String;->charAt(I)C

    move-result v6

    invoke-static {v6}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v6

    if-eqz v6, :cond_e

    goto :goto_c

    :cond_e
    const/16 v39, 0x0

    goto :goto_d

    :cond_f
    :goto_c
    const/16 v39, 0x1

    :goto_d
    if-nez v41, :cond_11

    .line 61
    invoke-virtual {v5, v7}, Ljava/lang/String;->charAt(I)C

    move-result v6

    invoke-static {v6}, Ljava/lang/Character;->isLowerCase(C)Z

    move-result v6

    if-eqz v6, :cond_10

    goto :goto_e

    :cond_10
    const/16 v41, 0x0

    goto :goto_f

    :cond_11
    :goto_e
    const/16 v41, 0x1

    :goto_f
    if-eqz v39, :cond_12

    if-eqz v41, :cond_12

    :goto_10
    const/4 v7, 0x0

    goto :goto_11

    :cond_12
    add-int/lit8 v7, v7, 0x1

    goto :goto_b

    .line 62
    :cond_13
    invoke-static {v5}, Lcom/auris/utils/TUtils;->В(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    goto :goto_10

    .line 63
    :goto_11
    invoke-virtual {v1, v2, v5, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/16 v5, 0x20

    .line 64
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    goto :goto_12

    :cond_14
    const/16 v5, 0x20

    const/4 v7, 0x0

    :goto_12
    const v6, 0x7f080183

    .line 65
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 66
    iget v5, v8, Lׅ/z22;->v:I

    .line 67
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5, v6}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v2, v5, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/16 v5, 0x20

    .line 68
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 69
    invoke-virtual {v8}, Lׅ/z22;->K()I

    move-result v5

    if-lez v5, :cond_15

    add-int/lit16 v5, v5, 0x1f4

    .line 70
    div-int/lit16 v5, v5, 0x3e8

    :cond_15
    if-lez v5, :cond_17

    .line 71
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v5, 0x7f0802ce

    .line 72
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 73
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v7, 0x0

    invoke-virtual {v1, v2, v5, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_16
    :goto_13
    const/16 v5, 0xa

    goto :goto_14

    :cond_17
    const/4 v7, 0x0

    if-gez v5, :cond_16

    const v5, 0x7f0809a3

    .line 74
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 75
    invoke-virtual {v1, v2, v5, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_13

    .line 76
    :goto_14
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 77
    iget v6, v8, Lׅ/z22;->s:I

    .line 78
    invoke-virtual {v1, v6}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 79
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 80
    iget v6, v8, Lׅ/z22;->u:I

    if-lez v6, :cond_18

    .line 81
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v2, v5, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/16 v5, 0xa

    .line 82
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 83
    :cond_18
    iget-boolean v5, v8, Lׅ/z22;->J:Z

    if-eqz v5, :cond_19

    .line 84
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 85
    const-string v6, "fade"

    invoke-virtual {v5, v15, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v6, 0x1

    .line 86
    invoke-virtual {v5, v0, v6}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const v6, 0x7f080248

    .line 87
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 88
    invoke-virtual {v1, v2, v6, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 89
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 90
    :cond_19
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 91
    :goto_15
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    const v6, 0x7f08018d

    const/4 v7, 0x0

    .line 92
    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 93
    const-string v6, "?"

    if-eqz v8, :cond_1b

    move-object/from16 v39, v11

    .line 94
    iget-object v11, v8, Lׅ/z22;->D:Ljava/lang/String;

    if-eqz v11, :cond_1a

    .line 95
    invoke-virtual {v1, v2, v11, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 96
    iget-object v7, v8, Lׅ/z22;->E:Ljava/lang/String;

    .line 97
    invoke-virtual {v3, v7}, Lcom/auris/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/ah0;

    move-result-object v7

    goto :goto_17

    .line 98
    :cond_1a
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_16

    :cond_1b
    move-object/from16 v39, v11

    .line 99
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :goto_16
    const/4 v7, 0x0

    :goto_17
    if-eqz v7, :cond_1c

    .line 100
    invoke-virtual {v7}, Lׅ/ah0;->А()I

    move-result v11

    goto :goto_18

    :cond_1c
    const/4 v11, 0x0

    :goto_18
    if-eqz v7, :cond_1d

    .line 101
    invoke-virtual {v7}, Lׅ/ah0;->х()Z

    move-result v7

    if-eqz v7, :cond_1d

    const/4 v7, 0x1

    goto :goto_19

    :cond_1d
    const/4 v7, 0x0

    .line 102
    :goto_19
    invoke-virtual {v1, v5, v11, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    .line 103
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 104
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 105
    const-string v5, "\n\n"

    const-wide/32 v41, 0x8000000

    const-string v11, "-"

    const-string v7, " \u2794 "

    if-eqz v8, :cond_25

    move-object/from16 v44, v14

    .line 106
    iget v14, v10, Lׅ/p41;->Х:I

    move-object/from16 v45, v5

    iget v5, v10, Lׅ/p41;->X:I

    move-object/from16 v46, v10

    .line 107
    iget v10, v8, Lׅ/z22;->s:I

    if-eqz v10, :cond_24

    if-eq v10, v14, :cond_24

    move/from16 v47, v10

    .line 108
    invoke-static {v14}, Ljava/lang/Math;->abs(I)I

    move-result v10

    move/from16 v48, v5

    .line 109
    invoke-static/range {v47 .. v47}, Ljava/lang/Math;->abs(I)I

    move-result v5

    move-object/from16 v47, v6

    .line 110
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    move-object/from16 v49, v11

    .line 111
    new-instance v11, Landroid/os/Bundle;

    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    move-object/from16 v50, v13

    .line 112
    const-string v13, "audio_resampler"

    invoke-virtual {v11, v15, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v13, 0x1

    .line 113
    invoke-virtual {v11, v0, v13}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    if-le v10, v5, :cond_1f

    .line 114
    rem-int/2addr v10, v5

    if-nez v10, :cond_1e

    const v5, 0x7f08095f

    goto :goto_1a

    :cond_1e
    const v5, 0x7f080992

    goto :goto_1a

    :cond_1f
    const v5, 0x7f080628

    .line 115
    :goto_1a
    invoke-virtual {v1, v2, v5, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 116
    const-string v5, "com.auris.audioplayer/plugin.resampler3"

    invoke-virtual {v3, v5}, Lcom/auris/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/ah0;

    move-result-object v5

    check-cast v5, Lcom/auris/audioplayer/plugin/resampler3/Resampler3PluginService;

    .line 117
    iget v10, v5, Lcom/auris/audioplayer/plugin/resampler3/Resampler3PluginService;->x:I

    .line 118
    invoke-virtual/range {v18 .. v18}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    const v13, 0x7f0f0068

    invoke-virtual {v11, v13}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v11

    if-ltz v10, :cond_21

    .line 119
    array-length v13, v11

    if-ge v10, v13, :cond_21

    .line 120
    aget-object v10, v11, v10

    if-eqz v10, :cond_20

    :goto_1b
    const/4 v11, 0x0

    goto :goto_1c

    :cond_20
    move-object/from16 v10, v27

    goto :goto_1b

    :goto_1c
    invoke-virtual {v1, v2, v10, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 121
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 122
    iget v10, v5, Lcom/auris/audioplayer/plugin/resampler3/Resampler3PluginService;->K:I

    const v13, 0x7f080181

    .line 123
    invoke-virtual {v4, v13}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v13

    const/16 v35, 0xa

    .line 124
    div-int/lit8 v10, v10, 0xa

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v10, v13}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v1, v2, v10, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 125
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 126
    invoke-virtual {v5}, Lcom/auris/audioplayer/plugin/resampler3/Resampler3PluginService;->А()I

    move-result v5

    const/4 v10, 0x0

    invoke-virtual {v1, v6, v5, v10}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    goto :goto_1d

    :cond_21
    const/4 v5, 0x0

    .line 127
    invoke-virtual {v1, v6, v5, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    .line 128
    :goto_1d
    iget v5, v8, Lׅ/z22;->s:I

    .line 129
    invoke-virtual {v1, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v5

    const/4 v11, 0x0

    invoke-virtual {v1, v2, v5, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 130
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 131
    invoke-virtual {v1, v14}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v2, v5, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 132
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 133
    iget v5, v8, Lׅ/z22;->u:I

    if-lez v5, :cond_22

    .line 134
    invoke-static/range {v48 .. v48}, Lׅ/cy0;->р(I)I

    move-result v6

    if-eq v5, v6, :cond_22

    .line 135
    invoke-virtual {v1, v2, v12, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V

    .line 136
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v13, v47

    move/from16 v6, v48

    move-object/from16 v10, v49

    move-object/from16 v5, v50

    .line 137
    invoke-static {v6, v10, v5, v13}, Lׅ/cy0;->C(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 138
    invoke-virtual {v1, v2, v6, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 139
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_1e

    :cond_22
    move-object/from16 v13, v47

    move-object/from16 v10, v49

    move-object/from16 v5, v50

    .line 140
    :goto_1e
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_23
    move-object/from16 v6, v45

    goto :goto_1f

    :cond_24
    move-object v10, v11

    move-object v5, v13

    move-object v13, v6

    and-long v47, v21, v41

    cmp-long v6, v47, v32

    if-nez v6, :cond_23

    const v6, 0x7f080402

    .line 141
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 142
    invoke-virtual {v2, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v6, v45

    .line 143
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_1f

    :cond_25
    move-object/from16 v44, v6

    move-object v6, v5

    move-object v5, v13

    move-object/from16 v13, v44

    move-object/from16 v46, v10

    move-object v10, v11

    move-object/from16 v44, v14

    :goto_1f
    and-long v41, v21, v41

    cmp-long v11, v41, v32

    if-nez v11, :cond_26

    move-object/from16 v18, v3

    move-object/from16 v42, v8

    move/from16 v41, v11

    move-object/from16 v14, v36

    move-object/from16 v11, v40

    move-object/from16 v40, v7

    move-object/from16 v36, v12

    move/from16 v7, v38

    move-object/from16 v12, v46

    goto/16 :goto_24

    .line 144
    :cond_26
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v14

    move-object/from16 v18, v3

    const v3, 0x7f020226

    move/from16 v41, v11

    const/4 v11, 0x0

    invoke-virtual {v1, v14, v3, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    .line 145
    const-string v3, "audio_output_device_opts#perfect_bit_perfect"

    move-object/from16 v14, v36

    move-object/from16 v11, v40

    move-object/from16 v36, v12

    move-object/from16 v12, v44

    .line 146
    invoke-static {v3, v14, v11, v12}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    move-object/from16 v40, v7

    const v7, 0x7f080470

    .line 147
    invoke-virtual {v1, v2, v7, v3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    if-nez v30, :cond_2a

    if-eqz v8, :cond_29

    .line 148
    iget v3, v8, Lׅ/z22;->s:I

    move/from16 v7, v38

    if-eq v3, v7, :cond_28

    const v3, 0x7f0807de

    .line 149
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 150
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const/16 v3, 0xa

    .line 151
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 152
    invoke-virtual/range {v24 .. v24}, Lׅ/t01;->В()Ljava/lang/String;

    move-result-object v35

    invoke-static/range {v35 .. v35}, Lׅ/l30;->d(Ljava/lang/String;)Lׅ/j30;

    move-result-object v3

    .line 153
    iget-object v3, v3, Lׅ/j30;->d:Lׅ/ti0;

    .line 154
    iget v3, v3, Lׅ/qg0;->А:I

    if-eqz v3, :cond_27

    const v3, 0x7f08005b

    .line 155
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v42, v8

    .line 156
    const-string v8, "audio_output_device_opts#allowed_srs"

    move-object/from16 v44, v12

    move-object/from16 v12, v46

    .line 157
    invoke-static {v8, v12}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Lׅ/p41;)Landroid/os/Bundle;

    move-result-object v8

    .line 158
    invoke-virtual {v1, v2, v3, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/16 v3, 0xa

    .line 159
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    goto :goto_23

    :cond_27
    move-object/from16 v42, v8

    move-object/from16 v44, v12

    goto :goto_22

    :cond_28
    :goto_20
    move-object/from16 v42, v8

    move-object/from16 v44, v12

    move-object/from16 v12, v46

    const v3, 0x7f080402

    goto :goto_21

    :cond_29
    move/from16 v7, v38

    goto :goto_20

    .line 160
    :goto_21
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 161
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 162
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_23

    :cond_2a
    move-object/from16 v42, v8

    move-object/from16 v44, v12

    move/from16 v7, v38

    :goto_22
    move-object/from16 v12, v46

    :goto_23
    const v3, 0x7f0803f1

    .line 163
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 164
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 165
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 166
    :goto_24
    const-string v3, "%)"

    const-string v6, " ("

    const-string v8, "%.2f"

    move-object/from16 v38, v11

    const-string v11, ", Q: "

    move-object/from16 v43, v14

    const-string v14, "profileName"

    move-object/from16 v45, v14

    const-string v14, "device"

    move-object/from16 v46, v14

    const-string v14, "uniqName"

    move-object/from16 v47, v14

    if-eqz v41, :cond_2b

    move-object/from16 v49, v0

    move v11, v7

    move/from16 v27, v28

    move-object/from16 v10, v37

    move-object/from16 v13, v38

    move-object/from16 v14, v43

    move-object/from16 v3, v44

    move-object/from16 v0, v45

    move-object/from16 v6, v46

    move-object/from16 v8, v47

    move-object/from16 v37, v5

    move-object/from16 v38, v26

    goto/16 :goto_33

    .line 167
    :cond_2b
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v14

    move-object/from16 v49, v0

    const v0, 0x7f020273

    move-object/from16 v50, v15

    const/4 v15, 0x0

    invoke-virtual {v1, v14, v0, v15}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    const v0, 0x7f0801c3

    const/4 v14, 0x0

    .line 168
    invoke-virtual {v1, v2, v0, v14}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 169
    invoke-virtual {v1, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0, v14}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 170
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const-wide/32 v14, 0x800000

    and-long v14, v21, v14

    cmp-long v0, v14, v32

    if-eqz v0, :cond_2c

    const v0, 0x7f080221

    .line 171
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 172
    const-string v14, "audio_output_device_opts#follow_sr"

    invoke-static {v14, v12}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Lׅ/p41;)Landroid/os/Bundle;

    move-result-object v14

    invoke-virtual {v1, v2, v0, v14}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 173
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 174
    :cond_2c
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v0

    const/4 v14, 0x3

    move/from16 v15, v28

    if-ne v15, v14, :cond_2d

    .line 175
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v28, v7

    const/4 v7, 0x4

    move-object/from16 v51, v3

    move-object/from16 v3, v27

    invoke-static {v7, v10, v3, v13}, Lׅ/cy0;->C(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v7, "/"

    .line 176
    invoke-static {v14, v3, v7}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v7, 0x0

    .line 177
    invoke-virtual {v1, v2, v3, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_25

    :cond_2d
    move-object/from16 v51, v3

    move/from16 v28, v7

    const/4 v7, 0x0

    .line 178
    :goto_25
    invoke-static {v15, v10, v5, v13}, Lׅ/cy0;->C(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 179
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v3

    const-string v7, "audio_output_device_opts#pipeline64"

    invoke-static {v7, v12}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Lׅ/p41;)Landroid/os/Bundle;

    move-result-object v7

    .line 180
    new-instance v10, Lׅ/m02;

    invoke-direct {v10, v7}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    const/16 v7, 0x21

    .line 181
    invoke-virtual {v2, v10, v0, v3, v7}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    const/16 v3, 0xa

    .line 182
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    const v0, 0x7f0801e6

    .line 183
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 184
    invoke-virtual {v1, v2, v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 185
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    sget-object v3, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    if-eq v0, v3, :cond_37

    const v3, 0x7f0d047b

    .line 186
    invoke-interface {v0, v3}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    move-result v0

    if-eqz v0, :cond_2e

    const v3, 0x7f080458

    goto :goto_26

    :cond_2e
    const v3, 0x7f080258

    .line 187
    :goto_26
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    const v7, 0x7f080538

    .line 188
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    .line 189
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v7

    const-string v10, ": "

    invoke-virtual {v7, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-eqz v0, :cond_2f

    const v7, 0x7f010989

    goto :goto_27

    :cond_2f
    const v7, 0x7f010988

    :goto_27
    const v10, 0x1010036

    .line 190
    filled-new-array {v10, v7}, [I

    move-result-object v7

    move-object/from16 v10, v37

    invoke-virtual {v10, v7}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v7

    const/high16 v13, -0x1000000

    const/4 v14, 0x0

    .line 191
    invoke-virtual {v7, v14, v13}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v13

    const/4 v14, 0x1

    .line 192
    invoke-virtual {v7, v14}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v27

    .line 193
    invoke-virtual {v7}, Landroid/content/res/TypedArray;->recycle()V

    if-nez v27, :cond_30

    move/from16 v27, v0

    move-object/from16 v37, v5

    move-object/from16 v0, v39

    goto :goto_28

    .line 194
    :cond_30
    invoke-virtual/range {v27 .. v27}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v7

    .line 195
    invoke-virtual {v7, v13}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 196
    new-instance v13, Landroid/text/style/ImageSpan;

    invoke-direct {v13, v7}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 197
    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v14

    move/from16 v27, v0

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v0

    move-object/from16 v37, v5

    const/4 v5, 0x0

    invoke-virtual {v7, v5, v5, v14, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    move-object/from16 v0, v39

    const/4 v7, 0x0

    .line 198
    invoke-static {v2, v0, v13, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 199
    :goto_28
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v5, "audio_equ#equ_type"

    invoke-static {v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v5

    invoke-virtual {v1, v2, v3, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 200
    iget-object v3, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v5, 0x7f0d0128

    invoke-interface {v3, v5}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v3

    if-nez v27, :cond_31

    .line 201
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_29

    .line 202
    :cond_31
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :goto_29
    if-eqz v3, :cond_34

    const/16 v5, 0xa

    .line 203
    invoke-virtual {v3, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v7

    if-lez v7, :cond_33

    const/4 v5, 0x0

    .line 204
    invoke-virtual {v3, v5, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v13

    if-eqz v27, :cond_32

    const/4 v5, 0x0

    goto :goto_2a

    :cond_32
    const-string v5, "peq_equ_bands"

    invoke-static {v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v5

    :goto_2a
    invoke-virtual {v1, v2, v13, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 205
    invoke-virtual {v3, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    const/4 v7, 0x0

    invoke-virtual {v1, v2, v3, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_2b

    :cond_33
    const/4 v7, 0x0

    .line 206
    invoke-virtual {v1, v2, v3, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 207
    :goto_2b
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_34
    const v3, 0x7f080970

    .line 208
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 209
    invoke-virtual {v1, v2, v3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 210
    iget-object v3, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v5, 0x7f0d0484

    invoke-interface {v3, v5}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Lcom/auris/dsp/data/Band;

    if-eqz v3, :cond_35

    .line 211
    array-length v5, v3

    const/4 v7, 0x2

    if-lt v5, v7, :cond_35

    const/16 v17, 0x0

    aget-object v5, v3, v17

    .line 212
    iget-boolean v5, v5, Lcom/auris/dsp/data/Band;->y:Z

    if-eqz v5, :cond_35

    .line 213
    new-instance v5, Ljava/util/Formatter;

    new-instance v13, Ljava/lang/StringBuilder;

    const/16 v14, 0x80

    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-direct {v5, v13}, Ljava/util/Formatter;-><init>(Ljava/lang/Appendable;)V

    .line 214
    :try_start_0
    aget-object v13, v3, v17

    const v14, 0x7f0800ae

    .line 215
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v14

    .line 216
    const-string v27, "peq_equ_tone#_bassFreq"

    invoke-static/range {v27 .. v27}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v1, v2, v14, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 217
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 218
    sget-object v7, Lcom/auris/dsp/data/Band;->H:Lׅ/nr;

    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v14

    move-object/from16 v27, v3

    invoke-virtual {v13}, Lcom/auris/dsp/data/Band;->B()I

    move-result v3

    move-object/from16 v39, v0

    int-to-double v0, v3

    invoke-virtual {v7, v14, v0, v1}, Lׅ/nr;->H(Landroid/content/res/Resources;D)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 219
    invoke-virtual {v2, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v0

    invoke-virtual {v13}, Lcom/auris/dsp/data/Band;->А()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const/4 v14, 0x1

    new-array v3, v14, [Ljava/lang/Object;

    const/16 v17, 0x0

    aput-object v1, v3, v17

    invoke-virtual {v5, v8, v3}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 220
    invoke-virtual {v5}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    move-result-object v0

    check-cast v0, Ljava/lang/StringBuilder;

    const/4 v14, 0x0

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 221
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 222
    iget v0, v13, Lcom/auris/dsp/data/Band;->X:F

    .line 223
    invoke-static {v0}, Lcom/auris/utils/Utils;->А(F)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v0, v51

    .line 224
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 225
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const/16 v31, 0x1

    .line 226
    aget-object v1, v27, v31

    const v3, 0x7f08097c

    .line 227
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 228
    const-string v13, "peq_equ_tone#_trebleFreq"

    invoke-static {v13}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v13

    move-object/from16 v14, p0

    invoke-virtual {v14, v2, v3, v13}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    move-object/from16 v3, v39

    .line 229
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 230
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    move/from16 v27, v15

    invoke-virtual {v1}, Lcom/auris/dsp/data/Band;->B()I

    move-result v15

    int-to-double v14, v15

    invoke-virtual {v7, v13, v14, v15}, Lׅ/nr;->H(Landroid/content/res/Resources;D)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 231
    invoke-virtual {v2, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v7

    invoke-virtual {v1}, Lcom/auris/dsp/data/Band;->А()F

    move-result v11

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    const/4 v14, 0x1

    new-array v13, v14, [Ljava/lang/Object;

    const/16 v17, 0x0

    aput-object v11, v13, v17

    invoke-virtual {v5, v8, v13}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    move-result-object v8

    invoke-virtual {v8}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 232
    invoke-virtual {v5}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    move-result-object v7

    check-cast v7, Ljava/lang/StringBuilder;

    const/4 v14, 0x0

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 233
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 234
    iget v1, v1, Lcom/auris/dsp/data/Band;->X:F

    .line 235
    invoke-static {v1}, Lcom/auris/utils/Utils;->А(F)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 236
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 237
    invoke-virtual {v5}, Ljava/util/Formatter;->close()V

    goto :goto_2d

    :catchall_0
    move-exception v0

    move-object v1, v0

    .line 238
    :try_start_1
    invoke-virtual {v5}, Ljava/util/Formatter;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2c

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2c
    throw v1

    :cond_35
    move-object v3, v0

    move/from16 v27, v15

    const v0, 0x7f080974

    .line 239
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 240
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 241
    :goto_2d
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v1, p0

    .line 242
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v5, 0x7f0d0118

    invoke-interface {v0, v5}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v0

    .line 243
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_38

    const v5, 0x7f0807b1

    .line 244
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 245
    invoke-virtual {v1, v2, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    const/4 v7, 0x0

    .line 246
    invoke-virtual {v1, v2, v0, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 247
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v5, 0x7f0d0429

    invoke-interface {v0, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v0

    const/16 v6, 0xff

    if-eq v0, v6, :cond_36

    .line 248
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 249
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    invoke-interface {v0, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v0

    invoke-static {v10, v0}, Lׅ/i21;->у(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    .line 250
    iget v5, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->O:I

    invoke-static {v10, v5}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    move-result-object v6

    const/4 v7, 0x0

    invoke-static {v2, v0, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 251
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v6, 0x7f0d042a

    invoke-interface {v0, v6}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v0

    .line 252
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_36

    .line 253
    invoke-static {v10, v5}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v2, v3, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 254
    invoke-static {v10, v5}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2, v0, v3, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 255
    :cond_36
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_2e

    :cond_37
    move/from16 v27, v15

    move-object/from16 v10, v37

    move-object/from16 v37, v5

    :cond_38
    :goto_2e
    const v0, 0x7f080508

    .line 256
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 257
    invoke-virtual {v1, v2, v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    move-object/from16 v0, v26

    const/4 v5, 0x0

    .line 258
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 259
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f0f0036

    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v3

    .line 260
    sget-object v5, Lׅ/b40;->Р:Lׅ/av1;

    .line 261
    iget v5, v5, Lׅ/qg0;->А:I

    if-ltz v5, :cond_39

    .line 262
    array-length v6, v3

    if-ge v5, v6, :cond_39

    .line 263
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 264
    const-string v7, "fade#crossfade_auto_advance"

    move-object/from16 v15, v50

    invoke-virtual {v6, v15, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v7, v49

    const/4 v14, 0x1

    .line 265
    invoke-virtual {v6, v7, v14}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 266
    aget-object v3, v3, v5

    invoke-virtual {v1, v2, v3, v6}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_2f

    :cond_39
    move-object/from16 v7, v49

    move-object/from16 v15, v50

    .line 267
    :goto_2f
    const-string v3, " / "

    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const/4 v5, 0x0

    .line 268
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 269
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f0f0043

    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v3

    .line 270
    sget-object v5, Lׅ/b40;->р:Lׅ/av1;

    .line 271
    iget v5, v5, Lׅ/qg0;->А:I

    if-ltz v5, :cond_3a

    .line 272
    array-length v6, v3

    if-ge v5, v6, :cond_3a

    .line 273
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 274
    const-string v8, "fade#fade_manual_advance"

    invoke-virtual {v6, v15, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v14, 0x1

    .line 275
    invoke-virtual {v6, v7, v14}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 276
    aget-object v3, v3, v5

    invoke-virtual {v1, v2, v3, v6}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 277
    :cond_3a
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 278
    iget-object v3, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v5, 0x7f0d00af

    invoke-interface {v3, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v3

    const v5, 0x7f0800c7

    .line 279
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 280
    invoke-virtual {v1, v2, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 281
    iget-object v5, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v6, 0x7f0d00b0

    invoke-interface {v5, v6}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v5

    .line 282
    iget-object v6, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v8, 0x7f0d00b1

    invoke-interface {v6, v8}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v6

    int-to-float v8, v5

    move/from16 v11, v28

    int-to-float v13, v11

    div-float/2addr v8, v13

    const/high16 v13, 0x447a0000    # 1000.0f

    mul-float v8, v8, v13

    const/high16 v13, 0x3f000000    # 0.5f

    add-float/2addr v8, v13

    float-to-int v8, v8

    const/4 v14, 0x0

    .line 283
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 284
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "x ("

    .line 285
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v6, 0x7f080186

    .line 286
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v13

    .line 287
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v8, v13}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, ", "

    .line 288
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v8, 0x7f080182

    .line 289
    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 290
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5, v8}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ")"

    .line 291
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    invoke-static/range {v43 .. v43}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3b

    invoke-static/range {v38 .. v38}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3b

    .line 293
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 294
    const-string v8, "audio_output_device_opts#buffer_size"

    invoke-virtual {v5, v15, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v14, 0x1

    .line 295
    invoke-virtual {v5, v7, v14}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    move-object/from16 v14, v43

    move-object/from16 v8, v47

    .line 296
    invoke-virtual {v5, v8, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v13, v38

    move-object/from16 v6, v46

    .line 297
    invoke-virtual {v5, v6, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v38, v0

    move/from16 v28, v3

    move-object/from16 v3, v44

    move-object/from16 v0, v45

    .line 298
    invoke-virtual {v5, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_30
    move-object/from16 v49, v7

    goto :goto_31

    :cond_3b
    move/from16 v28, v3

    move-object/from16 v13, v38

    move-object/from16 v14, v43

    move-object/from16 v3, v44

    move-object/from16 v6, v46

    move-object/from16 v8, v47

    move-object/from16 v38, v0

    move-object/from16 v0, v45

    const/4 v5, 0x0

    goto :goto_30

    .line 299
    :goto_31
    invoke-virtual/range {v38 .. v38}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v1, v2, v7, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/16 v5, 0xa

    .line 300
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    const v7, 0x7f0802e1

    .line 301
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    .line 302
    invoke-virtual {v1, v2, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    if-lez v28, :cond_3c

    const v7, 0x7f080186

    .line 303
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    .line 304
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5, v7}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v7, 0x0

    invoke-virtual {v1, v2, v5, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_32

    .line 305
    :cond_3c
    const-string v5, "~"

    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 306
    :goto_32
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 307
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :goto_33
    if-eqz v30, :cond_3f

    .line 308
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    .line 309
    const-string v7, "audio_output_device_opts#dsd_remaster"

    invoke-static {v7, v12}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Lׅ/p41;)Landroid/os/Bundle;

    move-result-object v7

    move-object/from16 v50, v15

    const v15, 0x7f0801bc

    invoke-virtual {v1, v2, v15, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    const v7, 0x7f0202d6

    const/4 v15, 0x0

    .line 310
    invoke-virtual {v1, v5, v7, v15}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    packed-switch v27, :pswitch_data_0

    packed-switch v34, :pswitch_data_1

    goto :goto_34

    :pswitch_0
    const/4 v5, 0x1

    goto :goto_35

    :goto_34
    :pswitch_1
    const/4 v5, 0x0

    :goto_35
    if-eqz v5, :cond_3d

    move/from16 v15, v27

    .line 311
    invoke-static {v10, v15}, Lׅ/uh;->E(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v7

    const/4 v15, 0x0

    .line 312
    invoke-virtual {v1, v2, v7, v15}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    move-object/from16 v7, v40

    .line 313
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move/from16 v26, v5

    move/from16 v5, v34

    .line 314
    invoke-static {v10, v5}, Lׅ/uh;->E(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    .line 315
    invoke-virtual {v1, v2, v5, v15}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 316
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 317
    invoke-virtual {v1, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v2, v5, v15}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 318
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :goto_36
    move/from16 v15, v29

    goto :goto_37

    :cond_3d
    move/from16 v26, v5

    move-object/from16 v7, v40

    goto :goto_36

    .line 319
    :goto_37
    invoke-virtual {v1, v15}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v5

    const-string v11, "audio_output_device_opts#dsd_remaster_sample_rate"

    .line 320
    invoke-static {v11, v14, v13, v3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v11

    .line 321
    invoke-virtual {v1, v2, v5, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 322
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-nez v26, :cond_3e

    const v5, 0x7f080401

    .line 323
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 324
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 325
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 326
    :cond_3e
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_38

    :cond_3f
    move-object/from16 v50, v15

    move/from16 v15, v29

    move-object/from16 v7, v40

    .line 327
    :goto_38
    iget-object v5, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v11, 0x7f0d079c

    invoke-interface {v5, v11}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v11

    .line 328
    invoke-static {v14}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_40

    invoke-static {v13}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_40

    .line 329
    const-string v5, "audio_output_device_opts"

    invoke-static {v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v5

    .line 330
    invoke-virtual {v5, v8, v14}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 331
    invoke-virtual {v5, v6, v13}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 332
    invoke-virtual {v5, v0, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object v0, v5

    goto :goto_39

    :cond_40
    const/4 v0, 0x0

    .line 333
    :goto_39
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    .line 334
    iget-object v6, v12, Lׅ/p41;->Р:Lׅ/g92;

    const-wide/32 v26, 0x40000

    and-long v26, v19, v26

    cmp-long v8, v26, v32

    if-eqz v8, :cond_41

    .line 335
    const-string v8, "audio_output_device_opts#volume_type"

    invoke-static {v8, v12}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Lׅ/p41;)Landroid/os/Bundle;

    move-result-object v8

    :goto_3a
    move-object/from16 v40, v7

    goto :goto_3b

    :cond_41
    const/4 v8, 0x0

    goto :goto_3a

    :goto_3b
    const v7, 0x7f0809b3

    .line 336
    invoke-virtual {v1, v2, v7, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    const v7, 0x7f020190

    const/4 v8, 0x0

    .line 337
    invoke-virtual {v1, v5, v7, v8}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    .line 338
    iget v5, v6, Lׅ/g92;->X:I

    .line 339
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    const/4 v7, 0x0

    .line 340
    invoke-virtual {v1, v2, v5, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 341
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 342
    sget-object v5, Lׅ/g92;->p:Lׅ/g92;

    if-ne v6, v5, :cond_42

    .line 343
    iget-object v5, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v6, 0x7f0d012a

    invoke-interface {v5, v6}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v5

    if-lez v5, :cond_42

    .line 344
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 345
    const-string v7, "audio_tweaks"

    move-object/from16 v8, v50

    invoke-virtual {v6, v8, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move/from16 v26, v5

    move-object/from16 v7, v49

    const/4 v5, 0x1

    .line 346
    invoke-virtual {v6, v7, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const/16 v31, 0x1

    const v5, 0x7f080766

    .line 347
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    add-int/lit8 v26, v26, -0x1

    .line 348
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v7, v5}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 349
    invoke-virtual {v1, v2, v5, v6}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 350
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_3c

    :cond_42
    move-object/from16 v8, v50

    :goto_3c
    if-nez v41, :cond_4a

    move-object/from16 v5, v38

    const/4 v6, 0x0

    .line 351
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 352
    const-string v7, "audio_dvc#dvc_enabled"

    invoke-static {v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    const-wide/16 v26, 0x80

    and-long v26, v21, v26

    const-wide/16 v28, 0x10

    cmp-long v17, v26, v32

    if-eqz v17, :cond_43

    .line 353
    const-string v6, "Float32 DVC"

    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_3d

    :cond_43
    and-long v26, v21, v28

    cmp-long v6, v26, v32

    if-eqz v6, :cond_44

    .line 354
    const-string v6, "DVC"

    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 355
    iget-object v6, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v7, 0x7f0d058e

    invoke-interface {v6, v7}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    move-result v6

    if-eqz v6, :cond_47

    .line 356
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const v6, 0x7f080502

    .line 357
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 358
    const-string v7, "audio_dvc#compensate_dvc_vol"

    invoke-static {v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_3d

    :cond_44
    move-object/from16 v6, v24

    .line 359
    iget v6, v6, Lׅ/t01;->y:I

    const/16 v31, 0x1

    and-int/lit8 v6, v6, 0x1

    if-eqz v6, :cond_45

    const v6, 0x7f0805b7

    .line 360
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 361
    const-string v7, "audio_dvc#no_dvc_bt_absvol"

    invoke-static {v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_3d

    .line 362
    :cond_45
    sget-object v6, Lׅ/b40;->Н:Lׅ/xu1;

    .line 363
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    if-eqz v6, :cond_46

    .line 364
    const-string v6, "audio_output_device_opts#no_dvc"

    invoke-static {v6, v14, v13, v3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    :cond_46
    const v6, 0x7f0805d7

    .line 365
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 366
    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 367
    :cond_47
    :goto_3d
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const-wide/16 v6, 0x20

    and-long v6, v21, v6

    const/high16 v24, 0x42c80000    # 100.0f

    move-object/from16 v44, v3

    const v3, 0x7f080184

    cmp-long v26, v6, v32

    if-nez v26, :cond_48

    and-long v6, v21, v28

    cmp-long v26, v6, v32

    if-nez v26, :cond_48

    const v6, 0x7f080554

    .line 368
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 369
    invoke-virtual {v1, v2, v6}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 370
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 371
    sget-object v7, Lׅ/b40;->c:Lׅ/av1;

    .line 372
    iget v7, v7, Lׅ/qg0;->А:I

    int-to-float v7, v7

    div-float v7, v7, v24

    .line 373
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-static {v7, v6}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "audio_dvc#no_dvc_gain_mb"

    .line 374
    invoke-static {v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    .line 375
    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 376
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_48
    const v6, 0x7f0804a9

    .line 377
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 378
    invoke-virtual {v1, v2, v6}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 379
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 380
    iget-object v7, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    const v3, 0x7f0d0426

    invoke-interface {v7, v3}, Lcom/auris/widget/StateBus;->getFloatState(I)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {v3, v6}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v7, 0x0

    invoke-virtual {v1, v2, v3, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 381
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 382
    sget-object v3, Lׅ/b40;->s:Lׅ/av1;

    .line 383
    iget v3, v3, Lׅ/qg0;->А:I

    if-eqz v3, :cond_4b

    const v3, 0x7f080643

    .line 384
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 385
    invoke-virtual {v1, v2, v3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    if-eqz v42, :cond_49

    move-object/from16 v3, v42

    .line 386
    iget v3, v3, Lׅ/z22;->M:I

    if-eqz v3, :cond_49

    const v3, 0x7f080184

    .line 387
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 388
    sget-object v4, Lׅ/b40;->r:Lׅ/av1;

    .line 389
    iget v4, v4, Lׅ/qg0;->А:I

    int-to-float v4, v4

    div-float v4, v4, v24

    .line 390
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v4, v3}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "rg#rg_preamp_mb"

    .line 391
    invoke-static {v4}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v4

    .line 392
    invoke-virtual {v1, v2, v3, v4}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_3e

    :cond_49
    const v3, 0x7f080184

    .line 393
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 394
    sget-object v4, Lׅ/b40;->q:Lׅ/av1;

    .line 395
    iget v4, v4, Lׅ/qg0;->А:I

    int-to-float v4, v4

    div-float v4, v4, v24

    .line 396
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v4, v3}, Lcom/auris/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "rg#rg_default_mb"

    .line 397
    invoke-static {v4}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v4

    .line 398
    invoke-virtual {v1, v2, v3, v4}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 399
    :goto_3e
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_3f

    :cond_4a
    move-object/from16 v44, v3

    move-object/from16 v5, v38

    :cond_4b
    :goto_3f
    const-wide/16 v3, 0x800

    and-long v3, v21, v3

    cmp-long v6, v3, v32

    if-eqz v6, :cond_4c

    .line 400
    const-string v3, "Volume Provider"

    const/4 v7, 0x0

    invoke-virtual {v1, v2, v3, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 401
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_40

    :cond_4c
    const/4 v7, 0x0

    .line 402
    :goto_40
    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v52, v5

    move-object/from16 v55, v8

    move-object/from16 v56, v9

    move-object v5, v13

    move-object v4, v14

    move/from16 v29, v15

    move-object/from16 v3, v18

    move-wide/from16 v7, v21

    move-object/from16 v14, v23

    move/from16 v9, v30

    move-object/from16 v13, v36

    move-object/from16 v53, v40

    move-object/from16 v6, v44

    move-object/from16 v54, v49

    move-object v15, v10

    move-object v10, v12

    move-object/from16 v12, v37

    .line 403
    invoke-virtual/range {v1 .. v14}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H(Landroid/text/SpannableStringBuilder;Lcom/auris/audioplayer/plugin/NativePluginManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLׅ/p41;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object v14, v4

    .line 404
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v3

    const v4, 0x7f080428

    .line 405
    invoke-virtual {v1, v2, v4, v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 406
    invoke-static/range {v25 .. v25}, Lׅ/su0;->Н(I)Z

    move-result v0

    if-eqz v0, :cond_4d

    move/from16 v0, v25

    .line 407
    invoke-static {v15, v0}, Lׅ/i21;->у(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v6

    goto :goto_41

    :cond_4d
    move-object v6, v5

    .line 408
    :goto_41
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v4, 0x7f0d00bd

    invoke-interface {v0, v4}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v0

    .line 409
    iget-object v4, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v7, 0x7f0d00bb

    invoke-interface {v4, v7}, Lcom/auris/widget/StateBus;->getIntState(I)I

    move-result v4

    .line 410
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_50

    const/4 v7, 0x2

    if-eq v4, v7, :cond_4f

    if-nez v4, :cond_4e

    goto :goto_42

    :cond_4e
    const/4 v14, 0x1

    goto :goto_43

    .line 411
    :cond_4f
    :goto_42
    invoke-static {v14}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_4e

    invoke-static {v5}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_4e

    .line 412
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    move-object/from16 v7, v54

    const/4 v14, 0x1

    .line 413
    invoke-virtual {v5, v7, v14}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 414
    const-string v6, "headset"

    move-object/from16 v8, v55

    invoke-virtual {v5, v8, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_44

    :goto_43
    const/4 v5, 0x0

    .line 415
    :goto_44
    invoke-virtual {v1, v2, v0, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    :goto_45
    move-object/from16 v0, v56

    goto :goto_46

    :cond_50
    const/4 v7, 0x0

    const/4 v14, 0x1

    .line 416
    invoke-virtual {v1, v2, v6, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_45

    .line 417
    :goto_46
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 418
    iget-object v5, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    const v6, 0x7f0d02d9

    invoke-interface {v5, v6}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lׅ/q01;

    if-eqz v5, :cond_51

    .line 419
    iget v12, v5, Lׅ/q01;->Х:I

    goto :goto_47

    :cond_51
    const/4 v12, 0x0

    :goto_47
    move/from16 v6, v29

    if-eqz v29, :cond_53

    if-ne v6, v11, :cond_52

    if-eq v6, v12, :cond_53

    :cond_52
    const/4 v7, 0x1

    goto :goto_48

    :cond_53
    const/4 v7, 0x0

    :goto_48
    const-wide/high16 v8, 0x2000000000000000L

    and-long v8, v19, v8

    cmp-long v10, v8, v32

    if-eqz v10, :cond_54

    const/4 v8, 0x1

    goto :goto_49

    :cond_54
    const/4 v8, 0x0

    .line 420
    :goto_49
    iget-object v9, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    move-object/from16 v10, v52

    invoke-static {v10, v9, v7, v13, v8}, Lׅ/uh;->r(Ljava/lang/StringBuilder;Lcom/auris/widget/StateBus;ZLjava/lang/String;Z)Z

    move-result v9

    if-eqz v9, :cond_55

    const/4 v7, 0x1

    :cond_55
    if-eqz v7, :cond_5d

    if-eq v11, v6, :cond_56

    if-nez v6, :cond_57

    :cond_56
    if-eqz v12, :cond_58

    if-eq v11, v12, :cond_58

    .line 421
    :cond_57
    invoke-virtual {v1, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v7

    const/4 v11, 0x0

    invoke-virtual {v1, v2, v7, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    move-object/from16 v7, v53

    .line 422
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-eqz v8, :cond_59

    .line 423
    const-string v8, "Android"

    invoke-virtual {v2, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 424
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_4a

    :cond_58
    move-object/from16 v7, v53

    :cond_59
    :goto_4a
    if-eqz v6, :cond_5a

    .line 425
    invoke-virtual {v1, v6}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v8

    const/4 v11, 0x0

    invoke-virtual {v1, v2, v8, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_4b

    :cond_5a
    const/4 v11, 0x0

    :goto_4b
    if-eqz v12, :cond_5c

    if-eq v6, v12, :cond_5c

    if-eqz v6, :cond_5b

    .line 426
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 427
    :cond_5b
    invoke-virtual {v1, v12}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v2, v6, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 428
    :cond_5c
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 429
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v2, v6, v11}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 430
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_5d
    if-eqz v5, :cond_5f

    .line 431
    iget-object v0, v5, Lׅ/q01;->А:Ljava/lang/String;

    iget-object v5, v5, Lׅ/q01;->A:Ljava/lang/String;

    invoke-static {v5}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_5f

    .line 432
    invoke-static {v0}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_5e

    .line 433
    invoke-virtual {v1, v2, v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 434
    :cond_5e
    iget v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->О:I

    invoke-static {v15, v0}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    move-result-object v0

    const/4 v7, 0x0

    invoke-static {v2, v5, v0, v7}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    const/16 v5, 0xa

    .line 435
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 436
    :cond_5f
    invoke-static {v4}, Lׅ/i21;->K(I)I

    move-result v0

    const/4 v5, 0x0

    invoke-virtual {v1, v3, v0, v5}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/yr;

    return-object v2

    :cond_60
    const v0, 0x7f08008f

    .line 437
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 438
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x16
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 2
    .line 3
    iget v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->P:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, p2, v0, p3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final В(IIZ)Lׅ/yr;
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const p2, 0x7f02030b

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 18
    .line 19
    const/high16 v1, 0x41c00000    # 24.0f

    .line 20
    .line 21
    mul-float v0, v0, v1

    .line 22
    .line 23
    const/high16 v1, 0x3f000000    # 0.5f

    .line 24
    .line 25
    add-float/2addr v0, v1

    .line 26
    float-to-int v0, v0

    .line 27
    iget-object v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1, p2}, Lׅ/e0;->y(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-nez p2, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    return-object p1

    .line 41
    :cond_1
    if-nez p3, :cond_2

    .line 42
    .line 43
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    :cond_2
    new-instance v1, Lׅ/q50;

    .line 48
    .line 49
    invoke-direct {v1, p2, v0, v0}, Lׅ/q50;-><init>(Landroid/graphics/drawable/Drawable;II)V

    .line 50
    .line 51
    .line 52
    new-instance p2, Lׅ/yr;

    .line 53
    .line 54
    invoke-direct {p2, v1, p1, p3}, Lׅ/yr;-><init>(Lׅ/q50;IZ)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A:Lׅ/oy;

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-object p2
.end method

.method public final К()V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x8

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->о:Lׅ/xr;

    .line 18
    .line 19
    if-eqz v2, :cond_6

    .line 20
    .line 21
    iget-object v3, v2, Lׅ/xr;->B:Lׅ/oy;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_6

    .line 28
    .line 29
    invoke-virtual {v3}, Lׅ/oy;->clear()V

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    iput-boolean v4, v2, Lׅ/xr;->A:Z

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    :goto_0
    iget-object v7, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->A:Lׅ/oy;

    .line 38
    .line 39
    iget v8, v7, Lׅ/oy;->A:I

    .line 40
    .line 41
    if-ge v6, v8, :cond_5

    .line 42
    .line 43
    iget-object v7, v7, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v7, [Lׅ/yr;

    .line 46
    .line 47
    aget-object v7, v7, v6

    .line 48
    .line 49
    iget v8, v7, Lׅ/yr;->A:I

    .line 50
    .line 51
    iget-object v9, v7, Lׅ/wr;->В:Lׅ/q50;

    .line 52
    .line 53
    iget-object v10, v7, Lׅ/wr;->B:Landroid/graphics/Rect;

    .line 54
    .line 55
    invoke-virtual {v0, v8}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-gez v8, :cond_1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v0, v8, v10}, Landroid/text/Layout;->getLineBounds(ILandroid/graphics/Rect;)I

    .line 63
    .line 64
    .line 65
    move-result v11

    .line 66
    invoke-virtual {v0, v8}, Landroid/text/Layout;->getLineAscent(I)I

    .line 67
    .line 68
    .line 69
    move-result v12

    .line 70
    invoke-virtual {v0, v8}, Landroid/text/Layout;->getLineDescent(I)I

    .line 71
    .line 72
    .line 73
    move-result v13

    .line 74
    add-int/2addr v12, v11

    .line 75
    iput v12, v10, Landroid/graphics/Rect;->top:I

    .line 76
    .line 77
    add-int/2addr v11, v13

    .line 78
    iput v11, v10, Landroid/graphics/Rect;->bottom:I

    .line 79
    .line 80
    if-nez v8, :cond_2

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/text/Layout;->getTopPadding()I

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    sub-int/2addr v12, v11

    .line 87
    iput v12, v10, Landroid/graphics/Rect;->top:I

    .line 88
    .line 89
    :cond_2
    invoke-virtual {v0}, Landroid/text/Layout;->getLineCount()I

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    sub-int/2addr v11, v4

    .line 94
    if-ne v8, v11, :cond_3

    .line 95
    .line 96
    iget v8, v10, Landroid/graphics/Rect;->bottom:I

    .line 97
    .line 98
    invoke-virtual {v0}, Landroid/text/Layout;->getBottomPadding()I

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    sub-int/2addr v8, v11

    .line 103
    iput v8, v10, Landroid/graphics/Rect;->bottom:I

    .line 104
    .line 105
    :cond_3
    iget v8, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->m:I

    .line 106
    .line 107
    add-int/2addr v8, v1

    .line 108
    invoke-virtual {v10, v5, v8}, Landroid/graphics/Rect;->offset(II)V

    .line 109
    .line 110
    .line 111
    iget-boolean v8, v7, Lׅ/yr;->х:Z

    .line 112
    .line 113
    invoke-virtual {v9}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v9, v2}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 117
    .line 118
    .line 119
    if-nez v8, :cond_4

    .line 120
    .line 121
    iget-object v8, v2, Lׅ/xr;->X:Landroid/content/res/ColorStateList;

    .line 122
    .line 123
    invoke-virtual {v9, v8}, Lׅ/px;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    invoke-virtual {v3, v7}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iput-boolean v4, v2, Lׅ/xr;->A:Z

    .line 130
    .line 131
    add-int/lit8 v6, v6, 0x1

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_5
    :goto_1
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 135
    .line 136
    .line 137
    iput-boolean v5, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->f:Z

    .line 138
    .line 139
    :cond_6
    :goto_2
    return-void
.end method

.method public final Н()Lcom/auris/widget/base/FastLayout;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lcom/auris/widget/base/FastLayout;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    check-cast v0, Lcom/auris/widget/base/FastLayout;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return-object v0
.end method

.method public final О(Z)V
    .locals 12

    .line 1
    const/16 v0, 0x15e

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x15e

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->B:Lׅ/xd0;

    .line 10
    .line 11
    iget-object v2, v1, Lׅ/xd0;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Lׅ/zp1;

    .line 14
    .line 15
    iget-object v3, v1, Lׅ/xd0;->А:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v3, Landroid/os/Handler;

    .line 18
    .line 19
    iget-wide v4, v1, Lׅ/xd0;->В:J

    .line 20
    .line 21
    const-wide/16 v6, 0x0

    .line 22
    .line 23
    cmp-long v8, v4, v6

    .line 24
    .line 25
    if-nez v8, :cond_1

    .line 26
    .line 27
    move-wide v4, v6

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    iget-wide v8, v1, Lׅ/xd0;->В:J

    .line 34
    .line 35
    sub-long v8, v4, v8

    .line 36
    .line 37
    sub-long v4, v6, v4

    .line 38
    .line 39
    cmp-long v10, v4, v6

    .line 40
    .line 41
    if-gez v10, :cond_2

    .line 42
    .line 43
    move-wide v4, v6

    .line 44
    :cond_2
    int-to-long v10, v0

    .line 45
    sub-long/2addr v10, v8

    .line 46
    cmp-long v0, v10, v6

    .line 47
    .line 48
    if-gez v0, :cond_3

    .line 49
    .line 50
    move-wide v10, v6

    .line 51
    :cond_3
    invoke-static {v4, v5, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    :goto_1
    int-to-long v8, p1

    .line 56
    cmp-long p1, v4, v8

    .line 57
    .line 58
    if-gez p1, :cond_4

    .line 59
    .line 60
    move-wide v4, v8

    .line 61
    :cond_4
    cmp-long p1, v4, v6

    .line 62
    .line 63
    if-gtz p1, :cond_5

    .line 64
    .line 65
    iget-object p1, v1, Lׅ/xd0;->A:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p1, Lׅ/zp1;

    .line 68
    .line 69
    invoke-virtual {v3, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    iput-wide v2, v1, Lׅ/xd0;->В:J

    .line 77
    .line 78
    iget-object p1, v1, Lׅ/xd0;->B:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p1, Lׅ/О;

    .line 81
    .line 82
    invoke-virtual {p1}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_5
    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public final Р()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->r:Lׅ/eq;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->q:Landroid/view/ViewTreeObserver;

    .line 12
    .line 13
    if-ne v1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->р()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_2

    .line 30
    .line 31
    :goto_0
    return-void

    .line 32
    :cond_2
    new-instance v1, Lׅ/eq;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-direct {v1, v2, p0}, Lׅ/eq;-><init>(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->r:Lׅ/eq;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->q:Landroid/view/ViewTreeObserver;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final Х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/text/style/AbsoluteSizeSpan;

    .line 2
    .line 3
    iget v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->j:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    .line 7
    .line 8
    .line 9
    const-string v1, "\n"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {p1, v1, v0, v2}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 16
    .line 17
    iget v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->О:I

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1, p2, v0, v2}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    const/16 p2, 0xa

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final р()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->r:Lׅ/eq;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->q:Landroid/view/ViewTreeObserver;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->q:Landroid/view/ViewTreeObserver;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->r:Lׅ/eq;

    .line 23
    .line 24
    return-void
.end method

.method public final х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 2
    .line 3
    iget v1, p0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->р:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, p2, v0, p3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
