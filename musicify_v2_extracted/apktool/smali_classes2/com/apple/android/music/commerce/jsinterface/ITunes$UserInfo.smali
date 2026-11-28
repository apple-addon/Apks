.class Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/jsinterface/ITunes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "UserInfo"
.end annotation


# instance fields
.field private currentTab:Ljava/lang/String;

.field private loc:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private originalUrl:Ljava/lang/String;

.field private reason:Ljava/lang/String;

.field private storePlatformData:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;-><init>()V

    return-void
.end method


# virtual methods
.method public getLoc()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->loc:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStorePlatformData()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->storePlatformData:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setCurrentTab(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->currentTab:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLoc(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->loc:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setOriginalUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->originalUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setReason(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->reason:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStorePlatformData(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->storePlatformData:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
