.class public final Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;
.super Lcom/auris/audioplayer/preference/RawTextPreference;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic k:I


# instance fields
.field public final h:Landroid/os/Handler;

.field public final i:Lׅ/u70;

.field public final j:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Landroid/os/Handler;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {p2, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->h:Landroid/os/Handler;

    .line 15
    .line 16
    new-instance p2, Lׅ/u70;

    .line 17
    .line 18
    const/16 v1, 0x1b

    .line 19
    .line 20
    invoke-direct {p2, v1, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->i:Lׅ/u70;

    .line 24
    .line 25
    const/16 p2, 0x29

    .line 26
    .line 27
    new-array p2, p2, [I

    .line 28
    .line 29
    fill-array-data p2, :array_0

    .line 30
    .line 31
    .line 32
    const/16 v1, 0x35

    .line 33
    .line 34
    const/16 v2, 0x3f

    .line 35
    .line 36
    const/16 v3, 0x2e

    .line 37
    .line 38
    filled-new-array {v2, v3, v1}, [I

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/4 v3, 0x0

    .line 43
    invoke-virtual {p0, v3}, Landroid/preference/Preference;->setPersistent(Z)V

    .line 44
    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const-string v6, "com.android.vending"

    .line 52
    .line 53
    invoke-virtual {v5, v6}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    iget v6, v6, Landroid/util/DisplayMetrics;->density:F

    .line 66
    .line 67
    const/high16 v7, 0x42000000    # 32.0f

    .line 68
    .line 69
    mul-float v6, v6, v7

    .line 70
    .line 71
    invoke-static {v6}, Lkotlin/math/MathKt;->А(F)I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    new-instance v7, Lׅ/q50;

    .line 76
    .line 77
    invoke-direct {v7, v5, v6, v6}, Lׅ/q50;-><init>(Landroid/graphics/drawable/Drawable;II)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v7}, Lcom/auris/audioplayer/preference/RawTextPreference;->setIcon(Landroid/graphics/drawable/Drawable;)V

    .line 81
    .line 82
    .line 83
    new-instance v5, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 84
    .line 85
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 86
    .line 87
    .line 88
    new-instance v6, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 89
    .line 90
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 91
    .line 92
    .line 93
    const v7, 0x7f0804d8

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    iput-object v7, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 101
    .line 102
    invoke-static {p1}, Lׅ/qq;->х(Landroid/content/Context;)Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    if-eqz v7, :cond_2

    .line 107
    .line 108
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 109
    .line 110
    const/16 v8, 0x1f

    .line 111
    .line 112
    if-lt v7, v8, :cond_0

    .line 113
    .line 114
    const-string v7, "AurAudioUnlocker-build-310"

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :catchall_0
    move-exception p1

    .line 118
    goto :goto_1

    .line 119
    :cond_0
    const/16 v8, 0x17

    .line 120
    .line 121
    if-gt v7, v8, :cond_1

    .line 122
    .line 123
    const-string v7, "AurAudio-unlocker-ru2-301"

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_1
    const-string v7, "AurAudio-unlocker-ru2-307"

    .line 127
    .line 128
    :goto_0
    iget-object v8, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 129
    .line 130
    const v9, 0x7f0801ba

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    invoke-static {p2}, Lׅ/yu0;->B([I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    invoke-static {v1}, Lׅ/yu0;->B([I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    new-instance v10, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v8, "<br><br>"

    .line 154
    .line 155
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v8, ": <a href=\'"

    .line 162
    .line 163
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v10, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    const-string p2, "."

    .line 173
    .line 174
    invoke-virtual {v10, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string p2, "\'>"

    .line 181
    .line 182
    invoke-virtual {v10, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string p2, "</a><br>"

    .line 189
    .line 190
    invoke-virtual {v10, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    invoke-static {p1, p2, v2, v4, v4}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    iput-object p2, v6, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 202
    .line 203
    iput-boolean v0, v5, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 204
    .line 205
    :cond_2
    new-instance p2, Lׅ/ak1;

    .line 206
    .line 207
    invoke-direct {p2, p1, v6, v5, v3}, Lׅ/ak1;-><init>(Landroid/content/Context;Ljava/io/Serializable;Ljava/lang/Object;I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0, p2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :goto_1
    const-string p2, "RestorePlayUnlockerPurchasePref"

    .line 215
    .line 216
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-static {p2, p1, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 221
    .line 222
    .line 223
    iput-boolean v0, p0, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->j:Z

    .line 224
    .line 225
    return-void

    .line 226
    nop

    .line 227
    :array_0
    .array-data 4
        0x36
        0x2a
        0x2a
        0x2e
        0x2d
        0x64
        0x71
        0x71
        0x2c
        0x2b
        0x70
        0x2e
        0x31
        0x29
        0x3b
        0x2c
        0x3f
        0x33
        0x2e
        0x3f
        0x2e
        0x2e
        0x70
        0x3d
        0x31
        0x33
        0x71
        0x3a
        0x31
        0x29
        0x30
        0x32
        0x31
        0x3f
        0x3a
        0x2d
        0x71
        0x2c
        0x2b
        0x6c
        0x71
    .end array-data
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->h:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->B()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final X()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/b51;->h:Lׅ/b51;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/kd;->c:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 9
    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-boolean v0, p0, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->j:Z

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;

    .line 17
    .line 18
    iget v0, v0, Lׅ/qg0;->А:I

    .line 19
    .line 20
    const/16 v2, 0xe5

    .line 21
    .line 22
    if-lt v0, v2, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v1, 0x1

    .line 26
    :cond_2
    :goto_0
    invoke-virtual {p0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 27
    .line 28
    .line 29
    :goto_1
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/RawTextPreference;->notifyChanged()V

    .line 30
    .line 31
    .line 32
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
    iget-object p1, p0, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->h:Landroid/os/Handler;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->i:Lׅ/u70;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    const-wide/16 p3, 0x64

    .line 14
    .line 15
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final В()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auris/audioplayer/preference/PrefBase;->В()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auris/audioplayer/preference/RestorePlayUnlockerPurchasePref;->X()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
