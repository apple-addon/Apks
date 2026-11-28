.class public final LU5/q$a;
.super Landroidx/room/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU5/q;-><init>(Landroidx/room/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/f<",
        "LU5/m;",
        ">;"
    }
.end annotation


# virtual methods
.method public final bind(Lo5/c;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p2, LU5/m;

    .line 2
    .line 3
    const-string p0, "statement"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "entity"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    iget-object v0, p2, LU5/m;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {p1, p0, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget p0, p2, LU5/m;->b:I

    .line 20
    .line 21
    int-to-long v0, p0

    .line 22
    const/4 p0, 0x2

    .line 23
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 24
    .line 25
    .line 26
    iget p0, p2, LU5/m;->c:I

    .line 27
    .line 28
    int-to-long v0, p0

    .line 29
    const/4 p0, 0x3

    .line 30
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final createQuery()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)"

    .line 2
    .line 3
    return-object p0
.end method
