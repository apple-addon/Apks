.class public final Lde/X;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:[Lbe/n;

.field public final synthetic r:I

.field public final synthetic s:Lorg/json/JSONObject;

.field public final synthetic t:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;[Lbe/n;ILorg/json/JSONObject;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lde/X;->q:[Lbe/n;

    .line 2
    .line 3
    iput p3, p0, Lde/X;->r:I

    .line 4
    .line 5
    iput-object p4, p0, Lde/X;->s:Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lde/X;->t:Lde/h;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-direct {p0, p1, p2}, Lde/D;-><init>(Lde/h;Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lde/X;->t:Lde/h;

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
    iget-object v2, p0, Lde/X;->q:[Lbe/n;

    .line 13
    .line 14
    array-length v3, v2

    .line 15
    if-eqz v3, :cond_5

    .line 16
    .line 17
    new-instance v3, Lorg/json/JSONObject;

    .line 18
    .line 19
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lge/v;->c()J

    .line 23
    .line 24
    .line 25
    move-result-wide v4

    .line 26
    :try_start_0
    const-string v6, "requestId"

    .line 27
    .line 28
    invoke-virtual {v3, v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    const-string v6, "type"

    .line 32
    .line 33
    const-string v7, "QUEUE_INSERT"

    .line 34
    .line 35
    invoke-virtual {v3, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    const-string v6, "mediaSessionId"

    .line 39
    .line 40
    invoke-virtual {v0}, Lge/q;->e()J

    .line 41
    .line 42
    .line 43
    move-result-wide v7

    .line 44
    invoke-virtual {v3, v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    new-instance v6, Lorg/json/JSONArray;

    .line 48
    .line 49
    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V

    .line 50
    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    move v8, v7

    .line 54
    :goto_0
    array-length v9, v2

    .line 55
    if-ge v8, v9, :cond_0

    .line 56
    .line 57
    aget-object v9, v2, v8

    .line 58
    .line 59
    invoke-virtual {v9}, Lbe/n;->b0()Lorg/json/JSONObject;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    invoke-virtual {v6, v8, v9}, Lorg/json/JSONArray;->put(ILjava/lang/Object;)Lorg/json/JSONArray;

    .line 64
    .line 65
    .line 66
    add-int/lit8 v8, v8, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    const-string v2, "items"

    .line 70
    .line 71
    invoke-virtual {v3, v2, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    iget v2, p0, Lde/X;->r:I

    .line 75
    .line 76
    if-eqz v2, :cond_1

    .line 77
    .line 78
    :try_start_1
    const-string v6, "insertBefore"

    .line 79
    .line 80
    invoke-virtual {v3, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 81
    .line 82
    .line 83
    :cond_1
    iget-object p0, p0, Lde/X;->s:Lorg/json/JSONObject;

    .line 84
    .line 85
    if-eqz p0, :cond_2

    .line 86
    .line 87
    :try_start_2
    const-string v2, "customData"

    .line 88
    .line 89
    invoke-virtual {v3, v2, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 90
    .line 91
    .line 92
    :cond_2
    iget p0, v0, Lge/q;->i:I

    .line 93
    .line 94
    const/4 v2, -0x1

    .line 95
    if-eq p0, v2, :cond_3

    .line 96
    .line 97
    const/4 v7, 0x1

    .line 98
    :cond_3
    if-eqz v7, :cond_4

    .line 99
    .line 100
    const-string v2, "sequenceNumber"

    .line 101
    .line 102
    invoke-virtual {v3, v2, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 103
    .line 104
    .line 105
    :catch_0
    :cond_4
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {v0, v4, v5, p0}, Lge/v;->b(JLjava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance p0, Lge/o;

    .line 113
    .line 114
    invoke-direct {p0, v0, v1}, Lge/o;-><init>(Lge/q;Lge/r;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, v0, Lge/q;->r:Lge/t;

    .line 118
    .line 119
    invoke-virtual {v0, v4, v5, p0}, Lge/t;->a(JLge/r;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 124
    .line 125
    const-string v0, "itemsToInsert must not be null or empty."

    .line 126
    .line 127
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p0
.end method
