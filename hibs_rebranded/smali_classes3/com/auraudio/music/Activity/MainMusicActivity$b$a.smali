.class public Lcom/auraudio/music/Activity/MainMusicActivity$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/MainMusicActivity$b;->display(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:Lcom/auraudio/music/Activity/MainMusicActivity$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity$b;Landroid/graphics/Bitmap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->a:Landroid/graphics/Bitmap;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->a:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity$b;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->F3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x4

    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity$b;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->w3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/widget/ImageView;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 26
    .line 27
    iget-object v1, v1, Lcom/auraudio/music/Activity/MainMusicActivity$b;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const v2, 0x7f0800a4

    .line 34
    .line 35
    .line 36
    invoke-static {v1, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ImageTransitionTool;->startImageTransition(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 45
    .line 46
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity$b;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->F3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 57
    .line 58
    iget-object v0, v0, Lcom/auraudio/music/Activity/MainMusicActivity$b;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->a:Landroid/graphics/Bitmap;

    .line 61
    .line 62
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 67
    .line 68
    iget-object v1, v1, Lcom/auraudio/music/Activity/MainMusicActivity$b;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 69
    .line 70
    invoke-static {v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->w3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/widget/ImageView;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v1, v0}, Lcom/auraudio/music/tools/ImageTransitionTool;->startImageTransition(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 78
    .line 79
    iget-object v1, v1, Lcom/auraudio/music/Activity/MainMusicActivity$b;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 80
    .line 81
    invoke-static {v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->v3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/Activity/MainMusicActivity$h;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    if-eqz v1, :cond_1

    .line 86
    .line 87
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->b:Lcom/auraudio/music/Activity/MainMusicActivity$b;

    .line 88
    .line 89
    iget-object v1, v1, Lcom/auraudio/music/Activity/MainMusicActivity$b;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 90
    .line 91
    invoke-static {v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->v3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/Activity/MainMusicActivity$h;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$b$a;->a:Landroid/graphics/Bitmap;

    .line 96
    .line 97
    invoke-interface {v1, v2, v0}, Lcom/auraudio/music/Activity/MainMusicActivity$h;->b(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    .line 98
    .line 99
    .line 100
    :cond_1
    return-void
.end method
