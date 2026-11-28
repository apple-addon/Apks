.class public final LN4/a$b;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LN4/m$b;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/ArrayList;

.field public final synthetic c:LN4/a;


# direct methods
.method public constructor <init>(LN4/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/a$b;->c:LN4/a;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LN4/a$b;->a:Ljava/util/ArrayList;

    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LN4/a$b;->b:Ljava/util/ArrayList;

    .line 19
    .line 20
    return-void
.end method

.method public static a(LN4/m$b;ILjava/lang/Object;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LN4/m$b;->a:LN4/m;

    .line 2
    .line 3
    const v1, 0xff00

    .line 4
    .line 5
    .line 6
    and-int/2addr v1, p1

    .line 7
    const/16 v2, 0x100

    .line 8
    .line 9
    iget-object v3, p0, LN4/m$b;->b:LN4/m$a;

    .line 10
    .line 11
    if-eq v1, v2, :cond_3

    .line 12
    .line 13
    const/16 p0, 0x200

    .line 14
    .line 15
    if-eq v1, p0, :cond_2

    .line 16
    .line 17
    const/16 p0, 0x300

    .line 18
    .line 19
    if-eq v1, p0, :cond_0

    .line 20
    .line 21
    goto/16 :goto_4

    .line 22
    .line 23
    :cond_0
    const/16 p0, 0x301

    .line 24
    .line 25
    if-eq p1, p0, :cond_1

    .line 26
    .line 27
    goto/16 :goto_4

    .line 28
    .line 29
    :cond_1
    check-cast p2, LN4/q;

    .line 30
    .line 31
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onRouterParamsChanged(LN4/m;LN4/q;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    check-cast p2, LN4/m$f;

    .line 36
    .line 37
    packed-switch p1, :pswitch_data_0

    .line 38
    .line 39
    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :pswitch_0
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onProviderChanged(LN4/m;LN4/m$f;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_1
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onProviderRemoved(LN4/m;LN4/m$f;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_2
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onProviderAdded(LN4/m;LN4/m$f;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    const/16 v1, 0x108

    .line 55
    .line 56
    const/16 v2, 0x106

    .line 57
    .line 58
    if-eq p1, v1, :cond_6

    .line 59
    .line 60
    if-ne p1, v2, :cond_4

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_4
    const/16 v1, 0x109

    .line 64
    .line 65
    const/4 v4, 0x0

    .line 66
    if-eq p1, v1, :cond_5

    .line 67
    .line 68
    const/16 v1, 0x10a

    .line 69
    .line 70
    if-eq p1, v1, :cond_5

    .line 71
    .line 72
    check-cast p2, LN4/m$g;

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_5
    check-cast p2, LN4/a$h;

    .line 76
    .line 77
    throw v4

    .line 78
    :cond_6
    :goto_0
    check-cast p2, LN4/a$i;

    .line 79
    .line 80
    iget-object v1, p2, LN4/a$i;->b:LN4/m$g;

    .line 81
    .line 82
    iget-object v4, p2, LN4/a$i;->a:LN4/m$g;

    .line 83
    .line 84
    move-object p2, v1

    .line 85
    :goto_1
    if-eqz p2, :cond_c

    .line 86
    .line 87
    iget v1, p0, LN4/m$b;->d:I

    .line 88
    .line 89
    and-int/lit8 v1, v1, 0x2

    .line 90
    .line 91
    const/4 v5, 0x1

    .line 92
    if-nez v1, :cond_a

    .line 93
    .line 94
    iget-object p0, p0, LN4/m$b;->c:LN4/l;

    .line 95
    .line 96
    invoke-virtual {p2, p0}, LN4/m$g;->h(LN4/l;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-eqz p0, :cond_7

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_7
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    iget-object p0, p0, LN4/a;->v:LN4/q;

    .line 108
    .line 109
    const/4 v1, 0x0

    .line 110
    if-nez p0, :cond_8

    .line 111
    .line 112
    move p0, v1

    .line 113
    goto :goto_2

    .line 114
    :cond_8
    iget-boolean p0, p0, LN4/q;->d:Z

    .line 115
    .line 116
    :goto_2
    if-eqz p0, :cond_9

    .line 117
    .line 118
    invoke-virtual {p2}, LN4/m$g;->d()Z

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    if-eqz p0, :cond_9

    .line 123
    .line 124
    if-ne p1, v2, :cond_9

    .line 125
    .line 126
    const/4 p0, 0x3

    .line 127
    if-ne p3, p0, :cond_9

    .line 128
    .line 129
    if-eqz v4, :cond_9

    .line 130
    .line 131
    invoke-virtual {v4}, LN4/m$g;->d()Z

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    xor-int/2addr v5, p0

    .line 136
    goto :goto_3

    .line 137
    :cond_9
    move v5, v1

    .line 138
    :cond_a
    :goto_3
    if-nez v5, :cond_b

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_b
    packed-switch p1, :pswitch_data_1

    .line 142
    .line 143
    .line 144
    goto :goto_4

    .line 145
    :pswitch_3
    invoke-virtual {v3, v0, v4, p2, p3}, LN4/m$a;->onRouteDisconnected(LN4/m;LN4/m$g;LN4/m$g;I)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :pswitch_4
    invoke-virtual {v3, v0, v4, p2}, LN4/m$a;->onRouteConnected(LN4/m;LN4/m$g;LN4/m$g;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_5
    invoke-virtual {v3, v0, p2, p3, v4}, LN4/m$a;->onRouteSelected(LN4/m;LN4/m$g;ILN4/m$g;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :pswitch_6
    invoke-virtual {v3, v0, p2, p3}, LN4/m$a;->onRouteUnselected(LN4/m;LN4/m$g;I)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_7
    invoke-virtual {v3, v0, p2, p3, p2}, LN4/m$a;->onRouteSelected(LN4/m;LN4/m$g;ILN4/m$g;)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :pswitch_8
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onRoutePresentationDisplayChanged(LN4/m;LN4/m$g;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :pswitch_9
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onRouteVolumeChanged(LN4/m;LN4/m$g;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :pswitch_a
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onRouteChanged(LN4/m;LN4/m$g;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :pswitch_b
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onRouteRemoved(LN4/m;LN4/m$g;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :pswitch_c
    invoke-virtual {v3, v0, p2}, LN4/m$a;->onRouteAdded(LN4/m;LN4/m$g;)V

    .line 182
    .line 183
    .line 184
    :cond_c
    :goto_4
    return-void

    .line 185
    :pswitch_data_0
    .packed-switch 0x201
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    :pswitch_data_1
    .packed-switch 0x101
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch
.end method


# virtual methods
.method public final b(ILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 7

    .line 1
    iget-object v0, p0, LN4/a$b;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget v1, p1, Landroid/os/Message;->what:I

    .line 4
    .line 5
    iget-object v2, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 6
    .line 7
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 8
    .line 9
    const/16 v3, 0x103

    .line 10
    .line 11
    iget-object v4, p0, LN4/a$b;->c:LN4/a;

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v4}, LN4/a;->h()LN4/m$g;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    iget-object v3, v3, LN4/m$g;->c:Ljava/lang/String;

    .line 20
    .line 21
    move-object v5, v2

    .line 22
    check-cast v5, LN4/m$g;

    .line 23
    .line 24
    iget-object v5, v5, LN4/m$g;->c:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-virtual {v4, v3}, LN4/a;->r(Z)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p0, p0, LN4/a$b;->b:Ljava/util/ArrayList;

    .line 37
    .line 38
    const/16 v3, 0x106

    .line 39
    .line 40
    if-eq v1, v3, :cond_2

    .line 41
    .line 42
    const/16 v3, 0x108

    .line 43
    .line 44
    if-eq v1, v3, :cond_1

    .line 45
    .line 46
    packed-switch v1, :pswitch_data_0

    .line 47
    .line 48
    .line 49
    goto/16 :goto_1

    .line 50
    .line 51
    :pswitch_0
    iget-object p0, v4, LN4/a;->t:LN4/t$a;

    .line 52
    .line 53
    move-object v3, v2

    .line 54
    check-cast v3, LN4/m$g;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, LN4/m$g;->c()LN4/i;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    if-eq v5, p0, :cond_5

    .line 64
    .line 65
    invoke-virtual {p0, v3}, LN4/t$b;->k(LN4/m$g;)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-ltz v3, :cond_5

    .line 70
    .line 71
    iget-object p0, p0, LN4/t$b;->T:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, LN4/t$b$c;

    .line 78
    .line 79
    invoke-static {p0}, LN4/t$b;->t(LN4/t$b$c;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :pswitch_1
    iget-object p0, v4, LN4/a;->t:LN4/t$a;

    .line 84
    .line 85
    move-object v3, v2

    .line 86
    check-cast v3, LN4/m$g;

    .line 87
    .line 88
    invoke-virtual {p0, v3}, LN4/t$b;->p(LN4/m$g;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_2
    iget-object p0, v4, LN4/a;->t:LN4/t$a;

    .line 93
    .line 94
    move-object v3, v2

    .line 95
    check-cast v3, LN4/m$g;

    .line 96
    .line 97
    invoke-virtual {p0, v3}, LN4/t$b;->o(LN4/m$g;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    move-object v3, v2

    .line 102
    check-cast v3, LN4/a$i;

    .line 103
    .line 104
    iget-object v5, v3, LN4/a$i;->b:LN4/m$g;

    .line 105
    .line 106
    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    iget-object p0, v4, LN4/a;->t:LN4/t$a;

    .line 110
    .line 111
    invoke-virtual {p0, v5}, LN4/t$b;->o(LN4/m$g;)V

    .line 112
    .line 113
    .line 114
    iget-boolean p0, v3, LN4/a$i;->c:Z

    .line 115
    .line 116
    if-eqz p0, :cond_5

    .line 117
    .line 118
    iget-object p0, v4, LN4/a;->t:LN4/t$a;

    .line 119
    .line 120
    invoke-virtual {p0, v5}, LN4/t$b;->q(LN4/m$g;)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_2
    move-object v3, v2

    .line 125
    check-cast v3, LN4/a$i;

    .line 126
    .line 127
    iget-object v5, v3, LN4/a$i;->b:LN4/m$g;

    .line 128
    .line 129
    iget-boolean v3, v3, LN4/a$i;->c:Z

    .line 130
    .line 131
    if-eqz v3, :cond_3

    .line 132
    .line 133
    iget-object v3, v4, LN4/a;->t:LN4/t$a;

    .line 134
    .line 135
    invoke-virtual {v3, v5}, LN4/t$b;->q(LN4/m$g;)V

    .line 136
    .line 137
    .line 138
    :cond_3
    iget-object v3, v4, LN4/a;->w:LN4/m$g;

    .line 139
    .line 140
    if-eqz v3, :cond_5

    .line 141
    .line 142
    invoke-virtual {v5}, LN4/m$g;->d()Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-eqz v3, :cond_5

    .line 147
    .line 148
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    if-eqz v5, :cond_4

    .line 157
    .line 158
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    check-cast v5, LN4/m$g;

    .line 163
    .line 164
    iget-object v6, v4, LN4/a;->t:LN4/t$a;

    .line 165
    .line 166
    invoke-virtual {v6, v5}, LN4/t$b;->p(LN4/m$g;)V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_4
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 171
    .line 172
    .line 173
    :cond_5
    :goto_1
    :try_start_0
    iget-object p0, v4, LN4/a;->i:Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 176
    .line 177
    .line 178
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 179
    :goto_2
    add-int/lit8 p0, p0, -0x1

    .line 180
    .line 181
    if-ltz p0, :cond_7

    .line 182
    .line 183
    iget-object v3, v4, LN4/a;->i:Ljava/util/ArrayList;

    .line 184
    .line 185
    :try_start_1
    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    check-cast v5, Ljava/lang/ref/WeakReference;

    .line 190
    .line 191
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    check-cast v5, LN4/m;

    .line 196
    .line 197
    if-nez v5, :cond_6

    .line 198
    .line 199
    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :catchall_0
    move-exception p0

    .line 204
    goto :goto_4

    .line 205
    :cond_6
    iget-object v3, v5, LN4/m;->b:Ljava/util/ArrayList;

    .line 206
    .line 207
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 208
    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_7
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    if-eqz v3, :cond_8

    .line 220
    .line 221
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    check-cast v3, LN4/m$b;

    .line 226
    .line 227
    invoke-static {v3, v1, v2, p1}, LN4/a$b;->a(LN4/m$b;ILjava/lang/Object;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_8
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :goto_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 236
    .line 237
    .line 238
    throw p0

    .line 239
    :pswitch_data_0
    .packed-switch 0x101
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
