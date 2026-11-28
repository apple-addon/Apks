.class public final Lz0/H1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lni/b;
.end annotation


# direct methods
.method public static final a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V
    .locals 1

    .line 1
    invoke-interface {p0}, Lz0/n;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0, p1, p2}, Lz0/n;->a(Ljava/lang/Object;Loi/p;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static final b(Lz0/n;Lo1/g$a$a;)V
    .locals 3

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    new-instance v1, LCa/c;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p1, v2}, LCa/c;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lz0/n;->a(Ljava/lang/Object;Loi/p;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static final c(Ljava/lang/Object;Loi/p;Lz0/n;)V
    .locals 1

    .line 1
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    :goto_0
    invoke-interface {p2, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p2, p0, p1}, Lz0/n;->a(Ljava/lang/Object;Loi/p;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
