.class public final Lcom/apple/android/music/common/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/a;->onAttachedToWindow()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "LP9/d;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/a$a;->a:Lcom/apple/android/music/common/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, LP9/d;

    .line 3
    .line 4
    iget-object p1, p1, LP9/d;->b:Ljava/lang/Object;

    .line 5
    .line 6
    instance-of v1, p1, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/a$a;->a:Lcom/apple/android/music/common/a;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast p1, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 14
    .line 15
    sget v1, Lcom/apple/android/music/common/a;->k:I

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_e

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 34
    .line 35
    invoke-static {p1}, LF9/o;->x(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v1, LJ4/k0;

    .line 48
    .line 49
    invoke-direct {v1, p0, v0}, LJ4/k0;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 53
    .line 54
    invoke-virtual {p1, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 55
    .line 56
    .line 57
    goto/16 :goto_0

    .line 58
    .line 59
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;

    .line 60
    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    check-cast p1, Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;

    .line 64
    .line 65
    sget v0, Lcom/apple/android/music/common/a;->k:I

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_e

    .line 72
    .line 73
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 74
    .line 75
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 79
    .line 80
    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :cond_1
    instance-of v1, p1, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 84
    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    check-cast p1, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 88
    .line 89
    sget v1, Lcom/apple/android/music/common/a;->k:I

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_2

    .line 96
    .line 97
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->f(LE9/b;)Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_e

    .line 102
    .line 103
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 104
    .line 105
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 109
    .line 110
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 114
    .line 115
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 119
    .line 120
    .line 121
    goto/16 :goto_0

    .line 122
    .line 123
    :cond_3
    instance-of v1, p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;

    .line 124
    .line 125
    if-eqz v1, :cond_5

    .line 126
    .line 127
    check-cast p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;

    .line 128
    .line 129
    sget v1, Lcom/apple/android/music/common/a;->k:I

    .line 130
    .line 131
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-nez v1, :cond_4

    .line 136
    .line 137
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->f(LE9/b;)Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-eqz p1, :cond_e

    .line 142
    .line 143
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 144
    .line 145
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 149
    .line 150
    .line 151
    goto/16 :goto_0

    .line 152
    .line 153
    :cond_5
    instance-of v0, p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 154
    .line 155
    if-eqz v0, :cond_7

    .line 156
    .line 157
    check-cast p1, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 158
    .line 159
    sget v0, Lcom/apple/android/music/common/a;->k:I

    .line 160
    .line 161
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_6

    .line 166
    .line 167
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->f(LE9/b;)Z

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_e

    .line 172
    .line 173
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 174
    .line 175
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 176
    .line 177
    .line 178
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 179
    .line 180
    invoke-virtual {p1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setLoading(Z)V

    .line 181
    .line 182
    .line 183
    iget-object p1, p0, Lcom/apple/android/music/common/a;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 184
    .line 185
    const-wide/16 v0, 0x0

    .line 186
    .line 187
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 191
    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_7
    instance-of v0, p1, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent;

    .line 195
    .line 196
    const/4 v1, 0x6

    .line 197
    if-eqz v0, :cond_9

    .line 198
    .line 199
    check-cast p1, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent;

    .line 200
    .line 201
    sget v0, Lcom/apple/android/music/common/a;->k:I

    .line 202
    .line 203
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-nez v0, :cond_8

    .line 208
    .line 209
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->f(LE9/b;)Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    if-eqz p1, :cond_e

    .line 214
    .line 215
    :cond_8
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 216
    .line 217
    .line 218
    goto :goto_0

    .line 219
    :cond_9
    instance-of v0, p1, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;

    .line 220
    .line 221
    if-eqz v0, :cond_a

    .line 222
    .line 223
    check-cast p1, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;

    .line 224
    .line 225
    sget v0, Lcom/apple/android/music/common/a;->k:I

    .line 226
    .line 227
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    if-eqz p1, :cond_e

    .line 232
    .line 233
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 234
    .line 235
    .line 236
    goto :goto_0

    .line 237
    :cond_a
    instance-of v0, p1, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;

    .line 238
    .line 239
    if-eqz v0, :cond_c

    .line 240
    .line 241
    check-cast p1, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;

    .line 242
    .line 243
    sget v0, Lcom/apple/android/music/common/a;->k:I

    .line 244
    .line 245
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-nez v0, :cond_b

    .line 250
    .line 251
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->f(LE9/b;)Z

    .line 252
    .line 253
    .line 254
    move-result p1

    .line 255
    if-eqz p1, :cond_e

    .line 256
    .line 257
    :cond_b
    const/4 p1, 0x4

    .line 258
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 259
    .line 260
    .line 261
    goto :goto_0

    .line 262
    :cond_c
    instance-of v0, p1, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;

    .line 263
    .line 264
    if-eqz v0, :cond_e

    .line 265
    .line 266
    check-cast p1, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;

    .line 267
    .line 268
    sget v0, Lcom/apple/android/music/common/a;->k:I

    .line 269
    .line 270
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->g(LE9/b;)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-nez v0, :cond_d

    .line 275
    .line 276
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->f(LE9/b;)Z

    .line 277
    .line 278
    .line 279
    move-result p1

    .line 280
    if-eqz p1, :cond_e

    .line 281
    .line 282
    :cond_d
    const/4 p1, 0x3

    .line 283
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/a;->setState(I)V

    .line 284
    .line 285
    .line 286
    :cond_e
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 287
    .line 288
    return-object p0
.end method
