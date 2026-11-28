.class public final Lvj/a;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(ZLvj/e;Lvj/g$a;I)Luj/X;
    .locals 6

    .line 1
    sget-object v3, Lvj/r;->a:Lvj/r;

    .line 2
    .line 3
    and-int/lit8 v0, p3, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lvj/e$a;->b:Lvj/e$a;

    .line 8
    .line 9
    :cond_0
    move-object v4, p1

    .line 10
    and-int/lit8 p1, p3, 0x10

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    sget-object p2, Lvj/g$a;->a:Lvj/g$a;

    .line 15
    .line 16
    :cond_1
    move-object v5, p2

    .line 17
    const-string p1, "kotlinTypePreparator"

    .line 18
    .line 19
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p1, "kotlinTypeRefiner"

    .line 23
    .line 24
    invoke-static {v5, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Luj/X;

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    move v1, p0

    .line 31
    invoke-direct/range {v0 .. v5}, Luj/X;-><init>(ZZLvj/b;Lvj/e;Lvj/g;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method
