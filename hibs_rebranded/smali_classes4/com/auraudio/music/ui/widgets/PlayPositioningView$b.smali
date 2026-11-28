.class public Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/PlayPositioningView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/PlayPositioningView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->d(Lcom/auraudio/music/ui/widgets/PlayPositioningView;)Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->d(Lcom/auraudio/music/ui/widgets/PlayPositioningView;)Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;->a:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->d(Lcom/auraudio/music/ui/widgets/PlayPositioningView;)Lcom/auraudio/music/ui/widgets/PlayPositioningView$b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-wide/16 v2, 0xc80

    .line 52
    .line 53
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method
