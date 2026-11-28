.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;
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
        "Ljava/lang/String;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$fetchSharedPaymentDetails$lambda$6$$inlined$flatMapLatest$1"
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

.field public final synthetic d:J

.field public final synthetic e:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

.field public final synthetic f:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(JLcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->d:J

    .line 2
    .line 3
    iput-object p4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->e:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->f:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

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
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->f:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 9
    .line 10
    iget-wide v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->d:J

    .line 11
    .line 12
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->e:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 13
    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;-><init>(JLcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->b:LQj/h;

    .line 18
    .line 19
    iput-object p2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->c:Ljava/lang/Object;

    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->b:LQj/h;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->c:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v4, v1

    .line 30
    check-cast v4, Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    new-instance v3, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;

    .line 36
    .line 37
    iget-object v8, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->f:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 38
    .line 39
    iget-wide v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->d:J

    .line 40
    .line 41
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->e:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;

    .line 42
    .line 43
    const/4 v9, 0x0

    .line 44
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$M;-><init>(Ljava/lang/String;JLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyUserAction;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    new-instance v1, LQj/m0;

    .line 48
    .line 49
    invoke-direct {v1, v3}, LQj/m0;-><init>(Loi/p;)V

    .line 50
    .line 51
    .line 52
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$O;->a:I

    .line 53
    .line 54
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-ne p0, v0, :cond_2

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
