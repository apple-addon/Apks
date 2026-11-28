.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getCreateChildTermsAndConditions(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;)LQj/g;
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
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;",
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$getCreateChildTermsAndConditions$1$1"
    f = "FamilyViewModel.kt"
    l = {
        0x30d,
        0x30c,
        0x313
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LQj/h;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

.field public final synthetic f:Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;

.field public final synthetic g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->g:Ljava/util/Map;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->g:Ljava/util/Map;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;-><init>(Ljava/lang/String;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->c:Ljava/lang/Object;

    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->b:I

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
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->c:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->a:LQj/h;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, LQj/h;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    move-object v11, p0

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->c:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v1, p1

    .line 51
    check-cast v1, LQj/h;

    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 54
    .line 55
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->d:Ljava/lang/String;

    .line 56
    .line 57
    if-eqz v7, :cond_5

    .line 58
    .line 59
    sget-object v6, LFb/v;->a:LFb/v;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getJson$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)Lgk/c;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    sget-object v8, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;

    .line 69
    .line 70
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;->serializer()Lbk/c;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    iget-object v9, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;

    .line 75
    .line 76
    invoke-virtual {v2, v8, v9}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    invoke-static {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getOrganizerStoreFront(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->c:Ljava/lang/Object;

    .line 85
    .line 86
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->a:LQj/h;

    .line 87
    .line 88
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->b:I

    .line 89
    .line 90
    iget-object v10, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->g:Ljava/util/Map;

    .line 91
    .line 92
    move-object v11, p0

    .line 93
    invoke-virtual/range {v6 .. v11}, LFb/v;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v0, :cond_4

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_4
    move-object v2, v1

    .line 101
    :goto_1
    iput-object v2, v11, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->c:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object v5, v11, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->a:LQj/h;

    .line 104
    .line 105
    iput v3, v11, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->b:I

    .line 106
    .line 107
    invoke-interface {v1, p1, v11}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    if-ne p0, v0, :cond_6

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_5
    move-object v11, p0

    .line 115
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    invoke-static {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$get_icloudUIError$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LPj/h;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    new-instance p1, Lcom/apple/android/music/common/viewmodel/a$c;

    .line 123
    .line 124
    invoke-direct {p1}, Lcom/apple/android/music/common/viewmodel/a;-><init>()V

    .line 125
    .line 126
    .line 127
    iput-object v5, v11, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->c:Ljava/lang/Object;

    .line 128
    .line 129
    iput v2, v11, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$T;->b:I

    .line 130
    .line 131
    invoke-interface {p0, p1, v11}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-ne p0, v0, :cond_6

    .line 136
    .line 137
    :goto_2
    return-object v0

    .line 138
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0
.end method
