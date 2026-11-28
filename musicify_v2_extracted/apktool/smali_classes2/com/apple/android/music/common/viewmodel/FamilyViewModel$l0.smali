.class public final Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->removeMemberFromFamily(J)LQj/g;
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
    c = "com.apple.android.music.common.viewmodel.FamilyViewModel$removeMemberFromFamily$$inlined$flatMapLatest$1"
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

.field public final synthetic e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;JLcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 0

    .line 1
    iput-wide p2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->d:J

    .line 2
    .line 3
    iput-object p4, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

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
    .locals 4

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 8
    .line 9
    iget-wide v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->d:J

    .line 10
    .line 11
    invoke-direct {v0, p3, v2, v3, v1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;-><init>(Lkotlin/coroutines/Continuation;JLcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->b:LQj/h;

    .line 15
    .line 16
    iput-object p2, v0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->c:Ljava/lang/Object;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->b:LQj/h;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->c:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v4, v1

    .line 30
    check-cast v4, Ljava/lang/String;

    .line 31
    .line 32
    new-instance v3, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$m0;

    .line 33
    .line 34
    iget-object v7, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->e:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    iget-wide v5, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->d:J

    .line 38
    .line 39
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$m0;-><init>(Ljava/lang/String;JLcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, LQj/m0;

    .line 43
    .line 44
    invoke-direct {v1, v3}, LQj/m0;-><init>(Loi/p;)V

    .line 45
    .line 46
    .line 47
    iput v2, p0, Lcom/apple/android/music/common/viewmodel/FamilyViewModel$l0;->a:I

    .line 48
    .line 49
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    if-ne p0, v0, :cond_2

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method
