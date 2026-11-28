.class Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->getMenuContent(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$400()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "code = "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ", data="

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    if-nez p1, :cond_3

    .line 38
    .line 39
    new-instance p1, Lcom/google/gson/Gson;

    .line 40
    .line 41
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    const-class v1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 51
    .line 52
    invoke-virtual {p1, p2, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 57
    .line 58
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$502(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Lcom/auraudio/music/dingfang/ClassifySingerInfo;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 68
    .line 69
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    iget-object p2, p2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 74
    .line 75
    invoke-static {p2}, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->filter(Ljava/util/List;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    iput-object p2, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 88
    .line 89
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    iget-object p2, p2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    iput p2, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->total:I

    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 102
    .line 103
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$600(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Landroid/widget/ListView;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const/4 p2, 0x0

    .line 108
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 112
    .line 113
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$000(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Landroid/widget/ProgressBar;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const/16 v0, 0x8

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 123
    .line 124
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$202(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Z)Z

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 128
    .line 129
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 134
    .line 135
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    const/16 p2, 0xa

    .line 140
    .line 141
    if-ne p1, p2, :cond_0

    .line 142
    .line 143
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 144
    .line 145
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$700(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 150
    .line 151
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 156
    .line 157
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->access$800(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;Ljava/util/List;)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 161
    .line 162
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$900(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 167
    .line 168
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    iget-object v0, v0, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 173
    .line 174
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 175
    .line 176
    .line 177
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 178
    .line 179
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$1012(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;I)I

    .line 180
    .line 181
    .line 182
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 183
    .line 184
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$1112(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;I)I

    .line 185
    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 189
    .line 190
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 195
    .line 196
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    const/4 v0, 0x1

    .line 201
    if-nez p1, :cond_1

    .line 202
    .line 203
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 204
    .line 205
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$102(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Z)Z

    .line 206
    .line 207
    .line 208
    goto :goto_0

    .line 209
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 210
    .line 211
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    iget-object p1, p1, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 216
    .line 217
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 218
    .line 219
    .line 220
    move-result p1

    .line 221
    if-ge p1, p2, :cond_2

    .line 222
    .line 223
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 224
    .line 225
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$700(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 230
    .line 231
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 232
    .line 233
    .line 234
    move-result-object p2

    .line 235
    iget-object p2, p2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 236
    .line 237
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;->access$800(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$MyListViewAdapter;Ljava/util/List;)V

    .line 238
    .line 239
    .line 240
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 241
    .line 242
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$900(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Ljava/util/List;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 247
    .line 248
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$500(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;)Lcom/auraudio/music/dingfang/ClassifySingerInfo;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    iget-object p2, p2, Lcom/auraudio/music/dingfang/ClassifySingerInfo;->album:Ljava/util/List;

    .line 253
    .line 254
    invoke-interface {p1, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 255
    .line 256
    .line 257
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity$2;->this$0:Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 258
    .line 259
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$102(Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;Z)Z

    .line 260
    .line 261
    .line 262
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$400()Lorg/apache/log4j/Logger;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetMenuContent Success !!!!!!!!!!!!!!!"

    .line 267
    .line 268
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    goto :goto_1

    .line 272
    :cond_3
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;->access$400()Lorg/apache/log4j/Logger;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testGetMenuContent error !!!!!!!!!!!!!!!"

    .line 277
    .line 278
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    :goto_1
    return-void
.end method
