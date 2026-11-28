.class public final Lb9/f$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/f$b;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;

    .line 2
    .line 3
    sget p1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->f:I

    .line 4
    .line 5
    iget-object p0, p0, Lb9/f$b;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-virtual {p1, p2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->setChildAccountToCreate(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->refreshFamilyMemberDetails()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lb9/b;->x1()V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
