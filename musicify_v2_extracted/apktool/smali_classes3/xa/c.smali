.class public final Lxa/c;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lxa/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLxa/b;)V
    .locals 0

    .line 1
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-boolean p2, p0, Lxa/c;->a:Z

    .line 4
    .line 5
    iput-object p3, p0, Lxa/c;->b:Lxa/b;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-boolean p1, p0, Lxa/c;->a:Z

    .line 2
    .line 3
    if-eqz p1, :cond_4

    .line 4
    .line 5
    instance-of p1, p2, Ljava/net/SocketTimeoutException;

    .line 6
    .line 7
    iget-object p0, p0, Lxa/c;->b:Lxa/b;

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
    iget-object p0, p0, Lxa/b;->e:Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 48
    .line 49
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 50
    .line 51
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    invoke-direct {p1, v0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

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
    iget-object p0, p0, Lxa/b;->e:Landroidx/lifecycle/MutableLiveData;

    .line 61
    .line 62
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 63
    .line 64
    sget-object v0, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 65
    .line 66
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    invoke-direct {p1, v0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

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
    iget-object p0, p0, Lxa/b;->e:Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 78
    .line 79
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL_RETRY_SUGGESTED:Lcom/apple/android/music/common/U0;

    .line 80
    .line 81
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    invoke-direct {p1, v0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_4
    throw p2
.end method
