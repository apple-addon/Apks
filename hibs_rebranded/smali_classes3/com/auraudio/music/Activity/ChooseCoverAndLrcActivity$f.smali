.class public Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->U0(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/j<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;Landroid/graphics/Bitmap;Lja/D;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->c(Landroid/graphics/Bitmap;Lja/D;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->d(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method private synthetic c(Landroid/graphics/Bitmap;Lja/D;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p2, p1}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p2}, Lja/k;->onComplete()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private synthetic d(Landroid/graphics/Bitmap;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->J3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Landroidx/viewpager/widget/ViewPager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v2, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/bumptech/glide/request/target/b;->onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->J3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)Landroidx/viewpager/widget/ViewPager;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Li3/c<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    new-instance v0, Lcom/auraudio/music/Activity/S0;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/S0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;Landroid/graphics/Bitmap;)V

    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    move-result-object p1

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 4
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/Activity/T0;

    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/T0;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;)V

    new-instance v1, LB4/Q;

    invoke-direct {v1}, LB4/Q;-><init>()V

    .line 5
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    move-result-object p1

    .line 6
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->I3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Loa/c;)Loa/c;

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
