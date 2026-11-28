.class public final LE7/o;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LD7/p;",
        "LD7/p;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "LD7/p;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$2$2"
    f = "CollectionTrackListHelper.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:LD7/p;

.field public synthetic b:LD7/p;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LD7/p;

    .line 2
    .line 3
    check-cast p2, LD7/p;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance p0, LE7/o;

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    invoke-direct {p0, v0, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LE7/o;->a:LD7/p;

    .line 14
    .line 15
    iput-object p2, p0, LE7/o;->b:LD7/p;

    .line 16
    .line 17
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, LE7/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LE7/o;->a:LD7/p;

    .line 7
    .line 8
    iget-object p0, p0, LE7/o;->b:LD7/p;

    .line 9
    .line 10
    instance-of v0, p0, LD7/p$b;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    check-cast p0, LD7/p$b;

    .line 16
    .line 17
    iget-object p0, p0, LD7/p$b;->a:LD7/h;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    :goto_0
    iget-object p0, p0, LD7/h;->e:LD7/j;

    .line 25
    .line 26
    instance-of v0, p0, LD7/j$b;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    new-instance v0, LD7/p$c;

    .line 31
    .line 32
    check-cast p0, LD7/j$b;

    .line 33
    .line 34
    iget-object v1, p0, LD7/j$b;->a:LD7/a;

    .line 35
    .line 36
    iget-object p0, p0, LD7/j$b;->b:Ljava/util/List;

    .line 37
    .line 38
    invoke-direct {v0, v1, p0, p1}, LD7/p$c;-><init>(LD7/a;Ljava/util/List;Z)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    instance-of v0, p0, LD7/j$a;

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    new-instance v0, LD7/p$a;

    .line 47
    .line 48
    check-cast p0, LD7/j$a;

    .line 49
    .line 50
    iget v1, p0, LD7/j$a;->a:I

    .line 51
    .line 52
    iget-object p0, p0, LD7/j$a;->b:Ljava/util/List;

    .line 53
    .line 54
    invoke-direct {v0, v1, p0, p1}, LD7/p$a;-><init>(ILjava/util/List;Z)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_3
    if-nez p0, :cond_4

    .line 59
    .line 60
    :goto_1
    const/4 p0, 0x0

    .line 61
    return-object p0

    .line 62
    :cond_4
    new-instance p0, Lai/n;

    .line 63
    .line 64
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p0
.end method
