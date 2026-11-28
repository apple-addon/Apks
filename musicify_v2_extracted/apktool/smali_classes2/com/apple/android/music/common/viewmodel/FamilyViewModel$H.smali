.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;-><init>(Landroid/app/Application;)V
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
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$familyMemberDetailsFlow$1$1$1"
    f = "FamilyViewModel.kt"
    l = {
        0xd3,
        0xd6,
        0xd3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LQj/h;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->b:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_3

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
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->c:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, LQj/h;

    .line 32
    .line 33
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->a:LQj/h;

    .line 38
    .line 39
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v4, LQj/h;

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
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->c:Ljava/lang/Object;

    .line 51
    .line 52
    move-object v1, p1

    .line 53
    check-cast v1, LQj/h;

    .line 54
    .line 55
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->d:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    sget-object v6, LFb/v;->a:LFb/v;

    .line 63
    .line 64
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->c:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->a:LQj/h;

    .line 67
    .line 68
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->b:I

    .line 69
    .line 70
    invoke-virtual {v6, p1, p0}, LFb/v;->l(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v0, :cond_4

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_4
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 78
    .line 79
    if-nez p1, :cond_7

    .line 80
    .line 81
    :cond_5
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$get_icloudUIError$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LPj/h;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance v4, Lcom/apple/android/music/common/viewmodel/a$c;

    .line 91
    .line 92
    invoke-direct {v4}, Lcom/apple/android/music/common/viewmodel/a;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->c:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->a:LQj/h;

    .line 98
    .line 99
    iput v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->b:I

    .line 100
    .line 101
    invoke-interface {p1, v4, p0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-ne p1, v0, :cond_6

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    :goto_1
    move-object p1, v5

    .line 109
    :cond_7
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->c:Ljava/lang/Object;

    .line 110
    .line 111
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->a:LQj/h;

    .line 112
    .line 113
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$H;->b:I

    .line 114
    .line 115
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    if-ne p0, v0, :cond_8

    .line 120
    .line 121
    :goto_2
    return-object v0

    .line 122
    :cond_8
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0
.end method
