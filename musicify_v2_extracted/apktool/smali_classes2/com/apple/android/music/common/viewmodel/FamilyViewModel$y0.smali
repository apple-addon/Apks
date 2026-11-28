.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->updateFamilyMember(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;)LQj/g;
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$1$1"
    f = "FamilyViewModel.kt"
    l = {
        0x1a1,
        0x1a1,
        0x1a5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LQj/h;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

.field public final synthetic f:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->e:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->f:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->e:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->f:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->d:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;-><init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->b:I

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
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->c:Ljava/lang/Object;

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
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->a:LQj/h;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->c:Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->c:Ljava/lang/Object;

    .line 48
    .line 49
    move-object v1, p1

    .line 50
    check-cast v1, LQj/h;

    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->d:Ljava/lang/String;

    .line 53
    .line 54
    if-eqz p1, :cond_5

    .line 55
    .line 56
    sget-object v2, LFb/v;->a:LFb/v;

    .line 57
    .line 58
    sget-object v6, Lgk/c;->d:Lgk/c$a;

    .line 59
    .line 60
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    sget-object v7, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;

    .line 64
    .line 65
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;->serializer()Lbk/c;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    iget-object v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->e:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 70
    .line 71
    invoke-virtual {v6, v7, v8}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->c:Ljava/lang/Object;

    .line 76
    .line 77
    iput-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->a:LQj/h;

    .line 78
    .line 79
    iput v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->b:I

    .line 80
    .line 81
    invoke-virtual {v2, p1, v6, p0}, LFb/v;->t(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-ne p1, v0, :cond_4

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_4
    move-object v2, v1

    .line 89
    :goto_1
    iput-object v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->c:Ljava/lang/Object;

    .line 90
    .line 91
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->a:LQj/h;

    .line 92
    .line 93
    iput v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->b:I

    .line 94
    .line 95
    invoke-interface {v1, p1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-ne p0, v0, :cond_6

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->f:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$get_icloudUIError$p(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LPj/h;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    new-instance v1, Lcom/apple/android/music/common/viewmodel/a$c;

    .line 112
    .line 113
    invoke-direct {v1}, Lcom/apple/android/music/common/viewmodel/a;-><init>()V

    .line 114
    .line 115
    .line 116
    iput-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->c:Ljava/lang/Object;

    .line 117
    .line 118
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;->b:I

    .line 119
    .line 120
    invoke-interface {p1, v1, p0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    if-ne p0, v0, :cond_6

    .line 125
    .line 126
    :goto_2
    return-object v0

    .line 127
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method
