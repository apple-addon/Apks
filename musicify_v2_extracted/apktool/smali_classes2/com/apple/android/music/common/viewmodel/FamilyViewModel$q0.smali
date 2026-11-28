.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->sendInvitation(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)LQj/g;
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$sendInvitation$1$1"
    f = "FamilyViewModel.kt"
    l = {
        0x242,
        0x242,
        0x24a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LQj/h;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "ZZ",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->e:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->f:Ljava/lang/String;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->g:Z

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->h:Z

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->j:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->k:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;

    .line 2
    .line 3
    iget-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->j:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->k:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->f:Ljava/lang/String;

    .line 12
    .line 13
    iget-boolean v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->g:Z

    .line 14
    .line 15
    iget-boolean v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->h:Z

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->c:Ljava/lang/Object;

    .line 22
    .line 23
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->b:I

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
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->c:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->a:LQj/h;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, LQj/h;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object v13, p0

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->c:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v1, p1

    .line 51
    check-cast v1, LQj/h;

    .line 52
    .line 53
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->d:Ljava/lang/String;

    .line 54
    .line 55
    if-eqz v7, :cond_5

    .line 56
    .line 57
    sget-object v6, LFb/v;->a:LFb/v;

    .line 58
    .line 59
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->c:Ljava/lang/Object;

    .line 60
    .line 61
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->a:LQj/h;

    .line 62
    .line 63
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->b:I

    .line 64
    .line 65
    iget-object v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->e:Ljava/lang/String;

    .line 66
    .line 67
    iget-boolean v11, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->h:Z

    .line 68
    .line 69
    iget-object v12, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->j:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v9, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->f:Ljava/lang/String;

    .line 72
    .line 73
    iget-boolean v10, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->g:Z

    .line 74
    .line 75
    move-object v13, p0

    .line 76
    invoke-virtual/range {v6 .. v13}, LFb/v;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_4

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    move-object v2, v1

    .line 84
    :goto_1
    iput-object v2, v13, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->c:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object v5, v13, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->a:LQj/h;

    .line 87
    .line 88
    iput v3, v13, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->b:I

    .line 89
    .line 90
    invoke-interface {v1, p1, v13}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-ne p0, v0, :cond_6

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_5
    move-object v13, p0

    .line 98
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    iget-object p0, v13, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->k:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 102
    .line 103
    invoke-static {p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$get_icloudUIError$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LPj/h;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    new-instance p1, Lcom/apple/android/music/common/viewmodel/a$c;

    .line 108
    .line 109
    invoke-direct {p1}, Lcom/apple/android/music/common/viewmodel/a;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object v5, v13, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    iput v2, v13, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$q0;->b:I

    .line 115
    .line 116
    invoke-interface {p0, p1, v13}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    if-ne p0, v0, :cond_6

    .line 121
    .line 122
    :goto_2
    return-object v0

    .line 123
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method
