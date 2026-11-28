.class public Lcom/auraudio/music/smartplayer/PlayerHistory;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/PlayerHistory$IHistoryRecord;
    }
.end annotation


# instance fields
.field private mRecords:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/RecordImpl;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 7
    .line 8
    .line 9
    const-class v1, Lcom/auraudio/music/smartplayer/meta/RecordImpl;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/PlayerHistory;->mRecords:Ljava/util/List;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public addRecord(Ljava/lang/String;)Z
    .locals 7

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    .line 1
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/PlayerHistory;->addRecord(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)Z

    move-result p1

    return p1
.end method

.method public addRecord(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)Z
    .locals 8

    .line 2
    new-instance v7, Lcom/auraudio/music/smartplayer/meta/RecordImpl;

    move-object v0, v7

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move v5, p5

    move v6, p6

    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/meta/RecordImpl;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)V

    .line 3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/PlayerHistory;->mRecords:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    const/4 p3, 0x0

    const/4 p5, 0x1

    if-eqz p2, :cond_0

    .line 4
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/PlayerHistory;->mRecords:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p6

    sub-int/2addr p6, p5

    invoke-interface {p2, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/RecordImpl;

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->getUri()Ljava/lang/String;

    move-result-object p6

    invoke-virtual {p6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/RecordImpl;->startAt()I

    move-result p1

    if-ne p1, p4, :cond_0

    return p3

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/PlayerHistory;->mRecords:Ljava/util/List;

    invoke-interface {p1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 7
    invoke-virtual {v7}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    return p5

    :cond_1
    return p3
.end method

.method public getRecords(I)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/PlayerHistory$IHistoryRecord;",
            ">;"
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
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/PlayerHistory;->mRecords:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, p1, :cond_0

    .line 14
    .line 15
    if-ge v2, v1, :cond_0

    .line 16
    .line 17
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/PlayerHistory;->mRecords:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcom/auraudio/music/smartplayer/PlayerHistory$IHistoryRecord;

    .line 24
    .line 25
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-object v0
.end method
