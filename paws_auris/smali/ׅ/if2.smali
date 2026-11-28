.class public final Lׅ/if2;
.super Lׅ/ei2;
.source "_"


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lׅ/hd1;


# direct methods
.method public constructor <init>(Lׅ/hd1;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/if2;->k:I

    .line 2
    iput-object p1, p0, Lׅ/if2;->l:Lׅ/hd1;

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lׅ/ei2;-><init>(Lׅ/hd1;Z)V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/hd1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/if2;->k:I

    iput-object p1, p0, Lׅ/if2;->l:Lׅ/hd1;

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lׅ/ei2;-><init>(Lׅ/hd1;Z)V

    return-void
.end method


# virtual methods
.method public final z()V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/if2;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/if2;->l:Lׅ/hd1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/hd1;->А:Lׅ/lg2;

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/ei2;->D()Lׅ/rg2;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v2, Lorg/json/JSONObject;

    .line 18
    .line 19
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/nk2;->B()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    :try_start_0
    const-string v5, "requestId"

    .line 27
    .line 28
    invoke-virtual {v2, v5, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    const-string v5, "type"

    .line 32
    .line 33
    const-string v6, "GET_STATUS"

    .line 34
    .line 35
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    iget-object v5, v0, Lׅ/lg2;->Х:Lcom/google/android/gms/cast/MediaStatus;

    .line 39
    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    const-string v6, "mediaSessionId"

    .line 43
    .line 44
    iget-wide v7, v5, Lcom/google/android/gms/cast/MediaStatus;->A:J

    .line 45
    .line 46
    invoke-virtual {v2, v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    :catch_0
    :cond_0
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v0, v2, v3, v4}, Lׅ/nk2;->А(Ljava/lang/String;J)V

    .line 54
    .line 55
    .line 56
    iget-object v0, v0, Lׅ/lg2;->р:Lׅ/zg2;

    .line 57
    .line 58
    invoke-virtual {v0, v3, v4, v1}, Lׅ/zg2;->В(JLׅ/rg2;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :pswitch_0
    iget-object v0, p0, Lׅ/if2;->l:Lׅ/hd1;

    .line 63
    .line 64
    iget-object v0, v0, Lׅ/hd1;->А:Lׅ/lg2;

    .line 65
    .line 66
    invoke-virtual {p0}, Lׅ/ei2;->D()Lׅ/rg2;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    new-instance v2, Lorg/json/JSONObject;

    .line 74
    .line 75
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Lׅ/nk2;->B()J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    :try_start_1
    const-string v5, "requestId"

    .line 83
    .line 84
    invoke-virtual {v2, v5, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 85
    .line 86
    .line 87
    const-string v5, "type"

    .line 88
    .line 89
    const-string v6, "QUEUE_GET_ITEM_IDS"

    .line 90
    .line 91
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 92
    .line 93
    .line 94
    const-string v5, "mediaSessionId"

    .line 95
    .line 96
    invoke-virtual {v0}, Lׅ/lg2;->Р()J

    .line 97
    .line 98
    .line 99
    move-result-wide v6

    .line 100
    invoke-virtual {v2, v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 101
    .line 102
    .line 103
    :catch_1
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v0, v2, v3, v4}, Lׅ/nk2;->А(Ljava/lang/String;J)V

    .line 108
    .line 109
    .line 110
    iget-object v0, v0, Lׅ/lg2;->О:Lׅ/zg2;

    .line 111
    .line 112
    invoke-virtual {v0, v3, v4, v1}, Lׅ/zg2;->В(JLׅ/rg2;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :pswitch_1
    iget-object v0, p0, Lׅ/if2;->l:Lׅ/hd1;

    .line 117
    .line 118
    iget-object v0, v0, Lׅ/hd1;->А:Lׅ/lg2;

    .line 119
    .line 120
    invoke-virtual {p0}, Lׅ/ei2;->D()Lׅ/rg2;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    const/4 v2, 0x1

    .line 125
    invoke-virtual {v0, v1, v2}, Lׅ/lg2;->A(Lׅ/rg2;I)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_2
    iget-object v0, p0, Lׅ/if2;->l:Lׅ/hd1;

    .line 130
    .line 131
    iget-object v0, v0, Lׅ/hd1;->А:Lׅ/lg2;

    .line 132
    .line 133
    invoke-virtual {p0}, Lׅ/ei2;->D()Lׅ/rg2;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const/4 v2, -0x1

    .line 138
    invoke-virtual {v0, v1, v2}, Lׅ/lg2;->A(Lׅ/rg2;I)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
