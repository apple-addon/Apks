.class public Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse$RedeemedCredit;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "RedeemedCredit"
.end annotation


# instance fields
.field public isAMCCard:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse;

.field public totalCredit:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse$RedeemedCredit;->this$0:Lcom/apple/android/music/data/subscription/RedeemCodeSuccessResponse;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
