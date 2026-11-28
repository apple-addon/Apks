.class public final Lja/r$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lja/r;->b()LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/s<",
        "Ljava/lang/Double;",
        "Ljava/lang/Double;",
        "Ljava/lang/Boolean;",
        "Ljava/lang/String;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lj8/B;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.preferences.ConcertsPreferencesManager$concertSelectedLocationFlow$1"
    f = "ConcertsPreferencesManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:D

.field public synthetic b:D

.field public synthetic c:Z

.field public synthetic d:Ljava/lang/String;


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-wide v2, p0, Lja/r$b;->a:D

    .line 7
    .line 8
    iget-wide v4, p0, Lja/r$b;->b:D

    .line 9
    .line 10
    iget-boolean v6, p0, Lja/r$b;->c:Z

    .line 11
    .line 12
    iget-object p0, p0, Lja/r$b;->d:Ljava/lang/String;

    .line 13
    .line 14
    const-wide v0, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    cmpg-double p1, v2, v0

    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    cmpg-double p1, v4, v0

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    :goto_0
    const/4 p0, 0x0

    .line 29
    return-object p0

    .line 30
    :cond_1
    new-instance v1, Lj8/B;

    .line 31
    .line 32
    sget-object p1, Lj8/J;->a:Lj8/J;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {p0}, Lj8/J;->i(Ljava/lang/String;)Lj8/K;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    invoke-direct/range {v1 .. v7}, Lj8/B;-><init>(DDZLj8/K;)V

    .line 42
    .line 43
    .line 44
    return-object v1
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    check-cast p2, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    check-cast p3, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    check-cast p4, Ljava/lang/String;

    .line 20
    .line 21
    check-cast p5, Lkotlin/coroutines/Continuation;

    .line 22
    .line 23
    new-instance p3, Lja/r$b;

    .line 24
    .line 25
    const/4 v2, 0x5

    .line 26
    invoke-direct {p3, v2, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    iput-wide p0, p3, Lja/r$b;->a:D

    .line 30
    .line 31
    iput-wide v0, p3, Lja/r$b;->b:D

    .line 32
    .line 33
    iput-boolean p2, p3, Lja/r$b;->c:Z

    .line 34
    .line 35
    iput-object p4, p3, Lja/r$b;->d:Ljava/lang/String;

    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    invoke-virtual {p3, p0}, Lja/r$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method
