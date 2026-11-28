.class public Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AudioPlayTVActivity;->W(Lcom/auraudio/music/smartplayer/meta/PlayMode;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

.field public final synthetic b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;->a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$a;->a:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;->a:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Landroid/widget/ImageButton;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const v1, 0x7f0804b7

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Landroid/widget/ImageButton;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f0804b8

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Landroid/widget/ImageButton;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const v1, 0x7f0804b9

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$h;->b:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->E3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Landroid/widget/ImageButton;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const v1, 0x7f0804b6

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 73
    .line 74
    .line 75
    :goto_0
    return-void
.end method
