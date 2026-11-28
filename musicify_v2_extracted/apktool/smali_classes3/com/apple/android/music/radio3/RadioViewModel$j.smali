.class public final Lcom/apple/android/music/radio3/RadioViewModel$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio3/RadioViewModel;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/radio3/g;",
        ">;",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.radio3.RadioViewModel$special$$inlined$flatMapLatest$1"
    f = "RadioViewModel.kt"
    l = {
        0xbd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LQj/h;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/radio3/RadioViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio3/RadioViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio3/RadioViewModel$j;->d:Lcom/apple/android/music/radio3/RadioViewModel;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/radio3/RadioViewModel$j;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel$j;->d:Lcom/apple/android/music/radio3/RadioViewModel;

    .line 8
    .line 9
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/radio3/RadioViewModel$j;-><init>(Lcom/apple/android/music/radio3/RadioViewModel;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/radio3/RadioViewModel$j;->b:LQj/h;

    .line 13
    .line 14
    iput-object p2, v0, Lcom/apple/android/music/radio3/RadioViewModel$j;->c:Ljava/lang/Object;

    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Lcom/apple/android/music/radio3/RadioViewModel$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/radio3/RadioViewModel$j;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/radio3/RadioViewModel$j;->b:LQj/h;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/radio3/RadioViewModel$j;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iget-object v3, p0, Lcom/apple/android/music/radio3/RadioViewModel$j;->d:Lcom/apple/android/music/radio3/RadioViewModel;

    .line 36
    .line 37
    invoke-static {v3}, Lcom/apple/android/music/radio3/RadioViewModel;->access$getDataSource$p(Lcom/apple/android/music/radio3/RadioViewModel;)Lcom/apple/android/music/radio3/RadioViewModel$b;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    new-instance v5, Lcom/apple/android/music/radio3/h;

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    invoke-direct {v5, v4, v6}, Lcom/apple/android/music/radio3/h;-><init>(Lcom/apple/android/music/radio3/RadioViewModel$b;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    new-instance v4, LQj/m0;

    .line 51
    .line 52
    invoke-direct {v4, v5}, LQj/m0;-><init>(Loi/p;)V

    .line 53
    .line 54
    .line 55
    sget-object v5, LNj/Y;->a:LXj/c;

    .line 56
    .line 57
    sget-object v5, LXj/b;->b:LXj/b;

    .line 58
    .line 59
    invoke-static {v4, v5}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    new-instance v5, Lcom/apple/android/music/radio3/RadioViewModel$h;

    .line 64
    .line 65
    invoke-direct {v5, v3, v1, v6}, Lcom/apple/android/music/radio3/RadioViewModel$h;-><init>(Lcom/apple/android/music/radio3/RadioViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v4, v5}, Lcom/apple/android/music/library3/Q0;->C(LQj/g;Loi/p;)LRj/k;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iput v2, p0, Lcom/apple/android/music/radio3/RadioViewModel$j;->a:I

    .line 73
    .line 74
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-ne p0, v0, :cond_2

    .line 79
    .line 80
    return-object v0

    .line 81
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
