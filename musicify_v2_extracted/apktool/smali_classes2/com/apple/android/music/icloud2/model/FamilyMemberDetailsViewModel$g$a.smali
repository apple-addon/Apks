.class public final Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

.field public final synthetic b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$a;->a:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$a;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$a;->a:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$a;->b:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 6
    .line 7
    invoke-static {p1, p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$onActionComplete(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
