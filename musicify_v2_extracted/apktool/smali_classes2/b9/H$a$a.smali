.class public final Lb9/H$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/H$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/H$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 2
    .line 3
    sget p2, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->e:I

    .line 4
    .line 5
    iget-object p0, p0, Lb9/H$a$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->z1()Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->onSharedPaymentDetails(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
