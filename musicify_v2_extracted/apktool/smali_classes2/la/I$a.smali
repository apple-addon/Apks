.class public final Lla/I$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/I;->c(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmh/w;Lla/d;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistScrollableContent$1$1"
    f = "ArtistContent.kt"
    l = {
        0x1e9
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;


# direct methods
.method public constructor <init>(Lz0/D1;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/D1<",
            "Ljava/lang/Float;",
            ">;",
            "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lla/I$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lla/I$a;->b:Lz0/D1;

    .line 2
    .line 3
    iput-object p2, p0, Lla/I$a;->c:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance p1, Lla/I$a;

    .line 2
    .line 3
    iget-object v0, p0, Lla/I$a;->b:Lz0/D1;

    .line 4
    .line 5
    iget-object p0, p0, Lla/I$a;->c:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lla/I$a;-><init>(Lz0/D1;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lla/I$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lla/I$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lla/I$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lla/I$a;->a:I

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
    new-instance p1, LK/L0;

    .line 26
    .line 27
    iget-object v1, p0, Lla/I$a;->b:Lz0/D1;

    .line 28
    .line 29
    const/4 v3, 0x6

    .line 30
    invoke-direct {p1, v1, v3}, LK/L0;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1}, LC4/f;->l(Loi/a;)LQj/m0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, Lla/I$a$b;

    .line 38
    .line 39
    invoke-direct {v1, p1}, Lla/I$a$b;-><init>(LQj/m0;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v1, Lla/I$a$a;

    .line 47
    .line 48
    iget-object v3, p0, Lla/I$a;->c:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 49
    .line 50
    invoke-direct {v1, v3}, Lla/I$a$a;-><init>(Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;)V

    .line 51
    .line 52
    .line 53
    iput v2, p0, Lla/I$a;->a:I

    .line 54
    .line 55
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-ne p0, v0, :cond_2

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
