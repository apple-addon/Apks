.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/billingclient/api/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "GooglePurchasesUpdatedLisenter"
.end annotation


# instance fields
.field private mHasConsumeAsyncList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/Purchase;",
            ">;"
        }
    .end annotation
.end field

.field private mReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->mHasConsumeAsyncList:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->mReference:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->mReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$GooglePurchasesUpdatedLisenter;->mHasConsumeAsyncList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public onPurchasesUpdated(Lcom/android/billingclient/api/o;Ljava/util/List;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method
