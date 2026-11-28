.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OnEventRunnable"
.end annotation


# instance fields
.field event:I

.field path:Ljava/lang/String;

.field final synthetic this$1:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;->this$1:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;->lambda$run$0()V

    return-void
.end method

.method private synthetic lambda$run$0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;->this$1:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;->event:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;->path:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/e;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver$OnEventRunnable;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
