.class public final Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;
.super Lcom/maxmpz/audioplayer/preference/RawTextPreference;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic m:I


# instance fields
.field public h:Lcom/maxmpz/widget/MsgBus;

.field public i:Z

.field public j:Z

.field public k:I

.field public l:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->h:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setKeepPaddings(Z)V

    .line 10
    .line 11
    .line 12
    const p1, 0x7f04012b

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setApplyIconTint(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setKeepPaddings(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconAlignedTop(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setIconAlignedHorCenter(Z)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0, v0}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->h:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/maxmpz/widget/MsgBusHelper;->А(Lcom/maxmpz/widget/MsgBus;Lcom/maxmpz/widget/MsgBusSubscriber;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->h:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->B()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final X()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->i:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    new-instance v3, Lׅ/kc1;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v5, 0x18

    .line 26
    .line 27
    if-lt v4, v5, :cond_1

    .line 28
    .line 29
    invoke-static {v1}, Lׅ/kg;->Н(Landroid/content/Context;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v5, 0x1

    .line 35
    :goto_0
    const-string v6, "PackageManagerCompat"

    .line 36
    .line 37
    if-nez v5, :cond_2

    .line 38
    .line 39
    invoke-virtual {v3, v2}, Lׅ/kc1;->y(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    const-string v0, "User is in locked direct boot mode"

    .line 43
    .line 44
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    goto/16 :goto_1

    .line 48
    .line 49
    :cond_2
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-static {v5}, Lׅ/th;->В(Landroid/content/pm/PackageManager;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-nez v5, :cond_3

    .line 58
    .line 59
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v3, v0}, Lׅ/kc1;->y(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto/16 :goto_1

    .line 67
    .line 68
    :cond_3
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    iget v5, v5, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 73
    .line 74
    const/16 v7, 0x1e

    .line 75
    .line 76
    if-ge v5, v7, :cond_4

    .line 77
    .line 78
    invoke-virtual {v3, v2}, Lׅ/kc1;->y(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    const-string v0, "Target SDK version below API 30"

    .line 82
    .line 83
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    const/4 v2, 0x2

    .line 88
    const/4 v6, 0x4

    .line 89
    const/16 v8, 0x1f

    .line 90
    .line 91
    if-lt v4, v8, :cond_7

    .line 92
    .line 93
    invoke-static {v1}, Lׅ/fk1;->B(Landroid/content/Context;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_6

    .line 98
    .line 99
    if-lt v5, v8, :cond_5

    .line 100
    .line 101
    const/4 v6, 0x5

    .line 102
    :cond_5
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v3, v0}, Lׅ/kc1;->y(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v3, v0}, Lׅ/kc1;->y(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_7
    if-ne v4, v7, :cond_9

    .line 119
    .line 120
    invoke-static {v1}, Lׅ/fk1;->B(Landroid/content/Context;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_8

    .line 125
    .line 126
    const/4 v2, 0x4

    .line 127
    :cond_8
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v3, v0}, Lׅ/kc1;->y(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_9
    new-instance v2, Lׅ/x42;

    .line 136
    .line 137
    invoke-direct {v2, v1}, Lׅ/x42;-><init>(Landroid/content/Context;)V

    .line 138
    .line 139
    .line 140
    new-instance v4, Lׅ/f50;

    .line 141
    .line 142
    const/16 v5, 0x19

    .line 143
    .line 144
    invoke-direct {v4, v5, v2}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    invoke-virtual {v3, v4, v5}, Lׅ/g1;->А(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 152
    .line 153
    .line 154
    iget-boolean v4, v2, Lׅ/x42;->А:Z

    .line 155
    .line 156
    if-nez v4, :cond_a

    .line 157
    .line 158
    iput-boolean v0, v2, Lׅ/x42;->А:Z

    .line 159
    .line 160
    iput-object v3, v2, Lׅ/x42;->В:Lׅ/kc1;

    .line 161
    .line 162
    new-instance v4, Landroid/content/Intent;

    .line 163
    .line 164
    const-string v5, "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService"

    .line 165
    .line 166
    invoke-direct {v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    invoke-static {v5}, Lׅ/th;->о(Landroid/content/pm/PackageManager;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    invoke-virtual {v4, v5}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-virtual {v1, v4, v2, v0}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 182
    .line 183
    .line 184
    :goto_1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    const-string v1, "__Executors"

    .line 193
    .line 194
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    const-string v1, "null cannot be cast to non-null type com.maxmpz.async.Executors"

    .line 199
    .line 200
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    check-cast v0, Lׅ/e10;

    .line 204
    .line 205
    new-instance v1, Lׅ/ka;

    .line 206
    .line 207
    const/16 v2, 0x12

    .line 208
    .line 209
    invoke-direct {v1, v3, v2, p0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    iget-object v0, v0, Lׅ/e10;->В:Lׅ/gd;

    .line 213
    .line 214
    invoke-virtual {v3, v1, v0}, Lׅ/g1;->А(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 219
    .line 220
    const-string v1, "Each UnusedAppRestrictionsBackportServiceConnection can only be bound once."

    .line 221
    .line 222
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw v0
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

.method public final onBindView(Landroid/view/View;)V
    .locals 9

    .line 1
    instance-of v0, p1, Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onBindView(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->j:Z

    .line 17
    .line 18
    const v2, 0x1020010

    .line 19
    .line 20
    .line 21
    const v3, 0x1020016

    .line 22
    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const v5, 0x7f0d02e7

    .line 26
    .line 27
    .line 28
    if-nez v1, :cond_5

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, p1, v4, v1, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/16 v1, 0x8

    .line 46
    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    :cond_2
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    :cond_3
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    :cond_4
    return-void

    .line 71
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    iget v6, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->k:I

    .line 76
    .line 77
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    iget v8, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->l:I

    .line 82
    .line 83
    invoke-virtual {v0, v1, v6, v7, v8}, Landroid/view/View;->setPadding(IIII)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v3}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-eqz v1, :cond_6

    .line 91
    .line 92
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 93
    .line 94
    .line 95
    :cond_6
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_7

    .line 100
    .line 101
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 102
    .line 103
    .line 104
    :cond_7
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_8

    .line 109
    .line 110
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 111
    .line 112
    .line 113
    :cond_8
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Lcom/maxmpz/widget/base/BusActionButton;

    .line 118
    .line 119
    iget-object v0, v0, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 120
    .line 121
    const v1, 0x7f0d0549

    .line 122
    .line 123
    .line 124
    iput v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 125
    .line 126
    invoke-virtual {p0}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    iput-object v1, v0, Lcom/maxmpz/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 131
    .line 132
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onBindView(Landroid/view/View;)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0549

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p5, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    const p3, 0x240c8400

    .line 21
    .line 22
    .line 23
    int-to-long p3, p3

    .line 24
    add-long/2addr p1, p3

    .line 25
    sget-object p3, Lׅ/p20;->z2:Lׅ/fn0;

    .line 26
    .line 27
    invoke-virtual {p3, p1, p2}, Lׅ/gn0;->у(J)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    sput-boolean p1, Lׅ/th;->К:Z

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    instance-of p2, p1, Lׅ/f71;

    .line 42
    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    check-cast p1, Lׅ/f71;

    .line 48
    .line 49
    invoke-interface {p1}, Lׅ/f71;->getPrefHost()Lׅ/g71;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    :goto_0
    if-eqz p1, :cond_2

    .line 54
    .line 55
    check-cast p1, Lׅ/yq1;

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Lׅ/yq1;->j(Lcom/maxmpz/audioplayer/preference/RawTextPreference;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    const p1, 0x7f0d0185

    .line 62
    .line 63
    .line 64
    if-ne p2, p1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p5, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_2

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->X()V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method public final onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->k:I

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->l:I

    .line 16
    .line 17
    return-object p1
.end method

.method public final В()V
    .locals 5

    .line 1
    sget-boolean v0, Lׅ/th;->К:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lׅ/p20;->z2:Lׅ/fn0;

    .line 6
    .line 7
    iget-wide v0, v0, Lׅ/gn0;->B:J

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-ltz v4, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->В()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->X()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->h:Lcom/maxmpz/widget/MsgBus;

    .line 29
    .line 30
    const v2, 0x7f0d015d

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1, v2, p0}, Lcom/maxmpz/widget/MsgBusHelper;->В(Landroid/content/Context;Lcom/maxmpz/widget/MsgBus;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/maxmpz/audioplayer/preference/ManageAppWarnPref;->h:Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->getParentGroup()Landroid/preference/PreferenceGroup;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method
