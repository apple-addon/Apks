.class public final LH0/l$a;
.super LE0/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH0/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LE0/f<",
        "Lz0/C<",
        "Ljava/lang/Object;",
        ">;",
        "Lz0/I1<",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation


# instance fields
.field public g:LH0/l;


# direct methods
.method public constructor <init>(LH0/l;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractMap;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE0/f;->a:LE0/d;

    .line 5
    .line 6
    new-instance v0, LBh/b;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, v1}, LBh/b;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LE0/f;->b:LBh/b;

    .line 13
    .line 14
    iget-object v0, p1, LE0/d;->a:LE0/t;

    .line 15
    .line 16
    iput-object v0, p0, LE0/f;->c:LE0/t;

    .line 17
    .line 18
    invoke-virtual {p1}, LE0/d;->d()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, LE0/f;->f:I

    .line 23
    .line 24
    iput-object p1, p0, LH0/l$a;->g:LH0/l;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final bridge containsKey(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lz0/C;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Lz0/C;

    .line 8
    .line 9
    invoke-super {p0, p1}, LE0/f;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final bridge containsValue(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lz0/I1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Lz0/I1;

    .line 8
    .line 9
    invoke-super {p0, p1}, Ljava/util/AbstractMap;->containsValue(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final bridge synthetic f()LE0/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LH0/l$a;->i()LH0/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    instance-of v0, p1, Lz0/C;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    check-cast p1, Lz0/C;

    .line 8
    .line 9
    invoke-super {p0, p1}, LE0/f;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lz0/I1;

    .line 14
    .line 15
    return-object p0
.end method

.method public final bridge getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    instance-of v0, p1, Lz0/C;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p2

    .line 6
    :cond_0
    check-cast p1, Lz0/C;

    .line 7
    .line 8
    check-cast p2, Lz0/I1;

    .line 9
    .line 10
    invoke-super {p0, p1, p2}, Ljava/util/AbstractMap;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lz0/I1;

    .line 15
    .line 16
    return-object p0
.end method

.method public final i()LH0/l;
    .locals 3

    .line 1
    iget-object v0, p0, LE0/f;->c:LE0/t;

    .line 2
    .line 3
    iget-object v1, p0, LH0/l$a;->g:LH0/l;

    .line 4
    .line 5
    iget-object v2, v1, LE0/d;->a:LE0/t;

    .line 6
    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LBh/b;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, v1}, LBh/b;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LE0/f;->b:LBh/b;

    .line 17
    .line 18
    new-instance v1, LH0/l;

    .line 19
    .line 20
    iget-object v0, p0, LE0/f;->c:LE0/t;

    .line 21
    .line 22
    invoke-virtual {p0}, LE0/f;->c()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-direct {v1, v0, v2}, LE0/d;-><init>(LE0/t;I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iput-object v1, p0, LH0/l$a;->g:LH0/l;

    .line 30
    .line 31
    return-object v1
.end method

.method public final bridge remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    instance-of v0, p1, Lz0/C;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    check-cast p1, Lz0/C;

    .line 8
    .line 9
    invoke-super {p0, p1}, LE0/f;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lz0/I1;

    .line 14
    .line 15
    return-object p0
.end method
