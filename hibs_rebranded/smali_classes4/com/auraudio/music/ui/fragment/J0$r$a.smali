.class public Lcom/auraudio/music/ui/fragment/J0$r$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/J0$r;->onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0$r;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0$r;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->G1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/lyric/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 10
    .line 11
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->b2(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/RelativeLayout;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/b;->K(Landroid/view/ViewGroup;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->T1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 36
    .line 37
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->U1(Lcom/auraudio/music/ui/fragment/J0;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 46
    .line 47
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->T1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/widget/ImageView;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const/4 v1, 0x4

    .line 54
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 58
    .line 59
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v1, 0x1

    .line 66
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 70
    .line 71
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$r$a;->a:Lcom/auraudio/music/ui/fragment/J0$r;

    .line 78
    .line 79
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/J0$r;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 80
    .line 81
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const/16 v2, 0x9

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 92
    .line 93
    .line 94
    :cond_1
    return-void
.end method
