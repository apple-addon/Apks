.class public Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public audioCount:I

.field public audioCountIncludingChildren:I

.field public folder:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            ">;"
        }
    .end annotation
.end field

.field public path:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 3
    iput v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    const/4 p1, 0x0

    .line 6
    iput p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 7
    iput p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    return-void
.end method

.method private addChildIfNotExist(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 20
    .line 21
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 31
    .line 32
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->addChild(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method


# virtual methods
.method public addChild(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public copyIgnoreChilds(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 4
    .line 5
    iget v0, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCount:I

    .line 8
    .line 9
    iget p1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 10
    .line 11
    iput p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 12
    .line 13
    return-void
.end method

.method public createLinkTree(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {v0, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->addChild(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V

    .line 15
    .line 16
    .line 17
    iget p3, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 18
    .line 19
    iget p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 20
    .line 21
    add-int/2addr p3, p2

    .line 22
    iput p3, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->addChildIfNotExist(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Ljava/io/File;

    .line 30
    .line 31
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 32
    .line 33
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    invoke-virtual {p0, v0, p2, p3}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->createLinkTree(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget p3, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 59
    .line 60
    iget p2, p2, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 61
    .line 62
    add-int/2addr p3, p2

    .line 63
    iput p3, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->audioCountIncludingChildren:I

    .line 64
    .line 65
    :cond_3
    :goto_1
    return-void
.end method

.method public getFolder()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setFolder(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
