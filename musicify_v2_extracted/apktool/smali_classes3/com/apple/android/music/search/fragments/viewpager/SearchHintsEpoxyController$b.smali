.class public final Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;-><init>(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$b$a;
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$b;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getIdForDownloadProgress()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final onDownloadProgressChanged(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 4

    .line 1
    const-string v0, "newState"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    if-eqz p1, :cond_e

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$b;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->getIdsToIndex()Ljava/util/Map;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/Integer;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v0, v1

    .line 40
    :goto_0
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-static {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->access$getResultsHintsResponse$p(Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;)Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;->getSuggestions()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    move-object v0, v1

    .line 66
    :goto_1
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getContent()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :cond_3
    invoke-static {}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    :cond_4
    if-eqz v1, :cond_5

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 83
    .line 84
    .line 85
    :cond_5
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    if-eqz v1, :cond_e

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    if-nez v0, :cond_7

    .line 95
    .line 96
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 97
    .line 98
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    if-eqz v2, :cond_6

    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 105
    .line 106
    .line 107
    move-result-wide v2

    .line 108
    goto :goto_2

    .line 109
    :cond_6
    const-wide/16 v2, 0x0

    .line 110
    .line 111
    :goto_2
    invoke-direct {v0, v2, v3}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 112
    .line 113
    .line 114
    :cond_7
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 115
    .line 116
    .line 117
    sget-object v0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController$b$a;->a:[I

    .line 118
    .line 119
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    aget p2, v0, p2

    .line 124
    .line 125
    const/16 v0, 0x8

    .line 126
    .line 127
    const/4 v2, 0x1

    .line 128
    packed-switch p2, :pswitch_data_0

    .line 129
    .line 130
    .line 131
    invoke-static {}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    goto/16 :goto_3

    .line 135
    .line 136
    :pswitch_0
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    if-eqz p2, :cond_8

    .line 141
    .line 142
    invoke-virtual {p2, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 143
    .line 144
    .line 145
    :cond_8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    if-eqz p2, :cond_9

    .line 150
    .line 151
    const/4 v0, 0x3

    .line 152
    invoke-virtual {p2, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 153
    .line 154
    .line 155
    :cond_9
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    if-eqz p2, :cond_a

    .line 160
    .line 161
    const/4 v0, 0x0

    .line 162
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p2, v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 167
    .line 168
    .line 169
    :cond_a
    invoke-static {p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->access$getTrackProgressListenerMap$p(Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;)Ljava/util/HashMap;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    check-cast p1, Lt8/c;

    .line 182
    .line 183
    if-eqz p1, :cond_d

    .line 184
    .line 185
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 186
    .line 187
    .line 188
    goto :goto_3

    .line 189
    :pswitch_1
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    if-eqz p1, :cond_b

    .line 194
    .line 195
    const/4 p2, 0x0

    .line 196
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 197
    .line 198
    .line 199
    :cond_b
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    if-eqz p1, :cond_d

    .line 204
    .line 205
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 206
    .line 207
    .line 208
    goto :goto_3

    .line 209
    :pswitch_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    if-eqz p1, :cond_c

    .line 214
    .line 215
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 216
    .line 217
    .line 218
    :cond_c
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 223
    .line 224
    .line 225
    move-result-object p2

    .line 226
    if-eqz p1, :cond_d

    .line 227
    .line 228
    if-eqz p2, :cond_d

    .line 229
    .line 230
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 231
    .line 232
    .line 233
    move-result-wide v0

    .line 234
    invoke-static {p0, p1, v0, v1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->access$getTrackDownloadProgressListener(Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;Ljava/lang/String;J)Lt8/c;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    invoke-static {p1}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 239
    .line 240
    .line 241
    goto :goto_3

    .line 242
    :pswitch_3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    if-eqz p1, :cond_d

    .line 247
    .line 248
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 249
    .line 250
    .line 251
    :cond_d
    :goto_3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 252
    .line 253
    .line 254
    :cond_e
    return-void

    .line 255
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final shouldReceiveDownloadProgress()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
