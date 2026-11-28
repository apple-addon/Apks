.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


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
        "Loi/q<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$updateFamilyMember$$inlined$flatMapLatest$1"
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

.field public final synthetic d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

.field public final synthetic e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 4
    .line 5
    const/4 p2, 0x3

    .line 6
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 10
    .line 11
    invoke-direct {v0, p3, v1, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->b:LQj/h;

    .line 15
    .line 16
    iput-object p2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->c:Ljava/lang/Object;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->b:LQj/h;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Ljava/lang/String;

    .line 30
    .line 31
    new-instance v3, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 34
    .line 35
    iget-object v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    invoke-direct {v3, v1, v5, v4, v6}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$y0;-><init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, LQj/m0;

    .line 42
    .line 43
    invoke-direct {v1, v3}, LQj/m0;-><init>(Loi/p;)V

    .line 44
    .line 45
    .line 46
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$x0;->a:I

    .line 47
    .line 48
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    if-ne p0, v0, :cond_2

    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
