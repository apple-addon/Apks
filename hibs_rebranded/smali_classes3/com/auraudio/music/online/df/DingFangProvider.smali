.class public Lcom/auraudio/music/online/df/DingFangProvider;
.super Lcom/auraudio/music/online/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/online/df/DingFangProvider$ProductMonthPlan;,
        Lcom/auraudio/music/online/df/DingFangProvider$ProductSingleAudio;,
        Lcom/auraudio/music/online/df/DingFangProvider$ProductAlbum;,
        Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;,
        Lcom/auraudio/music/online/df/DingFangProvider$ProductMusicList;,
        Lcom/auraudio/music/online/df/DingFangProvider$IdBaseProduct;,
        Lcom/auraudio/music/online/df/DingFangProvider$UserBaseProduct;
    }
.end annotation


# static fields
.field public static final ERROR_ALREADY_BUY:I = 0x5

.field public static final ERROR_BALANCE_NOT_ENOUGH:I = 0x1

.field public static final ERROR_BUY_FAILED:I = 0x19

.field public static final ERROR_DOWNLOAD_COUNTS_NOT_ENOUGH:I = 0x23

.field public static final ERROR_OUT_OF_COUNTS:I = 0x28

.field public static final ERROR_SUCCESS:I = 0x1e

.field public static final ERROR_USER_NOT_EXIT:I = 0xf

.field public static final KEY_SEARCH_TYPE:Ljava/lang/String; = "searchType"

.field public static final MY_PROVIDER:Ljava/lang/String; = "www.dfim.com"

.field public static final PLAN_TYPE_MONTHLY_PKG:I = 0x1

.field public static final QUERY_ALBUM:I = 0x1

.field public static final QUERY_ALL:I = 0x0

.field public static final QUERY_ARTIST:I = 0xa

.field public static final QUERY_PLAYLIST:I = 0x2

.field public static final QUERY_TRACK:I = 0x5

.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/online/df/DingFangProvider;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/online/f;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/auraudio/music/online/df/DingFangApi;->setVersionCode(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2100(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/online/df/DingFangProvider;IILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->transactionAccomplish(IILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static makeDownloadUrl(Ljava/lang/String;J)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/online/df/DingFangApi;->makeDownloadUrl(Ljava/lang/String;J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static makeStreamUrl(Ljava/lang/String;J)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/online/df/DingFangApi;->makeStreamUrl(Ljava/lang/String;J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public onRequestActiveUser(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "onRequestActiveUser"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    const-wide/16 v2, -0x1

    .line 14
    .line 15
    cmp-long v4, p3, v2

    .line 16
    .line 17
    if-nez v4, :cond_2

    .line 18
    .line 19
    const/4 p3, 0x0

    .line 20
    const-string p4, "onRequestActiveUser has no id param"

    .line 21
    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, p4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-object p3

    .line 28
    :cond_0
    const-string v2, "userId"

    .line 29
    .line 30
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Ljava/lang/Long;

    .line 35
    .line 36
    if-nez p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0, p4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-object p3

    .line 42
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 43
    .line 44
    .line 45
    move-result-wide p3

    .line 46
    :cond_2
    new-instance p2, Lcom/auraudio/music/online/df/DingFangProvider$22;

    .line 47
    .line 48
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$22;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p3, p4, p2}, Lcom/auraudio/music/online/df/DingFangApi;->requestActiveDevice(JLcom/auraudio/music/online/e;)V

    .line 52
    .line 53
    .line 54
    return-object v1
.end method

.method public onRequestAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestAlbum"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    const-wide/16 v1, -0x1

    .line 14
    .line 15
    cmp-long v3, p4, v1

    .line 16
    .line 17
    if-nez v3, :cond_2

    .line 18
    .line 19
    const/4 p4, 0x0

    .line 20
    const-string p5, "onRequestAlbum has no id param"

    .line 21
    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p3, p5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-object p4

    .line 28
    :cond_0
    const-string v1, "albumId"

    .line 29
    .line 30
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Ljava/lang/Long;

    .line 35
    .line 36
    if-nez p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p3, p5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-object p4

    .line 42
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 43
    .line 44
    .line 45
    move-result-wide p4

    .line 46
    :cond_2
    new-instance p2, Lcom/auraudio/music/online/df/DingFangProvider$4;

    .line 47
    .line 48
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$4;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p4, p5, p2}, Lcom/auraudio/music/online/df/DingFangApi;->requestAlbumInfo(JLcom/auraudio/music/online/e;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public onRequestAlbumBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    new-instance p3, Lcom/auraudio/music/online/n;

    .line 2
    .line 3
    invoke-direct {p3}, Lcom/auraudio/music/online/n;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    cmp-long v2, p6, v0

    .line 9
    .line 10
    if-nez v2, :cond_2

    .line 11
    .line 12
    const/4 p6, 0x0

    .line 13
    const-string p7, "onRequestTrackBuyState has no id param"

    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    invoke-virtual {p1, p7}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p6

    .line 23
    :cond_0
    const-string v0, "trackId"

    .line 24
    .line 25
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Ljava/lang/Long;

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    invoke-virtual {p1, p7}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object p6

    .line 39
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide p6

    .line 43
    :cond_2
    new-instance p2, Lcom/auraudio/music/online/df/DingFangProvider$12;

    .line 44
    .line 45
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$12;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {p4, p5, p6, p7, p2}, Lcom/auraudio/music/online/df/DingFangApi;->requestAlbumBuyState(JJLcom/auraudio/music/online/e;)V

    .line 49
    .line 50
    .line 51
    return-object p3
.end method

.method public onRequestAlbumByArtistId(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestAlbumByArtistId"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    const-string p1, "onRequestAlbumByArtistId have null params"

    .line 16
    .line 17
    invoke-virtual {p3, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    const-string p3, "startIndex"

    .line 23
    .line 24
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    const-string v1, "maxCount"

    .line 35
    .line 36
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    new-instance v1, Lcom/auraudio/music/online/df/DingFangProvider$8;

    .line 47
    .line 48
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$8;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p4, p5, p3, p2, v1}, Lcom/auraudio/music/online/df/DingFangApi;->requestAlbumByArtistId(JIILcom/auraudio/music/online/e;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public onRequestArtist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    new-instance p3, Lcom/auraudio/music/online/n;

    .line 2
    .line 3
    invoke-direct {p3}, Lcom/auraudio/music/online/n;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    cmp-long v2, p4, v0

    .line 9
    .line 10
    if-nez v2, :cond_2

    .line 11
    .line 12
    const/4 p4, 0x0

    .line 13
    const-string p5, "onRequestArtist has no id param"

    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    invoke-virtual {p1, p5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p4

    .line 23
    :cond_0
    const-string v0, "artistId"

    .line 24
    .line 25
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Ljava/lang/Long;

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    invoke-virtual {p1, p5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object p4

    .line 39
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide p4

    .line 43
    :cond_2
    new-instance p2, Lcom/auraudio/music/online/df/DingFangProvider$5;

    .line 44
    .line 45
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$5;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {p4, p5, p2}, Lcom/auraudio/music/online/df/DingFangApi;->requestArtistInfo(JLcom/auraudio/music/online/e;)V

    .line 49
    .line 50
    .line 51
    return-object p3
.end method

.method public onRequestArtistGroup(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p2, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string p3, "onRequestPlaylist"

    .line 4
    .line 5
    invoke-virtual {p2, p3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance p2, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {p2}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance p3, Lcom/auraudio/music/online/df/DingFangProvider$6;

    .line 14
    .line 15
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$6;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p3}, Lcom/auraudio/music/online/df/DingFangApi;->requestArtistGroup(Lcom/auraudio/music/online/e;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method public onRequestArtistGroupById(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestArtistGroupById"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    const-string p1, "onRequestArtistGroupById have null params"

    .line 16
    .line 17
    invoke-virtual {p3, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    const-string p3, "startIndex"

    .line 23
    .line 24
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    const-string v1, "maxCount"

    .line 35
    .line 36
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    new-instance v1, Lcom/auraudio/music/online/df/DingFangProvider$7;

    .line 47
    .line 48
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$7;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p4, p5, p3, p2, v1}, Lcom/auraudio/music/online/df/DingFangApi;->requestArtistByGroupId(JIILcom/auraudio/music/online/e;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public onRequestBuyProduct(ILjava/util/Map;Lcom/auraudio/music/online/p;)Lcom/auraudio/music/online/q;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/p;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    sget-object v3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v4, "onRequestBuyProduct"

    .line 10
    .line 11
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    new-instance v3, Lcom/auraudio/music/online/n;

    .line 15
    .line 16
    invoke-direct {v3}, Lcom/auraudio/music/online/n;-><init>()V

    .line 17
    .line 18
    .line 19
    instance-of v4, v2, Lcom/auraudio/music/online/df/DingFangProvider$ProductMonthPlan;

    .line 20
    .line 21
    const-string v5, "userId"

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2, v5}, Lcom/auraudio/music/online/p;->getLong(Ljava/lang/String;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    new-instance v2, Lcom/auraudio/music/online/df/DingFangProvider$19;

    .line 30
    .line 31
    invoke-direct {v2, v0, v1}, Lcom/auraudio/music/online/df/DingFangProvider$19;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 32
    .line 33
    .line 34
    invoke-static {v4, v5, v2}, Lcom/auraudio/music/online/df/DingFangApi;->requestBuyMonthPlan(JLcom/auraudio/music/online/e;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    instance-of v4, v2, Lcom/auraudio/music/online/df/DingFangProvider$ProductSingleAudio;

    .line 39
    .line 40
    const-string v6, "type"

    .line 41
    .line 42
    if-nez v4, :cond_2

    .line 43
    .line 44
    instance-of v4, v2, Lcom/auraudio/music/online/df/DingFangProvider$ProductAlbum;

    .line 45
    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    instance-of v4, v2, Lcom/auraudio/music/online/df/DingFangProvider$ProductMusicList;

    .line 50
    .line 51
    if-eqz v4, :cond_3

    .line 52
    .line 53
    invoke-virtual {v2, v5}, Lcom/auraudio/music/online/p;->getLong(Ljava/lang/String;)J

    .line 54
    .line 55
    .line 56
    move-result-wide v7

    .line 57
    const-string v4, "id"

    .line 58
    .line 59
    invoke-virtual {v2, v4}, Lcom/auraudio/music/online/p;->getLong(Ljava/lang/String;)J

    .line 60
    .line 61
    .line 62
    move-result-wide v9

    .line 63
    invoke-virtual {v2, v6}, Lcom/auraudio/music/online/p;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    new-instance v12, Lcom/auraudio/music/online/df/DingFangProvider$21;

    .line 68
    .line 69
    invoke-direct {v12, v0, v1}, Lcom/auraudio/music/online/df/DingFangProvider$21;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 70
    .line 71
    .line 72
    invoke-static/range {v7 .. v12}, Lcom/auraudio/music/online/df/DingFangApi;->requestBuyMusicList(JJLjava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    :goto_0
    invoke-virtual {v2, v5}, Lcom/auraudio/music/online/p;->getLong(Ljava/lang/String;)J

    .line 77
    .line 78
    .line 79
    move-result-wide v13

    .line 80
    const-string v4, "ordertype"

    .line 81
    .line 82
    invoke-virtual {v2, v4}, Lcom/auraudio/music/online/p;->getLong(Ljava/lang/String;)J

    .line 83
    .line 84
    .line 85
    move-result-wide v15

    .line 86
    const-string v4, "contentid"

    .line 87
    .line 88
    invoke-virtual {v2, v4}, Lcom/auraudio/music/online/p;->getLong(Ljava/lang/String;)J

    .line 89
    .line 90
    .line 91
    move-result-wide v17

    .line 92
    invoke-virtual {v2, v6}, Lcom/auraudio/music/online/p;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v19

    .line 96
    new-instance v2, Lcom/auraudio/music/online/df/DingFangProvider$20;

    .line 97
    .line 98
    invoke-direct {v2, v0, v1}, Lcom/auraudio/music/online/df/DingFangProvider$20;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 99
    .line 100
    .line 101
    move-object/from16 v20, v2

    .line 102
    .line 103
    invoke-static/range {v13 .. v20}, Lcom/auraudio/music/online/df/DingFangApi;->requestBuyAlbumOrSingleAudio(JJJLjava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 104
    .line 105
    .line 106
    :cond_3
    :goto_1
    return-object v3
.end method

.method public onRequestContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    new-instance p2, Lcom/auraudio/music/online/df/DfIndexRequestReceipt;

    .line 2
    .line 3
    invoke-direct {p2}, Lcom/auraudio/music/online/df/DfIndexRequestReceipt;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    cmp-long p3, p4, v0

    .line 9
    .line 10
    if-nez p3, :cond_0

    .line 11
    .line 12
    new-instance p3, Lcom/auraudio/music/online/df/DingFangProvider$1;

    .line 13
    .line 14
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$1;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p3}, Lcom/auraudio/music/online/df/DingFangApi;->requestIndexData(Lcom/auraudio/music/online/e;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object p2
.end method

.method public onRequestFavAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestFavAlbum"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    const-string p1, "onRequestFavAlbum have null params"

    .line 16
    .line 17
    invoke-virtual {p3, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    const-string p3, "startIndex"

    .line 23
    .line 24
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    const-string p3, "maxCount"

    .line 35
    .line 36
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    check-cast p3, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    const-wide/16 v1, -0x1

    .line 47
    .line 48
    cmp-long p3, p4, v1

    .line 49
    .line 50
    if-nez p3, :cond_1

    .line 51
    .line 52
    const-string p3, "albumId"

    .line 53
    .line 54
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Ljava/lang/Long;

    .line 59
    .line 60
    if-eqz p2, :cond_1

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide p4

    .line 66
    :cond_1
    move-wide v2, p4

    .line 67
    new-instance v6, Lcom/auraudio/music/online/df/DingFangProvider$14;

    .line 68
    .line 69
    invoke-direct {v6, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$14;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 70
    .line 71
    .line 72
    const/4 v1, 0x1

    .line 73
    invoke-static/range {v1 .. v6}, Lcom/auraudio/music/online/df/DingFangApi;->requestFavList(IJIILcom/auraudio/music/online/e;)V

    .line 74
    .line 75
    .line 76
    return-object v0
.end method

.method public onRequestFavTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestHotspot(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p2, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string p3, "onRequestHotspot"

    .line 4
    .line 5
    invoke-virtual {p2, p3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance p2, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {p2}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance p3, Lcom/auraudio/music/online/df/DingFangProvider$15;

    .line 14
    .line 15
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$15;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p3}, Lcom/auraudio/music/online/df/DingFangApi;->requestSearchFreq(Lcom/auraudio/music/online/e;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method public onRequestMenuContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestAlbumByArtistId"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    const-string p1, "onRequestAlbumByArtistId have null params"

    .line 16
    .line 17
    invoke-virtual {p3, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    const-string p3, "startIndex"

    .line 23
    .line 24
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    const-string v1, "maxCount"

    .line 35
    .line 36
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    new-instance v1, Lcom/auraudio/music/online/df/DingFangProvider$2;

    .line 47
    .line 48
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$2;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p4, p5, p3, p2, v1}, Lcom/auraudio/music/online/df/DingFangApi;->requestMenuContent(JIILcom/auraudio/music/online/e;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public onRequestMenuPlaylistContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestMenuPlaylist"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    const-string p1, "onRequestMenuPlaylist have null params"

    .line 16
    .line 17
    invoke-virtual {p3, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    const-string p3, "startIndex"

    .line 23
    .line 24
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    const-string v1, "maxCount"

    .line 35
    .line 36
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    new-instance v1, Lcom/auraudio/music/online/df/DingFangProvider$3;

    .line 47
    .line 48
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$3;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p4, p5, p3, p2, v1}, Lcom/auraudio/music/online/df/DingFangApi;->requestMenuPlaylistContent(JIILcom/auraudio/music/online/e;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public onRequestMusicListBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    new-instance p3, Lcom/auraudio/music/online/n;

    .line 2
    .line 3
    invoke-direct {p3}, Lcom/auraudio/music/online/n;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    cmp-long v2, p6, v0

    .line 9
    .line 10
    if-nez v2, :cond_2

    .line 11
    .line 12
    const/4 p6, 0x0

    .line 13
    const-string p7, "onRequestTrackBuyState has no id param"

    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    invoke-virtual {p1, p7}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p6

    .line 23
    :cond_0
    const-string v0, "trackId"

    .line 24
    .line 25
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Ljava/lang/Long;

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    invoke-virtual {p1, p7}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object p6

    .line 39
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide p6

    .line 43
    :cond_2
    move-wide v2, p6

    .line 44
    new-instance v5, Lcom/auraudio/music/online/df/DingFangProvider$13;

    .line 45
    .line 46
    invoke-direct {v5, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$13;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 47
    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    move-wide v0, p4

    .line 51
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/online/df/DingFangApi;->requestProductBuyState(JJILcom/auraudio/music/online/e;)V

    .line 52
    .line 53
    .line 54
    return-object p3
.end method

.method public onRequestOrderPlanListByPlanTyep(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;JI)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestPlaylist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestPlaylist"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    const-wide/16 v1, -0x1

    .line 14
    .line 15
    cmp-long v3, p4, v1

    .line 16
    .line 17
    if-nez v3, :cond_2

    .line 18
    .line 19
    const/4 p4, 0x0

    .line 20
    const-string p5, "onRequestPlaylist has no id param"

    .line 21
    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p3, p5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-object p4

    .line 28
    :cond_0
    const-string v1, "playlistId"

    .line 29
    .line 30
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Ljava/lang/Long;

    .line 35
    .line 36
    if-nez p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p3, p5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-object p4

    .line 42
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 43
    .line 44
    .line 45
    move-result-wide p4

    .line 46
    :cond_2
    new-instance p2, Lcom/auraudio/music/online/df/DingFangProvider$9;

    .line 47
    .line 48
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$9;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {p4, p5, p2}, Lcom/auraudio/music/online/df/DingFangApi;->requestPlaylistInfo(JLcom/auraudio/music/online/e;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method public onRequestSearch(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p3, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestSearch"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    const-string p1, "onRequestSearch have null params"

    .line 16
    .line 17
    invoke-virtual {p3, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    const-string p3, "searchType"

    .line 23
    .line 24
    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    const-string v1, "startIndex"

    .line 35
    .line 36
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const-string v2, "maxCount"

    .line 47
    .line 48
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Ljava/lang/Integer;

    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    const-string v3, "searchContent"

    .line 59
    .line 60
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Ljava/lang/String;

    .line 65
    .line 66
    new-instance v3, Lcom/auraudio/music/online/df/DingFangProvider$16;

    .line 67
    .line 68
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$16;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 69
    .line 70
    .line 71
    invoke-static {p3, p2, v1, v2, v3}, Lcom/auraudio/music/online/df/DingFangApi;->requestSearch(ILjava/lang/String;IILcom/auraudio/music/online/e;)V

    .line 72
    .line 73
    .line 74
    return-object v0
.end method

.method public onRequestTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    new-instance p3, Lcom/auraudio/music/online/n;

    .line 2
    .line 3
    invoke-direct {p3}, Lcom/auraudio/music/online/n;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    cmp-long v2, p4, v0

    .line 9
    .line 10
    if-nez v2, :cond_2

    .line 11
    .line 12
    const/4 p4, 0x0

    .line 13
    const-string p5, "onRequestTrack has no id param"

    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    invoke-virtual {p1, p5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p4

    .line 23
    :cond_0
    const-string v0, "trackId"

    .line 24
    .line 25
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Ljava/lang/Long;

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    invoke-virtual {p1, p5}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object p4

    .line 39
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide p4

    .line 43
    :cond_2
    new-instance p2, Lcom/auraudio/music/online/df/DingFangProvider$10;

    .line 44
    .line 45
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$10;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {p4, p5, p2}, Lcom/auraudio/music/online/df/DingFangApi;->requestTrackInfo(JLcom/auraudio/music/online/e;)V

    .line 49
    .line 50
    .line 51
    return-object p3
.end method

.method public onRequestTrackBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    new-instance p3, Lcom/auraudio/music/online/n;

    .line 2
    .line 3
    invoke-direct {p3}, Lcom/auraudio/music/online/n;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    cmp-long v2, p6, v0

    .line 9
    .line 10
    if-nez v2, :cond_2

    .line 11
    .line 12
    const/4 p6, 0x0

    .line 13
    const-string p7, "onRequestTrackBuyState has no id param"

    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    invoke-virtual {p1, p7}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p6

    .line 23
    :cond_0
    const-string v0, "trackId"

    .line 24
    .line 25
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Ljava/lang/Long;

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    sget-object p1, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    invoke-virtual {p1, p7}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-object p6

    .line 39
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide p6

    .line 43
    :cond_2
    new-instance p2, Lcom/auraudio/music/online/df/DingFangProvider$11;

    .line 44
    .line 45
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$11;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 46
    .line 47
    .line 48
    invoke-static {p4, p5, p6, p7, p2}, Lcom/auraudio/music/online/df/DingFangApi;->requestTrackBuyState(JJLcom/auraudio/music/online/e;)V

    .line 49
    .line 50
    .line 51
    return-object p3
.end method

.method public onRequestTrialInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestUserId(ILjava/util/Map;)Lcom/auraudio/music/online/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p2, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestUserId"

    .line 4
    .line 5
    invoke-virtual {p2, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance p2, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {p2}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/online/df/DingFangProvider$17;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$17;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/online/df/DingFangApi;->requestUserAccountNo(Lcom/auraudio/music/online/e;)V

    .line 19
    .line 20
    .line 21
    return-object p2
.end method

.method public onRequestUserInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestUserProfile(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestUserProfileByPlanType(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;JI)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    sget-object p2, Lcom/auraudio/music/online/df/DingFangProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v0, "onRequestUserProfileByPlanType"

    .line 4
    .line 5
    invoke-virtual {p2, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/online/n;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/online/n;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p5, v1, :cond_0

    .line 15
    .line 16
    new-instance p1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string p3, "onRequestUserProfileByPlanType unknown plantype : "

    .line 22
    .line 23
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    return-object p1

    .line 38
    :cond_0
    new-instance p2, Lcom/auraudio/music/online/df/DingFangProvider$18;

    .line 39
    .line 40
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$18;-><init>(Lcom/auraudio/music/online/df/DingFangProvider;I)V

    .line 41
    .line 42
    .line 43
    invoke-static {p3, p4, p2}, Lcom/auraudio/music/online/df/DingFangApi;->requestStreamValidInfo(JLcom/auraudio/music/online/e;)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method
