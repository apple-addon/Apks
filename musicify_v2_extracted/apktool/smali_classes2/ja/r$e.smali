.class public final Lja/r$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lja/r;->j(Lj8/B;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LO2/a;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertSelectedLocation$1"
    f = "ConcertsPreferencesManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:D

.field public final synthetic c:D

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(DDZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(DDZ",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lja/r$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lja/r$e;->b:D

    .line 2
    .line 3
    iput-wide p3, p0, Lja/r$e;->c:D

    .line 4
    .line 5
    iput-boolean p5, p0, Lja/r$e;->d:Z

    .line 6
    .line 7
    iput-object p6, p0, Lja/r$e;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p7, p0, Lja/r$e;->f:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lja/r$e;

    .line 2
    .line 3
    iget-object v6, p0, Lja/r$e;->e:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v7, p0, Lja/r$e;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-wide v1, p0, Lja/r$e;->b:D

    .line 8
    .line 9
    iget-wide v3, p0, Lja/r$e;->c:D

    .line 10
    .line 11
    iget-boolean v5, p0, Lja/r$e;->d:Z

    .line 12
    .line 13
    move-object v8, p2

    .line 14
    invoke-direct/range {v0 .. v8}, Lja/r$e;-><init>(DDZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lja/r$e;->a:Ljava/lang/Object;

    .line 18
    .line 19
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LO2/a;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lja/r$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lja/r$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lja/r$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lja/r$e;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LO2/a;

    .line 9
    .line 10
    sget-object v0, Lja/r;->j:LO2/e$a;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/Double;

    .line 13
    .line 14
    iget-wide v2, p0, Lja/r$e;->b:D

    .line 15
    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Double;-><init>(D)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sget-object v0, Lja/r;->k:LO2/e$a;

    .line 23
    .line 24
    new-instance v1, Ljava/lang/Double;

    .line 25
    .line 26
    iget-wide v2, p0, Lja/r$e;->c:D

    .line 27
    .line 28
    invoke-direct {v1, v2, v3}, Ljava/lang/Double;-><init>(D)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    sget-object v0, Lja/r;->b:LO2/e$a;

    .line 35
    .line 36
    iget-boolean v1, p0, Lja/r$e;->d:Z

    .line 37
    .line 38
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lja/r;->l:LO2/e$a;

    .line 46
    .line 47
    iget-object v1, p0, Lja/r$e;->e:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p1, v0, v1}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lja/r$e;->f:Ljava/lang/String;

    .line 53
    .line 54
    if-eqz p0, :cond_0

    .line 55
    .line 56
    sget-object v0, Lja/r;->i:LO2/e$a;

    .line 57
    .line 58
    invoke-virtual {p1, v0, p0}, LO2/a;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    sget-object p0, Lja/r;->i:LO2/e$a;

    .line 63
    .line 64
    invoke-virtual {p1, p0}, LO2/a;->g(LO2/e$a;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
