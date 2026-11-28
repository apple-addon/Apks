.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/local/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/c;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->a(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    move-result-object p1

    return-object p1
.end method
