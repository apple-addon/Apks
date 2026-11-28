.class public final synthetic Lb9/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

.field public final synthetic b:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lb9/V;->a:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 5
    .line 6
    iput-object p1, p0, Lb9/V;->b:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lb9/V;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    sget v0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->f:I

    .line 2
    .line 3
    iget-object v0, p0, Lb9/V;->a:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lb9/V;->c:Lz0/t0;

    .line 8
    .line 9
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/String;

    .line 14
    .line 15
    iget-object p0, p0, Lb9/V;->b:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->y1(Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
