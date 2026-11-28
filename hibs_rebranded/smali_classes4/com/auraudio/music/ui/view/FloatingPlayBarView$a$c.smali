.class public Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->subscribe(Lja/D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh3/f<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Lcom/bumptech/glide/request/target/m<",
            "Landroid/graphics/Bitmap;",
            ">;Z)Z"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const p2, 0x7f080492

    .line 14
    .line 15
    .line 16
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1, p2}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/16 p2, 0x96

    .line 29
    .line 30
    invoke-virtual {p1, p2, p2}, LI2/b;->x0(II)LI2/b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;

    .line 35
    .line 36
    iget-object p2, p2, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 37
    .line 38
    invoke-static {p2}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->b(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Lcom/bumptech/glide/request/target/c;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    return p1
.end method

.method public b(Landroid/graphics/Bitmap;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Lcom/bumptech/glide/request/target/m<",
            "Landroid/graphics/Bitmap;",
            ">;ZZ)Z"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;->a:Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;->b:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/ImageView;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-static {p2, p3, p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f(Lcom/auraudio/music/ui/view/FloatingPlayBarView;Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;->a(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a$c;->b(Landroid/graphics/Bitmap;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
