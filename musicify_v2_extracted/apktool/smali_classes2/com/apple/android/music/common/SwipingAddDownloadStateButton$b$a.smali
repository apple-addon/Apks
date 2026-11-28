.class public final Lcom/apple/android/music/common/SwipingAddDownloadStateButton$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/SwipingAddDownloadStateButton$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:Lcom/apple/android/music/common/SwipingAddDownloadStateButton;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/android/music/common/SwipingAddDownloadStateButton;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$b$a;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$b$a;->b:Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LP9/d;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$b$a;->a:LNj/G;

    .line 4
    .line 5
    invoke-static {p2}, LNj/H;->g(LNj/G;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_f

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton$b$a;->b:Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_0
    sget p2, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->L:I

    .line 22
    .line 23
    iget p2, p1, LP9/d;->a:I

    .line 24
    .line 25
    iget-object p2, p1, LP9/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    check-cast p2, Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 36
    .line 37
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_e

    .line 42
    .line 43
    iget-object p1, p2, LE9/b;->a:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->p(Z)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :cond_1
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    check-cast p2, Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;

    .line 55
    .line 56
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_e

    .line 61
    .line 62
    iget-object p1, p2, LE9/b;->a:Ljava/lang/String;

    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :cond_2
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;

    .line 71
    .line 72
    const/4 v2, 0x4

    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    check-cast p2, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$a;

    .line 76
    .line 77
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_3

    .line 82
    .line 83
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h(LE9/b;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_e

    .line 88
    .line 89
    :cond_3
    iget-object p1, p2, LE9/b;->a:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_0

    .line 95
    .line 96
    :cond_4
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 97
    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    check-cast p2, Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;

    .line 101
    .line 102
    invoke-static {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->c(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 103
    .line 104
    .line 105
    goto/16 :goto_0

    .line 106
    .line 107
    :cond_5
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;

    .line 108
    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    check-cast p2, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;

    .line 112
    .line 113
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_6

    .line 118
    .line 119
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h(LE9/b;)Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_e

    .line 124
    .line 125
    :cond_6
    iget-object p1, p2, LE9/b;->a:Ljava/lang/String;

    .line 126
    .line 127
    const/4 p1, 0x3

    .line 128
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_0

    .line 132
    .line 133
    :cond_7
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent;

    .line 134
    .line 135
    const/4 v3, 0x6

    .line 136
    if-eqz v0, :cond_9

    .line 137
    .line 138
    check-cast p2, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent;

    .line 139
    .line 140
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-nez p1, :cond_8

    .line 145
    .line 146
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h(LE9/b;)Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_e

    .line 151
    .line 152
    :cond_8
    iget-object p1, p2, LE9/b;->a:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setState(I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_9
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 162
    .line 163
    if-eqz v0, :cond_a

    .line 164
    .line 165
    check-cast p2, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 166
    .line 167
    invoke-static {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->b(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_a
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;

    .line 172
    .line 173
    if-eqz v0, :cond_c

    .line 174
    .line 175
    check-cast p2, Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;

    .line 176
    .line 177
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-nez p1, :cond_b

    .line 182
    .line 183
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->h(LE9/b;)Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_e

    .line 188
    .line 189
    :cond_b
    iget-object p1, p2, LE9/b;->a:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_c
    instance-of v0, p2, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;

    .line 196
    .line 197
    if-eqz v0, :cond_d

    .line 198
    .line 199
    check-cast p2, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;

    .line 200
    .line 201
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->i(LE9/b;)Z

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    if-eqz p1, :cond_e

    .line 206
    .line 207
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setState(I)V

    .line 208
    .line 209
    .line 210
    iget-object p1, p2, LE9/b;->a:Ljava/lang/String;

    .line 211
    .line 212
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setNewState(I)V

    .line 213
    .line 214
    .line 215
    goto :goto_0

    .line 216
    :cond_d
    new-instance p0, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    const-string v0, "No handling event. Id: "

    .line 219
    .line 220
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    iget p1, p1, LP9/d;->a:I

    .line 224
    .line 225
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    const-string p1, " data: "

    .line 229
    .line 230
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    const-string p1, "SwipingAddDownloadStateButton"

    .line 241
    .line 242
    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 243
    .line 244
    .line 245
    move-result p0

    .line 246
    invoke-static {p0}, LNj/K;->c(I)V

    .line 247
    .line 248
    .line 249
    :cond_e
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 250
    .line 251
    return-object p0

    .line 252
    :cond_f
    :goto_1
    sget p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->L:I

    .line 253
    .line 254
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 255
    .line 256
    return-object p0
.end method
