.class public final synthetic LE1/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LE1/K;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    iget p0, p0, LE1/K;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LV/x;

    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->e:I

    .line 12
    .line 13
    const-string p0, "$this$item"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, LV/x;->a()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-static {p0}, LGj/a;->b(I)J

    .line 23
    .line 24
    .line 25
    move-result-wide p0

    .line 26
    new-instance v0, LV/c;

    .line 27
    .line 28
    invoke-direct {v0, p0, p1}, LV/c;-><init>(J)V

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :pswitch_0
    check-cast p1, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->a(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;)Lkotlin/Unit;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :pswitch_1
    check-cast p1, Landroid/os/Bundle;

    .line 40
    .line 41
    const-string p0, "com.apple.android.music.playback.metadata.IN_LIBRARY"

    .line 42
    .line 43
    invoke-virtual {p1, p0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_2
    check-cast p1, Landroid/content/Context;

    .line 50
    .line 51
    const-string p0, "context"

    .line 52
    .line 53
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 57
    .line 58
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;-><init>(Landroid/content/Context;)V

    .line 59
    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_3
    check-cast p1, Lo5/a;

    .line 63
    .line 64
    const-string p0, "_connection"

    .line 65
    .line 66
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string p0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)"

    .line 70
    .line 71
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    :try_start_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_0

    .line 80
    .line 81
    invoke-interface {p0, v1}, Lo5/c;->n0(I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    long-to-int v1, v0

    .line 86
    goto :goto_0

    .line 87
    :catchall_0
    move-exception p1

    .line 88
    goto :goto_1

    .line 89
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 90
    .line 91
    .line 92
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    neg-int p0, p0

    .line 108
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :pswitch_5
    check-cast p1, Landroid/view/View;

    .line 114
    .line 115
    const-string p0, "it"

    .line 116
    .line 117
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    instance-of p1, p0, Landroid/view/View;

    .line 125
    .line 126
    if-eqz p1, :cond_1

    .line 127
    .line 128
    move-object v0, p0

    .line 129
    check-cast v0, Landroid/view/View;

    .line 130
    .line 131
    :cond_1
    return-object v0

    .line 132
    :pswitch_6
    check-cast p1, LO1/j;

    .line 133
    .line 134
    new-instance p0, LI/p;

    .line 135
    .line 136
    iget-wide v0, p1, LO1/j;->a:J

    .line 137
    .line 138
    const/16 p1, 0x20

    .line 139
    .line 140
    shr-long v2, v0, p1

    .line 141
    .line 142
    long-to-int p1, v2

    .line 143
    int-to-float p1, p1

    .line 144
    const-wide v2, 0xffffffffL

    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    and-long/2addr v0, v2

    .line 150
    long-to-int v0, v0

    .line 151
    int-to-float v0, v0

    .line 152
    invoke-direct {p0, p1, v0}, LI/p;-><init>(FF)V

    .line 153
    .line 154
    .line 155
    return-object p0

    .line 156
    :pswitch_7
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 157
    .line 158
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    check-cast p1, Ljava/util/List;

    .line 162
    .line 163
    new-instance p0, LE1/L;

    .line 164
    .line 165
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    sget-object v3, Lz1/H;->a:LL0/u;

    .line 170
    .line 171
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    if-eqz v5, :cond_3

    .line 178
    .line 179
    :cond_2
    move-object v1, v0

    .line 180
    goto :goto_2

    .line 181
    :cond_3
    if-eqz v1, :cond_2

    .line 182
    .line 183
    iget-object v3, v3, LL0/u;->b:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v3, Loi/l;

    .line 186
    .line 187
    invoke-interface {v3, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    check-cast v1, Lz1/c;

    .line 192
    .line 193
    :goto_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    sget v2, Lz1/W;->c:I

    .line 201
    .line 202
    sget-object v2, Lz1/H;->p:LL0/u;

    .line 203
    .line 204
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    if-eqz v3, :cond_5

    .line 209
    .line 210
    :cond_4
    move-object p1, v0

    .line 211
    goto :goto_3

    .line 212
    :cond_5
    if-eqz p1, :cond_4

    .line 213
    .line 214
    iget-object v2, v2, LL0/u;->b:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v2, Loi/l;

    .line 217
    .line 218
    invoke-interface {v2, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    check-cast p1, Lz1/W;

    .line 223
    .line 224
    :goto_3
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    iget-wide v2, p1, Lz1/W;->a:J

    .line 228
    .line 229
    invoke-direct {p0, v1, v2, v3, v0}, LE1/L;-><init>(Lz1/c;JLz1/W;)V

    .line 230
    .line 231
    .line 232
    return-object p0

    .line 233
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
