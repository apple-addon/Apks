.class public final Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0012\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0002\u0010\u0014J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000bH\u0016J\u0008\u0010\u0017\u001a\u00020\u0010H\u0016J\u0008\u0010\r\u001a\u00020\u000eH\u0016J\u0008\u0010\u0018\u001a\u00020\u0019H\u0016J\u0008\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0008\u0010\u001f\u001a\u00020\u001bH\u0016J\u0008\u0010 \u001a\u00020\u001bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0001X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\"\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;",
        "Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;",
        "<init>",
        "()V",
        "accountStore",
        "getAccountStore",
        "()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;",
        "setAccountStore",
        "(Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;)V",
        "accounts",
        "",
        "Lcom/apple/android/music/storeapi/model/Account;",
        "account",
        "dsid",
        "",
        "addAccount",
        "",
        "removeAccount",
        "setSignedOutDsid",
        "signedOutDsid",
        "()Ljava/lang/Long;",
        "activeAccount",
        "markActive",
        "clearActive",
        "isLoggedIn",
        "",
        "userEmail",
        "",
        "userName",
        "storeFrontId",
        "userInitials",
        "userFirstName",
        "userLastName",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field public accountStore:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->Companion:Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->TAG:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public account(J)Lcom/apple/android/music/storeapi/model/Account;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->account(J)Lcom/apple/android/music/storeapi/model/Account;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public accounts()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/Account;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->accounts()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public activeAccount()Lcom/apple/android/music/storeapi/model/Account;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public addAccount(Lcom/apple/android/music/storeapi/model/Account;)V
    .locals 1

    .line 1
    const-string v0, "account"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->addAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public clearActive()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->clearActive()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public dsid()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->accountStore:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "accountStore"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public isLoggedIn()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public markActive(Lcom/apple/android/music/storeapi/model/Account;)V
    .locals 1

    .line 1
    const-string v0, "account"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->markActive(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public removeAccount(Lcom/apple/android/music/storeapi/model/Account;)V
    .locals 1

    .line 1
    const-string v0, "account"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->removeAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setAccountStore(Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->accountStore:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 7
    .line 8
    return-void
.end method

.method public setSignedOutDsid(J)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->setSignedOutDsid(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public shouldSwapNameOrder()Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$DefaultImpls;->shouldSwapNameOrder(Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;)Z

    move-result p0

    return p0
.end method

.method public shouldSwapNameOrder(Ljava/lang/String;)Z
    .locals 0

    .line 2
    invoke-static {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$DefaultImpls;->shouldSwapNameOrder(Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public signedOutDsid()Ljava/lang/Long;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->signedOutDsid()Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public userEmail()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userEmail()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public userFirstName()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userFirstName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public userInitials(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "storeFrontId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userInitials(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public userLastName()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userLastName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public userName(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "storeFrontId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->getAccountStore()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userName(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
