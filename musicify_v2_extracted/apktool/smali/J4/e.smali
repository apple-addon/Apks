.class public final LJ4/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/e$a;
    }
.end annotation


# instance fields
.field public final a:LC3/g;

.field public b:LJ4/e$a;


# direct methods
.method public constructor <init>(LC3/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/e;->a:LC3/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lz3/y;)LZf/q;
    .locals 3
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
    iget-object v0, p0, LJ4/e;->b:LJ4/e$a;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, v0, LJ4/e$a;->b:Landroid/net/Uri;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v2, p1, Lz3/y;->n:Landroid/net/Uri;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    :cond_0
    iget-object v0, v0, LJ4/e$a;->a:[B

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v1, p1, Lz3/y;->k:[B

    .line 22
    .line 23
    invoke-static {v0, v1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    :cond_1
    iget-object p0, p0, LJ4/e;->b:LJ4/e$a;

    .line 30
    .line 31
    iget-object p0, p0, LJ4/e$a;->c:LZf/q;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_2
    iget-object v0, p0, LJ4/e;->a:LC3/g;

    .line 38
    .line 39
    invoke-interface {v0, p1}, LC3/g;->a(Lz3/y;)LZf/q;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-nez v0, :cond_3

    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    return-object p0

    .line 47
    :cond_3
    new-instance v1, LJ4/e$a;

    .line 48
    .line 49
    invoke-direct {v1, p1, v0}, LJ4/e$a;-><init>(Lz3/y;LZf/q;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, LJ4/e;->b:LJ4/e$a;

    .line 53
    .line 54
    return-object v0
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
    iget-object v0, p0, LJ4/e;->b:LJ4/e$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, LJ4/e$a;->b:Landroid/net/Uri;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, LJ4/e;->b:LJ4/e$a;

    .line 16
    .line 17
    iget-object p0, p0, LJ4/e$a;->c:LZf/q;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    iget-object v0, p0, LJ4/e;->a:LC3/g;

    .line 24
    .line 25
    invoke-interface {v0, p1}, LC3/g;->b(Landroid/net/Uri;)LZf/q;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, LJ4/e$a;

    .line 30
    .line 31
    invoke-direct {v1, p1, v0}, LJ4/e$a;-><init>(Landroid/net/Uri;LZf/q;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, LJ4/e;->b:LJ4/e$a;

    .line 35
    .line 36
    return-object v0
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
    iget-object v0, p0, LJ4/e;->b:LJ4/e$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, LJ4/e$a;->a:[B

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, LJ4/e;->b:LJ4/e$a;

    .line 16
    .line 17
    iget-object p0, p0, LJ4/e$a;->c:LZf/q;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    iget-object v0, p0, LJ4/e;->a:LC3/g;

    .line 24
    .line 25
    invoke-interface {v0, p1}, LC3/g;->c([B)LZf/q;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, LJ4/e$a;

    .line 30
    .line 31
    invoke-direct {v1, p1, v0}, LJ4/e$a;-><init>([BLZf/q;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, LJ4/e;->b:LJ4/e$a;

    .line 35
    .line 36
    return-object v0
.end method
