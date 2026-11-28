.class public Lcom/auraudio/music/ui/widgets/VolumeDialog2$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/VolumeDialog2;->m(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$g;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/MotionEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$g;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Handler;->hasMessages(I)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$g;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public b(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public c(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$g;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$g;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
