.class public final Lcom/apple/android/music/search2/SearchLandingViewModel$b;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search2/SearchLandingViewModel;->getLandingSearchItems()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search2/SearchLandingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search2/SearchLandingViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/search2/SearchLandingViewModel$b;->a:Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/search2/SearchLandingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    instance-of p1, p2, Landroid/accounts/NetworkErrorException;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingViewModel$b;->a:Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 8
    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    instance-of p1, p1, Landroid/accounts/NetworkErrorException;

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    instance-of p1, p2, Ljava/nio/channels/ConnectionPendingException;

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    instance-of p1, p1, Ljava/net/ConnectException;

    .line 28
    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 37
    .line 38
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 39
    .line 40
    invoke-direct {p1, v1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 52
    .line 53
    sget-object v1, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 54
    .line 55
    invoke-direct {p1, v1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :goto_1
    invoke-static {}, Lcom/apple/android/music/search2/SearchLandingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    return-void
.end method
