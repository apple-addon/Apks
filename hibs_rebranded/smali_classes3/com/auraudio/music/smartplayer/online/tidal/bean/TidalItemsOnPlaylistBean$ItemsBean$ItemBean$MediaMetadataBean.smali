.class public Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MediaMetadataBean"
.end annotation


# instance fields
.field private tags:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;->tags:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getTags()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;->tags:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public setTags(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;->tags:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method
