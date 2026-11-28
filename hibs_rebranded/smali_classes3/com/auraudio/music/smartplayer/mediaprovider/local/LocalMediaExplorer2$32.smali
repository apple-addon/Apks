.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChangeStart(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadStart()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$702(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 54
    .line 55
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$602(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 59
    .line 60
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$802(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 64
    .line 65
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$902(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 73
    .line 74
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1002(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-nez p1, :cond_1

    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 86
    .line 87
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;

    .line 88
    .line 89
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 90
    .line 91
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->fileList()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;)V

    .line 100
    .line 101
    .line 102
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;

    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 115
    .line 116
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->fileList()Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;->updateData(Ljava/util/List;)V

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 128
    .line 129
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 134
    .line 135
    .line 136
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 137
    .line 138
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    if-nez p1, :cond_2

    .line 143
    .line 144
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 145
    .line 146
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;

    .line 147
    .line 148
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 149
    .line 150
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->dirList()Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;)V

    .line 159
    .line 160
    .line 161
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1202(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 166
    .line 167
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;

    .line 172
    .line 173
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 174
    .line 175
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->dirList()Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;->updateData(Ljava/util/List;)V

    .line 184
    .line 185
    .line 186
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 187
    .line 188
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 193
    .line 194
    .line 195
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 196
    .line 197
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyListener()V

    .line 198
    .line 199
    .line 200
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 201
    .line 202
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadCompleted()V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_4

    .line 206
    .line 207
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 208
    .line 209
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    if-ne p1, v0, :cond_6

    .line 214
    .line 215
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 216
    .line 217
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    if-nez p1, :cond_4

    .line 222
    .line 223
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 224
    .line 225
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;

    .line 226
    .line 227
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 228
    .line 229
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->fileList()Ljava/util/List;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;)V

    .line 238
    .line 239
    .line 240
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 245
    .line 246
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;

    .line 251
    .line 252
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 253
    .line 254
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->fileList()Ljava/util/List;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;->updateData(Ljava/util/List;)V

    .line 263
    .line 264
    .line 265
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 266
    .line 267
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 272
    .line 273
    .line 274
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 275
    .line 276
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    if-nez p1, :cond_5

    .line 281
    .line 282
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 283
    .line 284
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;

    .line 285
    .line 286
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 287
    .line 288
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->dirList()Ljava/util/List;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;)V

    .line 297
    .line 298
    .line 299
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1202(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 300
    .line 301
    .line 302
    goto :goto_3

    .line 303
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 304
    .line 305
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 306
    .line 307
    .line 308
    move-result-object p1

    .line 309
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;

    .line 310
    .line 311
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 312
    .line 313
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->dirList()Ljava/util/List;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$FileListMediaList;->updateData(Ljava/util/List;)V

    .line 322
    .line 323
    .line 324
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 325
    .line 326
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 331
    .line 332
    .line 333
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 334
    .line 335
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyListener()V

    .line 336
    .line 337
    .line 338
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 339
    .line 340
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    if-eqz p1, :cond_6

    .line 345
    .line 346
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 347
    .line 348
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    .line 353
    .line 354
    .line 355
    move-result p1

    .line 356
    if-eqz p1, :cond_6

    .line 357
    .line 358
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 359
    .line 360
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadCompleted()V

    .line 361
    .line 362
    .line 363
    :cond_6
    :goto_4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$32;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadCompleted()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
