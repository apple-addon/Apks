.class public final Lfk/w0;
.super Lfk/f0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lfk/f0<",
        "Lai/z;",
        "Lai/A;",
        "Lfk/v0;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:Lfk/w0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfk/w0;

    .line 2
    .line 3
    sget-object v1, Lfk/x0;->a:Lfk/x0;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lfk/f0;-><init>(Lbk/c;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lfk/w0;->c:Lfk/w0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lai/A;

    .line 2
    .line 3
    iget-object p0, p1, Lai/A;->a:[J

    .line 4
    .line 5
    const-string p1, "$this$collectionSize"

    .line 6
    .line 7
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    array-length p0, p0

    .line 11
    return p0
.end method

.method public final f(Lek/a;ILjava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p3, Lfk/v0;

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
    invoke-interface {p1, p0, p2}, Lek/a;->R(Lfk/e0;I)Lek/c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, Lek/c;->I()J

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    invoke-static {p3}, Lfk/d0;->c(Lfk/d0;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p3, Lfk/v0;->a:[J

    .line 22
    .line 23
    iget v0, p3, Lfk/v0;->b:I

    .line 24
    .line 25
    add-int/lit8 v1, v0, 0x1

    .line 26
    .line 27
    iput v1, p3, Lfk/v0;->b:I

    .line 28
    .line 29
    aput-wide p0, p2, v0

    .line 30
    .line 31
    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lai/A;

    .line 2
    .line 3
    iget-object p0, p1, Lai/A;->a:[J

    .line 4
    .line 5
    const-string p1, "$this$toBuilder"

    .line 6
    .line 7
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lfk/v0;

    .line 11
    .line 12
    invoke-direct {p1}, Lfk/d0;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p0, p1, Lfk/v0;->a:[J

    .line 16
    .line 17
    array-length p0, p0

    .line 18
    iput p0, p1, Lfk/v0;->b:I

    .line 19
    .line 20
    const/16 p0, 0xa

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Lfk/v0;->b(I)V

    .line 23
    .line 24
    .line 25
    return-object p1
.end method

.method public final j()Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    new-array p0, p0, [J

    .line 3
    .line 4
    new-instance v0, Lai/A;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lai/A;-><init>([J)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final k(Lek/b;Ljava/lang/Object;I)V
    .locals 4

    .line 1
    check-cast p2, Lai/A;

    .line 2
    .line 3
    iget-object p2, p2, Lai/A;->a:[J

    .line 4
    .line 5
    const-string v0, "encoder"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    if-ge v0, p3, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lfk/f0;->b:Lfk/e0;

    .line 14
    .line 15
    invoke-interface {p1, v1, v0}, Lek/b;->o0(Lfk/e0;I)Lek/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    aget-wide v2, p2, v0

    .line 20
    .line 21
    invoke-interface {v1, v2, v3}, Lek/d;->T(J)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method
