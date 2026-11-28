.class public final Lcom/apple/android/music/profiles2/GenericProfileViewModel$d;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/GenericProfileViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/GenericProfileViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles2/GenericProfileViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/profiles2/GenericProfileViewModel$d;->a:Lcom/apple/android/music/profiles2/GenericProfileViewModel;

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
    new-instance p1, Lcom/apple/android/music/profiles2/GenericProfileViewModel$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/profiles2/GenericProfileViewModel$d;->a:Lcom/apple/android/music/profiles2/GenericProfileViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel$c;-><init>(Lcom/apple/android/music/profiles2/GenericProfileViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 9
    .line 10
    .line 11
    instance-of p1, p2, Landroid/accounts/NetworkErrorException;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    instance-of p1, p1, Landroid/accounts/NetworkErrorException;

    .line 21
    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    instance-of p1, p2, Ljava/net/ConnectException;

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    instance-of p1, p1, Ljava/net/ConnectException;

    .line 33
    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Lcom/apple/android/music/profiles2/d$a;

    .line 38
    .line 39
    invoke-direct {p1, v0}, Lcom/apple/android/music/profiles2/d$a;-><init>(Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    :goto_0
    new-instance p1, Lcom/apple/android/music/profiles2/d$c;

    .line 44
    .line 45
    invoke-direct {p1, v0}, Lcom/apple/android/music/profiles2/d$c;-><init>(Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->setUiState(Lcom/apple/android/music/profiles2/d;)V

    .line 49
    .line 50
    .line 51
    instance-of p1, p1, Lcom/apple/android/music/profiles2/d$c;

    .line 52
    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    sget-object p1, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    sget-object p1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 59
    .line 60
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getMGenericProfileResult()Landroidx/lifecycle/MediatorLiveData;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 65
    .line 66
    invoke-direct {v1, p1, v0, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method
