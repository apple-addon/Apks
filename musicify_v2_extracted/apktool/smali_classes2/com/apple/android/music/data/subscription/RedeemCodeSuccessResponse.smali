.class public Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse;
.super LZ6/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse$PlacardData;,
        Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse$TotalCredit;,
        Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse$RedeemedCredit;
    }
.end annotation


# instance fields
.field public customizedThankYouPageURL:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field public postRedemptionRedirectURL:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field public redeemedCredit:Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse$RedeemedCredit;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field public thankYouAMCData:Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse$PlacardData;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field public totalCredit:Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse$TotalCredit;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
