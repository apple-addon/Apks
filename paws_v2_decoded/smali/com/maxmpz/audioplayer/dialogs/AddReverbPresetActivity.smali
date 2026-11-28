.class public Lcom/maxmpz/audioplayer/dialogs/AddReverbPresetActivity;
.super Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;
.source "_"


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
    const-string v0, "reverb_presets._id"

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
    .locals 13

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
    if-nez v2, :cond_4

    .line 10
    .line 11
    if-eqz v0, :cond_4

    .line 12
    .line 13
    if-eqz v1, :cond_4

    .line 14
    .line 15
    const v2, 0x7f0d011d

    .line 16
    .line 17
    .line 18
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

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
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_4

    .line 39
    .line 40
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_4

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-string v3, "RestLibrary"

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lׅ/bf1;

    .line 57
    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    invoke-virtual {v2}, Lׅ/bf1;->getReverbPresets()Lׅ/vh1;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const v3, 0x7f0d0037

    .line 69
    .line 70
    .line 71
    invoke-static {p0, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    new-instance v3, Landroid/content/ContentValues;

    .line 76
    .line 77
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v5, "reverb_presets.name"

    .line 81
    .line 82
    invoke-static {v5}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v3, v5, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v5, "reverb_presets._data"

    .line 90
    .line 91
    invoke-static {v5}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-virtual {v3, v5, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-wide v5, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    const/4 v8, 0x1

    .line 102
    const-wide/16 v9, 0x0

    .line 103
    .line 104
    cmp-long v11, v5, v9

    .line 105
    .line 106
    if-eqz v11, :cond_0

    .line 107
    .line 108
    const/4 v11, 0x1

    .line 109
    goto :goto_0

    .line 110
    :cond_0
    const/4 v11, 0x0

    .line 111
    :goto_0
    const/4 v12, 0x0

    .line 112
    if-eqz v11, :cond_1

    .line 113
    .line 114
    new-array v8, v8, [J

    .line 115
    .line 116
    aput-wide v5, v8, v7

    .line 117
    .line 118
    :goto_1
    move-wide v5, v9

    .line 119
    goto :goto_2

    .line 120
    :cond_1
    move-object v8, v12

    .line 121
    goto :goto_1

    .line 122
    :goto_2
    new-instance v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 123
    .line 124
    invoke-direct {v9, v2, v8, v3, v12}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 125
    .line 126
    .line 127
    new-instance v2, Lׅ/s71;

    .line 128
    .line 129
    new-instance v3, Lׅ/zi1;

    .line 130
    .line 131
    invoke-direct {v3, v5, v6, v0, v1}, Lׅ/zi1;-><init>(JLjava/lang/String;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    const v0, 0x7f0d0100

    .line 135
    .line 136
    .line 137
    invoke-direct {v2, v0, v3, v12}, Lׅ/s71;-><init>(ILׅ/rv0;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    iput-object v2, v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->K:Lׅ/uy1;

    .line 141
    .line 142
    if-eqz v11, :cond_2

    .line 143
    .line 144
    const v0, 0x7f0d006d

    .line 145
    .line 146
    .line 147
    const v6, 0x7f0d006d

    .line 148
    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_2
    const v0, 0x7f0d0082

    .line 152
    .line 153
    .line 154
    const v6, 0x7f0d0082

    .line 155
    .line 156
    .line 157
    :goto_3
    const/4 v7, 0x0

    .line 158
    const/4 v8, 0x0

    .line 159
    move-object v5, p0

    .line 160
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    const/4 v0, -0x1

    .line 164
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_3
    move-object v5, p0

    .line 172
    new-instance v0, Ljava/lang/AssertionError;

    .line 173
    .line 174
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 175
    .line 176
    .line 177
    throw v0

    .line 178
    :cond_4
    move-object v5, p0

    .line 179
    return-void
.end method

.method public final o(Lcom/maxmpz/widget/StateBus;)V
    .locals 5

    .line 1
    const v0, 0x7f0d011c

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    iput-wide v0, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->i:J

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    const v0, 0x7f0d011b

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;->j:Ljava/lang/String;

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final p(Z)Landroid/net/Uri;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "RestLibrary"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lׅ/bf1;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lׅ/bf1;->getReverbPresets()Lׅ/vh1;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 27
    .line 28
    .line 29
    throw p1
.end method

.method public final р()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "reverb_presets"

    .line 2
    .line 3
    return-object v0
.end method
