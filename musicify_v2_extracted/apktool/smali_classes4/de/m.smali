.class public final Lde/m;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:I

.field public final synthetic r:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;I)V
    .locals 0

    .line 1
    iput p2, p0, Lde/m;->q:I

    .line 2
    .line 3
    iput-object p1, p0, Lde/m;->r:Lde/h;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-direct {p0, p1, p2}, Lde/D;-><init>(Lde/h;Z)V

    .line 7
    .line 8
    .line 9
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
    invoke-virtual {p0}, Lde/D;->m()Lge/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lde/m;->q:I

    .line 6
    .line 7
    filled-new-array {v1}, [I

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object p0, p0, Lde/m;->r:Lde/h;

    .line 12
    .line 13
    iget-object p0, p0, Lde/h;->c:Lge/q;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    new-instance v2, Lorg/json/JSONObject;

    .line 19
    .line 20
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lge/v;->c()J

    .line 24
    .line 25
    .line 26
    move-result-wide v3

    .line 27
    :try_start_0
    const-string v5, "requestId"

    .line 28
    .line 29
    invoke-virtual {v2, v5, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 30
    .line 31
    .line 32
    const-string v5, "type"

    .line 33
    .line 34
    const-string v6, "QUEUE_REMOVE"

    .line 35
    .line 36
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 37
    .line 38
    .line 39
    const-string v5, "mediaSessionId"

    .line 40
    .line 41
    invoke-virtual {p0}, Lge/q;->e()J

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    invoke-virtual {v2, v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 46
    .line 47
    .line 48
    new-instance v5, Lorg/json/JSONArray;

    .line 49
    .line 50
    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    .line 51
    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    aget v1, v1, v6

    .line 55
    .line 56
    invoke-virtual {v5, v6, v1}, Lorg/json/JSONArray;->put(II)Lorg/json/JSONArray;

    .line 57
    .line 58
    .line 59
    const-string v1, "itemIds"

    .line 60
    .line 61
    invoke-virtual {v2, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 62
    .line 63
    .line 64
    iget v1, p0, Lge/q;->i:I

    .line 65
    .line 66
    const/4 v5, -0x1

    .line 67
    if-eq v1, v5, :cond_0

    .line 68
    .line 69
    const/4 v6, 0x1

    .line 70
    :cond_0
    if-eqz v6, :cond_1

    .line 71
    .line 72
    const-string v5, "sequenceNumber"

    .line 73
    .line 74
    invoke-virtual {v2, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    .line 77
    :catch_0
    :cond_1
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p0, v3, v4, v1}, Lge/v;->b(JLjava/lang/String;)V

    .line 82
    .line 83
    .line 84
    new-instance v1, Lge/o;

    .line 85
    .line 86
    invoke-direct {v1, p0, v0}, Lge/o;-><init>(Lge/q;Lge/r;)V

    .line 87
    .line 88
    .line 89
    iget-object p0, p0, Lge/q;->t:Lge/t;

    .line 90
    .line 91
    invoke-virtual {p0, v3, v4, v1}, Lge/t;->a(JLge/r;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method
