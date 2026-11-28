.class public final synthetic LE1/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LE1/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LE1/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LE1/k;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LE1/k;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LE1/k;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LE1/k;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 11
    .line 12
    check-cast p1, Ljava/lang/Boolean;

    .line 13
    .line 14
    check-cast v0, Landroidx/lifecycle/MediatorLiveData;

    .line 15
    .line 16
    invoke-static {v0, v1, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->d(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    check-cast v0, Landroidx/work/b;

    .line 22
    .line 23
    check-cast v1, Ljava/lang/String;

    .line 24
    .line 25
    check-cast p1, Lo5/a;

    .line 26
    .line 27
    const-string p0, "_connection"

    .line 28
    .line 29
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string p0, "UPDATE workspec SET output=? WHERE id=?"

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :try_start_0
    sget-object p1, Landroidx/work/b;->b:Landroidx/work/b;

    .line 39
    .line 40
    invoke-static {v0}, Landroidx/work/b$b;->c(Landroidx/work/b;)[B

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 v0, 0x1

    .line 45
    invoke-interface {p0, v0, p1}, Lo5/c;->A(I[B)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x2

    .line 49
    invoke-interface {p0, p1, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p0}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 56
    .line 57
    .line 58
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 63
    .line 64
    .line 65
    throw p1

    .line 66
    :pswitch_1
    check-cast p1, LE1/j;

    .line 67
    .line 68
    check-cast v0, LE1/j;

    .line 69
    .line 70
    if-ne v0, p1, :cond_0

    .line 71
    .line 72
    const-string p0, " > "

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const-string p0, "   "

    .line 76
    .line 77
    :goto_0
    invoke-static {p0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    check-cast v1, LE1/l;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    instance-of v0, p1, LE1/b;

    .line 87
    .line 88
    const/16 v1, 0x29

    .line 89
    .line 90
    const-string v2, ", newCursorPosition="

    .line 91
    .line 92
    if-eqz v0, :cond_1

    .line 93
    .line 94
    new-instance v0, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v3, "CommitTextCommand(text.length="

    .line 97
    .line 98
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    check-cast p1, LE1/b;

    .line 102
    .line 103
    iget-object v3, p1, LE1/b;->a:Lz1/c;

    .line 104
    .line 105
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget p1, p1, LE1/b;->b:I

    .line 118
    .line 119
    :goto_1
    invoke-static {v0, p1, v1}, LJ3/x;->d(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    goto/16 :goto_2

    .line 124
    .line 125
    :cond_1
    instance-of v0, p1, LE1/H;

    .line 126
    .line 127
    if-eqz v0, :cond_2

    .line 128
    .line 129
    new-instance v0, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    const-string v3, "SetComposingTextCommand(text.length="

    .line 132
    .line 133
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    check-cast p1, LE1/H;

    .line 137
    .line 138
    iget-object v3, p1, LE1/H;->a:Lz1/c;

    .line 139
    .line 140
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    iget p1, p1, LE1/H;->b:I

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_2
    instance-of v0, p1, LE1/G;

    .line 156
    .line 157
    if-eqz v0, :cond_3

    .line 158
    .line 159
    check-cast p1, LE1/G;

    .line 160
    .line 161
    invoke-virtual {p1}, LE1/G;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    goto/16 :goto_2

    .line 166
    .line 167
    :cond_3
    instance-of v0, p1, LE1/h;

    .line 168
    .line 169
    if-eqz v0, :cond_4

    .line 170
    .line 171
    check-cast p1, LE1/h;

    .line 172
    .line 173
    invoke-virtual {p1}, LE1/h;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    goto :goto_2

    .line 178
    :cond_4
    instance-of v0, p1, LE1/i;

    .line 179
    .line 180
    if-eqz v0, :cond_5

    .line 181
    .line 182
    check-cast p1, LE1/i;

    .line 183
    .line 184
    invoke-virtual {p1}, LE1/i;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    goto :goto_2

    .line 189
    :cond_5
    instance-of v0, p1, LE1/I;

    .line 190
    .line 191
    if-eqz v0, :cond_6

    .line 192
    .line 193
    check-cast p1, LE1/I;

    .line 194
    .line 195
    invoke-virtual {p1}, LE1/I;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    goto :goto_2

    .line 200
    :cond_6
    instance-of v0, p1, LE1/n;

    .line 201
    .line 202
    if-eqz v0, :cond_7

    .line 203
    .line 204
    check-cast p1, LE1/n;

    .line 205
    .line 206
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    const-string p1, "FinishComposingTextCommand()"

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_7
    instance-of v0, p1, LE1/a;

    .line 213
    .line 214
    if-eqz v0, :cond_8

    .line 215
    .line 216
    check-cast p1, LE1/a;

    .line 217
    .line 218
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    .line 220
    .line 221
    const-string p1, "BackspaceCommand()"

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_8
    instance-of v0, p1, LE1/v;

    .line 225
    .line 226
    if-eqz v0, :cond_9

    .line 227
    .line 228
    check-cast p1, LE1/v;

    .line 229
    .line 230
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 231
    .line 232
    .line 233
    const-string p1, "MoveCursorCommand(amount=0)"

    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_9
    instance-of v0, p1, LE1/g;

    .line 237
    .line 238
    if-eqz v0, :cond_a

    .line 239
    .line 240
    check-cast p1, LE1/g;

    .line 241
    .line 242
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    const-string p1, "DeleteAllCommand()"

    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_a
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 253
    .line 254
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    invoke-interface {p1}, Lvi/d;->i()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    if-nez p1, :cond_b

    .line 263
    .line 264
    const-string p1, "{anonymous EditCommand}"

    .line 265
    .line 266
    :cond_b
    const-string v0, "Unknown EditCommand: "

    .line 267
    .line 268
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    :goto_2
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    return-object p0

    .line 280
    nop

    .line 281
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
