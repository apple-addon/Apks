.class public final synthetic Ll0/b1$e$a$a;
.super Lkotlin/jvm/internal/a;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll0/b1$e$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1019
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/a;",
        "Loi/l<",
        "LE1/p;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LE1/p;

    .line 2
    .line 3
    iget p1, p1, LE1/p;->a:I

    .line 4
    .line 5
    iget-object p0, p0, Lkotlin/jvm/internal/a;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ll0/b1;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x6

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget-object p1, Lp1/o0;->i:Lz0/E1;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, LT0/o;

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-interface {p0, p1}, LT0/o;->d(I)Z

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x5

    .line 29
    if-ne p1, v0, :cond_1

    .line 30
    .line 31
    sget-object p1, Lp1/o0;->i:Lz0/E1;

    .line 32
    .line 33
    invoke-static {p0, p1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, LT0/o;

    .line 38
    .line 39
    const/4 p1, 0x2

    .line 40
    invoke-interface {p0, p1}, LT0/o;->d(I)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v0, 0x7

    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Ll0/b1;->x2()Lp1/a1;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-interface {p0}, Lp1/a1;->b()V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
