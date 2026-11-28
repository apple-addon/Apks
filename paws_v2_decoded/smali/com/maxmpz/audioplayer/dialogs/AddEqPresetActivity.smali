.class public final Lcom/maxmpz/audioplayer/dialogs/AddEqPresetActivity;
.super Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;
.source "_"


# instance fields
.field public m:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final H()[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "eq_presets._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final K()V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->f:Lcom/maxmpz/widget/base/AutoCompleteTextView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->h:Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->isDialogCollapsedOrFinished()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_8

    .line 10
    .line 11
    if-eqz v0, :cond_8

    .line 12
    .line 13
    if-eqz v1, :cond_8

    .line 14
    .line 15
    const v2, 0x7f0d011a

    .line 16
    .line 17
    .line 18
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v1, :cond_8

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-lez v2, :cond_8

    .line 41
    .line 42
    const v2, 0x7f0d0037

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    new-instance v2, Landroid/content/ContentValues;

    .line 50
    .line 51
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 52
    .line 53
    .line 54
    const v4, 0x7f0d060d

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    const v5, 0x7f0d0615

    .line 62
    .line 63
    .line 64
    const-class v6, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;

    .line 65
    .line 66
    invoke-static {v6, v4, v5}, Lׅ/tt0;->p(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;

    .line 71
    .line 72
    invoke-virtual {v4, v2}, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->B(Landroid/content/ContentValues;)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    const v5, 0x7f0d0035

    .line 77
    .line 78
    .line 79
    invoke-static {p0, v5}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    const v6, 0x7f0d047b

    .line 84
    .line 85
    .line 86
    invoke-interface {v5, v6}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    const-string v6, "eq_presets.name"

    .line 91
    .line 92
    invoke-static {v6}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {v2, v6, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    instance-of v0, v1, Ljava/lang/String;

    .line 100
    .line 101
    const-string v6, "eq_presets._data"

    .line 102
    .line 103
    if-eqz v0, :cond_0

    .line 104
    .line 105
    invoke-static {v6}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v1, Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v2, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_0
    instance-of v0, v1, Lׅ/r71;

    .line 116
    .line 117
    if-eqz v0, :cond_8

    .line 118
    .line 119
    const-string v0, "eq_presets.data_blob"

    .line 120
    .line 121
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v1, Lׅ/r71;

    .line 126
    .line 127
    invoke-virtual {v1}, Lׅ/iv0;->y()[B

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v2, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 132
    .line 133
    .line 134
    invoke-static {v6}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    const-string v1, ""

    .line 139
    .line 140
    invoke-virtual {v2, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    :goto_0
    const-string v0, "parametric"

    .line 144
    .line 145
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-eqz v5, :cond_1

    .line 150
    .line 151
    const-string v1, "1"

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_1
    const-string v1, "0"

    .line 155
    .line 156
    :goto_1
    invoke-virtual {v2, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    iget-wide v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 160
    .line 161
    const-wide/16 v5, 0x0

    .line 162
    .line 163
    const/4 v7, 0x0

    .line 164
    const/4 v8, 0x1

    .line 165
    cmp-long v9, v0, v5

    .line 166
    .line 167
    if-eqz v9, :cond_2

    .line 168
    .line 169
    const/4 v9, 0x1

    .line 170
    goto :goto_2

    .line 171
    :cond_2
    const/4 v9, 0x0

    .line 172
    :goto_2
    const/4 v10, 0x0

    .line 173
    if-eqz v9, :cond_3

    .line 174
    .line 175
    new-array v11, v8, [J

    .line 176
    .line 177
    aput-wide v0, v11, v7

    .line 178
    .line 179
    :goto_3
    const/4 v0, 0x1

    .line 180
    goto :goto_4

    .line 181
    :cond_3
    move-object v11, v10

    .line 182
    goto :goto_3

    .line 183
    :goto_4
    new-instance v8, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 184
    .line 185
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/dialogs/AddEqPresetActivity;->p(Z)Landroid/net/Uri;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-direct {v8, v1, v11, v2, v10}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 190
    .line 191
    .line 192
    if-nez v9, :cond_4

    .line 193
    .line 194
    if-eqz v4, :cond_5

    .line 195
    .line 196
    :cond_4
    const/4 v7, 0x1

    .line 197
    :cond_5
    new-instance v0, Lׅ/s71;

    .line 198
    .line 199
    new-instance v1, Lׅ/yz;

    .line 200
    .line 201
    const/4 v2, 0x7

    .line 202
    invoke-direct {v1, v2, v5, v6}, Lׅ/yz;-><init>(IJ)V

    .line 203
    .line 204
    .line 205
    if-eqz v7, :cond_6

    .line 206
    .line 207
    const-string v10, "eq_preset_song_bind_data"

    .line 208
    .line 209
    :cond_6
    const v2, 0x7f0d00ff

    .line 210
    .line 211
    .line 212
    invoke-direct {v0, v2, v1, v10}, Lׅ/s71;-><init>(ILׅ/rv0;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    iput-object v0, v8, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 216
    .line 217
    if-eqz v9, :cond_7

    .line 218
    .line 219
    const v0, 0x7f0d006d

    .line 220
    .line 221
    .line 222
    const v5, 0x7f0d006d

    .line 223
    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_7
    const v0, 0x7f0d0082

    .line 227
    .line 228
    .line 229
    const v5, 0x7f0d0082

    .line 230
    .line 231
    .line 232
    :goto_5
    const/4 v6, 0x0

    .line 233
    const/4 v7, 0x0

    .line 234
    move-object v4, p0

    .line 235
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    const/4 v0, -0x1

    .line 239
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :cond_8
    move-object v4, p0

    .line 247
    return-void
.end method

.method public final P()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "name=? COLLATE NOCASE AND parametric=?"

    .line 2
    .line 3
    return-object v0
.end method

.method public final o(Lcom/maxmpz/widget/StateBus;)V
    .locals 5

    .line 1
    const v0, 0x7f0d0035

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0d047b

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/AddEqPresetActivity;->m:Z

    .line 16
    .line 17
    const v0, 0x7f0d0119

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 25
    .line 26
    const-wide/16 v2, 0x0

    .line 27
    .line 28
    cmp-long v4, v0, v2

    .line 29
    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    const v0, 0x7f0d0118

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->j:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->k:Lׅ/r8;

    .line 42
    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    invoke-virtual {p1}, Lׅ/ez0;->В()V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0277

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const v0, 0x7f0804ac

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final p(Z)Landroid/net/Uri;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "RestLibrary"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lׅ/bf1;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 30
    .line 31
    const-wide/16 v3, 0x0

    .line 32
    .line 33
    cmp-long p1, v1, v3

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 50
    .line 51
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public final К(Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    const-string v0, " parametric=? AND type!=20 AND "

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/dialogs/AddEqPresetActivity;->m:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const-string p1, "1"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string p1, "0"

    .line 14
    .line 15
    :goto_0
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final О()V
    .locals 4

    .line 1
    const v0, 0x7f0d060d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0d0615

    .line 9
    .line 10
    .line 11
    const-class v2, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;

    .line 12
    .line 13
    invoke-static {v2, v0, v1}, Lׅ/tt0;->p(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;

    .line 18
    .line 19
    iget-wide v1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    iput-boolean v3, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->p:Z

    .line 23
    .line 24
    iput-boolean v3, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->О:Z

    .line 25
    .line 26
    iput-wide v1, v0, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->y:J

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/EqPresetsBehavior;->А()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final Р(Lׅ/qc;)[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p1, p1, Lׅ/qc;->В:Ljava/lang/String;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/AddEqPresetActivity;->m:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "1"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "0"

    .line 11
    .line 12
    :goto_0
    filled-new-array {p1, v0}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final р()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "eq_presets"

    .line 2
    .line 3
    return-object v0
.end method
