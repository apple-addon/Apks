.class public final Leb/a$a;
.super Lbd/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Leb/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbd/g<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public b:Landroid/graphics/Bitmap;

.field public c:Ljava/lang/String;

.field public final synthetic d:Leb/a;


# direct methods
.method public constructor <init>(Leb/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Leb/a$a;->d:Leb/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lbd/g;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iput-object p1, p0, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    sget-object p1, Leb/a;->n:Lad/h;

    .line 6
    .line 7
    iget-object p0, p0, Leb/a$a;->d:Leb/a;

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/common/views/H;->a:Landroid/view/View;

    .line 10
    .line 11
    iget v0, p0, Leb/a;->m:I

    .line 12
    .line 13
    iget v1, p0, Leb/a;->e:I

    .line 14
    .line 15
    sub-int v1, v0, v1

    .line 16
    .line 17
    iget v2, p0, Leb/a;->d:I

    .line 18
    .line 19
    add-int/2addr v1, v2

    .line 20
    iget p0, p0, Leb/a;->l:I

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-interface {p1, v2, v1, p0, v0}, Lcom/apple/android/music/common/views/f0$a;->invalidate(IIII)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final i(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    iget-object p1, p0, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Leb/a$a;->b:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    sget-object p1, Leb/a;->n:Lad/h;

    .line 20
    .line 21
    iget-object p0, p0, Leb/a$a;->d:Leb/a;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/common/views/H;->a:Landroid/view/View;

    .line 24
    .line 25
    iget v0, p0, Leb/a;->m:I

    .line 26
    .line 27
    iget v1, p0, Leb/a;->e:I

    .line 28
    .line 29
    sub-int v1, v0, v1

    .line 30
    .line 31
    iget v2, p0, Leb/a;->d:I

    .line 32
    .line 33
    add-int/2addr v1, v2

    .line 34
    iget p0, p0, Leb/a;->l:I

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-interface {p1, v2, v1, p0, v0}, Lcom/apple/android/music/common/views/f0$a;->invalidate(IIII)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
