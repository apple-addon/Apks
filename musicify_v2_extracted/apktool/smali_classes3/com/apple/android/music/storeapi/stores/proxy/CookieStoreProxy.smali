.class public final Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0015\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJA\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J;\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ!\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010 \u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008 \u0010\u0003R\"\u0010\"\u001a\u00020\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;",
        "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;",
        "<init>",
        "()V",
        "",
        "cookieString",
        "",
        "dsid",
        "",
        "setCookieFromHeaderValue",
        "(Ljava/lang/String;J)V",
        "name",
        "removeCookieByName",
        "Lcom/apple/android/music/storeapi/model/Cookie;",
        "findCookieByName",
        "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;",
        "url",
        "Lkotlin/Function2;",
        "",
        "cookieFilter",
        "",
        "getCookieListForHttpHeader",
        "(Ljava/lang/String;JLoi/p;)Ljava/util/List;",
        "getCookieForHttpHeader",
        "(Ljava/lang/String;JLoi/p;)Ljava/lang/String;",
        "allCookiesForUser",
        "(J)Ljava/util/List;",
        "getCookieForUser",
        "(Ljava/lang/String;J)Ljava/lang/String;",
        "allow",
        "setExplicitContentState",
        "(ZJ)V",
        "clear",
        "(J)V",
        "cookieStore",
        "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;",
        "getCookieStore",
        "()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;",
        "setCookieStore",
        "(Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;)V",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field public cookieStore:Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->Companion:Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy$Companion;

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
    sput-object v0, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->TAG:Ljava/lang/String;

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
    sget-object v0, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public allCookiesForUser(J)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/Cookie;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->allCookiesForUser(J)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public clear()V
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    move-result-object p0

    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->clear()V

    return-void
.end method

.method public clear(J)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    move-result-object p0

    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->clear(J)V

    return-void
.end method

.method public findCookieByName(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->findCookieByName(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public getCookieForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Loi/p<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->getCookieForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public declared-synchronized getCookieForUser(Ljava/lang/String;J)Ljava/lang/String;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "name"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p2, p3}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->allCookiesForUser(J)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Ljava/lang/Iterable;

    .line 16
    .line 17
    new-instance p3, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    move-object v1, v0

    .line 37
    check-cast v1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    invoke-interface {p3, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 56
    .line 57
    .line 58
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    monitor-exit p0

    .line 62
    const/4 p0, 0x0

    .line 63
    return-object p0

    .line 64
    :cond_2
    const/4 p1, 0x0

    .line 65
    :try_start_1
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    monitor-exit p0

    .line 76
    return-object p1

    .line 77
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    throw p1
.end method

.method public getCookieListForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Loi/p<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/Cookie;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->getCookieListForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->cookieStore:Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "cookieStore"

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

.method public removeCookieByName(Ljava/lang/String;J)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->removeCookieByName(Ljava/lang/String;J)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setCookieFromHeaderValue(Ljava/lang/String;J)V
    .locals 1

    .line 1
    const-string v0, "cookieString"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->setCookieFromHeaderValue(Ljava/lang/String;J)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final setCookieStore(Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->cookieStore:Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 7
    .line 8
    return-void
.end method

.method public setExplicitContentState(ZJ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/CookieStoreProxy;->getCookieStore()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->setExplicitContentState(ZJ)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
