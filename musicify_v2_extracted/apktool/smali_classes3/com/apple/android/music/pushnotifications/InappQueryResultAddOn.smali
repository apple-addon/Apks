.class public Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final ADD_ON_KEY:Ljava/lang/String; = "com.apple.android.music.pushnotifications.InappQueryResultAddOn"


# instance fields
.field private bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/notifications/BannerTargetLocation;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;->bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;Ld8/a;)Lzh/m;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;->lambda$performAddOn$0(Ld8/a;)Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private lambda$performAddOn$0(Ld8/a;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/common/O0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;->bannerTarget:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 4
    .line 5
    invoke-direct {p1}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0x458

    .line 9
    .line 10
    iput v0, p1, Lcom/apple/android/music/common/O0;->e:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p1, Lcom/apple/android/music/common/O0;->f:Z

    .line 14
    .line 15
    iput-object p0, p1, Lcom/apple/android/music/common/O0;->c:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 16
    .line 17
    sget-object v1, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->Default:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 18
    .line 19
    if-eq p0, v1, :cond_0

    .line 20
    .line 21
    sget-object v2, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->Unknown:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 22
    .line 23
    if-ne p0, v2, :cond_1

    .line 24
    .line 25
    :cond_0
    iput-boolean v0, p1, Lcom/apple/android/music/common/w0;->b:Z

    .line 26
    .line 27
    :cond_1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_4

    .line 43
    .line 44
    iget-object p0, p1, Lcom/apple/android/music/common/O0;->c:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 45
    .line 46
    if-eq p0, v1, :cond_3

    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->Unknown:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 49
    .line 50
    if-ne p0, v1, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {v1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iput-boolean v0, p1, Lcom/apple/android/music/common/w0;->b:Z

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getLocation()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-interface {v1, p0}, Lcom/apple/android/music/model/notifications/NotificationsDB;->getNotificationSingle(Ljava/lang/String;)Lzh/m;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance v0, Lcom/apple/android/music/common/M0;

    .line 77
    .line 78
    invoke-direct {v0, p1}, Lcom/apple/android/music/common/M0;-><init>(Lcom/apple/android/music/common/O0;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    new-instance v0, Lcom/apple/android/music/common/L0;

    .line 86
    .line 87
    invoke-direct {v0, p1}, Lcom/apple/android/music/common/L0;-><init>(Lcom/apple/android/music/common/O0;)V

    .line 88
    .line 89
    .line 90
    new-instance p1, LMh/n;

    .line 91
    .line 92
    invoke-direct {p1, p0, v0}, LMh/n;-><init>(Lzh/m;LDh/g;)V

    .line 93
    .line 94
    .line 95
    return-object p1

    .line 96
    :cond_3
    :goto_0
    iput-boolean v0, p1, Lcom/apple/android/music/common/O0;->f:Z

    .line 97
    .line 98
    iput-boolean v0, p1, Lcom/apple/android/music/common/w0;->b:Z

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    const/4 p0, 0x1

    .line 102
    iput-boolean p0, p1, Lcom/apple/android/music/common/w0;->b:Z

    .line 103
    .line 104
    iput-boolean v0, p1, Lcom/apple/android/music/common/O0;->f:Z

    .line 105
    .line 106
    iget-object p0, p1, Lcom/apple/android/music/common/O0;->c:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 107
    .line 108
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    new-instance p0, Lcom/apple/android/music/common/N0;

    .line 112
    .line 113
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/N0;-><init>(Lcom/apple/android/music/common/O0;)V

    .line 114
    .line 115
    .line 116
    iput-object p0, p1, Lcom/apple/android/music/common/O0;->d:Lcom/apple/android/music/common/N0;

    .line 117
    .line 118
    iput-boolean v0, p1, Lcom/apple/android/music/common/O0;->f:Z

    .line 119
    .line 120
    :goto_1
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0
.end method


# virtual methods
.method public getDependenciesKeys()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getKey()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/pushnotifications/InappQueryResultAddOn;->ADD_ON_KEY:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public performAddOn()LDh/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LDh/g<",
            "Ld8/a;",
            "Lzh/m<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LJ4/H0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
