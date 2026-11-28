.class public final synthetic Lcom/auraudio/music/smartplayer/medialist/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/medialist/MediaListManager;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaListManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/a;->a:Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    return-void
.end method


# virtual methods
.method public final onProviderChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/a;->a:Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->a(Lcom/auraudio/music/smartplayer/medialist/MediaListManager;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    return-void
.end method
