.class public Lcom/auraudio/music/ui/fragment/H$y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "y"
.end annotation


# instance fields
.field public a:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/H;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H$y;->a:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$y;->a:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0xe3

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$y;->a:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/16 v1, 0xe6

    .line 20
    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H;->w2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 30
    .line 31
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/H$y;->a:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Lcom/hiby/music/sdk/MediaPlayer;->getForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/fragment/H;->H2(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H;->w2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, Lcom/auraudio/music/ui/fragment/H$C;

    .line 55
    .line 56
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 57
    .line 58
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment/H;->w2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-direct {v1, v2, v3}, Lcom/auraudio/music/ui/fragment/H$C;-><init>(Lcom/auraudio/music/ui/fragment/H;Lcom/auraudio/music/ui/widgets/UserInfoItem3;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H;->w2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const/4 v1, 0x1

    .line 75
    invoke-virtual {v0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 80
    .line 81
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_2

    .line 86
    .line 87
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H;->w2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 94
    .line 95
    const v2, 0x7f13074e

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$y;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 106
    .line 107
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H;->w2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-virtual {v0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 113
    .line 114
    .line 115
    :goto_0
    return-void
.end method
