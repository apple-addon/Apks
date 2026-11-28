.class public final Lcom/apple/android/music/player2/FullScreenVideoActivity$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/FullScreenVideoActivity;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LPj/t<",
        "-",
        "Ljava/util/Locale;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player2.FullScreenVideoActivity$localeChangedFlow$2$1"
    f = "FullScreenVideoActivity.kt"
    l = {
        0xbc
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/player2/FullScreenVideoActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player2/FullScreenVideoActivity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player2/FullScreenVideoActivity$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->c:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->c:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPj/t;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LPj/t;

    .line 28
    .line 29
    new-instance v1, Lcom/apple/android/music/player2/FullScreenVideoActivity$c$a;

    .line 30
    .line 31
    invoke-direct {v1, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity$c$a;-><init>(LPj/t;)V

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->c:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 35
    .line 36
    invoke-virtual {v3, v1}, Le/i;->F(Lw2/a;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, LBa/F;

    .line 40
    .line 41
    const/4 v5, 0x6

    .line 42
    invoke-direct {v4, v3, v5, v1}, LBa/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput v2, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$c;->a:I

    .line 46
    .line 47
    invoke-static {p1, v4, p0}, LPj/r;->a(LPj/t;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-ne p0, v0, :cond_2

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
