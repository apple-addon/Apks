.class public final Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$b$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$b$a$a;->a:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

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
    sget p2, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->f:I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$b$a$a;->a:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p0, p2}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->x1(Z)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->d:Lz0/C0;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method
