.class public final Lfk/m0;
.super Lfk/f0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lfk/f0<",
        "Ljava/lang/Short;",
        "[S",
        "Lfk/l0;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:Lfk/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfk/m0;

    .line 2
    .line 3
    sget-object v1, Lfk/n0;->a:Lfk/n0;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lfk/f0;-><init>(Lbk/c;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lfk/m0;->c:Lfk/m0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, [S

    .line 2
    .line 3
    const-string p0, "<this>"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    array-length p0, p1

    .line 9
    return p0
.end method

.method public final f(Lek/a;ILjava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p3, Lfk/l0;

    .line 2
    .line 3
    const-string v0, "builder"

    .line 4
    .line 5
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lfk/f0;->b:Lfk/e0;

    .line 9
    .line 10
    invoke-interface {p1, p0, p2}, Lek/a;->g0(Lfk/e0;I)S

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p3}, Lfk/d0;->c(Lfk/d0;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p3, Lfk/l0;->a:[S

    .line 18
    .line 19
    iget p2, p3, Lfk/l0;->b:I

    .line 20
    .line 21
    add-int/lit8 v0, p2, 0x1

    .line 22
    .line 23
    iput v0, p3, Lfk/l0;->b:I

    .line 24
    .line 25
    aput-short p0, p1, p2

    .line 26
    .line 27
    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [S

    .line 2
    .line 3
    const-string p0, "<this>"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance p0, Lfk/l0;

    .line 9
    .line 10
    invoke-direct {p0}, Lfk/d0;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lfk/l0;->a:[S

    .line 14
    .line 15
    array-length p1, p1

    .line 16
    iput p1, p0, Lfk/l0;->b:I

    .line 17
    .line 18
    const/16 p1, 0xa

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lfk/l0;->b(I)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public final j()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    new-array p0, p0, [S

    .line 3
    .line 4
    return-object p0
.end method

.method public final k(Lek/b;Ljava/lang/Object;I)V
    .locals 3

    .line 1
    check-cast p2, [S

    .line 2
    .line 3
    const-string v0, "encoder"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "content"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    if-ge v0, p3, :cond_0

    .line 15
    .line 16
    aget-short v1, p2, v0

    .line 17
    .line 18
    iget-object v2, p0, Lfk/f0;->b:Lfk/e0;

    .line 19
    .line 20
    invoke-interface {p1, v2, v0, v1}, Lek/b;->L(Lfk/e0;IS)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method
