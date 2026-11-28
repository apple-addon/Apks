.class public Lcom/auraudio/music/smartplayer/meta/RecordImpl;
.super Lcom/activeandroid/Model;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/PlayerHistory$IHistoryRecord;


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "PlayerHistory"
.end annotation


# instance fields
.field protected album:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "album"
    .end annotation
.end field

.field protected artist:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "artist"
    .end annotation
.end field

.field protected end_time:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "end_time"
    .end annotation
.end field

.field protected index:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "iso_index"
    .end annotation
.end field

.field protected start_time:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "start_time"
    .end annotation
.end field

.field protected time:Ljava/util/Date;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "time"
    .end annotation
.end field

.field protected uri:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "uri"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->uri:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->album:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->artist:Ljava/lang/String;

    .line 6
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->start_time:I

    .line 7
    iput p5, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->end_time:I

    .line 8
    iput p6, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->index:I

    .line 9
    new-instance p1, Ljava/util/Date;

    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->time:Ljava/util/Date;

    return-void
.end method


# virtual methods
.method public endAt()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-super {p0, p1}, Lcom/activeandroid/Model;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return v2

    .line 13
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eq v1, v3, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/RecordImpl;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/activeandroid/Model;->getId()Ljava/lang/Long;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p1}, Lcom/activeandroid/Model;->getId()Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-eq v1, v3, :cond_3

    .line 35
    .line 36
    return v2

    .line 37
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->time:Ljava/util/Date;

    .line 38
    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->time:Ljava/util/Date;

    .line 42
    .line 43
    if-eqz p1, :cond_5

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->time:Ljava/util/Date;

    .line 47
    .line 48
    invoke-virtual {v1, p1}, Ljava/util/Date;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_5

    .line 53
    .line 54
    return v2

    .line 55
    :cond_5
    return v0
.end method

.method public getAlbum()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getArtist()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public getMediaTitle()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getUri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->time:Ljava/util/Date;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/util/Date;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    const/16 v1, 0x1f

    .line 12
    .line 13
    add-int/2addr v1, v0

    .line 14
    return v1
.end method

.method public startAt()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
