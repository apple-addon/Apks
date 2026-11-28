.class public interface abstract LC3/g;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public a(Lz3/y;)LZf/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/y;",
            ")",
            "LZf/q<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lz3/y;->k:[B

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, v0}, LC3/g;->c([B)LZf/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p1, p1, Lz3/y;->n:Landroid/net/Uri;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p0, p1}, LC3/g;->b(Landroid/net/Uri;)LZf/q;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public abstract b(Landroid/net/Uri;)LZf/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "LZf/q<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end method

.method public abstract c([B)LZf/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "LZf/q<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end method
