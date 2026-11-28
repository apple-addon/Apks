.class public final Lde/v;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:Lbe/o;

.field public final synthetic r:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;Lbe/o;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lde/v;->q:Lbe/o;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lde/v;->r:Lde/h;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-direct {p0, p1, p2}, Lde/D;-><init>(Lde/h;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lde/v;->r:Lde/h;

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
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v2, Lorg/json/JSONObject;

    .line 13
    .line 14
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lge/v;->c()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    iget-object p0, p0, Lde/v;->q:Lbe/o;

    .line 22
    .line 23
    iget-wide v5, p0, Lbe/o;->a:J

    .line 24
    .line 25
    :try_start_0
    const-string p0, "requestId"

    .line 26
    .line 27
    invoke-virtual {v2, p0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 28
    .line 29
    .line 30
    const-string p0, "type"

    .line 31
    .line 32
    const-string v7, "SEEK"

    .line 33
    .line 34
    invoke-virtual {v2, p0, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    const-string p0, "mediaSessionId"

    .line 38
    .line 39
    invoke-virtual {v0}, Lge/q;->e()J

    .line 40
    .line 41
    .line 42
    move-result-wide v7

    .line 43
    invoke-virtual {v2, p0, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 44
    .line 45
    .line 46
    const-string p0, "currentTime"

    .line 47
    .line 48
    sget-object v7, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 49
    .line 50
    long-to-double v7, v5

    .line 51
    const-wide v9, 0x408f400000000000L    # 1000.0

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    div-double/2addr v7, v9

    .line 57
    invoke-virtual {v2, p0, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    :catch_0
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {v0, v3, v4, p0}, Lge/v;->b(JLjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    iput-object p0, v0, Lge/q;->g:Ljava/lang/Long;

    .line 72
    .line 73
    new-instance p0, LQg/b;

    .line 74
    .line 75
    invoke-direct {p0, v0, v1}, LQg/b;-><init>(Lge/q;Lge/r;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, v0, Lge/q;->n:Lge/t;

    .line 79
    .line 80
    invoke-virtual {v0, v3, v4, p0}, Lge/t;->a(JLge/r;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method
