.class public final Lׅ/cg2;
.super Lׅ/rh2;
.source "_"


# instance fields
.field public final synthetic h:I

.field public final synthetic i:Lorg/json/JSONObject;

.field public final synthetic j:Lׅ/vb1;


# direct methods
.method public synthetic constructor <init>(Lׅ/vb1;Lorg/json/JSONObject;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/cg2;->h:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/cg2;->i:Lorg/json/JSONObject;

    .line 4
    .line 5
    iput-object p1, p0, Lׅ/cg2;->j:Lׅ/vb1;

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-direct {p0, p1, p2}, Lׅ/rh2;-><init>(Lׅ/vb1;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final w()V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/cg2;->h:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/cg2;->j:Lׅ/vb1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/rh2;->z()Lׅ/dg2;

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
    invoke-virtual {v0}, Lׅ/ak2;->B()J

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
    const-string v6, "PLAY"

    .line 34
    .line 35
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    const-string v5, "mediaSessionId"

    .line 39
    .line 40
    invoke-virtual {v0}, Lׅ/xf2;->Р()J

    .line 41
    .line 42
    .line 43
    move-result-wide v6

    .line 44
    invoke-virtual {v2, v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    iget-object v5, p0, Lׅ/cg2;->i:Lorg/json/JSONObject;

    .line 48
    .line 49
    if-eqz v5, :cond_0

    .line 50
    .line 51
    :try_start_1
    const-string v6, "customData"

    .line 52
    .line 53
    invoke-virtual {v2, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 54
    .line 55
    .line 56
    :catch_0
    :cond_0
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v0, v2, v3, v4}, Lׅ/ak2;->А(Ljava/lang/String;J)V

    .line 61
    .line 62
    .line 63
    iget-object v0, v0, Lׅ/xf2;->K:Lׅ/mg2;

    .line 64
    .line 65
    invoke-virtual {v0, v3, v4, v1}, Lׅ/mg2;->В(JLׅ/dg2;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_0
    iget-object v0, p0, Lׅ/cg2;->j:Lׅ/vb1;

    .line 70
    .line 71
    iget-object v0, v0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 72
    .line 73
    invoke-virtual {p0}, Lׅ/rh2;->z()Lׅ/dg2;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iget-object v2, p0, Lׅ/cg2;->i:Lorg/json/JSONObject;

    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    new-instance v3, Lorg/json/JSONObject;

    .line 83
    .line 84
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Lׅ/ak2;->B()J

    .line 88
    .line 89
    .line 90
    move-result-wide v4

    .line 91
    :try_start_2
    const-string v6, "requestId"

    .line 92
    .line 93
    invoke-virtual {v3, v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 94
    .line 95
    .line 96
    const-string v6, "type"

    .line 97
    .line 98
    const-string v7, "STOP"

    .line 99
    .line 100
    invoke-virtual {v3, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 101
    .line 102
    .line 103
    const-string v6, "mediaSessionId"

    .line 104
    .line 105
    invoke-virtual {v0}, Lׅ/xf2;->Р()J

    .line 106
    .line 107
    .line 108
    move-result-wide v7

    .line 109
    invoke-virtual {v3, v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 110
    .line 111
    .line 112
    const-string v6, "customData"

    .line 113
    .line 114
    invoke-virtual {v3, v6, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_1

    .line 115
    .line 116
    .line 117
    :catch_1
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v0, v2, v4, v5}, Lׅ/ak2;->А(Ljava/lang/String;J)V

    .line 122
    .line 123
    .line 124
    iget-object v0, v0, Lׅ/xf2;->Н:Lׅ/mg2;

    .line 125
    .line 126
    invoke-virtual {v0, v4, v5, v1}, Lׅ/mg2;->В(JLׅ/dg2;)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :pswitch_1
    iget-object v0, p0, Lׅ/cg2;->j:Lׅ/vb1;

    .line 131
    .line 132
    iget-object v0, v0, Lׅ/vb1;->А:Lׅ/xf2;

    .line 133
    .line 134
    invoke-virtual {p0}, Lׅ/rh2;->z()Lׅ/dg2;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 139
    .line 140
    .line 141
    new-instance v2, Lorg/json/JSONObject;

    .line 142
    .line 143
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Lׅ/ak2;->B()J

    .line 147
    .line 148
    .line 149
    move-result-wide v3

    .line 150
    :try_start_3
    const-string v5, "requestId"

    .line 151
    .line 152
    invoke-virtual {v2, v5, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 153
    .line 154
    .line 155
    const-string v5, "type"

    .line 156
    .line 157
    const-string v6, "PAUSE"

    .line 158
    .line 159
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 160
    .line 161
    .line 162
    const-string v5, "mediaSessionId"

    .line 163
    .line 164
    invoke-virtual {v0}, Lׅ/xf2;->Р()J

    .line 165
    .line 166
    .line 167
    move-result-wide v6

    .line 168
    invoke-virtual {v2, v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 169
    .line 170
    .line 171
    iget-object v5, p0, Lׅ/cg2;->i:Lorg/json/JSONObject;

    .line 172
    .line 173
    if-eqz v5, :cond_1

    .line 174
    .line 175
    :try_start_4
    const-string v6, "customData"

    .line 176
    .line 177
    invoke-virtual {v2, v6, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_2

    .line 178
    .line 179
    .line 180
    :catch_2
    :cond_1
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v0, v2, v3, v4}, Lׅ/ak2;->А(Ljava/lang/String;J)V

    .line 185
    .line 186
    .line 187
    iget-object v0, v0, Lׅ/xf2;->К:Lׅ/mg2;

    .line 188
    .line 189
    invoke-virtual {v0, v3, v4, v1}, Lׅ/mg2;->В(JLׅ/dg2;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
