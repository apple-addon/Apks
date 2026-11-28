.class public final Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/stores/CookieStore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0018\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;",
        "",
        "<init>",
        "()V",
        "ANONYMOUS_DSID",
        "",
        "normalizeDsid",
        "dsid",
        "bucketMatches",
        "",
        "cookieDsid",
        "queryDsid",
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$bucketMatches(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;JJ)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->bucketMatches(JJ)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$normalizeDsid(Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;J)J
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->normalizeDsid(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private final bucketMatches(JJ)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->normalizeDsid(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-direct {p0, p3, p4}, Lcom/apple/android/music/storeapi/stores/CookieStore$Companion;->normalizeDsid(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p3

    .line 9
    cmp-long p0, p1, p3

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private final normalizeDsid(J)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long p0, p1, v0

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const-wide/16 p0, -0x1

    .line 8
    .line 9
    return-wide p0

    .line 10
    :cond_0
    return-wide p1
.end method
