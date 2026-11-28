.class public final Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->loadGroupingsPageResponse()Landroidx/lifecycle/H;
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
    c = "com.apple.android.music.groupings.EditorialGroupingPageViewModel$loadGroupingsPageResponse$1"
    f = "EditorialGroupingPageViewModel.kt"
    l = {
        0x6a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;->b:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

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
    new-instance p1, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;->b:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;->b:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getGroupingId$p(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    invoke-static {v2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getGroupingUrl$p(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {v2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getGroupingId$p(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_2
    if-eqz p1, :cond_4

    .line 47
    .line 48
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 49
    .line 50
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 51
    .line 52
    .line 53
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;->EDITORIAL_GROUPING_BY_ID:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 54
    .line 55
    invoke-virtual {v1, v5, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withGroup(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 56
    .line 57
    .line 58
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sget-object v5, Lbi/y;->a:Lbi/y;

    .line 69
    .line 70
    invoke-static {v5}, LX8/r;->a(Ljava/util/Map;)Ljava/util/HashMap;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    iput v3, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$c;->a:I

    .line 75
    .line 76
    invoke-interface {p1, v1, v5, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->getGroupResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_3

    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    move-object p1, v4

    .line 87
    :goto_1
    sget-object v5, Lcom/apple/android/music/groupings/a;->a:Lcom/apple/android/music/groupings/a$a;

    .line 88
    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-eqz p0, :cond_5

    .line 96
    .line 97
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    move-object v4, p0

    .line 102
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    :cond_5
    move-object v6, v4

    .line 105
    new-instance v7, Lh7/a;

    .line 106
    .line 107
    invoke-direct {v7}, Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-static {v2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getInternalGroupingsLiveResult(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    invoke-static {v2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getInternalExtrasLiveResult(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    const/16 v10, 0x10

    .line 119
    .line 120
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/groupings/a$a;->b(Lcom/apple/android/music/groupings/a$a;Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/n0;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;I)V

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method
