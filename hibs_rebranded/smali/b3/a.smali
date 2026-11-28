.class public Lb3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK2/a$a;


# instance fields
.field public final a:LP2/c;


# direct methods
.method public constructor <init>(LP2/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb3/a;->a:LP2/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/a;->a:LP2/c;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LP2/c;->b(Landroid/graphics/Bitmap;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public b(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/a;->a:LP2/c;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, LP2/c;->g(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
