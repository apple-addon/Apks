.class public final Lcom/apple/android/music/common/H$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/views/f0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/H;->c(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/common/H;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/H;Ljava/util/ArrayList;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/H$a;->d:Lcom/apple/android/music/common/H;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/H$a;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/H$a;->b:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/common/H$a;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/H$a;->d:Lcom/apple/android/music/common/H;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/H;->c:Lcom/apple/android/music/common/CustomImageView;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/CustomImageView;->setExtraImageLoadCallback(Lcom/apple/android/music/common/views/f0$a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final d(Landroid/graphics/Bitmap;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/H$a;->d:Lcom/apple/android/music/common/H;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/common/H;->c:Lcom/apple/android/music/common/CustomImageView;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/CustomImageView;->setExtraImageLoadCallback(Lcom/apple/android/music/common/views/f0$a;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, v0, Lcom/apple/android/music/common/H;->c:Lcom/apple/android/music/common/CustomImageView;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Lcom/bumptech/glide/c;->a(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v1, v1, Lcom/bumptech/glide/c;->a:LLc/b;

    .line 20
    .line 21
    invoke-static {v1, p1}, LRc/e;->d(LLc/b;Landroid/graphics/Bitmap;)LRc/e;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object v1, p0, Lcom/apple/android/music/common/H$a;->a:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    iget-object v3, v0, Lcom/apple/android/music/common/H;->c:Lcom/apple/android/music/common/CustomImageView;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, LRc/f;

    .line 44
    .line 45
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget v4, p0, Lcom/apple/android/music/common/H$a;->b:I

    .line 50
    .line 51
    iget v5, p0, Lcom/apple/android/music/common/H$a;->c:I

    .line 52
    .line 53
    invoke-virtual {v2, v3, p1, v4, v5}, LRc/f;->a(Landroid/content/Context;LKc/v;II)LKc/v;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-interface {p1}, LKc/v;->get()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Landroid/graphics/Bitmap;

    .line 63
    .line 64
    invoke-virtual {v3, p0}, Lq/o;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final invalidate(IIII)V
    .locals 0

    .line 1
    return-void
.end method
