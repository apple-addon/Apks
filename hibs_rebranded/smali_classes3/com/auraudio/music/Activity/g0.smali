.class public final synthetic Lcom/auraudio/music/Activity/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayActivity;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/hiby/dlna/dlnaserver/DlnaDevice;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;ZLcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/g0;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    iput-boolean p2, p0, Lcom/auraudio/music/Activity/g0;->b:Z

    iput-object p3, p0, Lcom/auraudio/music/Activity/g0;->c:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/g0;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    iget-boolean v1, p0, Lcom/auraudio/music/Activity/g0;->b:Z

    iget-object v2, p0, Lcom/auraudio/music/Activity/g0;->c:Lcom/hiby/dlna/dlnaserver/DlnaDevice;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/AudioPlayActivity;->R3(Lcom/auraudio/music/Activity/AudioPlayActivity;ZLcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    return-void
.end method
