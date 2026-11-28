.class public Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/view/FloatingPlayBarView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onAudioStarted(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->D()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->D()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->D()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->D()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
