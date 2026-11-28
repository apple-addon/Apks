.class Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->getIamgeLoaderListener()LY7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const p2, 0x7f08048f

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/tools/BitmapTool;->drawableToBitmap(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/16 p2, 0x14

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/BitmapTool;->doBlur(Landroid/graphics/Bitmap;IZ)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 30
    .line 31
    invoke-static {p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)Lt5/e$a;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-interface {p2, p1}, Lt5/e$a;->w(Landroid/graphics/Bitmap;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onLoadingComplete(Ljava/lang/String;Landroid/view/View;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    const/16 p1, 0x14

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-static {p3, p1, p2}, Lcom/auraudio/music/tools/BitmapTool;->doBlur(Landroid/graphics/Bitmap;IZ)Landroid/graphics/Bitmap;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 9
    .line 10
    invoke-static {p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)Lt5/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-interface {p2, p1}, Lt5/e$a;->w(Landroid/graphics/Bitmap;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onLoadingFailed(Ljava/lang/String;Landroid/view/View;LT7/b;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const p2, 0x7f08048f

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/auraudio/music/tools/BitmapTool;->drawableToBitmap(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/16 p2, 0x14

    .line 23
    .line 24
    const/4 p3, 0x0

    .line 25
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/tools/BitmapTool;->doBlur(Landroid/graphics/Bitmap;IZ)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    .line 30
    .line 31
    invoke-static {p2}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;)Lt5/e$a;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-interface {p2, p1}, Lt5/e$a;->w(Landroid/graphics/Bitmap;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onLoadingStarted(Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    return-void
.end method
