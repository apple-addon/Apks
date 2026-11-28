.class public final synthetic Lcb/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    check-cast p2, Ldb/g;

    .line 7
    .line 8
    const-string p0, "person"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p2, Ldb/g;->a:Ljava/lang/String;

    .line 14
    .line 15
    return-object p0
.end method
