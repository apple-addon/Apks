.class public final Lcom/auris/audioplayer/preference/UberLevelPref;
.super Lcom/auris/audioplayer/preference/RawTextPreference;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic l:I


# instance fields
.field public h:Z

.field public final i:Lׅ/eb0;

.field public final j:Lׅ/zp1;

.field public final k:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    sget-object v0, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->i:Lׅ/eb0;

    .line 8
    .line 9
    new-instance v0, Lׅ/zp1;

    .line 10
    .line 11
    const/16 v1, 0x14

    .line 12
    .line 13
    invoke-direct {v0, v1, p0}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->j:Lׅ/zp1;

    .line 17
    .line 18
    const v0, 0x10100e5

    .line 19
    .line 20
    .line 21
    filled-new-array {v0}, [I

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 p2, 0x0

    .line 30
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    iput-boolean p2, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->k:Z

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static final access$anim2(Lcom/auris/audioplayer/preference/UberLevelPref;Landroid/view/View;Landroid/view/animation/Interpolator;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-virtual {p0, p2}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-wide/16 p1, 0xfa

    .line 30
    .line 31
    invoke-virtual {p0, p1, p2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const/high16 p1, 0x3f800000    # 1.0f

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0, p1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/PrefBase;->y:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auris/audioplayer/preference/PrefBase;->y:Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/auris/audioplayer/preference/PrefBase;->y:Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->j:Lׅ/zp1;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->i:Lׅ/eb0;

    .line 21
    .line 22
    iget-object v1, v1, Lׅ/eb0;->В:Lׅ/x8;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->B()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final X()V
    .locals 11

    .line 1
    new-instance v0, Lׅ/lw1;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lׅ/aj0;->K:Lׅ/aj0;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lׅ/aj0;->d()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const-string v2, "0"

    .line 16
    .line 17
    const-string v3, "x"

    .line 18
    .line 19
    if-lez v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, v3}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lׅ/aj0;->d()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v0, v2}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-static {}, Lׅ/aj0;->d()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-lez v0, :cond_1

    .line 44
    .line 45
    invoke-static {}, Lׅ/aj0;->d()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-static {v0, v3}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    :cond_1
    invoke-static {}, Lׅ/aj0;->d()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    const/16 v1, 0x32

    .line 58
    .line 59
    const/4 v3, 0x1

    .line 60
    const/4 v4, 0x0

    .line 61
    if-lt v0, v1, :cond_2

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v0, 0x0

    .line 66
    :goto_1
    const-string v1, "\n"

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    invoke-static {v1, v2}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    :cond_3
    new-instance v5, Lׅ/lw1;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    const v7, 0x7f080985

    .line 81
    .line 82
    .line 83
    invoke-static {v6, v7, v2}, Lcom/auris/utils/AUtils;->o(Landroid/content/Context;ILjava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-direct {v5, v6}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lׅ/aj0;->d()I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    const/4 v7, 0x2

    .line 95
    const/16 v8, 0x21

    .line 96
    .line 97
    if-lt v6, v7, :cond_4

    .line 98
    .line 99
    invoke-static {}, Lׅ/aj0;->d()I

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    int-to-float v6, v6

    .line 104
    const v7, 0x3dcccccd    # 0.1f

    .line 105
    .line 106
    .line 107
    mul-float v6, v6, v7

    .line 108
    .line 109
    const/high16 v7, 0x3f800000    # 1.0f

    .line 110
    .line 111
    add-float/2addr v6, v7

    .line 112
    invoke-static {v6}, Lkotlin/math/MathKt;->В(F)F

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    add-float/2addr v6, v7

    .line 117
    invoke-static {v5, v2}, Lkotlin/text/StringsKt;->Р(Lׅ/lw1;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    const/4 v9, -0x1

    .line 122
    if-eq v7, v9, :cond_4

    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result v9

    .line 128
    add-int/2addr v9, v7

    .line 129
    invoke-virtual {v5}, Landroid/text/SpannableStringBuilder;->length()I

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    if-gt v9, v10, :cond_4

    .line 134
    .line 135
    new-instance v9, Landroid/text/style/RelativeSizeSpan;

    .line 136
    .line 137
    invoke-direct {v9, v6}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 138
    .line 139
    .line 140
    add-int/2addr v0, v7

    .line 141
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    add-int/2addr v2, v7

    .line 146
    invoke-virtual {v5, v9, v0, v2, v8}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 147
    .line 148
    .line 149
    :cond_4
    new-instance v0, Landroid/text/style/StyleSpan;

    .line 150
    .line 151
    invoke-direct {v0, v3}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v5}, Landroid/text/SpannableStringBuilder;->length()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    invoke-virtual {v5, v0, v4, v2, v8}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 159
    .line 160
    .line 161
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->k:Z

    .line 162
    .line 163
    if-eqz v0, :cond_5

    .line 164
    .line 165
    invoke-virtual {v5, v1}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    const v1, 0x7f08060f

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v5, v0}, Lׅ/lw1;->А(Ljava/lang/CharSequence;)V

    .line 180
    .line 181
    .line 182
    :cond_5
    invoke-virtual {p0, v5}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 183
    .line 184
    .line 185
    return-void
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/fw1;->В(Lׅ/sw;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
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

.method public final onAttachedToHierarchy(Landroid/preference/PreferenceManager;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/preference/PrefBase;->onAttachedToHierarchy(Landroid/preference/PreferenceManager;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->k:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    new-instance p1, Lׅ/bk1;

    .line 9
    .line 10
    const/16 v0, 0x19

    .line 11
    .line 12
    invoke-direct {p1, v0, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final onBindView(Landroid/view/View;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/preference/RawTextPreference;->onBindView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->h:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->h:Z

    .line 10
    .line 11
    check-cast p1, Landroid/view/ViewGroup;

    .line 12
    .line 13
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 14
    .line 15
    const/high16 v1, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 18
    .line 19
    .line 20
    sget-object v1, Lׅ/ua0;->INSTANCE:Lׅ/eb0;

    .line 21
    .line 22
    new-instance v2, Lׅ/m;

    .line 23
    .line 24
    const/16 v3, 0x12

    .line 25
    .line 26
    invoke-direct {v2, p1, v0, p0, v3}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    const-wide/16 v3, 0xfa

    .line 30
    .line 31
    invoke-virtual {v1, v2, v3, v4}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0669

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->h:Z

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->i:Lׅ/eb0;

    .line 10
    .line 11
    iget-object p2, p1, Lׅ/eb0;->В:Lׅ/x8;

    .line 12
    .line 13
    iget-object p3, p0, Lcom/auris/audioplayer/preference/UberLevelPref;->j:Lׅ/zp1;

    .line 14
    .line 15
    invoke-virtual {p2, p3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    const-wide/16 p4, 0x64

    .line 19
    .line 20
    invoke-virtual {p1, p3, p4, p5}, Lׅ/eb0;->B(Ljava/lang/Runnable;J)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->В()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/preference/PrefBase;->y:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const v1, 0x7f0d04a6

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/auris/audioplayer/preference/PrefBase;->y:Lcom/auris/widget/MsgBus;

    .line 26
    .line 27
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/UberLevelPref;->X()V

    .line 31
    .line 32
    .line 33
    return-void
.end method
