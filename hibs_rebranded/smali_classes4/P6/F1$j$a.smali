.class public LP6/F1$j$a;
.super Lcom/bumptech/glide/request/target/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/F1$j;->a(Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/F1$j;


# direct methods
.method public constructor <init>(LP6/F1$j;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/F1$j$a;->a:LP6/F1$j;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/bumptech/glide/request/target/c;-><init>(Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public setResource(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 2
    iget-object v0, p0, LP6/F1$j$a;->a:LP6/F1$j;

    iget-object v0, v0, LP6/F1$j;->a:LP6/F1;

    .line 3
    invoke-static {v0}, LP6/F1;->f(LP6/F1;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0, p1}, LP/m;->a(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)LP/l;

    move-result-object p1

    const/4 v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, LP/l;->l(Z)V

    .line 5
    iget-object v0, p0, LP6/F1$j$a;->a:LP6/F1$j;

    iget-object v0, v0, LP6/F1$j;->a:LP6/F1;

    invoke-static {v0}, LP6/F1;->h(LP6/F1;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public bridge synthetic setResource(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, LP6/F1$j$a;->setResource(Landroid/graphics/Bitmap;)V

    return-void
.end method
