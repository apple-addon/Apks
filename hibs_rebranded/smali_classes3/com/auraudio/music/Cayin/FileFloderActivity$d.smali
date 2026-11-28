.class public Lcom/auraudio/music/Cayin/FileFloderActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/FileFloderActivity;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/FileFloderActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/FileFloderActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    iget-object v1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageUtils;->getExtarlStorageModleList(Landroid/content/Context;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-ge v2, v3, :cond_4

    .line 25
    .line 26
    new-instance v3, Lcom/auraudio/music/tools/StorageModel;

    .line 27
    .line 28
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    move-object v5, v4

    .line 33
    check-cast v5, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 34
    .line 35
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    iget-object v4, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 46
    .line 47
    invoke-static {v4}, Lcom/auraudio/music/Cayin/FileFloderActivity;->x3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    iget-object v4, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 52
    .line 53
    iget-object v9, v4, Lcom/auraudio/music/Cayin/FileFloderActivity;->h:[I

    .line 54
    .line 55
    move-object v4, v3

    .line 56
    move v7, p3

    .line 57
    invoke-direct/range {v4 .. v9}, Lcom/auraudio/music/tools/StorageModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZLjava/lang/String;[I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    :cond_1
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_3

    .line 69
    .line 70
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;

    .line 75
    .line 76
    iget-object v6, v3, Lcom/auraudio/music/tools/StorageModel;->mPath:Ljava/lang/String;

    .line 77
    .line 78
    if-eqz v6, :cond_1

    .line 79
    .line 80
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->getPath()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-eqz v6, :cond_1

    .line 89
    .line 90
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->isSD()Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_2

    .line 95
    .line 96
    iget-object v6, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 97
    .line 98
    invoke-static {v6}, Lcom/auraudio/music/Cayin/FileFloderActivity;->y3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    const v7, 0x7f1306b4

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    iput-object v6, v3, Lcom/auraudio/music/tools/StorageModel;->mStorageName:Ljava/lang/String;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_2
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->getName()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    iput-object v6, v3, Lcom/auraudio/music/tools/StorageModel;->mStorageName:Ljava/lang/String;

    .line 121
    .line 122
    :goto_2
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->isSD()Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    invoke-virtual {v3, v6}, Lcom/auraudio/music/tools/StorageModel;->setSD(Z)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/StorageModelInfo;->isUSB()Z

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    invoke-virtual {v3, v5}, Lcom/auraudio/music/tools/StorageModel;->setUSB(Z)V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_3
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    add-int/lit8 v2, v2, 0x1

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 144
    .line 145
    const/16 p2, 0x18

    .line 146
    .line 147
    if-lt p1, p2, :cond_5

    .line 148
    .line 149
    iget-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 150
    .line 151
    invoke-static {p1}, Lcom/auraudio/music/Cayin/FileFloderActivity;->z3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/util/Comparator;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-static {v0, p1}, LC4/j;->a(Ljava/util/List;Ljava/util/Comparator;)V

    .line 156
    .line 157
    .line 158
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 159
    .line 160
    new-instance p2, Lcom/auraudio/music/Cayin/FileFloderActivity$d$a;

    .line 161
    .line 162
    invoke-direct {p2, p0, v0}, Lcom/auraudio/music/Cayin/FileFloderActivity$d$a;-><init>(Lcom/auraudio/music/Cayin/FileFloderActivity$d;Ljava/util/List;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 166
    .line 167
    .line 168
    return-void
.end method
