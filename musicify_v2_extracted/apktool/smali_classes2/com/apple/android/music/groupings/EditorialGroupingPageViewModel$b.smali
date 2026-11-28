.class public final Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$b;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->loadGroupingsPageResponse()Landroidx/lifecycle/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$b;->a:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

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
    invoke-static {}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    instance-of p1, p2, Ljava/net/SocketTimeoutException;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel$b;->a:Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 8
    .line 9
    if-nez p1, :cond_3

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    instance-of p1, p1, Ljava/net/SocketTimeoutException;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    instance-of p1, p2, Landroid/accounts/NetworkErrorException;

    .line 21
    .line 22
    if-nez p1, :cond_2

    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    instance-of p1, p1, Landroid/accounts/NetworkErrorException;

    .line 29
    .line 30
    if-nez p1, :cond_2

    .line 31
    .line 32
    instance-of p1, p2, Ljava/net/ConnectException;

    .line 33
    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    instance-of p1, p1, Ljava/net/ConnectException;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getInternalGroupingsLiveResult(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 50
    .line 51
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 52
    .line 53
    invoke-direct {p1, v1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getInternalGroupingsLiveResult(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 65
    .line 66
    sget-object v1, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 67
    .line 68
    invoke-direct {p1, v1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    :goto_1
    invoke-static {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->access$getInternalGroupingsLiveResult(Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 80
    .line 81
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL_RETRY_SUGGESTED:Lcom/apple/android/music/common/U0;

    .line 82
    .line 83
    invoke-direct {p1, v1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method
