.class public Lcom/auraudio/music/smartplayer/utils/GetBaseInfoRequest;
.super LH2/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LH2/n<",
        "Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;LG2/o$b;LG2/o$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LG2/o$b<",
            "Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;",
            ">;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct/range {p0 .. p5}, LH2/n;-><init>(ILjava/lang/String;Ljava/lang/String;LG2/o$b;LG2/o$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public parseNetworkResponse(LG2/j;)LG2/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/j;",
            ")",
            "LG2/o<",
            "Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    new-instance v1, Ljava/io/InputStreamReader;

    .line 10
    .line 11
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 12
    .line 13
    iget-object v3, p1, LG2/j;->b:[B

    .line 14
    .line 15
    invoke-direct {v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 19
    .line 20
    .line 21
    const-class v2, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception v0

    .line 31
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    :goto_0
    invoke-static {p1}, LH2/h;->a(LG2/j;)LG2/c$a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v0, p1}, LG2/o;->c(Ljava/lang/Object;LG2/c$a;)LG2/o;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method
