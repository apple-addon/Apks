.class public final Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->loadRemainingMemberSlots(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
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
    c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$loadRemainingMemberSlots$1"
    f = "AddNewMemberViewModel.kt"
    l = {
        0xa3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

.field public final synthetic c:Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->c:Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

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
    new-instance p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->c:Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;-><init>(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->getFamilyMemberDetailsFlow()LQj/x0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v1, LQj/a0;

    .line 32
    .line 33
    invoke-direct {v1, p1}, LQj/a0;-><init>(LQj/g;)V

    .line 34
    .line 35
    .line 36
    iput v2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->a:I

    .line 37
    .line 38
    invoke-static {v1, p0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p1, v0, :cond_2

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getFamilyMembers()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 52
    .line 53
    if-nez v0, :cond_3

    .line 54
    .line 55
    move-object v0, v1

    .line 56
    :cond_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->getFamilyInvitations()Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-nez p1, :cond_4

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    move-object v1, p1

    .line 68
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    add-int/2addr p1, v0

    .line 73
    rsub-int/lit8 p1, p1, 0x6

    .line 74
    .line 75
    if-gez p1, :cond_5

    .line 76
    .line 77
    const/4 p1, 0x0

    .line 78
    :cond_5
    invoke-static {}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$d;->c:Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 82
    .line 83
    invoke-static {p0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;)LQj/j0;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    :cond_6
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object v1, v0

    .line 92
    check-cast v1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 93
    .line 94
    new-instance v7, Ljava/lang/Integer;

    .line 95
    .line 96
    invoke-direct {v7, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 97
    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    const/4 v6, 0x0

    .line 101
    const/4 v2, 0x0

    .line 102
    const/4 v3, 0x0

    .line 103
    const/4 v4, 0x0

    .line 104
    const/16 v8, 0x3f

    .line 105
    .line 106
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/Boolean;Ljava/lang/Integer;I)Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_6

    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0
.end method
