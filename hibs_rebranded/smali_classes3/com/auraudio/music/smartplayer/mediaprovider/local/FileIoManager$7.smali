.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFielsRx(Ljava/util/List;)Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$7;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$7;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Ljava/lang/String;
    .locals 2
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    const-string v0, "meta_path"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 4
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Ljava/lang/String;

    :cond_0
    return-object v1
.end method
