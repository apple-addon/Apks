.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->loginToICloudUnreported(ZLjava/lang/String;)LQj/g;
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
        "Ljava/lang/String;",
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$loginToICloudUnreported$1"
    f = "FamilyViewModel.kt"
    l = {
        0xad,
        0xaf,
        0xb1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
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
    new-instance p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {p0, v0, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->c:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->b:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 9
    .line 10
    if-eq v1, v4, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_4

    .line 20
    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->a:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, LQj/h;

    .line 34
    .line 35
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v1, LQj/h;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, LQj/h;

    .line 53
    .line 54
    invoke-static {}, Lcom/apple/mediaservices/amsfacade/AmsApiKt;->getAmsApi()Lcom/apple/mediaservices/amsfacade/AmsApi;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->c:Ljava/lang/Object;

    .line 59
    .line 60
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->b:I

    .line 61
    .line 62
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amsfacade/AmsApi;->loginToICloud(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-ne v1, v0, :cond_4

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    move-object v5, v1

    .line 70
    move-object v1, p1

    .line 71
    move-object p1, v5

    .line 72
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 73
    .line 74
    if-eqz p1, :cond_7

    .line 75
    .line 76
    sget-object v4, Lja/c;->a:Lja/c;

    .line 77
    .line 78
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->c:Ljava/lang/Object;

    .line 79
    .line 80
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->a:Ljava/lang/String;

    .line 81
    .line 82
    iput v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->b:I

    .line 83
    .line 84
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    sget-object v4, Lja/c;->q:LO2/e$a;

    .line 92
    .line 93
    invoke-virtual {v3, v4, p1, p0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-ne v3, v0, :cond_5

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    :goto_1
    if-ne v3, v0, :cond_6

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_6
    move-object v3, v1

    .line 106
    move-object v1, p1

    .line 107
    :goto_2
    move-object p1, v1

    .line 108
    move-object v1, v3

    .line 109
    :cond_7
    const/4 v3, 0x0

    .line 110
    iput-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->c:Ljava/lang/Object;

    .line 111
    .line 112
    iput-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->a:Ljava/lang/String;

    .line 113
    .line 114
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g0;->b:I

    .line 115
    .line 116
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    if-ne p0, v0, :cond_8

    .line 121
    .line 122
    :goto_3
    return-object v0

    .line 123
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method
