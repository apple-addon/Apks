.class public final LU5/j$a;
.super Landroidx/room/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU5/j;-><init>(Landroidx/room/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/f<",
        "LU5/g;",
        ">;"
    }
.end annotation


# virtual methods
.method public final bind(Lo5/c;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p2, LU5/g;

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
    iget-object p0, p2, LU5/g;->a:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p2, LU5/g;->b:Ljava/lang/Long;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    const/4 p0, 0x2

    .line 26
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final createQuery()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)"

    .line 2
    .line 3
    return-object p0
.end method
