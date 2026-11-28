.class public Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/VolumeDialog2;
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
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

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
    .locals 3

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x3

    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->g(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)Landroid/media/AudioManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-ne v0, p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->l()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p1, 0x2

    .line 40
    if-ne v0, p1, :cond_2

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->v()V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    if-ne v0, v2, :cond_3

    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->x()V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const/4 p1, 0x6

    .line 67
    if-ne v0, p1, :cond_4

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    const/4 p1, 0x7

    .line 71
    if-ne v0, p1, :cond_5

    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;->a:Lcom/auraudio/music/ui/widgets/VolumeDialog2;

    .line 74
    .line 75
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 76
    .line 77
    .line 78
    :cond_5
    :goto_0
    return-void
.end method
