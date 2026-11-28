.class public Lcom/auraudio/music/Activity/MainMusicActivity$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "m"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$m;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadingCancelled(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public onLoadingComplete(Ljava/lang/String;Landroid/view/View;Landroid/graphics/Bitmap;)V
    .locals 0

    return-void
.end method

.method public onLoadingFailed(Ljava/lang/String;Landroid/view/View;LT7/b;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$m;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->v3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/Activity/MainMusicActivity$h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$m;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->v3(Lcom/auraudio/music/Activity/MainMusicActivity;)Lcom/auraudio/music/Activity/MainMusicActivity$h;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Lcom/auraudio/music/Activity/MainMusicActivity$h;->a()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$m;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/Activity/MainMusicActivity;->w3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/widget/ImageView;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$m;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const p3, 0x7f0800a4

    .line 31
    .line 32
    .line 33
    invoke-static {p2, p3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ImageTransitionTool;->startImageTransition(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onLoadingStarted(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    return-void
.end method
