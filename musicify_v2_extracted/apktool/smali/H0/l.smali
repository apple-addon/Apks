.class public final LH0/l;
.super LE0/d;
.source "MusicApp"

# interfaces
.implements Lz0/J0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH0/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LE0/d<",
        "Lz0/C<",
        "Ljava/lang/Object;",
        ">;",
        "Lz0/I1<",
        "Ljava/lang/Object;",
        ">;>;",
        "Lz0/J0;"
    }
.end annotation


# static fields
.field public static final d:LH0/l;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LH0/l;

    .line 2
    .line 3
    sget-object v1, LE0/t;->e:LE0/t;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LE0/d;-><init>(LE0/t;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LH0/l;->d:LH0/l;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final L0(Lz0/O0;Lz0/I1;)LH0/l;
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, LE0/d;->a:LE0/t;

    .line 7
    .line 8
    invoke-virtual {v2, v0, v1, p1, p2}, LE0/t;->u(IILjava/lang/Object;Ljava/lang/Object;)LE0/t$a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p2, LH0/l;

    .line 16
    .line 17
    iget-object v0, p1, LE0/t$a;->a:LE0/t;

    .line 18
    .line 19
    iget p1, p1, LE0/t$a;->b:I

    .line 20
    .line 21
    iget p0, p0, LE0/d;->b:I

    .line 22
    .line 23
    add-int/2addr p0, p1

    .line 24
    invoke-direct {p2, v0, p0}, LE0/d;-><init>(LE0/t;I)V

    .line 25
    .line 26
    .line 27
    return-object p2
.end method

.method public final a(Lz0/C;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lz0/C<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lz0/H;->a(Lz0/J0;Lz0/C;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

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
    invoke-super {p0, p1}, LE0/d;->containsKey(Ljava/lang/Object;)Z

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
    invoke-super {p0, p1}, Lbi/e;->containsValue(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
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
    invoke-super {p0, p1}, LE0/d;->get(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-super {p0, p1, p2}, Ljava/util/Map;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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

.method public final r()LH0/l$a;
    .locals 1

    .line 1
    new-instance v0, LH0/l$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LH0/l$a;-><init>(LH0/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
