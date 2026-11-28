.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PageInfo"
.end annotation


# static fields
.field public static final COL_END_INDEX:Ljava/lang/String; = "end_index"

.field public static final COL_PAGE:Ljava/lang/String; = "page"

.field public static final COL_START_INDEX:Ljava/lang/String; = "start_index"


# instance fields
.field endIndex:I

.field page:I

.field startIndex:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;III)V
    .locals 0

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    .line 7
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 8
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    .line 3
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 4
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "PageInfo{page="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->page:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", startIndex="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->startIndex:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", endIndex="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePersistenceImpl$PageInfo;->endIndex:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/16 v1, 0x7d

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method
