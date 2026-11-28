.class public Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$a;
.super Lcom/bumptech/glide/request/target/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->subscribe(Lja/D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$a;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;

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
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$a;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;

    iget-object v0, v0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    invoke-static {v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/ImageView;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f(Lcom/auraudio/music/ui/view/FloatingPlayBarView;Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public bridge synthetic setResource(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$a;->setResource(Landroid/graphics/Bitmap;)V

    return-void
.end method
