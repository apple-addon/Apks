.class public final Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCodeWithBody(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$f;->a:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;

    .line 2
    .line 3
    const-string v0, "redeemCodeResponse"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemCodeResponse;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel$f;->a:Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 15
    .line 16
    invoke-static {p0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->access$get_redeemCodeSrvResponseLiveData$p(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->setFlowInterrupted(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
