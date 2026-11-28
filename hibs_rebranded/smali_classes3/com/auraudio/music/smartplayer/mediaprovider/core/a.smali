.class public final synthetic Lcom/auraudio/music/smartplayer/mediaprovider/core/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/a;->a:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/a;->a:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->a(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;)V

    return-void
.end method
