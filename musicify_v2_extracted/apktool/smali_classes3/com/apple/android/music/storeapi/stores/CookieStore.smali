.class public final Lcom/apple/android/music/storeapi/stores/CookieStore;
.super Lcom/apple/android/music/storeapi/stores/BaseStore;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;,
        Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000245B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0004J\u000f\u0010\u0008\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0004J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0015JA\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J;\u0010!\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u001d\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008#\u0010$J!\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u001f\u0010(\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010*\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008*\u0010\u0004R\u0014\u0010,\u001a\u00020\t8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u001c\u0010/\u001a\n .*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00082\u00103\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/CookieStore;",
        "Lcom/apple/android/music/storeapi/stores/BaseStore;",
        "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;",
        "<init>",
        "()V",
        "",
        "dumpCookieStore",
        "normalizeDomains",
        "clearExpiredCookies",
        "",
        "existsJsonPreferenceFile",
        "()Z",
        "loadJsonPreferenceFile",
        "saveJsonPreferenceFile",
        "clearJsonPreferenceFile",
        "runMigration",
        "",
        "cookieString",
        "",
        "dsid",
        "setCookieFromHeaderValue",
        "(Ljava/lang/String;J)V",
        "name",
        "removeCookieByName",
        "url",
        "Lkotlin/Function2;",
        "cookieFilter",
        "",
        "Lcom/apple/android/music/storeapi/model/Cookie;",
        "getCookieListForHttpHeader",
        "(Ljava/lang/String;JLoi/p;)Ljava/util/List;",
        "findCookieByName",
        "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;",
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
        "dumpCookieStoreOnChanges",
        "Z",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;",
        "store",
        "Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;",
        "Companion",
        "CookieStoreTable",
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
.field public static final ANONYMOUS_DSID:J = -0x1L

.field public static final Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final dumpCookieStoreOnChanges:Z

.field private store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "CookieStore"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->constructStore()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/stores/CookieStore;->normalizeDomains()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/stores/CookieStore;->clearExpiredCookies()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;JLcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/stores/CookieStore;->removeCookieByName$lambda$7$lambda$6(Ljava/lang/String;JLcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/storeapi/stores/CookieStore;->clearExpiredCookies$lambda$26(Lcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Lcom/apple/android/music/storeapi/model/Cookie;Lcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/storeapi/stores/CookieStore;->setCookieFromHeaderValue$lambda$5$lambda$3(Lcom/apple/android/music/storeapi/model/Cookie;Lcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final clear$lambda$27(JLcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 3

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-static {v0, v1, v2, p0, p1}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method private final clearExpiredCookies()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LCc/a;

    .line 8
    .line 9
    const/16 v2, 0x9

    .line 10
    .line 11
    invoke-direct {v1, v2}, LCc/a;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->save()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method private static final clearExpiredCookies$lambda$26(Lcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->expired()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static synthetic d(Lcom/apple/android/music/storeapi/model/Cookie;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/storeapi/stores/CookieStore;->getCookieForHttpHeader$lambda$15$lambda$14(Lcom/apple/android/music/storeapi/model/Cookie;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final dumpCookieStore()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->dumpCookieStoreOnChanges:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 27
    .line 28
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    return-void
.end method

.method public static synthetic e(JLcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/CookieStore;->clear$lambda$27(JLcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(Lcom/apple/android/music/storeapi/model/Cookie;Lcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/storeapi/stores/CookieStore;->setCookieFromHeaderValue$lambda$5$lambda$2(Lcom/apple/android/music/storeapi/model/Cookie;Lcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final getCookieForHttpHeader$lambda$15$lambda$14(Lcom/apple/android/music/storeapi/model/Cookie;)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    const-string v0, "cookie"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v1, "="

    .line 15
    .line 16
    invoke-static {v0, v1, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private final normalizeDomains()V
    .locals 9

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 22
    .line 23
    sget-object v2, Lcom/apple/android/music/storeapi/model/Cookie;->Companion:Lcom/apple/android/music/storeapi/model/Cookie$Companion;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v2, v3}, Lcom/apple/android/music/storeapi/model/Cookie$Companion;->normalizeDomain(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/model/Cookie;->setDomain(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    move-object v3, v2

    .line 63
    check-cast v3, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 64
    .line 65
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 78
    .line 79
    .line 80
    move-result-wide v7

    .line 81
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    filled-new-array {v4, v5, v6, v3}, [Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    if-nez v4, :cond_1

    .line 98
    .line 99
    new-instance v4, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-interface {v1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    :cond_1
    check-cast v4, Ljava/util/List;

    .line 108
    .line 109
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_2
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Ljava/lang/Iterable;

    .line 118
    .line 119
    new-instance v2, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_3

    .line 133
    .line 134
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    check-cast v3, Ljava/util/List;

    .line 139
    .line 140
    invoke-static {v3}, Lbi/v;->W(Ljava/util/List;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    check-cast v3, Ljava/lang/Iterable;

    .line 145
    .line 146
    invoke-static {v3, v2}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_4

    .line 159
    .line 160
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    check-cast v2, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 165
    .line 166
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getExpiration()J

    .line 179
    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 183
    .line 184
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    check-cast v1, Ljava/lang/Iterable;

    .line 189
    .line 190
    new-instance v2, Ljava/util/ArrayList;

    .line 191
    .line 192
    const/16 v3, 0xa

    .line 193
    .line 194
    invoke-static {v1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    if-eqz v3, :cond_5

    .line 210
    .line 211
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    check-cast v3, Ljava/util/List;

    .line 216
    .line 217
    invoke-static {v3}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    check-cast v3, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 222
    .line 223
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_5
    new-instance v1, Ljava/util/ArrayList;

    .line 228
    .line 229
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->setCookies(Ljava/util/ArrayList;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->save()V

    .line 236
    .line 237
    .line 238
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 239
    .line 240
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    :catch_0
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/stores/CookieStore;->dumpCookieStore()V

    .line 249
    .line 250
    .line 251
    return-void
.end method

.method private static final removeCookieByName$lambda$7$lambda$6(Ljava/lang/String;JLcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    sget-object p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 17
    .line 18
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-static {p0, v0, v1, p1, p2}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method private static final setCookieFromHeaderValue$lambda$5$lambda$2(Lcom/apple/android/music/storeapi/model/Cookie;Lcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_0

    .line 63
    .line 64
    const/4 p0, 0x1

    .line 65
    return p0

    .line 66
    :cond_0
    const/4 p0, 0x0

    .line 67
    return p0
.end method

.method private static final setCookieFromHeaderValue$lambda$5$lambda$3(Lcom/apple/android/music/storeapi/model/Cookie;Lcom/apple/android/music/storeapi/model/Cookie;)Z
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    invoke-static {v0, v1, v2, v3, v4}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-static {p1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_0

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-static {p0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    const-string p1, "\"\""

    .line 96
    .line 97
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    if-eqz p0, :cond_1

    .line 102
    .line 103
    :goto_0
    const/4 p0, 0x1

    .line 104
    return p0

    .line 105
    :cond_1
    const/4 p0, 0x0

    .line 106
    return p0
.end method


# virtual methods
.method public declared-synchronized allCookiesForUser(J)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/Cookie;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    move-object v3, v2

    .line 28
    check-cast v3, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 29
    .line 30
    sget-object v4, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 31
    .line 32
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 33
    .line 34
    .line 35
    move-result-wide v5

    .line 36
    invoke-static {v4, v5, v6, p1, p2}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/Cookie;->expired()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_0

    .line 47
    .line 48
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_2

    .line 54
    :catch_0
    move-exception p1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    monitor-exit p0

    .line 57
    return-object v1

    .line 58
    :goto_1
    :try_start_1
    new-instance p2, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v1, "getLocalizedMessage(...)"

    .line 65
    .line 66
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-direct {p2, v0, p1}, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    invoke-static {p2}, Lcom/apple/android/music/storeapi/stores/BaseStoreKt;->reportThrowableToCrashlytics(Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    throw p1

    .line 76
    :goto_2
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    throw p1
.end method

.method public declared-synchronized clear()V
    .locals 1

    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->save()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public declared-synchronized clear(J)V
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    move-result-object v0

    new-instance v1, Lcom/apple/android/music/storeapi/stores/b;

    invoke-direct {v1, p1, p2}, Lcom/apple/android/music/storeapi/stores/b;-><init>(J)V

    invoke-static {v0, v1}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->save()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 3
    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public clearJsonPreferenceFile()V
    .locals 3

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->i()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    const-class v1, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lvi/d;->i()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    const-string v1, "unknown"

    .line 26
    .line 27
    :cond_0
    const-string v2, ".json"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-class p0, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 37
    .line 38
    monitor-enter p0

    .line 39
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    monitor-exit p0

    .line 46
    throw v0
.end method

.method public existsJsonPreferenceFile()Z
    .locals 3

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->i()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    const-class v1, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lvi/d;->i()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    const-string v1, "unknown"

    .line 26
    .line 27
    :cond_0
    const-string v2, ".json"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Ljb/n;->a:Ljb/n;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    const-class p0, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 45
    .line 46
    monitor-enter p0

    .line 47
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 48
    .line 49
    .line 50
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    monitor-exit p0

    .line 52
    return v0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    monitor-exit p0

    .line 55
    throw v0
.end method

.method public declared-synchronized findCookieByName(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;
    .locals 6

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    move-object v2, v1

    .line 28
    check-cast v2, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 29
    .line 30
    sget-object v3, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 33
    .line 34
    .line 35
    move-result-wide v4

    .line 36
    invoke-static {v3, v4, v5, p2, p3}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_0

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
    const/4 v1, 0x0

    .line 56
    :goto_0
    check-cast v1, Lcom/apple/android/music/storeapi/model/Cookie;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    monitor-exit p0

    .line 59
    return-object v1

    .line 60
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    throw p1
.end method

.method public declared-synchronized getCookieForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/lang/String;
    .locals 6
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
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "url"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    :try_start_1
    invoke-static {p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/stores/CookieStore;->getCookieListForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, Ljava/lang/Iterable;

    .line 16
    .line 17
    const-string v1, "; "

    .line 18
    .line 19
    new-instance v4, Lcom/apple/android/music/player2/A0;

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-direct {v4, p1}, Lcom/apple/android/music/player2/A0;-><init>(I)V

    .line 23
    .line 24
    .line 25
    const/16 v5, 0x1e

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    monitor-exit p0

    .line 34
    return-object p1

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    move-object p1, v0

    .line 37
    goto :goto_0

    .line 38
    :catch_0
    move-exception v0

    .line 39
    move-object p1, v0

    .line 40
    :try_start_2
    new-instance p2, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    const-string p4, "getLocalizedMessage(...)"

    .line 47
    .line 48
    invoke-static {p3, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p2, p3, p1}, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p2}, Lcom/apple/android/music/storeapi/stores/BaseStoreKt;->reportThrowableToCrashlytics(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :goto_0
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 59
    throw p1
.end method

.method public declared-synchronized getCookieForUser(Ljava/lang/String;J)Ljava/lang/String;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string p2, "name"

    .line 3
    .line 4
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    new-instance p3, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v1, v0

    .line 33
    check-cast v1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-interface {p3, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    monitor-exit p0

    .line 58
    const/4 p0, 0x0

    .line 59
    return-object p0

    .line 60
    :cond_2
    const/4 p1, 0x0

    .line 61
    :try_start_1
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 71
    monitor-exit p0

    .line 72
    return-object p1

    .line 73
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    throw p1
.end method

.method public declared-synchronized getCookieListForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/util/List;
    .locals 20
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
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v0, p4

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    const-string v4, "url"

    .line 9
    .line 10
    move-object/from16 v5, p1

    .line 11
    .line 12
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    :try_start_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-static {v5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v4}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-virtual {v4}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v4}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const-string v7, "https"

    .line 35
    .line 36
    const/4 v8, 0x1

    .line 37
    invoke-static {v4, v7, v8}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    iget-object v7, v1, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 42
    .line 43
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    new-instance v9, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    :cond_0
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    if-eqz v10, :cond_8

    .line 61
    .line 62
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v10

    .line 66
    move-object v11, v10

    .line 67
    check-cast v11, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 68
    .line 69
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getSecure()Z

    .line 70
    .line 71
    .line 72
    move-result v12

    .line 73
    if-eqz v12, :cond_1

    .line 74
    .line 75
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getSecure()Z

    .line 76
    .line 77
    .line 78
    move-result v12

    .line 79
    if-ne v12, v4, :cond_7

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    goto/16 :goto_9

    .line 84
    .line 85
    :catch_0
    move-exception v0

    .line 86
    goto/16 :goto_8

    .line 87
    .line 88
    :cond_1
    :goto_1
    sget-object v12, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 89
    .line 90
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 91
    .line 92
    .line 93
    move-result-wide v14

    .line 94
    invoke-static {v12, v14, v15, v2, v3}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z

    .line 95
    .line 96
    .line 97
    move-result v14

    .line 98
    if-nez v14, :cond_2

    .line 99
    .line 100
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 101
    .line 102
    .line 103
    move-result-wide v14

    .line 104
    invoke-static {v12, v14, v15}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$normalizeDsid(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;J)J

    .line 105
    .line 106
    .line 107
    move-result-wide v14

    .line 108
    const-wide/16 v16, -0x1

    .line 109
    .line 110
    cmp-long v12, v14, v16

    .line 111
    .line 112
    if-nez v12, :cond_7

    .line 113
    .line 114
    :cond_2
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getExpiration()J

    .line 115
    .line 116
    .line 117
    move-result-wide v14

    .line 118
    const-wide/16 v16, 0x0

    .line 119
    .line 120
    cmp-long v12, v14, v16

    .line 121
    .line 122
    if-eqz v12, :cond_3

    .line 123
    .line 124
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getExpiration()J

    .line 125
    .line 126
    .line 127
    move-result-wide v14

    .line 128
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 129
    .line 130
    .line 131
    move-result-wide v16

    .line 132
    const/16 v12, 0x3e8

    .line 133
    .line 134
    move-wide/from16 v18, v14

    .line 135
    .line 136
    int-to-long v13, v12

    .line 137
    div-long v16, v16, v13

    .line 138
    .line 139
    cmp-long v12, v18, v16

    .line 140
    .line 141
    if-ltz v12, :cond_7

    .line 142
    .line 143
    :cond_3
    if-eqz v5, :cond_4

    .line 144
    .line 145
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    invoke-static {v5, v12, v8}, LGj/w;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 150
    .line 151
    .line 152
    move-result v12

    .line 153
    goto :goto_2

    .line 154
    :cond_4
    const/4 v12, 0x0

    .line 155
    :goto_2
    if-eqz v12, :cond_7

    .line 156
    .line 157
    if-eqz v6, :cond_5

    .line 158
    .line 159
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v12

    .line 163
    invoke-static {v6, v12, v8}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    goto :goto_3

    .line 168
    :cond_5
    const/4 v12, 0x0

    .line 169
    :goto_3
    if-eqz v12, :cond_7

    .line 170
    .line 171
    if-eqz v0, :cond_6

    .line 172
    .line 173
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v12

    .line 177
    invoke-virtual {v11}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    invoke-interface {v0, v12, v11}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    check-cast v11, Ljava/lang/Boolean;

    .line 186
    .line 187
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 188
    .line 189
    .line 190
    move-result v11

    .line 191
    if-eqz v11, :cond_7

    .line 192
    .line 193
    :cond_6
    move v13, v8

    .line 194
    goto :goto_4

    .line 195
    :cond_7
    const/4 v13, 0x0

    .line 196
    :goto_4
    if-eqz v13, :cond_0

    .line 197
    .line 198
    invoke-interface {v9, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :cond_8
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 204
    .line 205
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    if-eqz v5, :cond_a

    .line 217
    .line 218
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    move-object v6, v5

    .line 223
    check-cast v6, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 224
    .line 225
    new-instance v7, Lai/u;

    .line 226
    .line 227
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/Cookie;->getDomain()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v8

    .line 231
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/Cookie;->getName()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v9

    .line 235
    invoke-virtual {v6}, Lcom/apple/android/music/storeapi/model/Cookie;->getPath()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    invoke-direct {v7, v8, v9, v6}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v6

    .line 246
    if-nez v6, :cond_9

    .line 247
    .line 248
    new-instance v6, Ljava/util/ArrayList;

    .line 249
    .line 250
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 251
    .line 252
    .line 253
    invoke-interface {v0, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    :cond_9
    check-cast v6, Ljava/util/List;

    .line 257
    .line 258
    invoke-interface {v6, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    goto :goto_5

    .line 262
    :cond_a
    new-instance v4, Ljava/util/ArrayList;

    .line 263
    .line 264
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 269
    .line 270
    .line 271
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    if-eqz v5, :cond_e

    .line 284
    .line 285
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    check-cast v5, Ljava/util/Map$Entry;

    .line 290
    .line 291
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    check-cast v5, Ljava/util/List;

    .line 296
    .line 297
    move-object v6, v5

    .line 298
    check-cast v6, Ljava/lang/Iterable;

    .line 299
    .line 300
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    :cond_b
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 305
    .line 306
    .line 307
    move-result v7

    .line 308
    if-eqz v7, :cond_c

    .line 309
    .line 310
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    move-object v8, v7

    .line 315
    check-cast v8, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 316
    .line 317
    sget-object v9, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 318
    .line 319
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/model/Cookie;->getUserDsid()J

    .line 320
    .line 321
    .line 322
    move-result-wide v10

    .line 323
    invoke-static {v9, v10, v11, v2, v3}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z

    .line 324
    .line 325
    .line 326
    move-result v8

    .line 327
    if-eqz v8, :cond_b

    .line 328
    .line 329
    goto :goto_7

    .line 330
    :cond_c
    const/4 v7, 0x0

    .line 331
    :goto_7
    check-cast v7, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 332
    .line 333
    if-nez v7, :cond_d

    .line 334
    .line 335
    invoke-static {v5}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v5

    .line 339
    move-object v7, v5

    .line 340
    check-cast v7, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 341
    .line 342
    :cond_d
    invoke-interface {v4, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 343
    .line 344
    .line 345
    goto :goto_6

    .line 346
    :cond_e
    monitor-exit p0

    .line 347
    return-object v4

    .line 348
    :goto_8
    :try_start_2
    new-instance v2, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;

    .line 349
    .line 350
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v3

    .line 354
    const-string v4, "getLocalizedMessage(...)"

    .line 355
    .line 356
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    invoke-direct {v2, v3, v0}, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 360
    .line 361
    .line 362
    invoke-static {v2}, Lcom/apple/android/music/storeapi/stores/BaseStoreKt;->reportThrowableToCrashlytics(Ljava/lang/Throwable;)V

    .line 363
    .line 364
    .line 365
    throw v0

    .line 366
    :goto_9
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 367
    throw v0
.end method

.method public loadJsonPreferenceFile()Z
    .locals 9

    .line 1
    const-string v0, "Content: "

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    new-array v3, v2, [Ljava/lang/Class;

    .line 7
    .line 8
    invoke-virtual {v1, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-array v3, v2, [Ljava/lang/Object;

    .line 13
    .line 14
    invoke-virtual {v1, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Llb/a;->i()Ljava/io/File;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    new-instance v4, Ljava/io/File;

    .line 27
    .line 28
    const-class v5, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 29
    .line 30
    sget-object v6, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 31
    .line 32
    invoke-virtual {v6, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-interface {v5}, Lvi/d;->i()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    if-nez v5, :cond_0

    .line 41
    .line 42
    const-string v5, "unknown"

    .line 43
    .line 44
    :cond_0
    const-string v6, ".json"

    .line 45
    .line 46
    invoke-virtual {v5, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-direct {v4, v3, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget-object v3, Ljb/n;->a:Ljb/n;

    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    const-class v3, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 62
    .line 63
    monitor-enter v3

    .line 64
    :try_start_0
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const/4 v6, 0x1

    .line 69
    if-nez v5, :cond_1

    .line 70
    .line 71
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    monitor-exit v3

    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception p0

    .line 77
    goto :goto_2

    .line 78
    :cond_1
    :try_start_1
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 79
    .line 80
    const-string v7, "UTF_8"

    .line 81
    .line 82
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-static {v4, v5}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    if-nez v7, :cond_2

    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 96
    .line 97
    .line 98
    monitor-exit v3

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    :try_start_3
    invoke-static {}, Ljb/n;->c()Lcom/google/gson/Gson;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    const-class v8, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 105
    .line 106
    invoke-virtual {v7, v5, v8}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 110
    if-nez v0, :cond_3

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    move-object v1, v0

    .line 114
    :goto_0
    monitor-exit v3

    .line 115
    :goto_1
    check-cast v1, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 116
    .line 117
    if-eqz v1, :cond_4

    .line 118
    .line 119
    iput-object v1, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 120
    .line 121
    return v6

    .line 122
    :cond_4
    return v2

    .line 123
    :catch_0
    move-exception p0

    .line 124
    :try_start_4
    sget-object v1, Ljb/n;->a:Ljb/n;

    .line 125
    .line 126
    const-string v2, "Failed to parse JSON"

    .line 127
    .line 128
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    invoke-static {v2, p0, v4, v6, v5}, Ljb/n;->d(Ljava/lang/String;Ljava/lang/Exception;Ljava/io/File;ZLjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    new-instance v1, Ljava/lang/RuntimeException;

    .line 135
    .line 136
    invoke-virtual {v0, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-direct {v1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 148
    .line 149
    .line 150
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->sendUnsentReports()V

    .line 155
    .line 156
    .line 157
    invoke-static {v4}, LE/a;->e(Ljava/io/File;)V

    .line 158
    .line 159
    .line 160
    throw p0

    .line 161
    :catch_1
    move-exception p0

    .line 162
    sget-object v0, Ljb/n;->a:Ljb/n;

    .line 163
    .line 164
    const-string v1, "Failed to read preferences file"

    .line 165
    .line 166
    const/16 v2, 0x18

    .line 167
    .line 168
    invoke-static {v0, v1, p0, v4, v2}, Ljb/n;->e(Ljb/n;Ljava/lang/String;Ljava/lang/Exception;Ljava/io/File;I)V

    .line 169
    .line 170
    .line 171
    invoke-static {v4}, LE/a;->e(Ljava/io/File;)V

    .line 172
    .line 173
    .line 174
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 175
    :goto_2
    monitor-exit v3

    .line 176
    throw p0
.end method

.method public declared-synchronized removeCookieByName(Ljava/lang/String;J)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "name"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    :try_start_1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/apple/android/music/storeapi/stores/c;

    .line 14
    .line 15
    invoke-direct {v1, p1, p2, p3}, Lcom/apple/android/music/storeapi/stores/c;-><init>(Ljava/lang/String;J)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->save()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_2

    .line 30
    :catch_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :goto_1
    :try_start_2
    new-instance p2, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    const-string v0, "getLocalizedMessage(...)"

    .line 43
    .line 44
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p2, p3, p1}, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    invoke-static {p2}, Lcom/apple/android/music/storeapi/stores/BaseStoreKt;->reportThrowableToCrashlytics(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :goto_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    throw p1
.end method

.method public runMigration()V
    .locals 3

    .line 1
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;->convert()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->setCookies(Ljava/util/ArrayList;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p0

    .line 19
    new-instance v0, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "getLocalizedMessage(...)"

    .line 26
    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v0, v1, p0}, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Lcom/apple/android/music/storeapi/stores/BaseStoreKt;->reportThrowableToCrashlytics(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw p0
.end method

.method public saveJsonPreferenceFile()V
    .locals 7

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 2
    .line 3
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Llb/a;->i()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lvi/d;->i()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    const-string v1, "unknown"

    .line 26
    .line 27
    :cond_0
    const-string v2, ".json"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    new-instance v2, Ljava/io/File;

    .line 34
    .line 35
    invoke-direct {v2, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v3, Ljava/io/File;

    .line 39
    .line 40
    const-string v4, ".tmp"

    .line 41
    .line 42
    invoke-static {v1, v4}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-direct {v3, v0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v4, Ljava/io/File;

    .line 50
    .line 51
    const-string v5, ".bak"

    .line 52
    .line 53
    invoke-static {v1, v5}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v4, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sget-object v0, Ljb/n;->a:Ljb/n;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    const-class v0, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 69
    .line 70
    monitor-enter v0

    .line 71
    :try_start_0
    invoke-static {}, Ljb/n;->c()Lcom/google/gson/Gson;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-class v5, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 76
    .line 77
    invoke-virtual {v1, p0, v5}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 81
    :try_start_1
    new-instance v1, Ljava/io/FileOutputStream;

    .line 82
    .line 83
    invoke-direct {v1, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    .line 85
    .line 86
    :try_start_2
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 90
    .line 91
    const-string v6, "UTF_8"

    .line 92
    .line 93
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    const-string v5, "getBytes(...)"

    .line 101
    .line 102
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, p0}, Ljava/io/FileOutputStream;->write([B)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Ljava/io/FileDescriptor;->sync()V

    .line 113
    .line 114
    .line 115
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 116
    .line 117
    :try_start_3
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 118
    .line 119
    .line 120
    :try_start_4
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 121
    .line 122
    .line 123
    move-result p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 124
    if-eqz p0, :cond_1

    .line 125
    .line 126
    :try_start_5
    invoke-static {v2, v4}, Ljb/n;->b(Ljava/io/File;Ljava/io/File;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :catch_0
    :try_start_6
    sget-object p0, Ljb/n;->a:Ljb/n;

    .line 131
    .line 132
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :catchall_0
    move-exception p0

    .line 137
    goto :goto_2

    .line 138
    :cond_1
    :goto_0
    :try_start_7
    sget-object p0, Ljb/n;->a:Ljb/n;

    .line 139
    .line 140
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    invoke-static {v3, v2}, Ljb/n;->a(Ljava/io/File;Ljava/io/File;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :catch_1
    move-exception p0

    .line 148
    :try_start_8
    sget-object v1, Ljb/n;->a:Ljb/n;

    .line 149
    .line 150
    const-string v2, "Atomic move failed"

    .line 151
    .line 152
    const/16 v4, 0x10

    .line 153
    .line 154
    invoke-static {v1, v2, p0, v3, v4}, Ljb/n;->e(Ljb/n;Ljava/lang/String;Ljava/lang/Exception;Ljava/io/File;I)V

    .line 155
    .line 156
    .line 157
    invoke-static {v3}, LE/a;->e(Ljava/io/File;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 158
    .line 159
    .line 160
    :goto_1
    :try_start_9
    sget-object p0, Ljb/n;->a:Ljb/n;

    .line 161
    .line 162
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-static {p0}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 173
    .line 174
    monitor-exit v0

    .line 175
    return-void

    .line 176
    :catchall_1
    move-exception p0

    .line 177
    goto :goto_3

    .line 178
    :catchall_2
    move-exception p0

    .line 179
    :try_start_a
    throw p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 180
    :catchall_3
    move-exception v2

    .line 181
    :try_start_b
    invoke-static {v1, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 182
    .line 183
    .line 184
    throw v2
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_2
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 185
    :catch_2
    move-exception p0

    .line 186
    :try_start_c
    sget-object v1, Ljb/n;->a:Ljb/n;

    .line 187
    .line 188
    const-string v2, "Failed to write temp file"

    .line 189
    .line 190
    const/16 v4, 0x18

    .line 191
    .line 192
    invoke-static {v1, v2, p0, v3, v4}, Ljb/n;->e(Ljb/n;Ljava/lang/String;Ljava/lang/Exception;Ljava/io/File;I)V

    .line 193
    .line 194
    .line 195
    invoke-static {v3}, LE/a;->e(Ljava/io/File;)V

    .line 196
    .line 197
    .line 198
    throw p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 199
    :goto_2
    :try_start_d
    sget-object v1, Ljb/n;->a:Ljb/n;

    .line 200
    .line 201
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-static {v1}, Ljava/nio/file/Files;->deleteIfExists(Ljava/nio/file/Path;)Z

    .line 209
    .line 210
    .line 211
    throw p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 212
    :goto_3
    monitor-exit v0

    .line 213
    throw p0
.end method

.method public declared-synchronized setCookieFromHeaderValue(Ljava/lang/String;J)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "cookieString"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    :try_start_1
    sget-object v0, Lcom/apple/android/music/storeapi/stores/CookieStore;->Companion:Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;

    .line 8
    .line 9
    invoke-static {v0, p2, p3}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->access$normalizeDsid(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;J)J

    .line 10
    .line 11
    .line 12
    move-result-wide p2

    .line 13
    sget-object v0, Lcom/apple/android/music/storeapi/model/Cookie;->Companion:Lcom/apple/android/music/storeapi/model/Cookie$Companion;

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2, p3}, Lcom/apple/android/music/storeapi/model/Cookie$Companion;->fromCookieHeaderValue(Ljava/lang/String;J)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const/4 p3, 0x0

    .line 24
    :cond_0
    move v0, p3

    .line 25
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    new-instance v3, LSb/F5;

    .line 44
    .line 45
    const/16 v4, 0xa

    .line 46
    .line 47
    invoke-direct {v3, v1, v4}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    invoke-static {v2, v3}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const/4 v3, 0x1

    .line 55
    if-nez v2, :cond_2

    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move v0, p3

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    :goto_1
    move v0, v3

    .line 63
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    new-instance v4, LZ/k;

    .line 70
    .line 71
    const/4 v5, 0x7

    .line 72
    invoke-direct {v4, v1, v5}, LZ/k;-><init>(Ljava/lang/Object;I)V

    .line 73
    .line 74
    .line 75
    invoke-static {v2, v4}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_3

    .line 80
    .line 81
    if-eqz v0, :cond_0

    .line 82
    .line 83
    :cond_3
    move v0, v3

    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto :goto_5

    .line 87
    :catch_0
    move-exception p1

    .line 88
    goto :goto_4

    .line 89
    :cond_4
    check-cast p1, Ljava/lang/Iterable;

    .line 90
    .line 91
    new-instance p2, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    :cond_5
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result p3

    .line 104
    if-eqz p3, :cond_6

    .line 105
    .line 106
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    move-object v1, p3

    .line 111
    check-cast v1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 112
    .line 113
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {v2}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-lez v2, :cond_5

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {v1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    const-string v2, "\"\""

    .line 144
    .line 145
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-nez v1, :cond_5

    .line 150
    .line 151
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/storeapi/stores/CookieStore;->store:Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;

    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/CookieStore$CookieStoreTable;->getCookies()Ljava/util/ArrayList;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 162
    .line 163
    .line 164
    if-nez v0, :cond_7

    .line 165
    .line 166
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    if-lez p1, :cond_8

    .line 171
    .line 172
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/BaseStore;->save()V

    .line 173
    .line 174
    .line 175
    :cond_8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 176
    .line 177
    monitor-exit p0

    .line 178
    return-void

    .line 179
    :goto_4
    :try_start_2
    new-instance p2, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;

    .line 180
    .line 181
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    const-string v0, "getLocalizedMessage(...)"

    .line 186
    .line 187
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-direct {p2, p3, p1}, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 191
    .line 192
    .line 193
    invoke-static {p2}, Lcom/apple/android/music/storeapi/stores/BaseStoreKt;->reportThrowableToCrashlytics(Ljava/lang/Throwable;)V

    .line 194
    .line 195
    .line 196
    throw p1

    .line 197
    :goto_5
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 198
    throw p1
.end method

.method public setExplicitContentState(ZJ)V
    .locals 5

    .line 1
    :try_start_0
    const-string v0, "itre=1; path=/; domain=.itunes.apple.com"

    .line 2
    .line 3
    const-string v1, "itre=1; path=/; domain=.music.apple.com"

    .line 4
    .line 5
    const-string v2, "itre"

    .line 6
    .line 7
    const-wide/16 v3, 0x0

    .line 8
    .line 9
    cmp-long v3, p2, v3

    .line 10
    .line 11
    if-gtz v3, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v0, p2, p3}, Lcom/apple/android/music/storeapi/stores/CookieStore;->setCookieFromHeaderValue(Ljava/lang/String;J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1, p2, p3}, Lcom/apple/android/music/storeapi/stores/CookieStore;->setCookieFromHeaderValue(Ljava/lang/String;J)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {p0, v2, p2, p3}, Lcom/apple/android/music/storeapi/stores/CookieStore;->removeCookieByName(Ljava/lang/String;J)V

    .line 24
    .line 25
    .line 26
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    return-void

    .line 29
    :catch_0
    move-exception p0

    .line 30
    new-instance p1, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    const-string p3, "getLocalizedMessage(...)"

    .line 37
    .line 38
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p1, p2, p0}, Lcom/apple/android/music/storeapi/stores/migrators/StoreApiLogException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1}, Lcom/apple/android/music/storeapi/stores/BaseStoreKt;->reportThrowableToCrashlytics(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw p0
.end method
