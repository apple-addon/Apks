.class Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->showOptionMenu(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

.field final synthetic val$mDialog:LP6/A;

.field final synthetic val$mpos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;ILP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mpos:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mDialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    iget p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mpos:I

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 12
    .line 13
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->myList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 14
    .line 15
    iget p4, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mpos:I

    .line 16
    .line 17
    new-instance p5, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$1;

    .line 18
    .line 19
    invoke-direct {p5, p0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$1;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p4, p5}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getGenenicPlaylistMetaInfo(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 30
    .line 31
    iget-object p4, p4, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    check-cast p4, Ljava/lang/String;

    .line 38
    .line 39
    iget-object p5, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 40
    .line 41
    invoke-static {p5}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$200(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object p5

    .line 45
    const v0, 0x7f13005c

    .line 46
    .line 47
    .line 48
    invoke-virtual {p5, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p5

    .line 52
    invoke-virtual {p4, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p4

    .line 56
    if-eqz p4, :cond_0

    .line 57
    .line 58
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 59
    .line 60
    iget-object p3, p2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 61
    .line 62
    invoke-static {p2, p3, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$300(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 68
    .line 69
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Ljava/lang/String;

    .line 76
    .line 77
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 78
    .line 79
    invoke-static {p4}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$200(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object p4

    .line 83
    const p5, 0x7f1301ef

    .line 84
    .line 85
    .line 86
    invoke-virtual {p4, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p4

    .line 90
    invoke-virtual {p1, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    const/4 p4, 0x1

    .line 95
    const p5, 0x7f140154

    .line 96
    .line 97
    .line 98
    if-eqz p1, :cond_1

    .line 99
    .line 100
    new-instance p1, LP6/A;

    .line 101
    .line 102
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 103
    .line 104
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 105
    .line 106
    invoke-direct {p1, p2, p5}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, p4}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 110
    .line 111
    .line 112
    iget-object p2, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 113
    .line 114
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 115
    .line 116
    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 117
    .line 118
    const p4, 0x7f130267

    .line 119
    .line 120
    .line 121
    invoke-static {p3, p4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    iget-object p2, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 129
    .line 130
    new-instance p3, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;

    .line 131
    .line 132
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$2;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;LP6/A;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 136
    .line 137
    .line 138
    iget-object p2, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 139
    .line 140
    new-instance p3, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$3;

    .line 141
    .line 142
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$3;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;LP6/A;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, LP6/A;->show()V

    .line 149
    .line 150
    .line 151
    goto/16 :goto_0

    .line 152
    .line 153
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 154
    .line 155
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 156
    .line 157
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Ljava/lang/String;

    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 164
    .line 165
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$200(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Landroid/content/res/Resources;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    const v1, 0x7f1301ed

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-eqz p1, :cond_3

    .line 181
    .line 182
    if-nez p2, :cond_2

    .line 183
    .line 184
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mDialog:LP6/A;

    .line 185
    .line 186
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_2
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance p2, LP6/A;

    .line 195
    .line 196
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 197
    .line 198
    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 199
    .line 200
    invoke-direct {p2, p3, p5}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, p4}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 204
    .line 205
    .line 206
    iget-object p3, p2, LP6/A;->f:Landroid/widget/TextView;

    .line 207
    .line 208
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 209
    .line 210
    iget-object p4, p4, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 211
    .line 212
    const p5, 0x7f130263

    .line 213
    .line 214
    .line 215
    invoke-static {p4, p5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p4

    .line 219
    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 220
    .line 221
    .line 222
    iget-object p3, p2, LP6/A;->c:Landroid/widget/TextView;

    .line 223
    .line 224
    new-instance p4, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;

    .line 225
    .line 226
    invoke-direct {p4, p0, p1, p2}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$4;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;Lcom/auraudio/music/smartplayer/meta/AudioItem;LP6/A;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 230
    .line 231
    .line 232
    iget-object p1, p2, LP6/A;->d:Landroid/widget/TextView;

    .line 233
    .line 234
    new-instance p3, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$5;

    .line 235
    .line 236
    invoke-direct {p3, p0, p2}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4$5;-><init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;LP6/A;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p2}, LP6/A;->show()V

    .line 243
    .line 244
    .line 245
    goto :goto_0

    .line 246
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 247
    .line 248
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->itemsList:Ljava/util/List;

    .line 249
    .line 250
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    check-cast p1, Ljava/lang/String;

    .line 255
    .line 256
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 257
    .line 258
    invoke-static {p3}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->access$200(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)Landroid/content/res/Resources;

    .line 259
    .line 260
    .line 261
    move-result-object p3

    .line 262
    const p4, 0x7f130631

    .line 263
    .line 264
    .line 265
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object p3

    .line 269
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    if-eqz p1, :cond_5

    .line 274
    .line 275
    if-nez p2, :cond_4

    .line 276
    .line 277
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mDialog:LP6/A;

    .line 278
    .line 279
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :cond_4
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 288
    .line 289
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->mContext:Landroid/app/Activity;

    .line 290
    .line 291
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/AudioOption;->showSongInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 292
    .line 293
    .line 294
    :cond_5
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$4;->val$mDialog:LP6/A;

    .line 295
    .line 296
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 297
    .line 298
    .line 299
    return-void
.end method
