.class public LM6/B0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/B0;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/B0;


# direct methods
.method public constructor <init>(LM6/B0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/B0$b;->a:LM6/B0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LM6/B0$b;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/B0$b;->b(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic b(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/B0$b;->a:LM6/B0;

    .line 2
    .line 3
    invoke-static {v0, p1}, LM6/B0;->y1(LM6/B0;Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LM6/B0$b;->a:LM6/B0;

    .line 7
    .line 8
    invoke-static {p1}, LM6/B0;->C1(LM6/B0;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public callback(Ljava/util/List;Ljava/util/List;Z)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageUtils;->getExtarlStorageModleList(Landroid/content/Context;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-ge v2, v3, :cond_2

    .line 22
    .line 23
    new-instance v3, Lcom/auraudio/music/tools/StorageModel;

    .line 24
    .line 25
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    move-object v5, v4

    .line 30
    check-cast v5, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 31
    .line 32
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    iget-object v4, p0, LM6/B0$b;->a:LM6/B0;

    .line 43
    .line 44
    invoke-static {v4}, LM6/B0;->A1(LM6/B0;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    iget-object v4, p0, LM6/B0$b;->a:LM6/B0;

    .line 49
    .line 50
    iget-object v9, v4, LM6/B0;->i:[I

    .line 51
    .line 52
    move-object v4, v3

    .line 53
    move v7, p3

    .line 54
    invoke-direct/range {v4 .. v9}, Lcom/auraudio/music/tools/StorageModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZLjava/lang/String;[I)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    :cond_0
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_1

    .line 66
    .line 67
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;

    .line 72
    .line 73
    iget-object v6, v3, Lcom/auraudio/music/tools/StorageModel;->mPath:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v6, :cond_0

    .line 76
    .line 77
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->getPath()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_0

    .line 86
    .line 87
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->getName()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    iput-object v5, v3, Lcom/auraudio/music/tools/StorageModel;->mStorageName:Ljava/lang/String;

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_1
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    add-int/lit8 v2, v2, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    :cond_3
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_4

    .line 109
    .line 110
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;

    .line 115
    .line 116
    new-instance v7, Lcom/auraudio/music/tools/StorageModel;

    .line 117
    .line 118
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 119
    .line 120
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->getPath()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->getName()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    iget-object v1, p0, LM6/B0$b;->a:LM6/B0;

    .line 132
    .line 133
    iget-object v6, v1, LM6/B0;->i:[I

    .line 134
    .line 135
    const/4 v3, 0x1

    .line 136
    move-object v1, v7

    .line 137
    move v4, p3

    .line 138
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/tools/StorageModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZLjava/lang/String;[I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->isUSB()Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-virtual {v7, v1}, Lcom/auraudio/music/tools/StorageModel;->setUSB(Z)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->isSD()Z

    .line 149
    .line 150
    .line 151
    move-result p2

    .line 152
    invoke-virtual {v7, p2}, Lcom/auraudio/music/tools/StorageModel;->setSD(Z)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v0, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result p2

    .line 159
    if-nez p2, :cond_3

    .line 160
    .line 161
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_4
    iget-object p1, p0, LM6/B0$b;->a:LM6/B0;

    .line 166
    .line 167
    invoke-static {p1}, LM6/B0;->B1(LM6/B0;)Landroid/app/Activity;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    if-eqz p1, :cond_5

    .line 172
    .line 173
    iget-object p1, p0, LM6/B0$b;->a:LM6/B0;

    .line 174
    .line 175
    invoke-static {p1}, LM6/B0;->B1(LM6/B0;)Landroid/app/Activity;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    new-instance p2, LM6/C0;

    .line 180
    .line 181
    invoke-direct {p2, p0, v0}, LM6/C0;-><init>(LM6/B0$b;Ljava/util/List;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 185
    .line 186
    .line 187
    :cond_5
    return-void
.end method
