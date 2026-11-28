.class public final synthetic Lׅ/gr0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/gr0;->B:I

    iput-object p1, p0, Lׅ/gr0;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/gr0;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/gr0;->x:Ljava/lang/Object;

    iput-object p4, p0, Lׅ/gr0;->y:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Thread;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/ArrayList;Lׅ/ka1;)V
    .locals 1

    .line 2
    const/4 v0, 0x4

    iput v0, p0, Lׅ/gr0;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/gr0;->A:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/gr0;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/gr0;->y:Ljava/lang/Object;

    iput-object p4, p0, Lׅ/gr0;->x:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/gr0;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lׅ/gr0;->A:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Ljava/lang/Thread;

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/gr0;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/gr0;->y:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v2, Ljava/util/ArrayList;

    .line 18
    .line 19
    iget-object v3, p0, Lׅ/gr0;->x:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v3, Lׅ/ka1;

    .line 22
    .line 23
    new-instance v4, Lׅ/xp;

    .line 24
    .line 25
    invoke-direct {v4}, Lׅ/xp;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v5, Lׅ/gk1;

    .line 29
    .line 30
    invoke-direct {v5}, Lׅ/gk1;-><init>()V

    .line 31
    .line 32
    .line 33
    :goto_0
    :try_start_0
    invoke-virtual {v0}, Ljava/lang/Thread;->isInterrupted()Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-nez v6, :cond_0

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-ge v6, v7, :cond_0

    .line 48
    .line 49
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    check-cast v6, Lׅ/pw1;

    .line 54
    .line 55
    iget-object v7, v6, Lׅ/pw1;->x:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v3, v7, v5, v4}, Lׅ/ka1;->у(Ljava/lang/String;Lׅ/gk1;Lׅ/xp;)Lׅ/uw1;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    iput-object v7, v6, Lׅ/pw1;->y:Lׅ/uw1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    const/4 v0, 0x0

    .line 67
    invoke-static {v5, v0}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :goto_1
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 72
    :catchall_1
    move-exception v1

    .line 73
    invoke-static {v5, v0}, Lkotlin/text/CharsKt;->closeFinally(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    throw v1

    .line 77
    :pswitch_0
    iget-object v0, p0, Lׅ/gr0;->A:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 80
    .line 81
    iget-object v2, p0, Lׅ/gr0;->X:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v2, Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;

    .line 84
    .line 85
    iget-object v3, p0, Lׅ/gr0;->x:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v3, Landroid/widget/ListView;

    .line 88
    .line 89
    iget-object v4, p0, Lׅ/gr0;->y:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v4, Landroid/app/ActionBar;

    .line 92
    .line 93
    sget-object v5, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->c:Ljava/lang/String;

    .line 94
    .line 95
    iget-object v2, v2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 96
    .line 97
    new-instance v5, Lׅ/ka1;

    .line 98
    .line 99
    const/4 v6, 0x5

    .line 100
    invoke-direct {v5, v3, v6, v4}, Lׅ/ka1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    const v3, 0x7f0d0032

    .line 104
    .line 105
    .line 106
    const/high16 v4, 0x3e800000    # 0.25f

    .line 107
    .line 108
    const/4 v6, 0x0

    .line 109
    invoke-virtual {v2, v3, v4, v6, v5}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 110
    .line 111
    .line 112
    iget-object v2, v0, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->o:Lׅ/fo1;

    .line 113
    .line 114
    if-nez v2, :cond_1

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_1
    iget-object v2, v2, Lׅ/fo1;->А:Lcom/maxmpz/widget/base/EditText;

    .line 118
    .line 119
    invoke-virtual {v0}, Landroid/app/Activity;->hasWindowFocus()Z

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-eqz v3, :cond_2

    .line 124
    .line 125
    invoke-virtual {v2}, Landroid/widget/EditText;->selectAll()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2}, Landroid/view/View;->requestFocus()Z

    .line 129
    .line 130
    .line 131
    :try_start_2
    const-string v3, "input_method"

    .line 132
    .line 133
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 138
    .line 139
    invoke-virtual {v0, v2, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 140
    .line 141
    .line 142
    :catchall_2
    :cond_2
    :goto_2
    return-void

    .line 143
    :pswitch_1
    iget-object v0, p0, Lׅ/gr0;->A:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 146
    .line 147
    iget-object v2, p0, Lׅ/gr0;->X:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v2, Lׅ/ov0;

    .line 150
    .line 151
    iget-object v3, p0, Lׅ/gr0;->x:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v3, Ljava/util/TreeSet;

    .line 154
    .line 155
    iget-object v4, p0, Lׅ/gr0;->y:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v4, Lׅ/m40;

    .line 158
    .line 159
    sget-boolean v5, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->W:Z

    .line 160
    .line 161
    new-instance v5, Lׅ/jm;

    .line 162
    .line 163
    invoke-direct {v5, v4, v3}, Lׅ/jm;-><init>(Lׅ/m40;Ljava/util/TreeSet;)V

    .line 164
    .line 165
    .line 166
    iget-boolean v3, v2, Lׅ/ov0;->х:Z

    .line 167
    .line 168
    if-eqz v3, :cond_3

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_3
    :try_start_3
    new-instance v3, Lׅ/jv0;

    .line 172
    .line 173
    iget-object v6, v2, Lׅ/ov0;->В:Landroid/content/Context;

    .line 174
    .line 175
    invoke-direct {v3, v6, v2}, Lׅ/jv0;-><init>(Landroid/content/Context;Lׅ/ov0;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 176
    .line 177
    .line 178
    if-nez v4, :cond_4

    .line 179
    .line 180
    :try_start_4
    invoke-virtual {v2, v5}, Lׅ/ov0;->B(Lׅ/jm;)V

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :catchall_3
    move-exception v4

    .line 185
    goto :goto_4

    .line 186
    :cond_4
    invoke-virtual {v2, v3, v5, v4}, Lׅ/ov0;->В(Lׅ/jv0;Lׅ/jm;Lׅ/m40;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 187
    .line 188
    .line 189
    :goto_3
    :try_start_5
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 190
    .line 191
    .line 192
    goto :goto_6

    .line 193
    :goto_4
    :try_start_6
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 194
    .line 195
    .line 196
    goto :goto_5

    .line 197
    :catchall_4
    move-exception v3

    .line 198
    :try_start_7
    invoke-virtual {v4, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 199
    .line 200
    .line 201
    :goto_5
    throw v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 202
    :catchall_5
    move-exception v3

    .line 203
    iput-boolean v1, v5, Lׅ/jm;->А:Z

    .line 204
    .line 205
    const-string v1, "MusicFoldersLoaderJob"

    .line 206
    .line 207
    const-string v4, ""

    .line 208
    .line 209
    invoke-static {v1, v4, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 210
    .line 211
    .line 212
    :goto_6
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;->t:Landroid/os/Handler;

    .line 213
    .line 214
    new-instance v3, Lׅ/m;

    .line 215
    .line 216
    const/16 v4, 0xb

    .line 217
    .line 218
    invoke-direct {v3, v0, v5, v2, v4}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :pswitch_2
    iget-object v0, p0, Lׅ/gr0;->A:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast v0, Lׅ/ir0;

    .line 228
    .line 229
    iget-object v1, p0, Lׅ/gr0;->X:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast v1, Lׅ/m80;

    .line 232
    .line 233
    iget-object v2, p0, Lׅ/gr0;->x:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast v2, Lׅ/er0;

    .line 236
    .line 237
    iget-object v3, p0, Lׅ/gr0;->y:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v3, Ljava/util/Collection;

    .line 240
    .line 241
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1, v0, v2, v3}, Lׅ/m80;->В(Lׅ/ir0;Lׅ/er0;Ljava/util/Collection;)V

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    :pswitch_3
    iget-object v0, p0, Lׅ/gr0;->A:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v0, Lׅ/ir0;

    .line 251
    .line 252
    iget-object v1, p0, Lׅ/gr0;->X:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v1, Lׅ/m80;

    .line 255
    .line 256
    iget-object v2, p0, Lׅ/gr0;->x:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast v2, Lׅ/er0;

    .line 259
    .line 260
    iget-object v3, p0, Lׅ/gr0;->y:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast v3, Ljava/util/ArrayList;

    .line 263
    .line 264
    invoke-virtual {v1, v0, v2, v3}, Lׅ/m80;->В(Lׅ/ir0;Lׅ/er0;Ljava/util/Collection;)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    nop

    .line 269
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
