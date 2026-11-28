.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/local/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/e;->a:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/e;->a:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;->a(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;)V

    return-void
.end method
