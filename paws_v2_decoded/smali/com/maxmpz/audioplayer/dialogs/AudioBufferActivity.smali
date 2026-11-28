.class public Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;
.super Lcom/maxmpz/audioplayer/BaseDialogActivity;
.source "_"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# instance fields
.field public f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

.field public g:Landroid/widget/SeekBar;

.field public h:Landroid/widget/SeekBar;

.field public i:[I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:Ljava/lang/String;

.field public s:Landroid/widget/Spinner;

.field public t:I

.field public u:I

.field public v:Lׅ/jg0;

.field public w:Lׅ/ig0;

.field public z:Lׅ/x10;


# direct methods
.method public constructor <init>()V
    .locals 9

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/ig0;

    .line 5
    .line 6
    const/16 v7, 0x8

    .line 7
    .line 8
    const/4 v8, 0x1

    .line 9
    const/16 v1, 0xa

    .line 10
    .line 11
    const/16 v2, 0x64

    .line 12
    .line 13
    const/16 v3, 0x12

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    const/16 v5, 0x8

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    invoke-direct/range {v0 .. v8}, Lׅ/ig0;-><init>(IIIIIIIZ)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final K()V
    .locals 5

    .line 1
    const v0, 0x7f0d023f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->o:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    const v3, 0x7f0d00af

    .line 17
    .line 18
    .line 19
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget-object v3, p0, Lcom/maxmpz/audioplayer/common/BaseActivity;->o:Lcom/maxmpz/widget/StateBus;

    .line 24
    .line 25
    const v4, 0x7f0d00ba

    .line 26
    .line 27
    .line 28
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const-string v4, "~"

    .line 33
    .line 34
    if-lez v2, :cond_0

    .line 35
    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object v2, v4

    .line 42
    :goto_0
    if-lez v3, :cond_1

    .line 43
    .line 44
    invoke-static {v3}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    :cond_1
    const/4 v3, 0x2

    .line 49
    new-array v3, v3, [Ljava/lang/Object;

    .line 50
    .line 51
    aput-object v2, v3, v1

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    aput-object v4, v3, v1

    .line 55
    .line 56
    const v1, 0x7f08022d

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    const v0, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    if-eq p2, v0, :cond_0

    .line 5
    .line 6
    const v0, 0x7f0d0092

    .line 7
    .line 8
    .line 9
    if-eq p2, v0, :cond_0

    .line 10
    .line 11
    const v0, 0x7f0d0097

    .line 12
    .line 13
    .line 14
    if-ne p2, v0, :cond_1

    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->K()V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->z:Lׅ/x10;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 16
    .line 17
    iget v0, v0, Lׅ/ig0;->B:I

    .line 18
    .line 19
    iget v1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->j:I

    .line 20
    .line 21
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iget-object p1, p1, Lׅ/x10;->Р:Lׅ/ci0;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lׅ/zf0;->у(I)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->z:Lׅ/x10;

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    iget v1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->k:I

    .line 34
    .line 35
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object p1, p1, Lׅ/x10;->P:Lׅ/ci0;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lׅ/zf0;->у(I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->z:Lׅ/x10;

    .line 45
    .line 46
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->l:I

    .line 47
    .line 48
    iget-object p1, p1, Lׅ/x10;->H:Lׅ/ci0;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lׅ/zf0;->у(I)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->z:Lׅ/x10;

    .line 54
    .line 55
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->m:I

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iget-object p1, p1, Lׅ/x10;->р:Lׅ/ci0;

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lׅ/zf0;->у(I)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->z:Lׅ/x10;

    .line 68
    .line 69
    invoke-virtual {p1, v1}, Lׅ/m30;->c(Z)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Lׅ/lz0;

    .line 73
    .line 74
    iget-object v5, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->n:Ljava/lang/String;

    .line 75
    .line 76
    iget v3, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->u:I

    .line 77
    .line 78
    iget-object v6, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->r:Ljava/lang/String;

    .line 79
    .line 80
    const/4 v7, 0x1

    .line 81
    const-string v4, "AudioBufferActivity"

    .line 82
    .line 83
    invoke-direct/range {v2 .. v7}, Lׅ/lz0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 84
    .line 85
    .line 86
    const p1, 0x7f0d0034

    .line 87
    .line 88
    .line 89
    invoke-static {p0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const/16 v5, 0x1001

    .line 94
    .line 95
    const/4 v6, 0x0

    .line 96
    const v4, 0x7f0d00d2

    .line 97
    .line 98
    .line 99
    move-object v3, p0

    .line 100
    move-object v7, v2

    .line 101
    move-object v2, p1

    .line 102
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_1
    const v0, 0x7f0d0233

    .line 110
    .line 111
    .line 112
    if-ne p1, v0, :cond_2

    .line 113
    .line 114
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 115
    .line 116
    .line 117
    :cond_2
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 13

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    sget-object p1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 22
    .line 23
    :cond_1
    const-string v0, "__debug"

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const-string v2, "device"

    .line 31
    .line 32
    const-string v3, "uniqName"

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const-string v0, "com.maxmpz.audioplayer/output.at"

    .line 37
    .line 38
    invoke-virtual {p1, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "headset"

    .line 42
    .line 43
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->n:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->q:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->n:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const-string v2, "AudioBufferActivity"

    .line 65
    .line 66
    if-nez v0, :cond_3

    .line 67
    .line 68
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->q:Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    :cond_3
    move-object v4, p0

    .line 77
    goto/16 :goto_7

    .line 78
    .line 79
    :cond_4
    const-string v0, "profileName"

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->r:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string v0, "__NativePluginManager"

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->n:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    if-nez v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 108
    .line 109
    .line 110
    const-string p1, "!nativePluginInfo"

    .line 111
    .line 112
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_5
    iget v3, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 117
    .line 118
    invoke-virtual {p1, v3}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х(I)Lׅ/b51;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    if-nez v3, :cond_6

    .line 123
    .line 124
    const-string p1, "!pluginInfo"

    .line 125
    .line 126
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_6
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->v:Lׅ/jg0;

    .line 140
    .line 141
    instance-of p1, p1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 142
    .line 143
    if-eqz p1, :cond_7

    .line 144
    .line 145
    new-instance v4, Lׅ/ig0;

    .line 146
    .line 147
    const/4 v11, -0x1

    .line 148
    const/4 v12, 0x0

    .line 149
    const/16 v5, 0x3e8

    .line 150
    .line 151
    const/16 v6, 0xfa0

    .line 152
    .line 153
    const/16 v7, 0x1e

    .line 154
    .line 155
    const/4 v8, -0x1

    .line 156
    const/4 v9, -0x1

    .line 157
    const/4 v10, -0x1

    .line 158
    invoke-direct/range {v4 .. v12}, Lׅ/ig0;-><init>(IIIIIIIZ)V

    .line 159
    .line 160
    .line 161
    iput-object v4, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 162
    .line 163
    :cond_7
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->q:Ljava/lang/String;

    .line 164
    .line 165
    invoke-static {p1}, Lׅ/cz0;->X(Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    iput p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->u:I

    .line 170
    .line 171
    const p1, 0x7f08057a

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 175
    .line 176
    .line 177
    const p1, 0x7f0806dc

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-virtual {v3, p0}, Lׅ/b51;->В(Landroid/content/Context;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    iget p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->u:I

    .line 189
    .line 190
    invoke-static {p0, p1}, Lׅ/f11;->у(Landroid/content/Context;I)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    const/4 v8, 0x1

    .line 195
    const/4 v9, 0x1

    .line 196
    move-object v4, p0

    .line 197
    invoke-static/range {v4 .. v9}, Lׅ/qa0;->х(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/CharSequence;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    const v0, 0x7f0d023c

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Landroid/widget/TextView;

    .line 209
    .line 210
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 211
    .line 212
    .line 213
    const p1, 0x7f0d0242

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    check-cast p1, Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 221
    .line 222
    iput-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 223
    .line 224
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 225
    .line 226
    iget v2, v0, Lׅ/ig0;->А:I

    .line 227
    .line 228
    const/4 v3, 0x2

    .line 229
    if-lt v2, v3, :cond_8

    .line 230
    .line 231
    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 232
    .line 233
    .line 234
    goto :goto_0

    .line 235
    :cond_8
    iget v2, v0, Lׅ/ig0;->В:I

    .line 236
    .line 237
    iget v0, v0, Lׅ/ig0;->B:I

    .line 238
    .line 239
    sub-int/2addr v2, v0

    .line 240
    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 241
    .line 242
    .line 243
    :goto_0
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 244
    .line 245
    invoke-virtual {p1, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 246
    .line 247
    .line 248
    const p1, 0x7f0d0245

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    check-cast p1, Landroid/widget/SeekBar;

    .line 256
    .line 257
    iput-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->g:Landroid/widget/SeekBar;

    .line 258
    .line 259
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 260
    .line 261
    iget v2, v0, Lׅ/ig0;->A:I

    .line 262
    .line 263
    const/16 v5, 0x8

    .line 264
    .line 265
    if-lez v2, :cond_9

    .line 266
    .line 267
    iget v0, v0, Lׅ/ig0;->х:I

    .line 268
    .line 269
    sub-int/2addr v2, v0

    .line 270
    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 271
    .line 272
    .line 273
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->g:Landroid/widget/SeekBar;

    .line 274
    .line 275
    invoke-virtual {p1, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 276
    .line 277
    .line 278
    goto :goto_1

    .line 279
    :cond_9
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 280
    .line 281
    .line 282
    const p1, 0x7f0d0243

    .line 283
    .line 284
    .line 285
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 290
    .line 291
    .line 292
    const p1, 0x7f0d04d6

    .line 293
    .line 294
    .line 295
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 300
    .line 301
    .line 302
    const p1, 0x7f0d0244

    .line 303
    .line 304
    .line 305
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 306
    .line 307
    .line 308
    move-result-object p1

    .line 309
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 310
    .line 311
    .line 312
    :goto_1
    const p1, 0x7f0d0248

    .line 313
    .line 314
    .line 315
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    check-cast p1, Landroid/widget/SeekBar;

    .line 320
    .line 321
    iput-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->h:Landroid/widget/SeekBar;

    .line 322
    .line 323
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 324
    .line 325
    iget v2, v0, Lׅ/ig0;->Х:I

    .line 326
    .line 327
    if-lez v2, :cond_a

    .line 328
    .line 329
    iget v0, v0, Lׅ/ig0;->X:I

    .line 330
    .line 331
    sub-int/2addr v2, v0

    .line 332
    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 333
    .line 334
    .line 335
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->h:Landroid/widget/SeekBar;

    .line 336
    .line 337
    invoke-virtual {p1, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 338
    .line 339
    .line 340
    goto :goto_2

    .line 341
    :cond_a
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 342
    .line 343
    .line 344
    const p1, 0x7f0d0246

    .line 345
    .line 346
    .line 347
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 352
    .line 353
    .line 354
    const p1, 0x7f0d04d7

    .line 355
    .line 356
    .line 357
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 362
    .line 363
    .line 364
    const p1, 0x7f0d0247

    .line 365
    .line 366
    .line 367
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 372
    .line 373
    .line 374
    :goto_2
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->n:Ljava/lang/String;

    .line 375
    .line 376
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->q:Ljava/lang/String;

    .line 377
    .line 378
    iget-object v2, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->r:Ljava/lang/String;

    .line 379
    .line 380
    invoke-static {p1, v0, v2}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 381
    .line 382
    .line 383
    move-result-object p1

    .line 384
    iput-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->z:Lׅ/x10;

    .line 385
    .line 386
    iget-object v0, p1, Lׅ/x10;->Р:Lׅ/ci0;

    .line 387
    .line 388
    iget v0, v0, Lׅ/zf0;->А:I

    .line 389
    .line 390
    iput v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->j:I

    .line 391
    .line 392
    iget-object v2, p1, Lׅ/x10;->P:Lׅ/ci0;

    .line 393
    .line 394
    iget v2, v2, Lׅ/zf0;->А:I

    .line 395
    .line 396
    iput v2, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->k:I

    .line 397
    .line 398
    iget-object v2, p1, Lׅ/x10;->H:Lׅ/ci0;

    .line 399
    .line 400
    iget v2, v2, Lׅ/zf0;->А:I

    .line 401
    .line 402
    iput v2, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->l:I

    .line 403
    .line 404
    iget-object p1, p1, Lׅ/x10;->р:Lׅ/ci0;

    .line 405
    .line 406
    iget p1, p1, Lׅ/zf0;->А:I

    .line 407
    .line 408
    iput p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->m:I

    .line 409
    .line 410
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 411
    .line 412
    iget v2, p1, Lׅ/ig0;->А:I

    .line 413
    .line 414
    if-lt v2, v3, :cond_b

    .line 415
    .line 416
    iget-object v3, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 417
    .line 418
    iget v6, p1, Lׅ/ig0;->B:I

    .line 419
    .line 420
    iget p1, p1, Lׅ/ig0;->В:I

    .line 421
    .line 422
    sub-int/2addr p1, v6

    .line 423
    int-to-float p1, p1

    .line 424
    int-to-float v2, v2

    .line 425
    div-float/2addr p1, v2

    .line 426
    sub-int/2addr v0, v6

    .line 427
    int-to-float v0, v0

    .line 428
    div-float/2addr v0, p1

    .line 429
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 430
    .line 431
    .line 432
    move-result p1

    .line 433
    invoke-virtual {v3, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 434
    .line 435
    .line 436
    goto :goto_3

    .line 437
    :cond_b
    iget-object v2, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 438
    .line 439
    iget p1, p1, Lׅ/ig0;->B:I

    .line 440
    .line 441
    sub-int/2addr v0, p1

    .line 442
    invoke-virtual {v2, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 443
    .line 444
    .line 445
    :goto_3
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 446
    .line 447
    iget v0, p1, Lׅ/ig0;->A:I

    .line 448
    .line 449
    if-lez v0, :cond_c

    .line 450
    .line 451
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->g:Landroid/widget/SeekBar;

    .line 452
    .line 453
    iget v2, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->k:I

    .line 454
    .line 455
    iget p1, p1, Lׅ/ig0;->х:I

    .line 456
    .line 457
    sub-int/2addr v2, p1

    .line 458
    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 459
    .line 460
    .line 461
    :cond_c
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 462
    .line 463
    iget v0, p1, Lׅ/ig0;->Х:I

    .line 464
    .line 465
    if-lez v0, :cond_d

    .line 466
    .line 467
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->h:Landroid/widget/SeekBar;

    .line 468
    .line 469
    iget v2, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->m:I

    .line 470
    .line 471
    iget p1, p1, Lׅ/ig0;->X:I

    .line 472
    .line 473
    sub-int/2addr v2, p1

    .line 474
    invoke-virtual {v0, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 475
    .line 476
    .line 477
    :cond_d
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 478
    .line 479
    .line 480
    move-result-object p1

    .line 481
    const v0, 0x7f0f003a

    .line 482
    .line 483
    .line 484
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 485
    .line 486
    .line 487
    move-result-object p1

    .line 488
    iput-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->i:[I

    .line 489
    .line 490
    const p1, 0x7f0d023d

    .line 491
    .line 492
    .line 493
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 494
    .line 495
    .line 496
    move-result-object p1

    .line 497
    check-cast p1, Landroid/widget/Spinner;

    .line 498
    .line 499
    iput-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->s:Landroid/widget/Spinner;

    .line 500
    .line 501
    iput v1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->t:I

    .line 502
    .line 503
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 504
    .line 505
    iget-boolean v0, v0, Lׅ/ig0;->x:Z

    .line 506
    .line 507
    if-eqz v0, :cond_11

    .line 508
    .line 509
    const v0, 0x7f0f0039

    .line 510
    .line 511
    .line 512
    const v2, 0x1090008

    .line 513
    .line 514
    .line 515
    invoke-static {p0, v0, v2}, Landroid/widget/ArrayAdapter;->createFromResource(Landroid/content/Context;II)Landroid/widget/ArrayAdapter;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    const v2, 0x1090009

    .line 520
    .line 521
    .line 522
    invoke-virtual {v0, v2}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {p1, p0}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 529
    .line 530
    .line 531
    const/4 v0, 0x0

    .line 532
    const/4 v2, 0x0

    .line 533
    :goto_4
    iget-object v3, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->i:[I

    .line 534
    .line 535
    array-length v5, v3

    .line 536
    if-ge v0, v5, :cond_10

    .line 537
    .line 538
    iget v5, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->l:I

    .line 539
    .line 540
    aget v3, v3, v0

    .line 541
    .line 542
    if-ne v5, v3, :cond_e

    .line 543
    .line 544
    move v2, v0

    .line 545
    goto :goto_5

    .line 546
    :cond_e
    if-nez v3, :cond_f

    .line 547
    .line 548
    iput v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->t:I

    .line 549
    .line 550
    :cond_f
    :goto_5
    add-int/lit8 v0, v0, 0x1

    .line 551
    .line 552
    goto :goto_4

    .line 553
    :cond_10
    invoke-virtual {p1, v2}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 554
    .line 555
    .line 556
    goto :goto_6

    .line 557
    :cond_11
    invoke-virtual {p1, v5}, Landroid/view/View;->setVisibility(I)V

    .line 558
    .line 559
    .line 560
    :goto_6
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 561
    .line 562
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 563
    .line 564
    .line 565
    move-result v0

    .line 566
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->К(Landroid/widget/SeekBar;I)V

    .line 567
    .line 568
    .line 569
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->g:Landroid/widget/SeekBar;

    .line 570
    .line 571
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 572
    .line 573
    .line 574
    move-result v0

    .line 575
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->К(Landroid/widget/SeekBar;I)V

    .line 576
    .line 577
    .line 578
    iget-object p1, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->h:Landroid/widget/SeekBar;

    .line 579
    .line 580
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 581
    .line 582
    .line 583
    move-result v0

    .line 584
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->К(Landroid/widget/SeekBar;I)V

    .line 585
    .line 586
    .line 587
    const p1, 0x7f0d0234

    .line 588
    .line 589
    .line 590
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 591
    .line 592
    .line 593
    move-result-object p1

    .line 594
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 595
    .line 596
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 597
    .line 598
    .line 599
    const v0, 0x7f080001

    .line 600
    .line 601
    .line 602
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 606
    .line 607
    .line 608
    const p1, 0x7f0d0233

    .line 609
    .line 610
    .line 611
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 612
    .line 613
    .line 614
    move-result-object p1

    .line 615
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 616
    .line 617
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 618
    .line 619
    .line 620
    const v0, 0x7f080169

    .line 621
    .line 622
    .line 623
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 624
    .line 625
    .line 626
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 627
    .line 628
    .line 629
    const p1, 0x7f0d0232

    .line 630
    .line 631
    .line 632
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->hideButton(I)Lcom/maxmpz/widget/base/FastButton;

    .line 633
    .line 634
    .line 635
    invoke-virtual {p0, v1}, Landroid/app/Activity;->setResult(I)V

    .line 636
    .line 637
    .line 638
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->K()V

    .line 639
    .line 640
    .line 641
    return-void

    .line 642
    :goto_7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 643
    .line 644
    const-string v0, "!mUniqName="

    .line 645
    .line 646
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 647
    .line 648
    .line 649
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->n:Ljava/lang/String;

    .line 650
    .line 651
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    const-string v0, " !mDevice="

    .line 655
    .line 656
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    iget-object v0, v4, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->q:Ljava/lang/String;

    .line 660
    .line 661
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 665
    .line 666
    .line 667
    move-result-object p1

    .line 668
    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 669
    .line 670
    .line 671
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 672
    .line 673
    .line 674
    return-void
.end method

.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->i:[I

    .line 2
    .line 3
    aget p1, p1, p3

    .line 4
    .line 5
    iput p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->l:I

    .line 6
    .line 7
    iget-object p2, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->n:Ljava/lang/String;

    .line 8
    .line 9
    iget p3, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->u:I

    .line 10
    .line 11
    const/4 p4, 0x2

    .line 12
    const/4 p5, 0x1

    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p1, :cond_4

    .line 15
    .line 16
    if-eq p1, p5, :cond_3

    .line 17
    .line 18
    if-eq p1, p4, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    if-eq p1, v1, :cond_0

    .line 25
    .line 26
    const-string p2, "bad bufPreset="

    .line 27
    .line 28
    invoke-static {p1, p2}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string p2, "OutputPrefs"

    .line 33
    .line 34
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    sget-object p1, Lׅ/jz0;->y:Lׅ/jz0;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    sget-object p1, Lׅ/jz0;->x:Lׅ/jz0;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    sget-object p1, Lׅ/jz0;->X:Lׅ/jz0;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    sget-object p1, Lׅ/jz0;->Х:Lׅ/jz0;

    .line 48
    .line 49
    :goto_0
    invoke-virtual {p1, p3, p2}, Lׅ/jz0;->B(ILjava/lang/String;)Lׅ/jz0;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 54
    .line 55
    invoke-virtual {p1, p5}, Landroid/view/View;->setEnabled(Z)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->g:Landroid/widget/SeekBar;

    .line 59
    .line 60
    invoke-virtual {p1, p5}, Landroid/view/View;->setEnabled(Z)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->h:Landroid/widget/SeekBar;

    .line 64
    .line 65
    invoke-virtual {p1, p5}, Landroid/view/View;->setEnabled(Z)V

    .line 66
    .line 67
    .line 68
    if-eqz v0, :cond_8

    .line 69
    .line 70
    iget p1, v0, Lׅ/jz0;->B:I

    .line 71
    .line 72
    iget-object p2, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 73
    .line 74
    iget p3, p2, Lׅ/ig0;->А:I

    .line 75
    .line 76
    if-lt p3, p4, :cond_5

    .line 77
    .line 78
    iget-object p4, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 79
    .line 80
    iget p5, p2, Lׅ/ig0;->B:I

    .line 81
    .line 82
    iget p2, p2, Lׅ/ig0;->В:I

    .line 83
    .line 84
    sub-int/2addr p2, p5

    .line 85
    int-to-float p2, p2

    .line 86
    int-to-float p3, p3

    .line 87
    div-float/2addr p2, p3

    .line 88
    sub-int/2addr p1, p5

    .line 89
    int-to-float p1, p1

    .line 90
    div-float/2addr p1, p2

    .line 91
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    invoke-virtual {p4, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_5
    iget-object p3, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 100
    .line 101
    iget p2, p2, Lׅ/ig0;->B:I

    .line 102
    .line 103
    sub-int/2addr p1, p2

    .line 104
    invoke-virtual {p3, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 105
    .line 106
    .line 107
    :goto_2
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 108
    .line 109
    iget p2, p1, Lׅ/ig0;->A:I

    .line 110
    .line 111
    if-lez p2, :cond_6

    .line 112
    .line 113
    iget-object p2, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->g:Landroid/widget/SeekBar;

    .line 114
    .line 115
    iget p3, v0, Lׅ/jz0;->А:I

    .line 116
    .line 117
    iget p1, p1, Lׅ/ig0;->х:I

    .line 118
    .line 119
    sub-int/2addr p3, p1

    .line 120
    invoke-virtual {p2, p3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 121
    .line 122
    .line 123
    :cond_6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 124
    .line 125
    iget p2, p1, Lׅ/ig0;->Х:I

    .line 126
    .line 127
    if-lez p2, :cond_7

    .line 128
    .line 129
    iget-object p2, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->h:Landroid/widget/SeekBar;

    .line 130
    .line 131
    iget p3, v0, Lׅ/jz0;->A:I

    .line 132
    .line 133
    iget p1, p1, Lׅ/ig0;->X:I

    .line 134
    .line 135
    sub-int/2addr p3, p1

    .line 136
    invoke-virtual {p2, p3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 137
    .line 138
    .line 139
    :cond_7
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->f:Lcom/maxmpz/audioplayer/widget/TickSeekBar;

    .line 140
    .line 141
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->К(Landroid/widget/SeekBar;I)V

    .line 146
    .line 147
    .line 148
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->g:Landroid/widget/SeekBar;

    .line 149
    .line 150
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->К(Landroid/widget/SeekBar;I)V

    .line 155
    .line 156
    .line 157
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->h:Landroid/widget/SeekBar;

    .line 158
    .line 159
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->К(Landroid/widget/SeekBar;I)V

    .line 164
    .line 165
    .line 166
    :cond_8
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 1

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget p3, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->l:I

    .line 5
    .line 6
    if-eqz p3, :cond_1

    .line 7
    .line 8
    iget-object p3, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 9
    .line 10
    iget-boolean p3, p3, Lׅ/ig0;->x:Z

    .line 11
    .line 12
    if-eqz p3, :cond_1

    .line 13
    .line 14
    const/4 p3, 0x0

    .line 15
    iput p3, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->l:I

    .line 16
    .line 17
    iget-object p3, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->s:Landroid/widget/Spinner;

    .line 18
    .line 19
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->t:I

    .line 20
    .line 21
    invoke-virtual {p3, v0}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->К(Landroid/widget/SeekBar;I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final К(Landroid/widget/SeekBar;I)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d0242

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 11
    .line 12
    iget v0, p1, Lׅ/ig0;->А:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    iget v1, p1, Lׅ/ig0;->B:I

    .line 18
    .line 19
    iget p1, p1, Lׅ/ig0;->В:I

    .line 20
    .line 21
    sub-int/2addr p1, v1

    .line 22
    int-to-float p1, p1

    .line 23
    int-to-float v0, v0

    .line 24
    div-float/2addr p1, v0

    .line 25
    int-to-float p2, p2

    .line 26
    mul-float p2, p2, p1

    .line 27
    .line 28
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    add-int/2addr p1, v1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget p1, p1, Lׅ/ig0;->B:I

    .line 35
    .line 36
    add-int/2addr p1, p2

    .line 37
    :goto_0
    const p2, 0x7f0d0241

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Landroid/widget/TextView;

    .line 45
    .line 46
    const v0, 0x7f0801ec

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1, v0}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    iput p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->j:I

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    const v0, 0x7f0d0245

    .line 68
    .line 69
    .line 70
    const/16 v1, 0xa

    .line 71
    .line 72
    if-ne p1, v0, :cond_2

    .line 73
    .line 74
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 75
    .line 76
    iget p1, p1, Lׅ/ig0;->х:I

    .line 77
    .line 78
    add-int/2addr p2, p1

    .line 79
    const p1, 0x7f0d0244

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Landroid/widget/TextView;

    .line 87
    .line 88
    invoke-static {p2, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 93
    .line 94
    .line 95
    iput p2, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->k:I

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_2
    const v0, 0x7f0d0248

    .line 99
    .line 100
    .line 101
    if-ne p1, v0, :cond_3

    .line 102
    .line 103
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->w:Lׅ/ig0;

    .line 104
    .line 105
    iget p1, p1, Lׅ/ig0;->X:I

    .line 106
    .line 107
    add-int/2addr p2, p1

    .line 108
    const p1, 0x7f0d0247

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Landroid/widget/TextView;

    .line 116
    .line 117
    invoke-static {p2, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 122
    .line 123
    .line 124
    iput p2, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->m:I

    .line 125
    .line 126
    :cond_3
    :goto_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->v:Lׅ/jg0;

    .line 127
    .line 128
    instance-of p1, p1, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 129
    .line 130
    const/4 p2, 0x1

    .line 131
    if-eqz p1, :cond_4

    .line 132
    .line 133
    iget p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->j:I

    .line 134
    .line 135
    add-int/lit16 p1, p1, 0xc8

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_4
    iget p1, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->j:I

    .line 139
    .line 140
    iget v0, p0, Lcom/maxmpz/audioplayer/dialogs/AudioBufferActivity;->k:I

    .line 141
    .line 142
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    add-int/2addr v0, p2

    .line 147
    mul-int p1, p1, v0

    .line 148
    .line 149
    :goto_2
    const v0, 0x7f0d023e

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Landroid/widget/TextView;

    .line 157
    .line 158
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    new-array p2, p2, [Ljava/lang/Object;

    .line 163
    .line 164
    const/4 v1, 0x0

    .line 165
    aput-object p1, p2, v1

    .line 166
    .line 167
    const p1, 0x7f080371

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    return-void
.end method
