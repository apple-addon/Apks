.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->addMemberToFamily(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)LQj/g;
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$addMemberToFamily$1$1"
    f = "FamilyViewModel.kt"
    l = {
        0x355,
        0x355,
        0x35f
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

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Z

.field public final synthetic l:Ljava/lang/Boolean;

.field public final synthetic x:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/Boolean;",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->e:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->f:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->g:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->h:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->j:Ljava/lang/String;

    .line 12
    .line 13
    iput-boolean p7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->k:Z

    .line 14
    .line 15
    iput-object p8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->l:Ljava/lang/Boolean;

    .line 16
    .line 17
    iput-object p9, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->x:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1, p10}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 11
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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;

    .line 2
    .line 3
    iget-object v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->l:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object v9, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->x:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->f:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->g:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->h:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->j:Ljava/lang/String;

    .line 18
    .line 19
    iget-boolean v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->k:Z

    .line 20
    .line 21
    move-object v10, p2

    .line 22
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->c:Ljava/lang/Object;

    .line 26
    .line 27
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v9, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->b:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v10, 0x2

    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v11, 0x0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    if-eq v0, v2, :cond_2

    .line 12
    .line 13
    if-eq v0, v10, :cond_1

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, LQj/h;

    .line 29
    .line 30
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->a:LQj/h;

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, LQj/h;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    move-object v12, v0

    .line 45
    move-object v0, p1

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->c:Ljava/lang/Object;

    .line 51
    .line 52
    move-object v12, v0

    .line 53
    check-cast v12, LQj/h;

    .line 54
    .line 55
    move v0, v1

    .line 56
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->d:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz v1, :cond_6

    .line 59
    .line 60
    sget-object v0, LFb/v;->a:LFb/v;

    .line 61
    .line 62
    iget-boolean v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->k:Z

    .line 63
    .line 64
    if-ne v3, v2, :cond_4

    .line 65
    .line 66
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->l:Ljava/lang/Boolean;

    .line 67
    .line 68
    move-object v7, v3

    .line 69
    goto :goto_1

    .line 70
    :cond_4
    move-object v7, v11

    .line 71
    :goto_1
    iput-object v12, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->c:Ljava/lang/Object;

    .line 72
    .line 73
    iput-object v12, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->a:LQj/h;

    .line 74
    .line 75
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->b:I

    .line 76
    .line 77
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->e:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->f:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->g:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->h:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v6, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->j:Ljava/lang/String;

    .line 86
    .line 87
    move-object v8, p0

    .line 88
    invoke-virtual/range {v0 .. v8}, LFb/v;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lgi/c;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    if-ne v0, v9, :cond_5

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_5
    move-object v1, v12

    .line 96
    :goto_2
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->c:Ljava/lang/Object;

    .line 97
    .line 98
    iput-object v11, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->a:LQj/h;

    .line 99
    .line 100
    iput v10, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->b:I

    .line 101
    .line 102
    invoke-interface {v12, v0, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-ne v0, v9, :cond_7

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_6
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->x:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 113
    .line 114
    invoke-static {v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$get_icloudUIError$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LPj/h;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    new-instance v2, Lcom/apple/android/music/common/viewmodel/a$c;

    .line 119
    .line 120
    invoke-direct {v2}, Lcom/apple/android/music/common/viewmodel/a;-><init>()V

    .line 121
    .line 122
    .line 123
    iput-object v11, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->c:Ljava/lang/Object;

    .line 124
    .line 125
    iput v0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$g;->b:I

    .line 126
    .line 127
    invoke-interface {v1, v2, p0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-ne v0, v9, :cond_7

    .line 132
    .line 133
    :goto_3
    return-object v9

    .line 134
    :cond_7
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object v0
.end method
