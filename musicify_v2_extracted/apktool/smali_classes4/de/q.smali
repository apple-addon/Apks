.class public final Lde/q;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:[I

.field public final synthetic r:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;[I)V
    .locals 0

    .line 1
    iput-object p2, p0, Lde/q;->q:[I

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lde/q;->r:Lde/h;

    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    invoke-direct {p0, p1, p2}, Lde/D;-><init>(Lde/h;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lde/q;->r:Lde/h;

    .line 2
    .line 3
    iget-object v0, v0, Lde/h;->c:Lge/q;

    .line 4
    .line 5
    invoke-virtual {p0}, Lde/D;->m()Lge/r;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, Lde/q;->q:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    new-instance v2, Lorg/json/JSONObject;

    .line 15
    .line 16
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lge/v;->c()J

    .line 20
    .line 21
    .line 22
    move-result-wide v3

    .line 23
    :try_start_0
    const-string v5, "requestId"

    .line 24
    .line 25
    invoke-virtual {v2, v5, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    const-string v5, "type"

    .line 29
    .line 30
    const-string v6, "QUEUE_GET_ITEMS"

    .line 31
    .line 32
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 33
    .line 34
    .line 35
    const-string v5, "mediaSessionId"

    .line 36
    .line 37
    invoke-virtual {v0}, Lge/q;->e()J

    .line 38
    .line 39
    .line 40
    move-result-wide v6

    .line 41
    invoke-virtual {v2, v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    new-instance v5, Lorg/json/JSONArray;

    .line 45
    .line 46
    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    .line 47
    .line 48
    .line 49
    array-length v6, p0

    .line 50
    const/4 v7, 0x0

    .line 51
    :goto_0
    if-ge v7, v6, :cond_0

    .line 52
    .line 53
    aget v8, p0, v7

    .line 54
    .line 55
    invoke-virtual {v5, v8}, Lorg/json/JSONArray;->put(I)Lorg/json/JSONArray;

    .line 56
    .line 57
    .line 58
    add-int/lit8 v7, v7, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const-string p0, "itemIds"

    .line 62
    .line 63
    invoke-virtual {v2, p0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    :catch_0
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {v0, v3, v4, p0}, Lge/v;->b(JLjava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, v0, Lge/q;->w:Lge/t;

    .line 74
    .line 75
    invoke-virtual {p0, v3, v4, v1}, Lge/t;->a(JLge/r;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method
