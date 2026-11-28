.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->createChildAccount(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)LQj/g;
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
        "Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;",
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$createChildAccount$1$1"
    f = "FamilyViewModel.kt"
    l = {
        0x330,
        0x32f,
        0x334
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LQj/h;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

.field public final synthetic f:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->d:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;-><init>(Ljava/lang/String;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->c:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->b:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v4, :cond_2

    .line 12
    .line 13
    if-eq v1, v3, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, LQj/h;

    .line 29
    .line 30
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->a:LQj/h;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, LQj/h;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->c:Ljava/lang/Object;

    .line 48
    .line 49
    move-object v1, p1

    .line 50
    check-cast v1, LQj/h;

    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 53
    .line 54
    iget-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->d:Ljava/lang/String;

    .line 55
    .line 56
    if-eqz v6, :cond_5

    .line 57
    .line 58
    sget-object v2, LFb/v;->a:LFb/v;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getJson$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)Lgk/c;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    sget-object v7, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;

    .line 68
    .line 69
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;->serializer()Lbk/c;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    iget-object v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 74
    .line 75
    invoke-virtual {p1, v7, v8}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->c:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->a:LQj/h;

    .line 82
    .line 83
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->b:I

    .line 84
    .line 85
    invoke-virtual {v2, v6, p1, p0}, LFb/v;->g(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-ne p1, v0, :cond_4

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_4
    move-object v2, v1

    .line 93
    :goto_1
    iput-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->c:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->a:LQj/h;

    .line 96
    .line 97
    iput v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->b:I

    .line 98
    .line 99
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-ne p0, v0, :cond_6

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_5
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    invoke-static {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$get_icloudUIError$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LPj/h;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance v1, Lcom/apple/android/music/common/viewmodel/a$c;

    .line 114
    .line 115
    invoke-direct {v1}, Lcom/apple/android/music/common/viewmodel/a;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->c:Ljava/lang/Object;

    .line 119
    .line 120
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$z;->b:I

    .line 121
    .line 122
    invoke-interface {p1, v1, p0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-ne p0, v0, :cond_6

    .line 127
    .line 128
    :goto_2
    return-object v0

    .line 129
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0
.end method
