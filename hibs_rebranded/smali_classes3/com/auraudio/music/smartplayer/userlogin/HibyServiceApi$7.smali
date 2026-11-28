.class Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi$7;
.super LH2/m;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->Logout(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LG2/o$b;LG2/o$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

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
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p1, LG2/j;->b:[B

    .line 6
    .line 7
    const-string v3, "UTF-8"

    .line 8
    .line 9
    invoke-direct {v1, v2, v3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, LH2/h;->a(LG2/j;)LG2/c$a;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {v0, p1}, LG2/o;->c(Ljava/lang/Object;LG2/c$a;)LG2/o;

    .line 20
    .line 21
    .line 22
    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    return-object p1

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_0

    .line 26
    :catch_1
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :goto_0
    new-instance v0, LG2/l;

    .line 29
    .line 30
    invoke-direct {v0, p1}, LG2/l;-><init>(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, LG2/o;->a(LG2/t;)LG2/o;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :goto_1
    new-instance v0, LG2/l;

    .line 39
    .line 40
    invoke-direct {v0, p1}, LG2/l;-><init>(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, LG2/o;->a(LG2/t;)LG2/o;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method
