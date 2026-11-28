.class Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/dlna/dlnaserver/service/DMSService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "IDMSObserver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;


# direct methods
.method public constructor <init>(Lcom/hiby/dlna/dlnaserver/service/DMSService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public browseChildren(Ljava/lang/String;II)[Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const/16 v1, 0x64

    .line 6
    .line 7
    if-lt p3, v1, :cond_1

    .line 8
    .line 9
    const/16 p3, 0x28

    .line 10
    .line 11
    :cond_1
    const-string v1, "0"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x1

    .line 18
    if-nez v1, :cond_8

    .line 19
    .line 20
    const/4 p1, 0x7

    .line 21
    if-le p2, p1, :cond_2

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_2
    new-array v1, p1, [Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 27
    .line 28
    invoke-static {v3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v3, :cond_3

    .line 34
    .line 35
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 36
    .line 37
    const-string v5, "ev"

    .line 38
    .line 39
    sget v6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 40
    .line 41
    invoke-static {v3, v5, v6, v2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    aput-object v3, v1, v4

    .line 46
    .line 47
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 48
    .line 49
    const-string v5, "iv"

    .line 50
    .line 51
    sget v6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 52
    .line 53
    invoke-static {v3, v5, v6, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    aput-object v3, v1, v2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    aput-object v0, v1, v4

    .line 61
    .line 62
    aput-object v0, v1, v2

    .line 63
    .line 64
    :goto_0
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 65
    .line 66
    invoke-static {v3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    const/4 v5, 0x3

    .line 71
    const/4 v6, 0x2

    .line 72
    if-eqz v3, :cond_4

    .line 73
    .line 74
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 75
    .line 76
    const-string v7, "ea"

    .line 77
    .line 78
    sget v8, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 79
    .line 80
    invoke-static {v3, v7, v8, v2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    aput-object v3, v1, v6

    .line 85
    .line 86
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 87
    .line 88
    const-string v6, "ia"

    .line 89
    .line 90
    sget v7, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 91
    .line 92
    invoke-static {v3, v6, v7, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    aput-object v3, v1, v5

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    aput-object v0, v1, v6

    .line 100
    .line 101
    aput-object v0, v1, v5

    .line 102
    .line 103
    :goto_1
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 104
    .line 105
    invoke-static {v3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    const/4 v5, 0x5

    .line 110
    const/4 v6, 0x4

    .line 111
    if-eqz v3, :cond_5

    .line 112
    .line 113
    iget-object v3, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 114
    .line 115
    const-string v7, "ei"

    .line 116
    .line 117
    sget v8, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    .line 118
    .line 119
    invoke-static {v3, v7, v8, v2}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    aput-object v2, v1, v6

    .line 124
    .line 125
    iget-object v2, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 126
    .line 127
    const-string v3, "ii"

    .line 128
    .line 129
    sget v6, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    .line 130
    .line 131
    invoke-static {v2, v3, v6, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$500(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;IZ)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    aput-object v2, v1, v5

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_5
    aput-object v0, v1, v6

    .line 139
    .line 140
    aput-object v0, v1, v5

    .line 141
    .line 142
    :goto_2
    if-ge v4, p2, :cond_6

    .line 143
    .line 144
    aput-object v0, v1, v4

    .line 145
    .line 146
    add-int/lit8 v4, v4, 0x1

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_6
    add-int/2addr p2, p3

    .line 150
    if-ge p2, p1, :cond_7

    .line 151
    .line 152
    :goto_3
    if-ge p2, p1, :cond_7

    .line 153
    .line 154
    aput-object v0, v1, p2

    .line 155
    .line 156
    add-int/lit8 p2, p2, 0x1

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_7
    return-object v1

    .line 160
    :cond_8
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    const/16 v3, 0x76

    .line 165
    .line 166
    if-ne v1, v3, :cond_a

    .line 167
    .line 168
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 169
    .line 170
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    if-nez v1, :cond_9

    .line 175
    .line 176
    return-object v0

    .line 177
    :cond_9
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 178
    .line 179
    sget v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 180
    .line 181
    invoke-static {v0, p1, v1, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$600(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;III)[Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    return-object p1

    .line 186
    :cond_a
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    const/16 v3, 0x61

    .line 191
    .line 192
    if-ne v1, v3, :cond_c

    .line 193
    .line 194
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 195
    .line 196
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-nez v1, :cond_b

    .line 201
    .line 202
    return-object v0

    .line 203
    :cond_b
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 204
    .line 205
    sget v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 206
    .line 207
    invoke-static {v0, p1, v1, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$600(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;III)[Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    return-object p1

    .line 212
    :cond_c
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    const/16 v2, 0x69

    .line 217
    .line 218
    if-ne v1, v2, :cond_e

    .line 219
    .line 220
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 221
    .line 222
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    if-nez v1, :cond_d

    .line 227
    .line 228
    return-object v0

    .line 229
    :cond_d
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 230
    .line 231
    sget v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    .line 232
    .line 233
    invoke-static {v0, p1, v1, p2, p3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$600(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;III)[Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    return-object p1

    .line 238
    :cond_e
    return-object v0
.end method

.method public browseMetaData(Ljava/lang/String;)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const-string v1, "0"

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const-string v3, "DMSService"

    .line 12
    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    const-string p1, "BrowseMetaData of root"

    .line 16
    .line 17
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    new-instance p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 21
    .line 22
    invoke-direct {p1}, Lcom/hiby/dlna/dlnaserver/ContentInfo;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->id:Ljava/lang/String;

    .line 26
    .line 27
    const-string v0, "-1"

    .line 28
    .line 29
    iput-object v0, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->parentId:Ljava/lang/String;

    .line 30
    .line 31
    const-string v0, "root"

    .line 32
    .line 33
    iput-object v0, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->title:Ljava/lang/String;

    .line 34
    .line 35
    const/4 v0, 0x6

    .line 36
    iput v0, p1, Lcom/hiby/dlna/dlnaserver/ContentInfo;->childCount:I

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_1
    const/4 v1, 0x1

    .line 40
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/16 v4, 0x76

    .line 45
    .line 46
    if-ne v2, v4, :cond_3

    .line 47
    .line 48
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 49
    .line 50
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_2

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    const-string v0, "BrowseMetaData of dirctory of video"

    .line 58
    .line 59
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 63
    .line 64
    sget v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_VIDEO:I

    .line 65
    .line 66
    invoke-static {v0, p1, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$700(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;I)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_3
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    const/16 v4, 0x61

    .line 76
    .line 77
    if-ne v2, v4, :cond_5

    .line 78
    .line 79
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 80
    .line 81
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-nez v1, :cond_4

    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_4
    const-string v0, "BrowseMetaData of dirctory of audio"

    .line 89
    .line 90
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 94
    .line 95
    sget v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_AUDIO:I

    .line 96
    .line 97
    invoke-static {v0, p1, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$700(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;I)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :cond_5
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    const/16 v2, 0x69

    .line 107
    .line 108
    if-ne v1, v2, :cond_7

    .line 109
    .line 110
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 111
    .line 112
    invoke-static {v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_6

    .line 117
    .line 118
    return-object v0

    .line 119
    :cond_6
    const-string v0, "BrowseMetaData of dirctory of image"

    .line 120
    .line 121
    invoke-static {v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 125
    .line 126
    sget v1, Lcom/hiby/dlna/dlnaserver/service/DMSService;->SHARED_TYPE_IMAGE:I

    .line 127
    .line 128
    invoke-static {v0, p1, v1}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$700(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;I)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    return-object p1

    .line 133
    :cond_7
    return-object v0
.end method

.method public cleanup()V
    .locals 0

    return-void
.end method

.method public getFileInfo(Ljava/lang/String;)Lcom/hiby/dlna/dlnaserver/ContentInfo;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$800(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-object v1

    .line 15
    :cond_0
    const/16 v0, 0x2f

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, -0x1

    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    return-object v1

    .line 25
    :cond_1
    const/4 v3, 0x1

    .line 26
    add-int/2addr v0, v3

    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/16 v0, 0x2e

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v4, 0x0

    .line 38
    if-eq v0, v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1, v4, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v2, "filename="

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v2, "getfileinfo"

    .line 62
    .line 63
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    const-string v0, "ev"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_3

    .line 81
    .line 82
    return-object v1

    .line 83
    :cond_3
    sget-object v0, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 84
    .line 85
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 86
    .line 87
    invoke-static {v1, p1, v0, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_4
    const-string v0, "ea"

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_6

    .line 99
    .line 100
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 101
    .line 102
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_5

    .line 107
    .line 108
    return-object v1

    .line 109
    :cond_5
    sget-object v0, Landroid/provider/MediaStore$Audio$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 112
    .line 113
    invoke-static {v1, p1, v0, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    return-object p1

    .line 118
    :cond_6
    const-string v0, "ei"

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_8

    .line 125
    .line 126
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 127
    .line 128
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-nez v0, :cond_7

    .line 133
    .line 134
    return-object v1

    .line 135
    :cond_7
    sget-object v0, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 136
    .line 137
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 138
    .line 139
    invoke-static {v1, p1, v0, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    return-object p1

    .line 144
    :cond_8
    const-string v0, "iv"

    .line 145
    .line 146
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_a

    .line 151
    .line 152
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 153
    .line 154
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$000(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-nez v0, :cond_9

    .line 159
    .line 160
    return-object v1

    .line 161
    :cond_9
    sget-object v0, Landroid/provider/MediaStore$Video$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 162
    .line 163
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 164
    .line 165
    invoke-static {v1, p1, v0, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    return-object p1

    .line 170
    :cond_a
    const-string v0, "ia"

    .line 171
    .line 172
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-eqz v0, :cond_c

    .line 177
    .line 178
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 179
    .line 180
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$200(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_b

    .line 185
    .line 186
    return-object v1

    .line 187
    :cond_b
    sget-object v0, Landroid/provider/MediaStore$Audio$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 188
    .line 189
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 190
    .line 191
    invoke-static {v1, p1, v0, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    return-object p1

    .line 196
    :cond_c
    const-string v0, "ii"

    .line 197
    .line 198
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_e

    .line 203
    .line 204
    iget-object v0, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 205
    .line 206
    invoke-static {v0}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$300(Lcom/hiby/dlna/dlnaserver/service/DMSService;)Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-nez v0, :cond_d

    .line 211
    .line 212
    return-object v1

    .line 213
    :cond_d
    sget-object v0, Landroid/provider/MediaStore$Images$Media;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 214
    .line 215
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 216
    .line 217
    invoke-static {v1, p1, v0, v4}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    return-object p1

    .line 222
    :cond_e
    const-string v0, "image-thumb-internal"

    .line 223
    .line 224
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_f

    .line 229
    .line 230
    sget-object v0, Landroid/provider/MediaStore$Images$Thumbnails;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 231
    .line 232
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 233
    .line 234
    invoke-static {v1, p1, v0, v3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    return-object p1

    .line 239
    :cond_f
    const-string v0, "video-thumb-internal"

    .line 240
    .line 241
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_10

    .line 246
    .line 247
    sget-object v0, Landroid/provider/MediaStore$Video$Thumbnails;->INTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 248
    .line 249
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 250
    .line 251
    invoke-static {v1, p1, v0, v3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    return-object p1

    .line 256
    :cond_10
    const-string v0, "image-thumb-external"

    .line 257
    .line 258
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_11

    .line 263
    .line 264
    sget-object v0, Landroid/provider/MediaStore$Images$Thumbnails;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 265
    .line 266
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 267
    .line 268
    invoke-static {v1, p1, v0, v3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    return-object p1

    .line 273
    :cond_11
    const-string v0, "video-thumb-external"

    .line 274
    .line 275
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_12

    .line 280
    .line 281
    sget-object v0, Landroid/provider/MediaStore$Video$Thumbnails;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 282
    .line 283
    iget-object v1, p0, Lcom/hiby/dlna/dlnaserver/service/DMSService$IDMSObserver;->this$0:Lcom/hiby/dlna/dlnaserver/service/DMSService;

    .line 284
    .line 285
    invoke-static {v1, p1, v0, v3}, Lcom/hiby/dlna/dlnaserver/service/DMSService;->access$900(Lcom/hiby/dlna/dlnaserver/service/DMSService;Ljava/lang/String;Landroid/net/Uri;Z)Lcom/hiby/dlna/dlnaserver/ContentInfo;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    return-object p1

    .line 290
    :cond_12
    return-object v1
.end method

.method public init()V
    .locals 0

    return-void
.end method
