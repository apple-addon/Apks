.class public final synthetic Lcom/auraudio/music/Activity/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/media/dlna/DlnaManager$OnDeviceNotifyFunc;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/d0;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    return-void
.end method


# virtual methods
.method public final onNotify(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/d0;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->H3(Lcom/auraudio/music/Activity/AudioPlayActivity;Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    return-void
.end method
