.class public final Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;",
        "",
        "<init>",
        "()V",
        "make",
        "Lcom/apple/mediaservices/amskit/AccountProviderOverride;",
        "storage",
        "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;",
        "accountChangedSubject",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;-><init>()V

    return-void
.end method

.method public static synthetic make$default(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/AccountProviderOverride;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance p2, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 6
    .line 7
    invoke-direct {p2}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;-><init>()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider$Companion;->make(Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)Lcom/apple/mediaservices/amskit/AccountProviderOverride;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method


# virtual methods
.method public final make(Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)Lcom/apple/mediaservices/amskit/AccountProviderOverride;
    .locals 1

    .line 1
    const-string p0, "storage"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "accountChangedSubject"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;

    .line 14
    .line 15
    invoke-direct {v0, p2, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProvider;-><init>(Lcom/apple/mediaservices/amskit/Subject;Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, v0, p2}, Lcom/apple/mediaservices/amskit/AccountProviderOverride;-><init>(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method
