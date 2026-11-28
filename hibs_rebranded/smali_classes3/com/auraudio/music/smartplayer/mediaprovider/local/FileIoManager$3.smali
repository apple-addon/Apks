.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$3;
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
        "Ljava/lang/String;",
        "Lja/G<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/String;)Lja/G;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lja/G<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->mRxFilePermission:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->request(Ljava/lang/String;)Lja/B;

    move-result-object p1

    return-object p1
.end method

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
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$3;->apply(Ljava/lang/String;)Lja/G;

    move-result-object p1

    return-object p1
.end method
