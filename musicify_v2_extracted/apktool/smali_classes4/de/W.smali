.class public final Lde/W;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lde/W;->q:Lde/h;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, Lde/D;-><init>(Lde/h;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lde/W;->q:Lde/h;

    .line 2
    .line 3
    iget-object v0, v0, Lde/h;->c:Lge/q;

    .line 4
    .line 5
    invoke-virtual {p0}, Lde/D;->m()Lge/r;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v1, Lorg/json/JSONObject;

    .line 13
    .line 14
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lge/v;->c()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    :try_start_0
    const-string v4, "requestId"

    .line 22
    .line 23
    invoke-virtual {v1, v4, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 24
    .line 25
    .line 26
    const-string v4, "type"

    .line 27
    .line 28
    const-string v5, "GET_STATUS"

    .line 29
    .line 30
    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    iget-object v4, v0, Lge/q;->f:Lbe/p;

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    const-string v5, "mediaSessionId"

    .line 38
    .line 39
    iget-wide v6, v4, Lbe/p;->b:J

    .line 40
    .line 41
    invoke-virtual {v1, v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    :catch_0
    :cond_0
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v2, v3, v1}, Lge/v;->b(JLjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, v0, Lge/q;->q:Lge/t;

    .line 52
    .line 53
    invoke-virtual {v0, v2, v3, p0}, Lge/t;->a(JLge/r;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
