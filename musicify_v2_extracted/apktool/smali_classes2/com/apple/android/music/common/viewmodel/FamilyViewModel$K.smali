.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->fetchSharedPaymentDetails(JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;)LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;",
        ">;",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$$inlined$flatMapLatest$1"
    f = "FamilyViewModel.kt"
    l = {
        0xbd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LQj/h;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

.field public final synthetic e:J

.field public final synthetic f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;


# direct methods
.method public constructor <init>(JLcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->d:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 2
    .line 3
    iput-wide p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->e:J

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    move-object v5, p3

    .line 4
    check-cast v5, Lkotlin/coroutines/Continuation;

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->d:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 9
    .line 10
    iget-wide v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->e:J

    .line 11
    .line 12
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 13
    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;-><init>(JLcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->b:LQj/h;

    .line 18
    .line 19
    iput-object p2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->c:Ljava/lang/Object;

    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->a:I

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
    goto :goto_2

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
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->b:LQj/h;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Ljava/lang/Boolean;

    .line 30
    .line 31
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_3

    .line 38
    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->d:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 43
    .line 44
    invoke-static {v7}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getICloudLoginToken(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)LQj/g;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    new-instance v4, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;

    .line 49
    .line 50
    const/4 v9, 0x0

    .line 51
    iget-wide v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->e:J

    .line 52
    .line 53
    iget-object v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->f:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 54
    .line 55
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;-><init>(JLcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lkotlin/coroutines/Continuation;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v1, v4}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    :goto_0
    new-instance v1, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$L;

    .line 64
    .line 65
    const/4 v3, 0x2

    .line 66
    const/4 v4, 0x0

    .line 67
    invoke-direct {v1, v3, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    new-instance v3, LQj/m0;

    .line 71
    .line 72
    invoke-direct {v3, v1}, LQj/m0;-><init>(Loi/p;)V

    .line 73
    .line 74
    .line 75
    move-object v1, v3

    .line 76
    :goto_1
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$K;->a:I

    .line 77
    .line 78
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-ne p0, v0, :cond_4

    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
