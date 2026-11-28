.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->checkAppleIDAvailability(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;",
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$checkAppleIDAvailability$1$1"
    f = "FamilyViewModel.kt"
    l = {
        0x2d2,
        0x2d2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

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
    .locals 2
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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;-><init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, LQj/h;

    .line 28
    .line 29
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    move-object v10, p0

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->b:Ljava/lang/Object;

    .line 38
    .line 39
    move-object v1, p1

    .line 40
    check-cast v1, LQj/h;

    .line 41
    .line 42
    iget-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->c:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v5, :cond_4

    .line 45
    .line 46
    sget-object v4, LFb/v;->a:LFb/v;

    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 49
    .line 50
    iget-object v6, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->appleId:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v7, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v8, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v9, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->password:Ljava/lang/String;

    .line 57
    .line 58
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->b:Ljava/lang/Object;

    .line 59
    .line 60
    iput v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->a:I

    .line 61
    .line 62
    move-object v10, p0

    .line 63
    invoke-virtual/range {v4 .. v10}, LFb/v;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v0, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 71
    iput-object p0, v10, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->b:Ljava/lang/Object;

    .line 72
    .line 73
    iput v2, v10, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$o;->a:I

    .line 74
    .line 75
    invoke-interface {v1, p1, v10}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v0, :cond_4

    .line 80
    .line 81
    :goto_1
    return-object v0

    .line 82
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0
.end method
