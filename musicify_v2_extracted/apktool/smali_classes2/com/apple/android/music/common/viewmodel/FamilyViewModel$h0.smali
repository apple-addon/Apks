.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;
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
        "Ljava/lang/Long;",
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$organizerDsidFlow$1"
    f = "FamilyViewModel.kt"
    l = {
        0xec,
        0xee
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->c:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->c:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->b:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->a:I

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
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_6

    .line 26
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LQj/h;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->c:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getOrganizerDsid()Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    if-eqz v4, :cond_4

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getOrganizerDsid()Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    const-wide/16 v1, 0x0

    .line 53
    .line 54
    :goto_1
    new-instance v4, Ljava/lang/Long;

    .line 55
    .line 56
    invoke-direct {v4, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 57
    .line 58
    .line 59
    iput v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->a:I

    .line 60
    .line 61
    invoke-interface {p1, v4, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, v0, :cond_8

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getFamilyMemberDetailsFlow()LQj/x0;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$h0;->a:I

    .line 73
    .line 74
    instance-of v2, p1, LQj/E0;

    .line 75
    .line 76
    if-nez v2, :cond_9

    .line 77
    .line 78
    new-instance v2, Li8/b;

    .line 79
    .line 80
    invoke-direct {v2, p1, v1}, Li8/b;-><init>(LQj/h;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 81
    .line 82
    .line 83
    new-instance p1, LQj/a0$a;

    .line 84
    .line 85
    invoke-direct {p1, v2}, LQj/a0$a;-><init>(LQj/h;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v3, p1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-ne p0, v0, :cond_5

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    :goto_2
    if-ne p0, v0, :cond_6

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    :goto_3
    if-ne p0, v0, :cond_7

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    :goto_4
    if-ne p0, v0, :cond_8

    .line 108
    .line 109
    :goto_5
    return-object v0

    .line 110
    :cond_8
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_9
    check-cast p1, LQj/E0;

    .line 114
    .line 115
    iget-object p0, p1, LQj/E0;->a:Ljava/lang/Throwable;

    .line 116
    .line 117
    throw p0
.end method
