.class public final Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$b;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->load()Landroidx/lifecycle/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$b;->a:Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;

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
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$b;->a:Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->getPath()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    instance-of p1, p2, Ljava/net/SocketTimeoutException;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    if-nez p1, :cond_3

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    instance-of p1, p1, Ljava/net/SocketTimeoutException;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    instance-of p1, p2, Landroid/accounts/NetworkErrorException;

    .line 24
    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    instance-of p1, p1, Landroid/accounts/NetworkErrorException;

    .line 32
    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    instance-of p1, p2, Ljava/net/ConnectException;

    .line 36
    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    instance-of p1, p1, Ljava/net/ConnectException;

    .line 44
    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 53
    .line 54
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 55
    .line 56
    invoke-direct {p1, v1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 68
    .line 69
    sget-object v1, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 70
    .line 71
    invoke-direct {p1, v1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    :goto_1
    invoke-static {p0}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 83
    .line 84
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL_RETRY_SUGGESTED:Lcom/apple/android/music/common/U0;

    .line 85
    .line 86
    invoke-direct {p1, v1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method
