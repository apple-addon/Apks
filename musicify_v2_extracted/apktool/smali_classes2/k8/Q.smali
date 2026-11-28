.class public final Lk8/Q;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.concerts.composables.ConcertDetailsScreenKt$ConcertDetailsScreen$2$1$1$1$5$4$1$1"
    f = "ConcertDetailsScreen.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic d:LN8/d;


# direct methods
.method public constructor <init>(Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/internals/Relationship;LN8/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            "LN8/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lk8/Q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lk8/Q;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, Lk8/Q;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lk8/Q;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 6
    .line 7
    iput-object p4, p0, Lk8/Q;->d:LN8/d;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lk8/Q;

    .line 2
    .line 3
    iget-object v3, p0, Lk8/Q;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 4
    .line 5
    iget-object v4, p0, Lk8/Q;->d:LN8/d;

    .line 6
    .line 7
    iget-object v1, p0, Lk8/Q;->a:Ljava/lang/String;

    .line 8
    .line 9
    iget v2, p0, Lk8/Q;->b:I

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lk8/Q;-><init>(Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/internals/Relationship;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lk8/Q;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lk8/Q;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lk8/Q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lk8/Q;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    const/4 v11, 0x0

    .line 13
    const/4 v12, 0x0

    .line 14
    iget-object v0, p0, Lk8/Q;->a:Ljava/lang/String;

    .line 15
    .line 16
    iget v1, p0, Lk8/Q;->b:I

    .line 17
    .line 18
    const-string v2, "shelf"

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v8, 0x0

    .line 25
    const/4 v9, 0x0

    .line 26
    iget-object v10, p0, Lk8/Q;->d:LN8/d;

    .line 27
    .line 28
    const/16 v13, 0x1bd8

    .line 29
    .line 30
    invoke-static/range {v0 .. v13}, LRb/I;->c(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;LN8/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
