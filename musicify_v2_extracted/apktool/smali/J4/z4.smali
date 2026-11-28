.class public final LJ4/z4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/g;


# instance fields
.field public final a:LC3/g;

.field public final b:I


# direct methods
.method public constructor <init>(LC3/g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/z4;->a:LC3/g;

    .line 5
    .line 6
    iput p2, p0, LJ4/z4;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lz3/y;)LZf/q;
    .locals 2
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
    iget-object v0, p0, LJ4/z4;->a:LC3/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LC3/g;->a(Lz3/y;)LZf/q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, LG8/p;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-direct {v0, p0, v1}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 18
    .line 19
    invoke-static {p1, v0, p0}, LZf/m;->k1(LZf/q;LTf/e;Ljava/util/concurrent/Executor;)LZf/f$a;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public final b(Landroid/net/Uri;)LZf/q;
    .locals 2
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

    .line 1
    iget-object v0, p0, LJ4/z4;->a:LC3/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LC3/g;->b(Landroid/net/Uri;)LZf/q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, LG8/p;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-direct {v0, p0, v1}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 14
    .line 15
    invoke-static {p1, v0, p0}, LZf/m;->k1(LZf/q;LTf/e;Ljava/util/concurrent/Executor;)LZf/f$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final c([B)LZf/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "LZf/q<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/z4;->a:LC3/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LC3/g;->c([B)LZf/q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, LG8/p;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-direct {v0, p0, v1}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 14
    .line 15
    invoke-static {p1, v0, p0}, LZf/m;->k1(LZf/q;LTf/e;Ljava/util/concurrent/Executor;)LZf/f$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
