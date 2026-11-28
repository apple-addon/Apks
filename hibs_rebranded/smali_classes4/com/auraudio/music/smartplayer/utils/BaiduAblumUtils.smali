.class public Lcom/auraudio/music/smartplayer/utils/BaiduAblumUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static BaseUri:Ljava/lang/String; = "http://image.baidu.com/data/imgs"

.field public static GET_JSON:Ljava/lang/String; = "http://image.baidu.com/search/index?&pn=&rn=10&tn=%s&ie=%s&word=%s"


# direct methods
.method static constructor <clinit>()V
    .locals 0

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

.method public static getRequestQueue()LG2/n;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static getResponseJson()Ljava/lang/String;
    .locals 6

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/BaiduAblumUtils;->GET_JSON:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "baiduimage"

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object v2, v1, v3

    .line 10
    .line 11
    const-string v2, "utf-8"

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    aput-object v2, v1, v4

    .line 15
    .line 16
    const-string v2, "\u4e13\u8f91\u5c01\u9762"

    .line 17
    .line 18
    const/4 v4, 0x2

    .line 19
    aput-object v2, v1, v4

    .line 20
    .line 21
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/BaiduAblumUtils;->getRequestQueue()LG2/n;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lcom/auraudio/music/smartplayer/utils/BaiduAblumUtils$1;

    .line 30
    .line 31
    invoke-direct {v2}, Lcom/auraudio/music/smartplayer/utils/BaiduAblumUtils$1;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v4, Lcom/auraudio/music/smartplayer/utils/BaiduAblumUtils$2;

    .line 35
    .line 36
    invoke-direct {v4}, Lcom/auraudio/music/smartplayer/utils/BaiduAblumUtils$2;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v5, LH2/s;

    .line 40
    .line 41
    invoke-direct {v5, v3, v0, v2, v4}, LH2/s;-><init>(ILjava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v5}, LG2/n;->a(LG2/m;)LG2/m;

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method
