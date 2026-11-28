.class public Lcom/auraudio/music/smartplayer/meta/DownloadModel;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "Download"
.end annotation


# static fields
.field public static downloadSonginInfos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public _downLength:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "downLength"
    .end annotation
.end field

.field public _downTotal:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "downTotal"
    .end annotation
.end field

.field public _downloadPath:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "downPath"
        unique = true
    .end annotation
.end field

.field public _nativePath:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "nativePath"
    .end annotation
.end field

.field public _songName:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "songName"
    .end annotation
.end field

.field public _threadId:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "threadId"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->downloadSonginInfos:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 10
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_threadId:I

    const-wide/16 v0, 0x0

    .line 12
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downLength:J

    .line 13
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downTotal:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IJJLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downloadPath:Ljava/lang/String;

    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_threadId:I

    .line 4
    iput-wide p3, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downLength:J

    .line 5
    iput-wide p5, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downTotal:J

    .line 6
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_songName:Ljava/lang/String;

    .line 7
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_nativePath:Ljava/lang/String;

    .line 8
    invoke-super {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 9
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string p2, "DownloadModel"

    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method

.method public static GetSonginfo()Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->downloadSonginInfos:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->getAllItem()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 27
    .line 28
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->downloadSonginInfos:Ljava/util/List;

    .line 29
    .line 30
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;

    .line 31
    .line 32
    iget-object v4, v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downloadPath:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v5, v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_songName:Ljava/lang/String;

    .line 35
    .line 36
    iget-wide v6, v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downLength:J

    .line 37
    .line 38
    long-to-int v7, v6

    .line 39
    iget-wide v8, v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downTotal:J

    .line 40
    .line 41
    long-to-int v1, v8

    .line 42
    invoke-direct {v3, v4, v5, v7, v1}, Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->downloadSonginInfos:Ljava/util/List;

    .line 50
    .line 51
    return-object v0
.end method

.method public static deleteDownloadSong(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "downPath=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p0, v2, v3

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static getAllItem()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadModel;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public static getAllPathFromSd()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 36
    .line 37
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_nativePath:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-object v1
.end method

.method public static getItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadModel;
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "downPath=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p0, v2, v3

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 29
    .line 30
    return-object p0
.end method

.method public static getProgress(Ljava/lang/String;)J
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "downPath=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p0, v2, v3

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 29
    .line 30
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_downLength:J

    .line 31
    .line 32
    return-wide v0
.end method

.method public static getThreadID(Ljava/lang/String;)J
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "downPath=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p0, v2, v3

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 29
    .line 30
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;->_threadId:I

    .line 31
    .line 32
    int-to-long v0, p0

    .line 33
    return-wide v0
.end method

.method public static isExit(Ljava/lang/String;)Z
    .locals 5

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "downPath=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v3, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    aput-object p0, v3, v4

    .line 19
    .line 20
    invoke-virtual {v0, v1, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 29
    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    return v4

    .line 33
    :cond_0
    return v2
.end method

.method public static updateProgress(JLjava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/activeandroid/query/Update;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 p1, 0x1

    .line 13
    new-array v1, p1, [Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object p0, v1, v2

    .line 17
    .line 18
    const-string p0, "downLength=?"

    .line 19
    .line 20
    invoke-virtual {v0, p0, v1}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v0, "downPath=?"

    .line 25
    .line 26
    new-array p1, p1, [Ljava/lang/Object;

    .line 27
    .line 28
    aput-object p2, p1, v2

    .line 29
    .line 30
    invoke-virtual {p0, v0, p1}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Lcom/activeandroid/query/Set;->execute()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static updateTotalSize(JLjava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/activeandroid/query/Update;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadModel;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 p1, 0x1

    .line 13
    new-array v1, p1, [Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object p0, v1, v2

    .line 17
    .line 18
    const-string p0, "downTotal=?"

    .line 19
    .line 20
    invoke-virtual {v0, p0, v1}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v0, "downPath=?"

    .line 25
    .line 26
    new-array p1, p1, [Ljava/lang/Object;

    .line 27
    .line 28
    aput-object p2, p1, v2

    .line 29
    .line 30
    invoke-virtual {p0, v0, p1}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Lcom/activeandroid/query/Set;->execute()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
