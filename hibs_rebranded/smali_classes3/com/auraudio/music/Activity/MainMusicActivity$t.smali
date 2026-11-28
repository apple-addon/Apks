.class public Lcom/auraudio/music/Activity/MainMusicActivity$t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "t"
.end annotation


# instance fields
.field public a:Landroid/graphics/Bitmap;

.field public b:Z

.field public final synthetic c:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLandroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->a:Landroid/graphics/Bitmap;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->F3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x8

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->w3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/widget/ImageView;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const v2, 0x7f0800a4

    .line 29
    .line 30
    .line 31
    invoke-static {v1, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ImageTransitionTool;->startImageTransition(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->F3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 50
    .line 51
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->w3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/widget/ImageView;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 56
    .line 57
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->a:Landroid/graphics/Bitmap;

    .line 58
    .line 59
    invoke-static {v1, v2}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ImageTransitionTool;->startImageTransition(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->v3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/Activity/MainMusicActivity$h;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->v3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/Activity/MainMusicActivity$h;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$t;->a:Landroid/graphics/Bitmap;

    .line 81
    .line 82
    invoke-interface {v0, v1, v1}, Lcom/auraudio/music/Activity/MainMusicActivity$h;->b(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void
.end method
