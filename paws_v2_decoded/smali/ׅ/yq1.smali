.class public abstract Lׅ/yq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/g71;
.implements Lׅ/gv;


# instance fields
.field public final A:I

.field public final B:Landroid/os/Handler;

.field public C:Ljava/lang/String;

.field public final H:Lׅ/n8;

.field public final K:Lׅ/xq1;

.field public final O:Lcom/maxmpz/widget/StateBus;

.field public final P:Lcom/maxmpz/widget/MsgBus;

.field public final X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public a:Z

.field public final b:Lׅ/t0;

.field public final c:I

.field public final d:Lׅ/vq1;

.field public final e:Lׅ/jq1;

.field public final f:Lׅ/nq1;

.field public final g:Lׅ/nq1;

.field public final h:Lׅ/nq1;

.field public final i:Lׅ/nq1;

.field public final j:Lׅ/nq1;

.field public final k:Lׅ/nq1;

.field public o:Ljava/lang/String;

.field public final p:Lcom/maxmpz/widget/MsgBus;

.field public final x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public y:Landroid/preference/PreferenceScreen;

.field public final О:Lcom/maxmpz/widget/MsgBus;

.field public final Р:Lׅ/bf1;

.field public final С:I

.field public о:Landroid/preference/Preference;

.field public final р:Lcom/maxmpz/widget/MsgBus;

.field public с:Z


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, Lׅ/t0;

    .line 16
    .line 17
    const/16 v1, 0x11

    .line 18
    .line 19
    invoke-direct {v0, v1, p0}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lׅ/yq1;->b:Lׅ/t0;

    .line 23
    .line 24
    new-instance v0, Lׅ/vq1;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, p0, v1}, Lׅ/vq1;-><init>(Lׅ/yq1;I)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lׅ/yq1;->d:Lׅ/vq1;

    .line 31
    .line 32
    new-instance v0, Lׅ/jq1;

    .line 33
    .line 34
    const/4 v2, 0x3

    .line 35
    invoke-direct {v0, p0, v2}, Lׅ/jq1;-><init>(Lׅ/yq1;I)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lׅ/yq1;->e:Lׅ/jq1;

    .line 39
    .line 40
    new-instance v0, Lׅ/nq1;

    .line 41
    .line 42
    const/4 v3, 0x2

    .line 43
    invoke-direct {v0, p0, v3}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lׅ/yq1;->f:Lׅ/nq1;

    .line 47
    .line 48
    new-instance v0, Lׅ/nq1;

    .line 49
    .line 50
    invoke-direct {v0, p0, v2}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lׅ/yq1;->g:Lׅ/nq1;

    .line 54
    .line 55
    new-instance v0, Lׅ/nq1;

    .line 56
    .line 57
    const/4 v2, 0x4

    .line 58
    invoke-direct {v0, p0, v2}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p0, Lׅ/yq1;->h:Lׅ/nq1;

    .line 62
    .line 63
    new-instance v0, Lׅ/nq1;

    .line 64
    .line 65
    const/4 v2, 0x5

    .line 66
    invoke-direct {v0, p0, v2}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lׅ/yq1;->i:Lׅ/nq1;

    .line 70
    .line 71
    new-instance v0, Lׅ/nq1;

    .line 72
    .line 73
    const/4 v2, 0x6

    .line 74
    invoke-direct {v0, p0, v2}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lׅ/yq1;->j:Lׅ/nq1;

    .line 78
    .line 79
    new-instance v0, Lׅ/nq1;

    .line 80
    .line 81
    invoke-direct {v0, p0, v1}, Lׅ/nq1;-><init>(Lׅ/yq1;I)V

    .line 82
    .line 83
    .line 84
    iput-object v0, p0, Lׅ/yq1;->k:Lׅ/nq1;

    .line 85
    .line 86
    iput-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 87
    .line 88
    iput-object p1, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 89
    .line 90
    iput-object p2, p0, Lׅ/yq1;->K:Lׅ/xq1;

    .line 91
    .line 92
    iput p3, p0, Lׅ/yq1;->A:I

    .line 93
    .line 94
    iput p4, p0, Lׅ/yq1;->c:I

    .line 95
    .line 96
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object p4

    .line 100
    const-string v0, "RestLibrary"

    .line 101
    .line 102
    invoke-virtual {p4, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p4

    .line 106
    check-cast p4, Lׅ/bf1;

    .line 107
    .line 108
    if-eqz p4, :cond_3

    .line 109
    .line 110
    iput-object p4, p0, Lׅ/yq1;->Р:Lׅ/bf1;

    .line 111
    .line 112
    const p4, 0x7f0d015b

    .line 113
    .line 114
    .line 115
    invoke-static {p1, p4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 116
    .line 117
    .line 118
    move-result-object p4

    .line 119
    iput-object p4, p0, Lׅ/yq1;->P:Lcom/maxmpz/widget/MsgBus;

    .line 120
    .line 121
    invoke-interface {p4, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 122
    .line 123
    .line 124
    const p4, 0x7f0d015c

    .line 125
    .line 126
    .line 127
    invoke-static {p1, p4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 128
    .line 129
    .line 130
    move-result-object p4

    .line 131
    iput-object p4, p0, Lׅ/yq1;->р:Lcom/maxmpz/widget/MsgBus;

    .line 132
    .line 133
    invoke-interface {p4, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 134
    .line 135
    .line 136
    const p4, 0x7f0d0033

    .line 137
    .line 138
    .line 139
    invoke-static {p1, p4}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 140
    .line 141
    .line 142
    move-result-object p4

    .line 143
    iput-object p4, p0, Lׅ/yq1;->O:Lcom/maxmpz/widget/StateBus;

    .line 144
    .line 145
    new-instance v0, Lׅ/n8;

    .line 146
    .line 147
    invoke-direct {v0, p1, p1, p4, v1}, Lׅ/n8;-><init>(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 148
    .line 149
    .line 150
    iput-object v0, p0, Lׅ/yq1;->H:Lׅ/n8;

    .line 151
    .line 152
    invoke-interface {p4}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 153
    .line 154
    .line 155
    move-result-object p4

    .line 156
    iput-object p4, p0, Lׅ/yq1;->p:Lcom/maxmpz/widget/MsgBus;

    .line 157
    .line 158
    invoke-interface {p4, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 159
    .line 160
    .line 161
    const p4, 0x7f0d0034

    .line 162
    .line 163
    .line 164
    invoke-static {p1, p4}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 165
    .line 166
    .line 167
    move-result-object p4

    .line 168
    iput-object p4, p0, Lׅ/yq1;->О:Lcom/maxmpz/widget/MsgBus;

    .line 169
    .line 170
    const/4 p4, 0x1

    .line 171
    invoke-virtual {v0, p4}, Lׅ/c41;->В(Z)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    new-instance p4, Ljava/lang/ref/WeakReference;

    .line 178
    .line 179
    invoke-direct {p4, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    iput-object p4, p1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->O:Ljava/lang/ref/WeakReference;

    .line 183
    .line 184
    invoke-virtual {p0, p3}, Lׅ/yq1;->A(I)Landroid/preference/PreferenceScreen;

    .line 185
    .line 186
    .line 187
    move-result-object p3

    .line 188
    iput-object p3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 189
    .line 190
    invoke-interface {p2}, Lׅ/xq1;->getArguments()Landroid/os/Bundle;

    .line 191
    .line 192
    .line 193
    move-result-object p2

    .line 194
    if-eqz p2, :cond_0

    .line 195
    .line 196
    const-string p3, "hash"

    .line 197
    .line 198
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 203
    .line 204
    .line 205
    move-result p3

    .line 206
    if-eqz p3, :cond_0

    .line 207
    .line 208
    iput-object p2, p0, Lׅ/yq1;->o:Ljava/lang/String;

    .line 209
    .line 210
    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    const-string p3, "keep_in_view_key"

    .line 215
    .line 216
    invoke-virtual {p2, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p4

    .line 220
    if-eqz p4, :cond_2

    .line 221
    .line 222
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->hasSavedState()Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    const-string v0, "keep_in_view_top"

    .line 227
    .line 228
    if-nez p1, :cond_1

    .line 229
    .line 230
    iput-object p4, p0, Lׅ/yq1;->C:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {p2, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 233
    .line 234
    .line 235
    move-result p1

    .line 236
    iput p1, p0, Lׅ/yq1;->С:I

    .line 237
    .line 238
    :cond_1
    invoke-virtual {p2, p3}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p2, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    :cond_2
    invoke-virtual {p0}, Lׅ/yq1;->D()V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p0}, Lׅ/yq1;->Х()V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :cond_3
    new-instance p1, Ljava/lang/AssertionError;

    .line 252
    .line 253
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 254
    .line 255
    .line 256
    throw p1
.end method

.method public static K(Landroid/widget/ListAdapter;Landroid/preference/Preference;)I
    .locals 3

    .line 1
    invoke-interface {p0}, Landroid/widget/Adapter;->getCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-interface {p0, v1}, Landroid/widget/Adapter;->getItem(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-ne v2, p1, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p0, -0x1

    .line 19
    return p0
.end method

.method public static q(Landroid/preference/PreferenceGroup;Lׅ/l3;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Landroid/preference/Preference;->isPersistent()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-class v4, Landroid/preference/Preference;

    .line 23
    .line 24
    if-eq v3, v4, :cond_1

    .line 25
    .line 26
    const-class v3, Landroid/preference/PreferenceGroup;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    iget-object v4, p1, Lׅ/l3;->B:Lj$/util/concurrent/ConcurrentHashMap;

    .line 49
    .line 50
    invoke-virtual {v4, v3}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lׅ/h3;

    .line 55
    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    instance-of v4, v3, Lׅ/ce;

    .line 59
    .line 60
    if-nez v4, :cond_0

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_0
    check-cast v3, Lׅ/ce;

    .line 64
    .line 65
    invoke-virtual {v3}, Lׅ/ce;->y()V

    .line 66
    .line 67
    .line 68
    :cond_1
    :goto_1
    instance-of v3, v2, Landroid/preference/PreferenceGroup;

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    check-cast v2, Landroid/preference/PreferenceGroup;

    .line 73
    .line 74
    invoke-static {v2, p1}, Lׅ/yq1;->q(Landroid/preference/PreferenceGroup;Lׅ/l3;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    return-void
.end method

.method public static Н(Landroid/preference/Preference;Ljava/lang/CharSequence;)Landroid/preference/Preference;
    .locals 3

    .line 1
    instance-of v0, p0, Lׅ/an1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lׅ/an1;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lׅ/an1;->scrollToThisForKey(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-virtual {p0}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0, p1}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_1
    instance-of v0, p0, Landroid/preference/PreferenceGroup;

    .line 27
    .line 28
    if-eqz v0, :cond_4

    .line 29
    .line 30
    check-cast p0, Landroid/preference/PreferenceGroup;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/4 v1, 0x0

    .line 37
    :goto_0
    if-ge v1, v0, :cond_4

    .line 38
    .line 39
    invoke-virtual {p0, v1}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    if-nez v2, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-static {v2, p1}, Lׅ/yq1;->Н(Landroid/preference/Preference;Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    return-object v2

    .line 53
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_4
    const/4 p0, 0x0

    .line 57
    return-object p0
.end method

.method public static о(Landroid/preference/PreferenceGroup;Lׅ/kw0;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    instance-of v3, v2, Lׅ/m2;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    move-object v3, v2

    .line 17
    check-cast v3, Lׅ/m2;

    .line 18
    .line 19
    iget v4, p1, Lׅ/kw0;->B:I

    .line 20
    .line 21
    packed-switch v4, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    invoke-interface {v3}, Lׅ/m2;->onActivityResume()V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :pswitch_0
    invoke-interface {v3}, Lׅ/m2;->onActivityStop()V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :pswitch_1
    invoke-interface {v3}, Lׅ/m2;->onActivityStart()V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :pswitch_2
    invoke-interface {v3}, Lׅ/m2;->onActivityDestroy()V

    .line 37
    .line 38
    .line 39
    :cond_0
    :goto_1
    instance-of v3, v2, Landroid/preference/PreferenceGroup;

    .line 40
    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    check-cast v2, Landroid/preference/PreferenceGroup;

    .line 44
    .line 45
    invoke-static {v2, p1}, Lׅ/yq1;->о(Landroid/preference/PreferenceGroup;Lׅ/kw0;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final A(I)Landroid/preference/PreferenceScreen;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yq1;->K:Lׅ/xq1;

    .line 2
    .line 3
    :try_start_0
    invoke-interface {v0, p1}, Lׅ/xq1;->addPreferencesFromResource(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    const-string v1, "SettingsHelperBase"

    .line 9
    .line 10
    const-string v2, ""

    .line 11
    .line 12
    invoke-static {v1, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-interface {v0}, Lׅ/xq1;->getPreferenceScreen()Landroid/preference/PreferenceScreen;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 20
    .line 21
    return-object p1
.end method

.method public C()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    new-instance v1, Lׅ/kw0;

    .line 4
    .line 5
    const/16 v2, 0xd

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lׅ/kw0;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Lׅ/yq1;->о(Landroid/preference/PreferenceGroup;Lׅ/kw0;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lׅ/yq1;->P:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lׅ/yq1;->р:Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lׅ/yq1;->p:Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-object v0, p0, Lׅ/yq1;->о:Landroid/preference/Preference;

    .line 30
    .line 31
    iput-object v0, p0, Lׅ/yq1;->o:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Lׅ/yq1;->с:Z

    .line 35
    .line 36
    iget-object v0, p0, Lׅ/yq1;->H:Lׅ/n8;

    .line 37
    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lׅ/c41;->B()V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public D()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/preference/Preference;->getTitleRes()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lׅ/yq1;->u(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V
    .locals 9

    .line 1
    const v0, 0x7f080169

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v8

    .line 10
    move-object v2, p0

    .line 11
    move-object v3, p1

    .line 12
    move-object v4, p2

    .line 13
    move-object v5, p3

    .line 14
    move-object v6, p4

    .line 15
    move-object v7, p5

    .line 16
    invoke-virtual/range {v2 .. v8}, Lׅ/yq1;->F(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final F(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 12
    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 18
    .line 19
    .line 20
    :cond_0
    new-instance p1, Lׅ/me0;

    .line 21
    .line 22
    const/4 p2, 0x2

    .line 23
    invoke-direct {p1, p0, p5, p3, p2}, Lׅ/me0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p4, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-virtual {v0, p6, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final G(II)V
    .locals 2

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 12
    .line 13
    .line 14
    const p1, 0x7f080001

    .line 15
    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-virtual {v0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final H()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yq1;->K:Lׅ/xq1;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/xq1;->getArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public final I(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 12
    .line 13
    .line 14
    const p1, 0x7f080001

    .line 15
    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    invoke-virtual {v0, p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public O()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/yq1;->Р()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "settings/"

    .line 6
    .line 7
    invoke-static {v1, v0}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final P()Landroid/widget/ListView;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yq1;->K:Lׅ/xq1;

    .line 2
    .line 3
    instance-of v1, v0, Landroid/app/Fragment;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Landroid/app/Fragment;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Fragment;->getView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const v1, 0x102000a

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/ListView;

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    return-object v0

    .line 27
    :cond_1
    check-cast v0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/app/ListActivity;->getListView()Landroid/widget/ListView;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public final X([Ljava/lang/String;)Z
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v2, v0, :cond_1

    .line 5
    .line 6
    aget-object v3, p1, v2

    .line 7
    .line 8
    iget-object v4, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    invoke-virtual {v4, v3}, Landroid/preference/PreferenceActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x1

    .line 21
    return p1
.end method

.method public a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    new-instance v1, Lׅ/kw0;

    .line 4
    .line 5
    const/16 v2, 0x10

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lׅ/kw0;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Lׅ/yq1;->о(Landroid/preference/PreferenceGroup;Lׅ/kw0;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lׅ/yq1;->a:Z

    .line 15
    .line 16
    return-void
.end method

.method public b()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/yq1;->H:Lׅ/n8;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lׅ/c41;->В(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/yq1;->C:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Lׅ/yq1;->C:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v1, p0, Lׅ/yq1;->о:Landroid/preference/Preference;

    .line 18
    .line 19
    iput-object v1, p0, Lׅ/yq1;->o:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, Lׅ/yq1;->P()Landroid/widget/ListView;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    if-nez v1, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Lׅ/uq1;

    .line 41
    .line 42
    iget v4, p0, Lׅ/yq1;->С:I

    .line 43
    .line 44
    invoke-direct {v3, p0, v1, v0, v4}, Lׅ/uq1;-><init>(Lׅ/yq1;Landroid/widget/ListView;Landroid/preference/Preference;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lׅ/yq1;->s()V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 54
    .line 55
    new-instance v1, Lׅ/kw0;

    .line 56
    .line 57
    const/16 v2, 0xe

    .line 58
    .line 59
    invoke-direct {v1, v2}, Lׅ/kw0;-><init>(I)V

    .line 60
    .line 61
    .line 62
    invoke-static {v0, v1}, Lׅ/yq1;->о(Landroid/preference/PreferenceGroup;Lׅ/kw0;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public c()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    sget-object v1, Lׅ/s50;->В:Lׅ/da0;

    .line 4
    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1d

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    new-instance v0, Landroid/content/Intent;

    .line 16
    .line 17
    const-string v1, "com.maxmpz.audioplayer.ACTION_FOREGROUND_PROTECTOR"

    .line 18
    .line 19
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/high16 v1, 0x50000000

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v4, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    sget-object v6, Lׅ/s50;->В:Lׅ/da0;

    .line 36
    .line 37
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 38
    .line 39
    iget-object v7, v0, Lׅ/u90;->В:Lׅ/v8;

    .line 40
    .line 41
    const/4 v9, 0x0

    .line 42
    const/4 v10, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v8, -0x1

    .line 45
    invoke-virtual/range {v3 .. v10}, Landroid/content/Context;->sendOrderedBroadcast(Landroid/content/Intent;Ljava/lang/String;Landroid/content/BroadcastReceiver;Landroid/os/Handler;ILjava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    const-string v1, "ForegroundProtectorUtils"

    .line 51
    .line 52
    const-string v2, ""

    .line 53
    .line 54
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    :cond_0
    return-void
.end method

.method public d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    new-instance v1, Lׅ/kw0;

    .line 4
    .line 5
    const/16 v2, 0xf

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lׅ/kw0;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Lׅ/yq1;->о(Landroid/preference/PreferenceGroup;Lׅ/kw0;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lׅ/yq1;->H:Lׅ/n8;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/c41;->B()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/preference/Preference;->getSharedPreferences()Landroid/content/SharedPreferences;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    instance-of v1, v0, Lׅ/l3;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    check-cast v0, Lׅ/l3;

    .line 33
    .line 34
    iget-object v0, v0, Lׅ/l3;->А:Lׅ/m3;

    .line 35
    .line 36
    invoke-virtual {v0}, Lׅ/m3;->В()V

    .line 37
    .line 38
    .line 39
    :cond_1
    const/4 v0, 0x1

    .line 40
    iput-boolean v0, p0, Lׅ/yq1;->a:Z

    .line 41
    .line 42
    return-void
.end method

.method public final e()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->e:Lׅ/jq1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const v1, 0x7f0d0034

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    const-string v2, "settings"

    .line 19
    .line 20
    const v3, 0x7f0d00d2

    .line 21
    .line 22
    .line 23
    const/16 v4, 0x1001

    .line 24
    .line 25
    invoke-interface {v0, v3, v4, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->e:Lׅ/jq1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const-wide/16 v2, 0x3e8

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public g()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lׅ/sv1;

    .line 8
    .line 9
    iget-object v2, v1, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iget-object v3, v1, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 14
    .line 15
    invoke-virtual {v1, v3, v2}, Lׅ/sv1;->К(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Landroid/content/res/Resources$Theme;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    iput-object v3, v1, Lׅ/sv1;->A:Landroid/content/res/Resources$Theme;

    .line 20
    .line 21
    iget-object v4, v1, Lׅ/sv1;->К:Lcom/maxmpz/audioplayer/Application;

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    iget-object v5, v2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 26
    .line 27
    iget v2, v2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 28
    .line 29
    invoke-virtual {v4, v1, v5, v2, v3}, Lcom/maxmpz/audioplayer/Application;->a(Lׅ/sv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lׅ/v02;->х()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final i(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final j(Lcom/maxmpz/audioplayer/preference/RawTextPreference;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/yq1;->K:Lׅ/xq1;

    .line 2
    .line 3
    instance-of v1, v0, Landroid/preference/PreferenceFragment;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Landroid/preference/PreferenceFragment;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Fragment;->getView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const v1, 0x102000a

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/ListView;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 27
    .line 28
    invoke-virtual {v3}, Landroid/preference/PreferenceGroup;->getPreferenceCount()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-ge v2, v3, :cond_1

    .line 33
    .line 34
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 35
    .line 36
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->getPreference(I)Landroid/preference/Preference;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-ne v3, p1, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    sub-int v3, v2, v3

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    if-eqz v9, :cond_0

    .line 53
    .line 54
    invoke-virtual {v9}, Landroid/view/View;->isShown()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_0

    .line 59
    .line 60
    const/4 v0, 0x1

    .line 61
    invoke-virtual {v9, v0}, Landroid/view/View;->setHasTransientState(Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    new-instance v4, Lׅ/k9;

    .line 69
    .line 70
    const/4 v6, 0x2

    .line 71
    move-object v7, p0

    .line 72
    move-object v8, p1

    .line 73
    invoke-direct/range {v4 .. v9}, Lׅ/k9;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    filled-new-array {v5, v1}, [I

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    const-wide/16 v0, 0x100

    .line 85
    .line 86
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 87
    .line 88
    .line 89
    new-instance v0, Lׅ/qq1;

    .line 90
    .line 91
    invoke-direct {v0, v9}, Lׅ/qq1;-><init>(Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, Lׅ/wq1;

    .line 98
    .line 99
    invoke-direct {v0, v4}, Lׅ/wq1;-><init>(Lׅ/k9;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 106
    .line 107
    .line 108
    iget-object p1, v7, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 109
    .line 110
    const-wide/16 v0, 0x132

    .line 111
    .line 112
    invoke-virtual {p1, v4, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_0
    move-object v7, p0

    .line 117
    move-object v8, p1

    .line 118
    add-int/lit8 v2, v2, 0x1

    .line 119
    .line 120
    move-object p1, v8

    .line 121
    goto :goto_0

    .line 122
    :cond_1
    move-object v7, p0

    .line 123
    move-object v8, p1

    .line 124
    iget-object p1, v7, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 125
    .line 126
    invoke-virtual {p1, v8}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public final k(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "Settings change"

    .line 8
    .line 9
    invoke-static {v0, v1, p1, v2}, Lׅ/pl2;->v(Landroid/content/Context;Landroid/content/Intent;ZLjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public l(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/high16 v2, 0x10000

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->finish()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const v2, 0x7f030023

    .line 20
    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const v3, 0x7f030023

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x0

    .line 29
    :goto_0
    if-eqz p1, :cond_1

    .line 30
    .line 31
    const v1, 0x7f030023

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {v0, v3, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final m(ILjava/lang/Runnable;Ljava/lang/Runnable;IZ)V
    .locals 7

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 6
    .line 7
    .line 8
    const v1, 0x7f0806c7

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setDismissOnPositive(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Lׅ/pq1;

    .line 25
    .line 26
    iget v4, p0, Lׅ/yq1;->A:I

    .line 27
    .line 28
    move-object v1, p0

    .line 29
    move-object v2, p2

    .line 30
    move-object v5, p3

    .line 31
    move v6, p4

    .line 32
    move v3, p5

    .line 33
    invoke-direct/range {v0 .. v6}, Lׅ/pq1;-><init>(Lׅ/yq1;Ljava/lang/Runnable;ZILjava/lang/Runnable;I)V

    .line 34
    .line 35
    .line 36
    const p2, 0x7f080001

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const p2, 0x7f080169

    .line 44
    .line 45
    .line 46
    const/4 p3, 0x0

    .line 47
    invoke-virtual {p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V
    .locals 6

    .line 1
    new-instance v2, Lׅ/ka;

    .line 2
    .line 3
    iget v0, p0, Lׅ/yq1;->A:I

    .line 4
    .line 5
    invoke-direct {v2, p0, v0, p1}, Lׅ/ka;-><init>(Lׅ/yq1;ILjava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const/4 v5, 0x1

    .line 9
    const v1, 0x7f0806c8

    .line 10
    .line 11
    .line 12
    move-object v0, p0

    .line 13
    move-object v3, p2

    .line 14
    move v4, p3

    .line 15
    invoke-virtual/range {v0 .. v5}, Lׅ/yq1;->m(ILjava/lang/Runnable;Ljava/lang/Runnable;IZ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public o(Landroid/view/Menu;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0092

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 7
    .line 8
    iget-object p2, p0, Lׅ/yq1;->O:Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->setMediaControllerAsNeeded(Landroid/app/Activity;Lcom/maxmpz/widget/StateBus;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const p1, 0x7f0d02ef

    .line 15
    .line 16
    .line 17
    if-ne p2, p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-virtual {p1, p2, p2}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->requestClose(ZZ)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    const p1, 0x7f0d0535

    .line 27
    .line 28
    .line 29
    if-ne p2, p1, :cond_2

    .line 30
    .line 31
    instance-of p1, p5, Ljava/lang/String;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    check-cast p5, Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0}, Lׅ/yq1;->Р()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Lׅ/yq1;->у()Z

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method public final p()Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, Lׅ/yq1;->c:I

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    :try_start_0
    iget-object v2, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    return-object v0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    const-string v2, "SettingsHelperBase"

    .line 20
    .line 21
    const-string v3, ""

    .line 22
    .line 23
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final r(Landroid/preference/Preference;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lׅ/yq1;->P()Landroid/widget/ListView;

    .line 2
    .line 3
    .line 4
    move-result-object v5

    .line 5
    if-eqz v5, :cond_1

    .line 6
    .line 7
    invoke-virtual {v5}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-eqz v3, :cond_1

    .line 12
    .line 13
    invoke-interface {v3}, Landroid/widget/Adapter;->getCount()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    invoke-virtual {v5}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    const/4 v0, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-ge v2, v4, :cond_1

    .line 24
    .line 25
    invoke-interface {v3, v2}, Landroid/widget/Adapter;->getItem(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-ne p1, v0, :cond_0

    .line 30
    .line 31
    new-instance v0, Lׅ/oq1;

    .line 32
    .line 33
    move-object v1, p0

    .line 34
    invoke-direct/range {v0 .. v6}, Lׅ/oq1;-><init>(Lׅ/yq1;ILandroid/widget/ListAdapter;ILandroid/widget/ListView;I)V

    .line 35
    .line 36
    .line 37
    const-wide/16 v3, 0x20

    .line 38
    .line 39
    iget-object p1, v1, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 40
    .line 41
    invoke-virtual {p1, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 42
    .line 43
    .line 44
    new-instance v0, Lׅ/v9;

    .line 45
    .line 46
    invoke-direct {v0, p0, v5, v2}, Lׅ/v9;-><init>(Lׅ/yq1;Landroid/widget/ListView;I)V

    .line 47
    .line 48
    .line 49
    const-wide/16 v2, 0x1f4

    .line 50
    .line 51
    invoke-virtual {p1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    move-object v1, p0

    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    move-object v1, p0

    .line 60
    return-void
.end method

.method public s()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/yq1;->К()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final t(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const v1, 0x7f0d0034

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const v3, 0x7f0d00e0

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v3, p1, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final u(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getActionBar()Landroid/app/ActionBar;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/app/ActionBar;->setTitle(I)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/app/Activity;->setTitle(I)V

    .line 16
    .line 17
    .line 18
    :goto_0
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/preference/Preference;->getTitleRes()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eq v0, p1, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Landroid/preference/Preference;->setTitle(I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final v(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getActionBar()Landroid/app/ActionBar;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/app/ActionBar;->setTitle(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0, p1}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public abstract w()V
.end method

.method public x()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/preference/PreferenceGroup;->removeAll()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->finish()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "__agg"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lׅ/m3;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/m3;->В()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final z()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/yq1;->w()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/yq1;->х()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getExtraOpenPath()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-lez v1, :cond_0

    .line 20
    .line 21
    const-string v1, "/"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    array-length v1, v0

    .line 28
    const/4 v2, 0x1

    .line 29
    if-le v1, v2, :cond_0

    .line 30
    .line 31
    aget-object v1, v0, v2

    .line 32
    .line 33
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    aget-object v0, v0, v2

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_0

    .line 50
    .line 51
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    new-instance v1, Lׅ/tq1;

    .line 60
    .line 61
    const/4 v2, 0x1

    .line 62
    invoke-direct {v1, p0, v2, v0}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    const-wide/16 v2, 0x15e

    .line 66
    .line 67
    iget-object v0, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 68
    .line 69
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 70
    .line 71
    .line 72
    :cond_0
    return-void
.end method

.method public final К()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yq1;->о:Landroid/preference/Preference;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/yq1;->o:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    new-instance v0, Lׅ/jq1;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-direct {v0, p0, v1}, Lׅ/jq1;-><init>(Lׅ/yq1;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lׅ/yq1;->О()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    iget-object v3, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 23
    .line 24
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    return v0
.end method

.method public О()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x30

    .line 2
    .line 3
    return-wide v0
.end method

.method public final Р()Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lׅ/yq1;->A:I

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-object v0

    .line 14
    :catch_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method public С(Landroid/view/MenuItem;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public Х()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const-class v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Lcom/maxmpz/app/base/BaseApplication;->p(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public р()Landroid/os/Bundle;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/yq1;->p()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    new-instance v1, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "open_path"

    .line 13
    .line 14
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    return-object v1

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    const-string v1, "SettingsHelperBase"

    .line 20
    .line 21
    const-string v2, ""

    .line 22
    .line 23
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    return-object v0
.end method

.method public с(I[Ljava/lang/String;[I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public у()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/yq1;->с:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 8
    .line 9
    new-instance v1, Lׅ/kw0;

    .line 10
    .line 11
    const/16 v2, 0xd

    .line 12
    .line 13
    invoke-direct {v1, v2}, Lׅ/kw0;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lׅ/yq1;->о(Landroid/preference/PreferenceGroup;Lׅ/kw0;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lׅ/yq1;->K:Lׅ/xq1;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-interface {v0, v1}, Lׅ/xq1;->setPreferenceScreen(Landroid/preference/PreferenceScreen;)V

    .line 23
    .line 24
    .line 25
    iget v0, p0, Lׅ/yq1;->A:I

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lׅ/yq1;->A(I)Landroid/preference/PreferenceScreen;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lׅ/yq1;->z()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lׅ/yq1;->a()V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    return v0
.end method

.method public х()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lׅ/q20;->v0:Lׅ/pt1;

    .line 4
    .line 5
    iget v1, v1, Lׅ/zf0;->А:I

    .line 6
    .line 7
    if-gtz v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_6

    .line 10
    .line 11
    :cond_0
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/preference/Preference;->getTitle()Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, ""

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object v2, v3

    .line 23
    :goto_0
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0}, Lׅ/yq1;->O()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-nez v5, :cond_d

    .line 36
    .line 37
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-nez v5, :cond_d

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/yq1;->p()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    sget-object v6, Lׅ/q20;->r0:Lׅ/xx1;

    .line 48
    .line 49
    sget-object v7, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    aget-object v7, v7, v8

    .line 53
    .line 54
    iget-object v6, v6, Lׅ/xx1;->B:[Ljava/lang/String;

    .line 55
    .line 56
    new-instance v7, Lׅ/bx;

    .line 57
    .line 58
    const/4 v9, 0x2

    .line 59
    if-eqz v6, :cond_2

    .line 60
    .line 61
    array-length v10, v6

    .line 62
    add-int/2addr v10, v9

    .line 63
    mul-int/lit8 v11, v1, 0x2

    .line 64
    .line 65
    invoke-static {v10, v11}, Ljava/lang/Math;->min(II)I

    .line 66
    .line 67
    .line 68
    move-result v10

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const/4 v10, 0x2

    .line 71
    :goto_1
    const/4 v11, 0x1

    .line 72
    invoke-direct {v7, v10, v11}, Lׅ/bx;-><init>(IZ)V

    .line 73
    .line 74
    .line 75
    if-eqz v6, :cond_b

    .line 76
    .line 77
    array-length v10, v6

    .line 78
    and-int/2addr v10, v11

    .line 79
    if-nez v10, :cond_b

    .line 80
    .line 81
    array-length v10, v6

    .line 82
    invoke-virtual {v7, v10, v6}, Lׅ/bx;->А(I[Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    array-length v10, v6

    .line 86
    div-int/2addr v10, v9

    .line 87
    sub-int/2addr v10, v11

    .line 88
    :goto_2
    if-ltz v10, :cond_b

    .line 89
    .line 90
    mul-int/lit8 v12, v10, 0x2

    .line 91
    .line 92
    aget-object v13, v6, v12

    .line 93
    .line 94
    if-eqz v13, :cond_3

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_3
    move-object v13, v3

    .line 98
    :goto_3
    add-int/lit8 v14, v12, 0x1

    .line 99
    .line 100
    aget-object v15, v6, v14

    .line 101
    .line 102
    if-eqz v15, :cond_4

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_4
    move-object v15, v3

    .line 106
    :goto_4
    invoke-virtual {v15, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v15

    .line 110
    if-eqz v15, :cond_8

    .line 111
    .line 112
    invoke-virtual {v13, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v13

    .line 116
    if-eqz v13, :cond_5

    .line 117
    .line 118
    goto/16 :goto_6

    .line 119
    .line 120
    :cond_5
    invoke-virtual {v7, v12, v14}, Lׅ/bx;->Х(II)V

    .line 121
    .line 122
    .line 123
    :cond_6
    const/16 v16, 0x2

    .line 124
    .line 125
    :cond_7
    const/16 v18, 0x1

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_8
    if-eqz v5, :cond_6

    .line 129
    .line 130
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 131
    .line 132
    .line 133
    move-result v15

    .line 134
    const/16 v16, 0x2

    .line 135
    .line 136
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 137
    .line 138
    .line 139
    move-result v9

    .line 140
    if-lt v15, v9, :cond_7

    .line 141
    .line 142
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    const/16 v15, 0x9

    .line 147
    .line 148
    invoke-virtual {v13, v15, v5, v8, v9}, Ljava/lang/String;->regionMatches(ILjava/lang/String;II)Z

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    if-eqz v9, :cond_7

    .line 153
    .line 154
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 159
    .line 160
    .line 161
    move-result v17

    .line 162
    const/16 v18, 0x1

    .line 163
    .line 164
    add-int/lit8 v11, v17, 0x9

    .line 165
    .line 166
    if-eq v9, v11, :cond_9

    .line 167
    .line 168
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 169
    .line 170
    .line 171
    move-result v9

    .line 172
    add-int/2addr v9, v15

    .line 173
    invoke-virtual {v13, v9}, Ljava/lang/String;->charAt(I)C

    .line 174
    .line 175
    .line 176
    move-result v9

    .line 177
    const/16 v11, 0x3f

    .line 178
    .line 179
    if-eq v9, v11, :cond_9

    .line 180
    .line 181
    const/16 v11, 0x23

    .line 182
    .line 183
    if-eq v9, v11, :cond_9

    .line 184
    .line 185
    const/16 v11, 0x26

    .line 186
    .line 187
    if-ne v9, v11, :cond_a

    .line 188
    .line 189
    :cond_9
    invoke-virtual {v7, v12, v14}, Lׅ/bx;->Х(II)V

    .line 190
    .line 191
    .line 192
    :cond_a
    :goto_5
    add-int/lit8 v10, v10, -0x1

    .line 193
    .line 194
    const/4 v9, 0x2

    .line 195
    const/4 v11, 0x1

    .line 196
    goto :goto_2

    .line 197
    :cond_b
    const/16 v16, 0x2

    .line 198
    .line 199
    const/16 v18, 0x1

    .line 200
    .line 201
    invoke-virtual {v7, v4}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v7, v2}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    iget v2, v7, Lׅ/bx;->A:I

    .line 208
    .line 209
    mul-int/lit8 v1, v1, 0x2

    .line 210
    .line 211
    if-le v2, v1, :cond_c

    .line 212
    .line 213
    sub-int/2addr v2, v1

    .line 214
    add-int/lit8 v2, v2, -0x1

    .line 215
    .line 216
    invoke-virtual {v7, v8, v2}, Lׅ/bx;->Х(II)V

    .line 217
    .line 218
    .line 219
    :cond_c
    const-class v1, Ljava/lang/String;

    .line 220
    .line 221
    iget v2, v7, Lׅ/bx;->A:I

    .line 222
    .line 223
    invoke-static {v1, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    check-cast v1, [Ljava/lang/Object;

    .line 228
    .line 229
    iget-object v2, v7, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 230
    .line 231
    iget v3, v7, Lׅ/bx;->A:I

    .line 232
    .line 233
    invoke-static {v2, v8, v1, v8, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 234
    .line 235
    .line 236
    check-cast v1, [Ljava/lang/String;

    .line 237
    .line 238
    invoke-static {v1}, Lׅ/q20;->g([Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    sget-object v1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 242
    .line 243
    invoke-virtual {v1, v8}, Lׅ/m30;->c(Z)V

    .line 244
    .line 245
    .line 246
    iget-object v1, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 247
    .line 248
    const v2, 0x7f0d015d

    .line 249
    .line 250
    .line 251
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    const v2, 0x7f0d0644

    .line 256
    .line 257
    .line 258
    const/4 v3, 0x0

    .line 259
    invoke-interface {v1, v2, v8, v8, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    :cond_d
    :goto_6
    return-void
.end method
