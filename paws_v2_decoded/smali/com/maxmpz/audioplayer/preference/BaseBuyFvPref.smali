.class public abstract Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;
.super Lcom/maxmpz/audioplayer/preference/BuyPrefBase;
.source "_"


# instance fields
.field public final D:Landroid/graphics/drawable/Drawable;

.field public final z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Lׅ/kd;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Lׅ/kd;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    const p3, 0x5265c00

    .line 9
    .line 10
    .line 11
    int-to-long v0, p3

    .line 12
    div-long/2addr p1, v0

    .line 13
    long-to-int p2, p1

    .line 14
    const/4 p1, 0x1

    .line 15
    and-int/2addr p2, p1

    .line 16
    const/4 p3, 0x0

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    const/4 p2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p2, 0x0

    .line 22
    :goto_0
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->z:Z

    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->l:Z

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    sget-boolean v0, Lׅ/t30;->В:Z

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    const p2, 0x7f0802a7

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const p2, 0x7f0802ac

    .line 41
    .line 42
    .line 43
    :goto_1
    sget-boolean v1, Lׅ/t30;->В:Z

    .line 44
    .line 45
    invoke-static {v0, p2, v1}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    new-instance p2, Lcom/maxmpz/widget/base/ProgressBar;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const v1, 0x101020f

    .line 59
    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-direct {p2, v0, v2, v1, p3}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2}, Landroid/widget/ProgressBar;->getIndeterminateDrawable()Landroid/graphics/drawable/Drawable;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    if-eqz p2, :cond_3

    .line 70
    .line 71
    invoke-virtual {p2, v2}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 72
    .line 73
    .line 74
    :cond_3
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->D:Landroid/graphics/drawable/Drawable;

    .line 75
    .line 76
    sget-object p2, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 77
    .line 78
    iget p2, p2, Lׅ/zf0;->А:I

    .line 79
    .line 80
    const/16 v0, 0xe5

    .line 81
    .line 82
    if-lt p2, v0, :cond_4

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_4
    const/4 p1, 0x0

    .line 86
    :goto_2
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 87
    .line 88
    return-void
.end method


# virtual methods
.method public abstract K()Z
.end method

.method public X()Z
    .locals 5

    .line 1
    const/16 v0, 0xe5

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    iget-boolean v3, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->v:Z

    .line 6
    .line 7
    if-eqz v3, :cond_1

    .line 8
    .line 9
    sget-object v4, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 10
    .line 11
    iget v4, v4, Lׅ/zf0;->А:I

    .line 12
    .line 13
    if-lt v4, v0, :cond_0

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-eqz v4, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->getHide_pref()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-nez v4, :cond_3

    .line 25
    .line 26
    sget-object v4, Lׅ/p20;->t2:Lׅ/yf0;

    .line 27
    .line 28
    iget v4, v4, Lׅ/zf0;->А:I

    .line 29
    .line 30
    if-gtz v4, :cond_3

    .line 31
    .line 32
    :cond_1
    if-nez v3, :cond_4

    .line 33
    .line 34
    sget-object v3, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 35
    .line 36
    iget v3, v3, Lׅ/zf0;->А:I

    .line 37
    .line 38
    if-lt v3, v0, :cond_2

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    :goto_1
    if-eqz v0, :cond_4

    .line 44
    .line 45
    :cond_3
    return v2

    .line 46
    :cond_4
    return v1
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public getFVBuyButtonLabel(Landroid/content/Context;ZZ)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    const-string v0, "\ud83d\udecd\ufe0f "

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, ""

    .line 7
    .line 8
    :goto_0
    sget-boolean v1, Lׅ/t30;->В:Z

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    const p2, 0x7f080142

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    const p2, 0x7f080143

    .line 17
    .line 18
    .line 19
    :goto_1
    invoke-static {p1, p2, p3}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {v0, p1}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final getFVSummary(Landroid/content/Context;ZZZ)Landroid/text/Spannable;
    .locals 11

    .line 1
    new-instance v0, Lׅ/dw1;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x2

    .line 15
    const/high16 v3, 0x41700000    # 15.0f

    .line 16
    .line 17
    invoke-static {v2, v3, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {v1}, Lkotlin/math/MathKt;->А(F)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    new-instance v2, Lׅ/dw1;

    .line 26
    .line 27
    invoke-direct {v2}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v3, "\u25cf  "

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    const-string v4, ""

    .line 36
    .line 37
    const-string v5, "  "

    .line 38
    .line 39
    const-string v6, " "

    .line 40
    .line 41
    if-eqz p4, :cond_0

    .line 42
    .line 43
    const v7, 0x7f0802ad

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    invoke-static {v6, v7, v5}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object v7, v4

    .line 56
    :goto_0
    invoke-virtual {v2, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    const v7, 0x7f0802b2

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-virtual {v2, v7}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    sget-boolean v7, Lׅ/t30;->В:Z

    .line 70
    .line 71
    invoke-static {v1}, Lׅ/t30;->B(I)Landroid/text/style/LeadingMarginSpan$Standard;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {v0, v2, v7}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const-string v2, "\n"

    .line 79
    .line 80
    const-string v7, "\n\n"

    .line 81
    .line 82
    if-eqz p3, :cond_1

    .line 83
    .line 84
    move-object v8, v7

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    move-object v8, v2

    .line 87
    :goto_1
    invoke-virtual {v0, v8}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    new-instance v8, Lׅ/dw1;

    .line 91
    .line 92
    invoke-direct {v8}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v8, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    if-eqz p4, :cond_2

    .line 99
    .line 100
    const v9, 0x7f0802ae

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    invoke-static {v6, v9, v5}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    goto :goto_2

    .line 112
    :cond_2
    move-object v9, v4

    .line 113
    :goto_2
    invoke-virtual {v8, v9}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    sget-boolean v9, Lׅ/t30;->В:Z

    .line 117
    .line 118
    const v10, 0x7f0802b3

    .line 119
    .line 120
    .line 121
    invoke-static {p1, v10, v9}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    invoke-virtual {v8, v10}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v1}, Lׅ/t30;->B(I)Landroid/text/style/LeadingMarginSpan$Standard;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    invoke-virtual {v0, v8, v10}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    if-nez p2, :cond_5

    .line 136
    .line 137
    if-eqz p3, :cond_3

    .line 138
    .line 139
    move-object v2, v7

    .line 140
    :cond_3
    invoke-virtual {v0, v2}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 141
    .line 142
    .line 143
    new-instance p2, Lׅ/dw1;

    .line 144
    .line 145
    invoke-direct {p2}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 149
    .line 150
    .line 151
    if-eqz p4, :cond_4

    .line 152
    .line 153
    const p3, 0x7f0802af

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    invoke-static {v6, p3, v5}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    :cond_4
    invoke-virtual {p2, v4}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 165
    .line 166
    .line 167
    const p3, 0x7f0802b4

    .line 168
    .line 169
    .line 170
    invoke-static {p1, p3, v9}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {p2, p1}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    invoke-static {v1}, Lׅ/t30;->B(I)Landroid/text/style/LeadingMarginSpan$Standard;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {v0, p2, p1}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_5
    return-object v0
.end method

.method public abstract getHide_pref()Z
.end method

.method public abstract getStoreIconRes()I
.end method

.method public final handleClose()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->setHide_pref(Z)V

    .line 3
    .line 4
    .line 5
    sget-object v0, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    instance-of v1, v0, Lׅ/f71;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    check-cast v0, Lׅ/f71;

    .line 26
    .line 27
    invoke-interface {v0}, Lׅ/f71;->getPrefHost()Lׅ/g71;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :goto_0
    if-eqz v0, :cond_1

    .line 32
    .line 33
    check-cast v0, Lׅ/yq1;

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Lׅ/yq1;->j(Lcom/maxmpz/audioplayer/preference/RawTextPreference;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 2

    .line 1
    const p1, 0x7f0d0669

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_3

    .line 5
    .line 6
    and-int/lit8 p1, p3, 0x4

    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    const/16 p3, 0x64

    .line 15
    .line 16
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->calcThrottleTimeDelayMs(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide p3

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->m:Z

    .line 23
    .line 24
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->i:Landroid/os/Handler;

    .line 25
    .line 26
    iget-object p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->j:Lׅ/Н;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 v0, 0x0

    .line 32
    .line 33
    cmp-long p5, p3, v0

    .line 34
    .line 35
    if-lez p5, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->update()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    const p1, 0x7f0d0542

    .line 46
    .line 47
    .line 48
    if-ne p2, p1, :cond_4

    .line 49
    .line 50
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->h:Lׅ/kd;

    .line 51
    .line 52
    iget p1, p1, Lׅ/kd;->x:I

    .line 53
    .line 54
    if-ne p3, p1, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->handleClose()V

    .line 57
    .line 58
    .line 59
    :cond_4
    return-void
.end method

.method public abstract setHide_pref(Z)V
.end method

.method public final update()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->h:Lׅ/kd;

    .line 4
    .line 5
    iget-boolean v2, v1, Lׅ/kd;->С:Z

    .line 6
    .line 7
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->s:Z

    .line 8
    .line 9
    iget v2, v1, Lׅ/kd;->h:I

    .line 10
    .line 11
    const/4 v3, 0x4

    .line 12
    const/4 v5, 0x1

    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->t:Z

    .line 19
    .line 20
    sget-object v2, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 21
    .line 22
    iget v2, v2, Lׅ/zf0;->А:I

    .line 23
    .line 24
    const/16 v3, 0xe5

    .line 25
    .line 26
    if-lt v2, v3, :cond_1

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v2, 0x0

    .line 31
    :goto_1
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 32
    .line 33
    iget-object v2, v1, Lׅ/kd;->C:Ljava/lang/String;

    .line 34
    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/4 v2, 0x0

    .line 40
    :goto_2
    iput-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->u:Z

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iget-object v3, v1, Lׅ/kd;->C:Ljava/lang/String;

    .line 47
    .line 48
    iget-boolean v6, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->K()Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    iget-object v8, v1, Lׅ/kd;->f:Ljava/util/LinkedHashSet;

    .line 55
    .line 56
    if-eqz v8, :cond_4

    .line 57
    .line 58
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v9

    .line 62
    if-eqz v9, :cond_4

    .line 63
    .line 64
    :cond_3
    const/4 v8, 0x0

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    :cond_5
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    if-eqz v9, :cond_3

    .line 75
    .line 76
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    check-cast v9, Ljava/lang/String;

    .line 81
    .line 82
    iget-object v10, v1, Lׅ/kd;->X:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-eqz v9, :cond_5

    .line 89
    .line 90
    const/4 v8, 0x1

    .line 91
    :goto_3
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    iget v1, v1, Lׅ/kd;->x:I

    .line 96
    .line 97
    const v11, 0x7f08030d

    .line 98
    .line 99
    .line 100
    const v12, 0x7f0808b4

    .line 101
    .line 102
    .line 103
    const/16 v14, 0x9

    .line 104
    .line 105
    const/16 v15, 0x8

    .line 106
    .line 107
    const/4 v13, 0x7

    .line 108
    const/4 v4, 0x2

    .line 109
    const v10, 0x7f0802c4

    .line 110
    .line 111
    .line 112
    if-eq v1, v5, :cond_a

    .line 113
    .line 114
    if-eq v1, v4, :cond_9

    .line 115
    .line 116
    if-eq v1, v13, :cond_8

    .line 117
    .line 118
    if-eq v1, v15, :cond_7

    .line 119
    .line 120
    if-eq v1, v14, :cond_6

    .line 121
    .line 122
    const/4 v1, 0x0

    .line 123
    goto :goto_4

    .line 124
    :cond_6
    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    goto :goto_4

    .line 129
    :cond_7
    invoke-virtual {v9, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    goto :goto_4

    .line 134
    :cond_8
    invoke-virtual {v9, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    goto :goto_4

    .line 139
    :cond_9
    const v1, 0x7f080531

    .line 140
    .line 141
    .line 142
    invoke-virtual {v9, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v9

    .line 146
    move-object v1, v9

    .line 147
    goto :goto_4

    .line 148
    :cond_a
    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    :goto_4
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    sget-object v11, Lׅ/ji0;->P:Lׅ/yf0;

    .line 157
    .line 158
    iget v11, v11, Lׅ/zf0;->А:I

    .line 159
    .line 160
    if-eq v11, v5, :cond_f

    .line 161
    .line 162
    if-eq v11, v4, :cond_e

    .line 163
    .line 164
    if-eq v11, v13, :cond_d

    .line 165
    .line 166
    if-eq v11, v15, :cond_c

    .line 167
    .line 168
    if-eq v11, v14, :cond_b

    .line 169
    .line 170
    const/4 v13, 0x0

    .line 171
    goto :goto_5

    .line 172
    :cond_b
    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v13

    .line 176
    goto :goto_5

    .line 177
    :cond_c
    invoke-virtual {v9, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v13

    .line 181
    goto :goto_5

    .line 182
    :cond_d
    const v4, 0x7f08030d

    .line 183
    .line 184
    .line 185
    invoke-virtual {v9, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v13

    .line 189
    goto :goto_5

    .line 190
    :cond_e
    const v4, 0x7f080531

    .line 191
    .line 192
    .line 193
    invoke-virtual {v9, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v13

    .line 197
    goto :goto_5

    .line 198
    :cond_f
    invoke-virtual {v9, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    :goto_5
    new-instance v4, Lׅ/dw1;

    .line 203
    .line 204
    invoke-direct {v4}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 205
    .line 206
    .line 207
    if-eqz v3, :cond_10

    .line 208
    .line 209
    if-nez v6, :cond_10

    .line 210
    .line 211
    invoke-virtual {v4, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 212
    .line 213
    .line 214
    :cond_10
    const-string v3, "\n"

    .line 215
    .line 216
    if-nez v7, :cond_12

    .line 217
    .line 218
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 219
    .line 220
    .line 221
    move-result v9

    .line 222
    if-lez v9, :cond_11

    .line 223
    .line 224
    invoke-virtual {v4, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 225
    .line 226
    .line 227
    :cond_11
    const v9, 0x7f0804a0

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    invoke-virtual {v4, v9}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 235
    .line 236
    .line 237
    const-string v9, " | "

    .line 238
    .line 239
    invoke-virtual {v4, v9}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    const v9, 0x7f080381

    .line 243
    .line 244
    .line 245
    invoke-virtual {v2, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    invoke-virtual {v4, v9}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 250
    .line 251
    .line 252
    :cond_12
    if-eqz v6, :cond_15

    .line 253
    .line 254
    if-eqz v13, :cond_18

    .line 255
    .line 256
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-nez v1, :cond_13

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_13
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    if-lez v1, :cond_14

    .line 268
    .line 269
    invoke-virtual {v4, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 270
    .line 271
    .line 272
    :cond_14
    invoke-static {v2}, Lׅ/qf0;->Х(Landroid/content/Context;)Lׅ/jz1;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {v4, v13, v1}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    goto :goto_6

    .line 280
    :cond_15
    if-eqz v1, :cond_18

    .line 281
    .line 282
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 283
    .line 284
    .line 285
    move-result v9

    .line 286
    if-nez v9, :cond_16

    .line 287
    .line 288
    goto :goto_6

    .line 289
    :cond_16
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 290
    .line 291
    .line 292
    move-result v9

    .line 293
    if-lez v9, :cond_17

    .line 294
    .line 295
    invoke-virtual {v4, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 296
    .line 297
    .line 298
    :cond_17
    invoke-static {v2}, Lׅ/qf0;->Х(Landroid/content/Context;)Lׅ/jz1;

    .line 299
    .line 300
    .line 301
    move-result-object v9

    .line 302
    invoke-virtual {v4, v1, v9}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    :cond_18
    :goto_6
    const-string v1, "settings/already_purchased"

    .line 306
    .line 307
    const v9, 0x7f080a43

    .line 308
    .line 309
    .line 310
    if-nez v6, :cond_1a

    .line 311
    .line 312
    if-eqz v7, :cond_1a

    .line 313
    .line 314
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 315
    .line 316
    .line 317
    move-result v6

    .line 318
    if-lez v6, :cond_19

    .line 319
    .line 320
    invoke-virtual {v4, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 321
    .line 322
    .line 323
    :cond_19
    const v6, 0x7f080851

    .line 324
    .line 325
    .line 326
    invoke-virtual {v2, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v6

    .line 330
    invoke-virtual {v4, v6}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v4, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v2, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    new-instance v3, Lׅ/k1;

    .line 341
    .line 342
    invoke-direct {v3, v1}, Lׅ/k1;-><init>(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v4, v2, v3}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    goto :goto_7

    .line 349
    :cond_1a
    if-nez v6, :cond_1c

    .line 350
    .line 351
    if-eqz v8, :cond_1c

    .line 352
    .line 353
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 354
    .line 355
    .line 356
    move-result v3

    .line 357
    if-lez v3, :cond_1b

    .line 358
    .line 359
    const-string v3, "\n\n"

    .line 360
    .line 361
    invoke-virtual {v4, v3}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 362
    .line 363
    .line 364
    :cond_1b
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 365
    .line 366
    .line 367
    move-result v3

    .line 368
    const v6, 0x7f0803da

    .line 369
    .line 370
    .line 371
    invoke-virtual {v2, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v6

    .line 375
    invoke-virtual {v4, v6}, Lׅ/dw1;->А(Ljava/lang/CharSequence;)V

    .line 376
    .line 377
    .line 378
    const/16 v6, 0xa

    .line 379
    .line 380
    invoke-virtual {v4, v6}, Lׅ/dw1;->В(C)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    new-instance v6, Lׅ/k1;

    .line 388
    .line 389
    invoke-direct {v6, v1}, Lׅ/k1;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v4, v2, v6}, Lׅ/dw1;->х(Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    new-instance v1, Landroid/text/style/RelativeSizeSpan;

    .line 396
    .line 397
    const v2, 0x3f8ccccd    # 1.1f

    .line 398
    .line 399
    .line 400
    invoke-direct {v1, v2}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {v4}, Landroid/text/SpannableStringBuilder;->length()I

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    const/16 v6, 0x21

    .line 408
    .line 409
    invoke-virtual {v4, v1, v3, v2, v6}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 410
    .line 411
    .line 412
    :cond_1c
    :goto_7
    iput-object v4, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->n:Lׅ/dw1;

    .line 413
    .line 414
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 415
    .line 416
    iget-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->l:Z

    .line 417
    .line 418
    if-eqz v1, :cond_1d

    .line 419
    .line 420
    sget-boolean v1, Lׅ/t30;->В:Z

    .line 421
    .line 422
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    const v3, 0x7f080a30

    .line 427
    .line 428
    .line 429
    sget-boolean v4, Lׅ/t30;->В:Z

    .line 430
    .line 431
    invoke-static {v1, v3, v4}, Lׅ/t30;->В(Landroid/content/Context;IZ)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    goto :goto_b

    .line 436
    :cond_1d
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    if-nez v2, :cond_1f

    .line 441
    .line 442
    iget-boolean v3, v0, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->z:Z

    .line 443
    .line 444
    if-eqz v3, :cond_1e

    .line 445
    .line 446
    goto :goto_9

    .line 447
    :cond_1e
    const/4 v3, 0x0

    .line 448
    :goto_8
    const/4 v4, 0x0

    .line 449
    goto :goto_a

    .line 450
    :cond_1f
    :goto_9
    const/4 v3, 0x1

    .line 451
    goto :goto_8

    .line 452
    :goto_a
    invoke-virtual {v0, v1, v3, v4}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->getFVBuyButtonLabel(Landroid/content/Context;ZZ)Ljava/lang/CharSequence;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    :goto_b
    iput-object v1, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->q:Ljava/lang/CharSequence;

    .line 457
    .line 458
    if-nez v2, :cond_20

    .line 459
    .line 460
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    iget-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 465
    .line 466
    xor-int/2addr v2, v5

    .line 467
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 468
    .line 469
    .line 470
    move-result-object v3

    .line 471
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 472
    .line 473
    .line 474
    move-result-object v3

    .line 475
    const v4, 0x7f060002

    .line 476
    .line 477
    .line 478
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 479
    .line 480
    .line 481
    move-result v3

    .line 482
    invoke-virtual {v0, v1, v2, v2, v3}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->getFVSummary(Landroid/content/Context;ZZZ)Landroid/text/Spannable;

    .line 483
    .line 484
    .line 485
    move-result-object v1

    .line 486
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 487
    .line 488
    .line 489
    :cond_20
    sget-boolean v1, Lׅ/tt0;->p:Z

    .line 490
    .line 491
    xor-int/2addr v1, v5

    .line 492
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->notifyChanged()V

    .line 496
    .line 497
    .line 498
    return-void
.end method

.method public x(Lcom/maxmpz/widget/base/FastLayout;ILandroid/widget/TextView;Landroid/widget/TextView;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Landroid/widget/TextView;)V
    .locals 3

    .line 1
    const/16 p1, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->getDp(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const p4, 0x7f020214

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, p4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const/4 p4, 0x0

    .line 22
    const/4 v0, 0x0

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    const/16 v1, 0x20

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->getDp(I)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->getDp(I)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {p2, v0, v0, v2, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3, p2, p4, p4, p4}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 42
    .line 43
    if-eqz p2, :cond_1

    .line 44
    .line 45
    iget-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->l:Z

    .line 46
    .line 47
    if-nez p2, :cond_1

    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    :cond_1
    invoke-virtual {p5, p1}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 54
    .line 55
    const p2, 0x7f080416

    .line 56
    .line 57
    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    const p3, 0x7f080561

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    const-string p3, " | "

    .line 89
    .line 90
    invoke-static {p1, p3, p2}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    :goto_0
    invoke-virtual {p7, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 98
    .line 99
    if-eqz p1, :cond_4

    .line 100
    .line 101
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const p2, 0x7f02056f

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_3

    .line 113
    .line 114
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 115
    .line 116
    .line 117
    move-result-object p4

    .line 118
    :cond_3
    if-eqz p4, :cond_7

    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    const p2, 0x1010036

    .line 125
    .line 126
    .line 127
    invoke-static {p1, p2}, Lׅ/h0;->о(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p4, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_4
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->s:Z

    .line 136
    .line 137
    if-eqz p1, :cond_5

    .line 138
    .line 139
    iget-object p4, p0, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->D:Landroid/graphics/drawable/Drawable;

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_5
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->getStoreIconRes()I

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 151
    .line 152
    .line 153
    move-result-object p4

    .line 154
    const/16 p1, 0x18

    .line 155
    .line 156
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/BaseBuyFvPref;->getDp(I)I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p4, :cond_7

    .line 161
    .line 162
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    if-gt p2, p1, :cond_6

    .line 167
    .line 168
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 169
    .line 170
    .line 171
    move-result p2

    .line 172
    if-nez p2, :cond_7

    .line 173
    .line 174
    :cond_6
    new-instance p2, Lׅ/f40;

    .line 175
    .line 176
    invoke-direct {p2, p4, p1, p1}, Lׅ/f40;-><init>(Landroid/graphics/drawable/Drawable;II)V

    .line 177
    .line 178
    .line 179
    move-object p4, p2

    .line 180
    :cond_7
    :goto_1
    invoke-virtual {p6, p4, v0}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 181
    .line 182
    .line 183
    iget-object p1, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->h:Lׅ/kd;

    .line 184
    .line 185
    iget p2, p1, Lׅ/kd;->B:I

    .line 186
    .line 187
    iget-object p3, p6, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 188
    .line 189
    iput p2, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->A:I

    .line 190
    .line 191
    const p2, 0xf0d015c

    .line 192
    .line 193
    .line 194
    iput p2, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 195
    .line 196
    iget-object p2, p1, Lׅ/kd;->X:Ljava/lang/String;

    .line 197
    .line 198
    iput-object p2, p3, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 199
    .line 200
    iget-object p2, p5, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 201
    .line 202
    const p3, 0x7f0d0542

    .line 203
    .line 204
    .line 205
    iput p3, p2, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 206
    .line 207
    iget p1, p1, Lׅ/kd;->x:I

    .line 208
    .line 209
    iput p1, p2, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 210
    .line 211
    invoke-virtual {p8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    const-string p2, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayoutParams"

    .line 216
    .line 217
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    check-cast p1, Lׅ/f30;

    .line 221
    .line 222
    iget-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->u:Z

    .line 223
    .line 224
    if-nez p2, :cond_8

    .line 225
    .line 226
    iget-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 227
    .line 228
    if-eqz p2, :cond_8

    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_8
    iget v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 232
    .line 233
    :goto_2
    iput v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 234
    .line 235
    const-string p1, "settings/buy_methods?no_backstack=1"

    .line 236
    .line 237
    iget-object p2, p7, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 238
    .line 239
    iput-object p1, p2, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 240
    .line 241
    return-void
.end method

.method public final y()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->u:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->t:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->s:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public final К()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->К()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final у()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
