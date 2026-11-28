.class public Li6/e$a;
.super Lcom/bumptech/glide/request/target/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li6/e;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/ImageView;

.field public final synthetic b:Li6/e;


# direct methods
.method public constructor <init>(Li6/e;Landroid/widget/ImageView;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li6/e$a;->b:Li6/e;

    .line 2
    .line 3
    iput-object p3, p0, Li6/e$a;->a:Landroid/widget/ImageView;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Lcom/bumptech/glide/request/target/c;-><init>(Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public setResource(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 2
    invoke-super {p0, p1}, Lcom/bumptech/glide/request/target/c;->setResource(Landroid/graphics/Bitmap;)V

    .line 3
    iget-object v0, p0, Li6/e$a;->b:Li6/e;

    .line 4
    invoke-static {v0}, Li6/e;->c(Li6/e;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-static {v0, p1}, LP/m;->a(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)LP/l;

    move-result-object p1

    const/high16 v0, 0x41000000    # 8.0f

    .line 5
    invoke-virtual {p1, v0}, LP/l;->m(F)V

    .line 6
    iget-object v0, p0, Li6/e$a;->a:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public bridge synthetic setResource(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, Li6/e$a;->setResource(Landroid/graphics/Bitmap;)V

    return-void
.end method
