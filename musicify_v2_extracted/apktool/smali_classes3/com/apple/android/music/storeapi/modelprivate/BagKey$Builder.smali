.class public final Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/modelprivate/BagKey;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u000cJ\u000e\u0010\'\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0012J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0019J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u001fJ\u0006\u0010*\u001a\u00020+R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e\u00a2\u0006\u0010\n\u0002\u0010\n\u001a\u0004\u0008\u0006\u0010\u0007\"\u0004\u0008\u0008\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u000cX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#\u00a8\u0006,"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;",
        "",
        "<init>",
        "()V",
        "accountId",
        "",
        "getAccountId$StoreApi_musicRelease",
        "()Ljava/lang/Long;",
        "setAccountId$StoreApi_musicRelease",
        "(Ljava/lang/Long;)V",
        "Ljava/lang/Long;",
        "type",
        "Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;",
        "getType$StoreApi_musicRelease",
        "()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;",
        "setType$StoreApi_musicRelease",
        "(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)V",
        "customBag",
        "",
        "getCustomBag$StoreApi_musicRelease",
        "()Ljava/lang/Boolean;",
        "setCustomBag$StoreApi_musicRelease",
        "(Ljava/lang/Boolean;)V",
        "Ljava/lang/Boolean;",
        "storeIdentifier",
        "",
        "getStoreIdentifier$StoreApi_musicRelease",
        "()Ljava/lang/String;",
        "setStoreIdentifier$StoreApi_musicRelease",
        "(Ljava/lang/String;)V",
        "varyHeaders",
        "Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "getVaryHeaders$StoreApi_musicRelease",
        "()Lcom/apple/android/music/storeapi/modelprivate/Headers;",
        "setVaryHeaders$StoreApi_musicRelease",
        "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V",
        "setAccountId",
        "value",
        "setType",
        "setCustomBag",
        "setStoreIdentifier",
        "setVaryHeaders",
        "build",
        "Lcom/apple/android/music/storeapi/modelprivate/BagKey;",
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
.field private accountId:Ljava/lang/Long;

.field private customBag:Ljava/lang/Boolean;

.field private storeIdentifier:Ljava/lang/String;

.field private type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

.field private varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/android/music/storeapi/modelprivate/BagKey;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/BagKey;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/storeapi/modelprivate/BagKey;-><init>(Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final getAccountId$StoreApi_musicRelease()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->accountId:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCustomBag$StoreApi_musicRelease()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->customBag:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStoreIdentifier$StoreApi_musicRelease()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->storeIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType$StoreApi_musicRelease()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVaryHeaders$StoreApi_musicRelease()Lcom/apple/android/music/storeapi/modelprivate/Headers;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setAccountId(J)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->accountId:Ljava/lang/Long;

    .line 6
    .line 7
    return-object p0
.end method

.method public final setAccountId$StoreApi_musicRelease(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->accountId:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setCustomBag(Z)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->customBag:Ljava/lang/Boolean;

    .line 6
    .line 7
    return-object p0
.end method

.method public final setCustomBag$StoreApi_musicRelease(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->customBag:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public final setStoreIdentifier(Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->storeIdentifier:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public final setStoreIdentifier$StoreApi_musicRelease(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->storeIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setType(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 7
    .line 8
    return-object p0
.end method

.method public final setType$StoreApi_musicRelease(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->type:Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;

    .line 2
    .line 3
    return-void
.end method

.method public final setVaryHeaders(Lcom/apple/android/music/storeapi/modelprivate/Headers;)Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAll(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final setVaryHeaders$StoreApi_musicRelease(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;->varyHeaders:Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 7
    .line 8
    return-void
.end method
