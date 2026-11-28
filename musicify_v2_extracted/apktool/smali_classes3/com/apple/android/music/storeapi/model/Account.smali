.class public final Lcom/apple/android/music/storeapi/model/Account;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001d\n\u0002\u0010\u0008\n\u0002\u00087\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008!\u0010\"R\u001c\u0010$\u001a\n #*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010&\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010\u0006R\"\u0010*\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00080\u0010%\u001a\u0004\u00081\u0010\u001a\"\u0004\u00082\u00103R\"\u00104\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00084\u0010%\u001a\u0004\u00085\u0010\u001a\"\u0004\u00086\u00103R\"\u00107\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00087\u0010%\u001a\u0004\u00088\u0010\u001a\"\u0004\u00089\u00103R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010%\u001a\u0004\u0008:\u0010\u001a\"\u0004\u0008;\u00103R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008=\u0010>\u001a\u0004\u0008?\u0010@\"\u0004\u0008A\u0010BR\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010>\u001a\u0004\u0008D\u0010@\"\u0004\u0008E\u0010BR\"\u0010F\u001a\u00020<8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008F\u0010>\u001a\u0004\u0008G\u0010@\"\u0004\u0008H\u0010BR\"\u0010I\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010%\u001a\u0004\u0008J\u0010\u001a\"\u0004\u0008K\u00103R\"\u0010L\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008L\u0010%\u001a\u0004\u0008M\u0010\u001a\"\u0004\u0008N\u00103R*\u0010P\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u00078\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010%\u001a\u0004\u0008Q\u0010\u001a\"\u0004\u0008R\u00103R\"\u0010S\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010%\u001a\u0004\u0008T\u0010\u001a\"\u0004\u0008U\u00103R$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010V\u001a\u0004\u0008W\u0010 \"\u0004\u0008X\u0010YR$\u0010Z\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008Z\u0010[\u001a\u0004\u0008\\\u0010\"\"\u0004\u0008]\u0010^R\"\u0010_\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008_\u0010+\u001a\u0004\u0008`\u0010-\"\u0004\u0008a\u0010/R$\u0010b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010%\u001a\u0004\u0008c\u0010\u001a\"\u0004\u0008d\u00103R\"\u0010e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008e\u0010%\u001a\u0004\u0008f\u0010\u001a\"\u0004\u0008g\u00103R\"\u0010h\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008h\u0010%\u001a\u0004\u0008i\u0010\u001a\"\u0004\u0008j\u00103R\"\u0010k\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008k\u0010%\u001a\u0004\u0008l\u0010\u001a\"\u0004\u0008m\u00103R\"\u0010n\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008n\u0010%\u001a\u0004\u0008o\u0010\u001a\"\u0004\u0008p\u00103R\u0016\u0010q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008q\u0010%R\u0018\u0010r\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008u\u0010&\u001a\u0004\u0008v\u0010(\"\u0004\u0008w\u0010\u0006\u00a8\u0006x"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/Account;",
        "",
        "<init>",
        "()V",
        "",
        "dsid",
        "(J)V",
        "",
        "id",
        "xTokenKeyName",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;",
        "store",
        "getxToken",
        "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)Ljava/lang/String;",
        "newXToken",
        "",
        "setxToken",
        "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;Ljava/lang/String;)V",
        "clearxToken",
        "(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)V",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "toString",
        "()Ljava/lang/String;",
        "Lcom/apple/android/music/storeapi/model/AccountFlags;",
        "flags",
        "()Lcom/apple/android/music/storeapi/model/AccountFlags;",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "subscriptionStatus",
        "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "getLastSignedInTimestamp",
        "()Ljava/lang/Long;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "J",
        "getDsid",
        "()J",
        "setDsid",
        "active",
        "Z",
        "getActive",
        "()Z",
        "setActive",
        "(Z)V",
        "creditString",
        "getCreditString",
        "setCreditString",
        "(Ljava/lang/String;)V",
        "firstName",
        "getFirstName",
        "setFirstName",
        "lastName",
        "getLastName",
        "setLastName",
        "getId",
        "setId",
        "",
        "imCanSubscribe",
        "I",
        "getImCanSubscribe",
        "()I",
        "setImCanSubscribe",
        "(I)V",
        "imSubscribed",
        "getImSubscribed",
        "setImSubscribed",
        "imSupported",
        "getImSupported",
        "setImSupported",
        "storeFront",
        "getStoreFront",
        "setStoreFront",
        "privacyAcknowledgement",
        "getPrivacyAcknowledgement",
        "setPrivacyAcknowledgement",
        "value",
        "accountFlagsJson",
        "getAccountFlagsJson",
        "setAccountFlagsJson",
        "guid",
        "getGuid",
        "setGuid",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "getSubscriptionStatus",
        "setSubscriptionStatus",
        "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V",
        "lastSigninTimestamp",
        "Ljava/lang/Long;",
        "getLastSigninTimestamp",
        "setLastSigninTimestamp",
        "(Ljava/lang/Long;)V",
        "mergedPrivacyAcknowledgement",
        "getMergedPrivacyAcknowledgement",
        "setMergedPrivacyAcknowledgement",
        "altDsid",
        "getAltDsid",
        "setAltDsid",
        "continuationKeyToken",
        "getContinuationKeyToken",
        "setContinuationKeyToken",
        "idmsAuthToken",
        "getIdmsAuthToken",
        "setIdmsAuthToken",
        "idmsHeartbeatToken",
        "getIdmsHeartbeatToken",
        "setIdmsHeartbeatToken",
        "idmsPersonalEmailToken",
        "getIdmsPersonalEmailToken",
        "setIdmsPersonalEmailToken",
        "xToken",
        "accountFlags",
        "Lcom/apple/android/music/storeapi/model/AccountFlags;",
        "Lai/z;",
        "lastLivenessTimestamp",
        "getLastLivenessTimestamp-s-VKNKU",
        "setLastLivenessTimestamp-VKZWuLQ",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final transient TAG:Ljava/lang/String;

.field private accountFlags:Lcom/apple/android/music/storeapi/model/AccountFlags;

.field private accountFlagsJson:Ljava/lang/String;

.field private active:Z

.field private altDsid:Ljava/lang/String;

.field private continuationKeyToken:Ljava/lang/String;

.field private creditString:Ljava/lang/String;

.field private dsid:J

.field private firstName:Ljava/lang/String;

.field private guid:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private idmsAuthToken:Ljava/lang/String;

.field private idmsHeartbeatToken:Ljava/lang/String;

.field private idmsPersonalEmailToken:Ljava/lang/String;

.field private imCanSubscribe:I

.field private imSubscribed:I

.field private imSupported:I

.field private lastLivenessTimestamp:J

.field private lastName:Ljava/lang/String;

.field private lastSigninTimestamp:Ljava/lang/Long;

.field private mergedPrivacyAcknowledgement:Z

.field private privacyAcknowledgement:Ljava/lang/String;

.field private storeFront:Ljava/lang/String;

.field private subscriptionStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

.field private transient xToken:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "Account"

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->TAG:Ljava/lang/String;

    .line 3
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->creditString:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->firstName:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->lastName:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->id:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->storeFront:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->privacyAcknowledgement:Ljava/lang/String;

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlagsJson:Ljava/lang/String;

    .line 10
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/Account;->guid:Ljava/lang/String;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->continuationKeyToken:Ljava/lang/String;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsAuthToken:Ljava/lang/String;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsHeartbeatToken:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsPersonalEmailToken:Ljava/lang/String;

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->xToken:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(J)V
    .locals 3

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    const-string v0, "Account"

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->TAG:Ljava/lang/String;

    .line 18
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->creditString:Ljava/lang/String;

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->firstName:Ljava/lang/String;

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->lastName:Ljava/lang/String;

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->id:Ljava/lang/String;

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->storeFront:Ljava/lang/String;

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->privacyAcknowledgement:Ljava/lang/String;

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlagsJson:Ljava/lang/String;

    .line 25
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/Account;->guid:Ljava/lang/String;

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->continuationKeyToken:Ljava/lang/String;

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsAuthToken:Ljava/lang/String;

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsHeartbeatToken:Ljava/lang/String;

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsPersonalEmailToken:Ljava/lang/String;

    .line 30
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->xToken:Ljava/lang/String;

    .line 31
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/model/Account;->dsid:J

    return-void
.end method


# virtual methods
.method public final clearxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)V
    .locals 1

    .line 1
    const-string v0, "store"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, ""

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->xToken:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->id:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/model/Account;->xTokenKeyName(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p1, p0}, Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;->removeKey(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/storeapi/model/Account;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/storeapi/model/Account;

    .line 7
    .line 8
    iget-wide v2, p1, Lcom/apple/android/music/storeapi/model/Account;->dsid:J

    .line 9
    .line 10
    iget-wide p0, p0, Lcom/apple/android/music/storeapi/model/Account;->dsid:J

    .line 11
    .line 12
    cmp-long p0, v2, p0

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    return v1
.end method

.method public final flags()Lcom/apple/android/music/storeapi/model/AccountFlags;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlags:Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlags:Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    :try_start_0
    new-instance v0, Lcom/google/gson/Gson;

    .line 11
    .line 12
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlagsJson:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/storeapi/model/Account$flags$flagsMap$1;

    .line 18
    .line 19
    invoke-direct {v2}, Lcom/apple/android/music/storeapi/model/Account$flags$flagsMap$1;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "fromJson(...)"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast v0, Ljava/util/Map;

    .line 36
    .line 37
    new-instance v1, Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 38
    .line 39
    invoke-direct {v1, v0}, Lcom/apple/android/music/storeapi/model/AccountFlags;-><init>(Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    new-instance v1, Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 48
    .line 49
    new-instance v0, Ljava/util/HashMap;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-direct {v1, v0}, Lcom/apple/android/music/storeapi/model/AccountFlags;-><init>(Ljava/util/Map;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlags:Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 58
    .line 59
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlags:Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 60
    .line 61
    if-nez p0, :cond_1

    .line 62
    .line 63
    new-instance p0, Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 64
    .line 65
    new-instance v0, Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-direct {p0, v0}, Lcom/apple/android/music/storeapi/model/AccountFlags;-><init>(Ljava/util/Map;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    return-object p0
.end method

.method public final getAccountFlagsJson()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlagsJson:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/Account;->active:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getAltDsid()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->altDsid:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContinuationKeyToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->continuationKeyToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCreditString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->creditString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDsid()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/Account;->dsid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getFirstName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->firstName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getGuid()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->guid:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdmsAuthToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsAuthToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdmsHeartbeatToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsHeartbeatToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdmsPersonalEmailToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsPersonalEmailToken:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getImCanSubscribe()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/Account;->imCanSubscribe:I

    .line 2
    .line 3
    return p0
.end method

.method public final getImSubscribed()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/Account;->imSubscribed:I

    .line 2
    .line 3
    return p0
.end method

.method public final getImSupported()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/Account;->imSupported:I

    .line 2
    .line 3
    return p0
.end method

.method public final getLastLivenessTimestamp-s-VKNKU()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/Account;->lastLivenessTimestamp:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getLastName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->lastName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLastSignedInTimestamp()Ljava/lang/Long;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/Account;->active:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->lastSigninTimestamp:Ljava/lang/Long;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->lastSigninTimestamp:Ljava/lang/Long;

    .line 18
    .line 19
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->lastSigninTimestamp:Ljava/lang/Long;

    .line 20
    .line 21
    return-object p0
.end method

.method public final getLastSigninTimestamp()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->lastSigninTimestamp:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMergedPrivacyAcknowledgement()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/Account;->mergedPrivacyAcknowledgement:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getPrivacyAcknowledgement()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->privacyAcknowledgement:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStoreFront()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->storeFront:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubscriptionStatus()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->subscriptionStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "store"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->xToken:Ljava/lang/String;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/Account;->id:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/model/Account;->xTokenKeyName(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p1, p0}, Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;->valueForKey(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    const-string p0, ""

    .line 27
    .line 28
    :cond_0
    return-object p0

    .line 29
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->xToken:Ljava/lang/String;

    .line 30
    .line 31
    return-object p0
.end method

.method public final setAccountFlagsJson(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlagsJson:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlags:Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 10
    .line 11
    return-void
.end method

.method public final setActive(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/Account;->active:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setAltDsid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->altDsid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setContinuationKeyToken(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->continuationKeyToken:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setCreditString(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->creditString:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setDsid(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/model/Account;->dsid:J

    .line 2
    .line 3
    return-void
.end method

.method public final setFirstName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->firstName:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setGuid(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->guid:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setId(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->id:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setIdmsAuthToken(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsAuthToken:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setIdmsHeartbeatToken(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsHeartbeatToken:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setIdmsPersonalEmailToken(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->idmsPersonalEmailToken:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setImCanSubscribe(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/model/Account;->imCanSubscribe:I

    .line 2
    .line 3
    return-void
.end method

.method public final setImSubscribed(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/model/Account;->imSubscribed:I

    .line 2
    .line 3
    return-void
.end method

.method public final setImSupported(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/storeapi/model/Account;->imSupported:I

    .line 2
    .line 3
    return-void
.end method

.method public final setLastLivenessTimestamp-VKZWuLQ(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/model/Account;->lastLivenessTimestamp:J

    .line 2
    .line 3
    return-void
.end method

.method public final setLastName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->lastName:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setLastSigninTimestamp(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->lastSigninTimestamp:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setMergedPrivacyAcknowledgement(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/Account;->mergedPrivacyAcknowledgement:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setPrivacyAcknowledgement(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->privacyAcknowledgement:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setStoreFront(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->storeFront:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setSubscriptionStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/Account;->subscriptionStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 2
    .line 3
    return-void
.end method

.method public final setxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "store"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newXToken"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/Account;->xToken:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p2, p0, Lcom/apple/android/music/storeapi/model/Account;->id:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p0, p2}, Lcom/apple/android/music/storeapi/model/Account;->xTokenKeyName(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->xToken:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {p1, p2, p0}, Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;->setValueForKey(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final subscriptionStatus()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->subscriptionStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 13

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v1, p0, Lcom/apple/android/music/storeapi/model/Account;->dsid:J

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/Account;->active:Z

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/storeapi/model/Account;->creditString:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/storeapi/model/Account;->firstName:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/android/music/storeapi/model/Account;->lastName:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/apple/android/music/storeapi/model/Account;->id:Ljava/lang/String;

    .line 16
    .line 17
    iget v8, p0, Lcom/apple/android/music/storeapi/model/Account;->imSupported:I

    .line 18
    .line 19
    iget v9, p0, Lcom/apple/android/music/storeapi/model/Account;->imSubscribed:I

    .line 20
    .line 21
    iget v10, p0, Lcom/apple/android/music/storeapi/model/Account;->imCanSubscribe:I

    .line 22
    .line 23
    iget-object v11, p0, Lcom/apple/android/music/storeapi/model/Account;->storeFront:Ljava/lang/String;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/Account;->accountFlagsJson:Ljava/lang/String;

    .line 26
    .line 27
    new-instance v12, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, " "

    .line 36
    .line 37
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v12, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-static {v12, v5, v0, v6, v0}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v12, v7, v0, v8, v0}, LJ3/B;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v12, v9, v0, v10, v0}, LI3/d;->f(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v12, v11, v0, p0}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method

.method public final xTokenKeyName(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "id"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "Account.XToken:"

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
