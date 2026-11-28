.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->resetCollabLinkAndShowShareLink()V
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$resetCollabLinkAndShowShareLink$1"
    f = "ManageCollabViewModel.kt"
    l = {
        0x102
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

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
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$m;->a:I

    .line 28
    .line 29
    invoke-static {v2, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$resetCollabInviteURL(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-ne p0, v0, :cond_2

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_2
    :goto_0
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollabActionsLiveData()Landroidx/lifecycle/H;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    new-instance p1, Ljava/lang/Integer;

    .line 41
    .line 42
    const/4 v0, 0x7

    .line 43
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-static {v2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$set(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollabActionsLiveData()Landroidx/lifecycle/H;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-instance p1, Ljava/lang/Integer;

    .line 54
    .line 55
    const/16 v0, 0xa

    .line 56
    .line 57
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-static {v2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$set(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0
.end method
