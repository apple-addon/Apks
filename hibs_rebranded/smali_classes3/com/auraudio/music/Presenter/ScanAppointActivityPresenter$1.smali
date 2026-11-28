.class Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/S$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->initCheckBox()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChecked(IZ)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v1, 0x0

    .line 29
    if-eqz p2, :cond_3

    .line 30
    .line 31
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 32
    .line 33
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    const/4 v0, 0x1

    .line 42
    if-ge v1, p2, :cond_2

    .line 43
    .line 44
    new-instance p2, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 50
    .line 51
    invoke-static {v2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, "/"

    .line 65
    .line 66
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    new-instance v3, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {p2, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-eqz p2, :cond_1

    .line 93
    .line 94
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 95
    .line 96
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-interface {p2, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    add-int/lit8 v1, v1, -0x1

    .line 104
    .line 105
    :cond_1
    add-int/2addr v1, v0

    .line 106
    goto :goto_0

    .line 107
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 108
    .line 109
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 117
    .line 118
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$208(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)I

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 122
    .line 123
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 128
    .line 129
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    if-ne p1, p2, :cond_6

    .line 138
    .line 139
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 140
    .line 141
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$302(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;Z)Z

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_3
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 146
    .line 147
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$210(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)I

    .line 148
    .line 149
    .line 150
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 151
    .line 152
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Z

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    if-eqz p2, :cond_5

    .line 157
    .line 158
    const/4 p2, 0x0

    .line 159
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 160
    .line 161
    invoke-static {v2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-ge p2, v2, :cond_4

    .line 170
    .line 171
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 172
    .line 173
    invoke-static {v2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 182
    .line 183
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 184
    .line 185
    invoke-static {v3}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    invoke-interface {v3, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 197
    .line 198
    invoke-static {v3}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    add-int/lit8 p2, p2, 0x1

    .line 210
    .line 211
    goto :goto_1

    .line 212
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 213
    .line 214
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    invoke-interface {p2, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 222
    .line 223
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 231
    .line 232
    invoke-static {p1, v1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$302(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;Z)Z

    .line 233
    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_5
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 237
    .line 238
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 239
    .line 240
    .line 241
    move-result-object p2

    .line 242
    invoke-interface {p2, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    :cond_6
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 246
    .line 247
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Lt5/S$a;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 252
    .line 253
    invoke-static {p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 258
    .line 259
    invoke-static {v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 264
    .line 265
    invoke-static {v1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    invoke-interface {p1, p2, v0, v1}, Lt5/S$a;->W1(Ljava/util/List;Ljava/util/List;Z)V

    .line 270
    .line 271
    .line 272
    return-void
.end method
