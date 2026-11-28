.class public final Landroidx/paging/T$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/T;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# direct methods
.method public static a(LNj/C;LNj/C;LNj/G;Landroidx/paging/T$a;Landroidx/paging/T$d;Landroidx/paging/b0$b$b;Landroidx/paging/b0;Ljava/lang/Object;)Landroidx/paging/g;
    .locals 9

    .line 1
    const-string v0, "pagingSource"

    .line 2
    .line 3
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "coroutineScope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyDispatcher"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "fetchDispatcher"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "config"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    if-nez p5, :cond_0

    .line 27
    .line 28
    new-instance v0, Landroidx/paging/b0$a$c;

    .line 29
    .line 30
    iget v4, p4, Landroidx/paging/T$d;->d:I

    .line 31
    .line 32
    iget-boolean v6, p4, Landroidx/paging/T$d;->c:Z

    .line 33
    .line 34
    move-object/from16 v8, p7

    .line 35
    .line 36
    invoke-direct {v0, v4, v8, v6}, Landroidx/paging/b0$a$c;-><init>(ILjava/lang/Object;Z)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Landroidx/paging/U;

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    invoke-direct {v4, p6, v0, v6}, Landroidx/paging/U;-><init>(Landroidx/paging/b0;Landroidx/paging/b0$a$c;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lei/f;->a:Lei/f;

    .line 46
    .line 47
    invoke-static {v0, v4}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroidx/paging/b0$b$b;

    .line 52
    .line 53
    move-object v6, v0

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move-object/from16 v8, p7

    .line 56
    .line 57
    move-object v6, p5

    .line 58
    :goto_0
    new-instance v0, Landroidx/paging/g;

    .line 59
    .line 60
    move-object v1, p0

    .line 61
    move-object v2, p1

    .line 62
    move-object v3, p2

    .line 63
    move-object v4, p3

    .line 64
    move-object v5, p4

    .line 65
    move-object v7, p6

    .line 66
    invoke-direct/range {v0 .. v8}, Landroidx/paging/g;-><init>(LNj/C;LNj/C;LNj/G;Landroidx/paging/T$a;Landroidx/paging/T$d;Landroidx/paging/b0$b$b;Landroidx/paging/b0;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-object v0
.end method
