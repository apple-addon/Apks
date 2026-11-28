.class Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->getIndexNetData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->lambda$onResult$1(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->lambda$onResult$0()V

    return-void
.end method

.method private synthetic lambda$onResult$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$200(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/RelativeLayout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$200(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private synthetic lambda$onResult$1(Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1200(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$BeautyPagerAdapter;->setContentData(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/LinearLayout;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-ge p1, v0, :cond_0

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 53
    .line 54
    invoke-static {v1, v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1400(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo$Menu;)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 p1, p1, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$700()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/ProgressBar;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/widget/ProgressBar;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    :cond_0
    if-nez p1, :cond_8

    .line 57
    .line 58
    instance-of p1, p2, Lorg/json/JSONObject;

    .line 59
    .line 60
    if-nez p1, :cond_1

    .line 61
    .line 62
    goto/16 :goto_5

    .line 63
    .line 64
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$902(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo;)Lcom/auraudio/music/online/df/IndexInfo;

    .line 68
    .line 69
    .line 70
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 71
    .line 72
    new-instance v0, Lcom/auraudio/music/online/df/IndexInfo;

    .line 73
    .line 74
    check-cast p2, Lorg/json/JSONObject;

    .line 75
    .line 76
    invoke-direct {v0, p2}, Lcom/auraudio/music/online/df/IndexInfo;-><init>(Lorg/json/JSONObject;)V

    .line 77
    .line 78
    .line 79
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$902(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo;)Lcom/auraudio/music/online/df/IndexInfo;

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 83
    .line 84
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1000(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)V

    .line 85
    .line 86
    .line 87
    new-instance p1, Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 90
    .line 91
    .line 92
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 93
    .line 94
    invoke-static {p2}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$1100(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    const/4 v0, 0x0

    .line 99
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    check-cast p2, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->sliderContent()Ljava/util/Set;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    const/4 v1, 0x0

    .line 114
    :cond_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_6

    .line 119
    .line 120
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    check-cast v2, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 125
    .line 126
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    const-string v4, "album"

    .line 131
    .line 132
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-eqz v3, :cond_5

    .line 137
    .line 138
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->albumName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    const-string v4, "DTS"

    .line 143
    .line 144
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-nez v3, :cond_5

    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    if-ge v3, v4, :cond_4

    .line 156
    .line 157
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 158
    .line 159
    .line 160
    move-result-wide v4

    .line 161
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    check-cast v6, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 166
    .line 167
    invoke-virtual {v6}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->contentId()J

    .line 168
    .line 169
    .line 170
    move-result-wide v6

    .line 171
    cmp-long v8, v4, v6

    .line 172
    .line 173
    if-nez v8, :cond_3

    .line 174
    .line 175
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :catch_0
    move-exception p1

    .line 183
    goto :goto_2

    .line 184
    :cond_3
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_4
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    add-int/lit8 v1, v1, 0x1

    .line 191
    .line 192
    :cond_5
    const/4 v2, 0x2

    .line 193
    if-le v1, v2, :cond_2

    .line 194
    .line 195
    :cond_6
    new-instance p2, Lcom/auraudio/music/dingfang/G;

    .line 196
    .line 197
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/dingfang/G;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;Ljava/util/List;)V

    .line 198
    .line 199
    .line 200
    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 201
    .line 202
    .line 203
    goto :goto_3

    .line 204
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 205
    .line 206
    .line 207
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 208
    .line 209
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$900(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Lcom/auraudio/music/online/df/IndexInfo;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    if-eqz p1, :cond_7

    .line 214
    .line 215
    invoke-static {}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$700()Lorg/apache/log4j/Logger;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testIndex Success !!!!!!!!!!!!!!!"

    .line 220
    .line 221
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    goto :goto_4

    .line 225
    :cond_7
    invoke-static {}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$700()Lorg/apache/log4j/Logger;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    const-string p2, "!!!!!!!!!!!!!!!!!!!! testIndex Failed !!!!!!!!!!!!!!!"

    .line 230
    .line 231
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :goto_4
    return-void

    .line 235
    :cond_8
    :goto_5
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 236
    .line 237
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$800(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    if-eqz p1, :cond_9

    .line 242
    .line 243
    new-instance p1, Lcom/auraudio/music/dingfang/F;

    .line 244
    .line 245
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/F;-><init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$5;)V

    .line 246
    .line 247
    .line 248
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 249
    .line 250
    .line 251
    :cond_9
    return-void
.end method
