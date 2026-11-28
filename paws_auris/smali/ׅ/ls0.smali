.class public final Lׅ/ls0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lׅ/ns0;

.field public final B:I

.field public final X:Ljava/util/ArrayList;

.field public final x:Ljava/lang/ref/WeakReference;

.field public y:Z

.field public final А:Z

.field public final В:Lׅ/ds0;

.field public final Х:Lׅ/ns0;

.field public у:Z

.field public final х:Lׅ/ns0;


# direct methods
.method public constructor <init>(Lׅ/aa0;Lׅ/ns0;Lׅ/ds0;IZLׅ/ns0;Ljava/util/Collection;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lׅ/ls0;->y:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lׅ/ls0;->у:Z

    .line 8
    .line 9
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/ls0;->x:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    iput-object p2, p0, Lׅ/ls0;->х:Lׅ/ns0;

    .line 17
    .line 18
    iput-object p3, p0, Lׅ/ls0;->В:Lׅ/ds0;

    .line 19
    .line 20
    iput p4, p0, Lׅ/ls0;->B:I

    .line 21
    .line 22
    iput-boolean p5, p0, Lׅ/ls0;->А:Z

    .line 23
    .line 24
    iget-object p2, p1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 25
    .line 26
    iput-object p2, p0, Lׅ/ls0;->A:Lׅ/ns0;

    .line 27
    .line 28
    iput-object p6, p0, Lׅ/ls0;->Х:Lׅ/ns0;

    .line 29
    .line 30
    if-nez p7, :cond_0

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p2, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {p2, p7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iput-object p2, p0, Lׅ/ls0;->X:Ljava/util/ArrayList;

    .line 40
    .line 41
    iget-object p1, p1, Lׅ/aa0;->В:Lׅ/x90;

    .line 42
    .line 43
    new-instance p2, Lׅ/u70;

    .line 44
    .line 45
    const/16 p3, 0xe

    .line 46
    .line 47
    invoke-direct {p2, p3, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const-wide/16 p3, 0x3a98

    .line 51
    .line 52
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 9

    .line 1
    invoke-static {}, Lׅ/os0;->B()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/ls0;->y:Z

    .line 5
    .line 6
    if-nez v0, :cond_b

    .line 7
    .line 8
    iget-boolean v0, p0, Lׅ/ls0;->у:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lׅ/ls0;->x:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lׅ/aa0;

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/ls0;->В:Lׅ/ds0;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    if-eqz v1, :cond_9

    .line 26
    .line 27
    iget-object v4, v1, Lׅ/aa0;->Х:Lׅ/ls0;

    .line 28
    .line 29
    if-ne v4, p0, :cond_9

    .line 30
    .line 31
    iput-boolean v3, p0, Lׅ/ls0;->y:Z

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    iput-object v3, v1, Lׅ/aa0;->Х:Lׅ/ls0;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lׅ/aa0;

    .line 41
    .line 42
    iget-object v4, p0, Lׅ/ls0;->A:Lׅ/ns0;

    .line 43
    .line 44
    iget v5, p0, Lׅ/ls0;->B:I

    .line 45
    .line 46
    if-eqz v1, :cond_5

    .line 47
    .line 48
    iget-object v6, v1, Lׅ/aa0;->B:Ljava/util/HashMap;

    .line 49
    .line 50
    iget-object v7, v1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 51
    .line 52
    if-eq v7, v4, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    iget-object v7, v1, Lׅ/aa0;->В:Lׅ/x90;

    .line 56
    .line 57
    const/16 v8, 0x107

    .line 58
    .line 59
    invoke-virtual {v7, v8, v4}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    iput v5, v7, Landroid/os/Message;->arg1:I

    .line 64
    .line 65
    invoke-virtual {v7}, Landroid/os/Message;->sendToTarget()V

    .line 66
    .line 67
    .line 68
    iget-object v7, v1, Lׅ/aa0;->х:Lׅ/ds0;

    .line 69
    .line 70
    if-eqz v7, :cond_2

    .line 71
    .line 72
    invoke-virtual {v7, v5}, Lׅ/ds0;->x(I)V

    .line 73
    .line 74
    .line 75
    iget-object v7, v1, Lׅ/aa0;->х:Lׅ/ds0;

    .line 76
    .line 77
    invoke-virtual {v7}, Lׅ/ds0;->A()V

    .line 78
    .line 79
    .line 80
    :cond_2
    invoke-virtual {v6}, Ljava/util/HashMap;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    if-nez v7, :cond_4

    .line 85
    .line 86
    invoke-virtual {v6}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-interface {v7}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-eqz v8, :cond_3

    .line 99
    .line 100
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    check-cast v8, Lׅ/ds0;

    .line 105
    .line 106
    invoke-virtual {v8, v5}, Lׅ/ds0;->x(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v8}, Lׅ/ds0;->A()V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    invoke-virtual {v6}, Ljava/util/HashMap;->clear()V

    .line 114
    .line 115
    .line 116
    :cond_4
    iput-object v3, v1, Lׅ/aa0;->х:Lׅ/ds0;

    .line 117
    .line 118
    :cond_5
    :goto_1
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Lׅ/aa0;

    .line 123
    .line 124
    if-nez v0, :cond_6

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_6
    iget-object v1, v0, Lׅ/aa0;->В:Lׅ/x90;

    .line 128
    .line 129
    iget-object v6, p0, Lׅ/ls0;->х:Lׅ/ns0;

    .line 130
    .line 131
    iput-object v6, v0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 132
    .line 133
    iput-object v2, v0, Lׅ/aa0;->х:Lׅ/ds0;

    .line 134
    .line 135
    iget-boolean v2, p0, Lׅ/ls0;->А:Z

    .line 136
    .line 137
    iget-object v7, p0, Lׅ/ls0;->Х:Lׅ/ns0;

    .line 138
    .line 139
    if-nez v7, :cond_7

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    new-instance v7, Lׅ/z90;

    .line 145
    .line 146
    invoke-direct {v7, v4, v6, v2}, Lׅ/z90;-><init>(Lׅ/ns0;Lׅ/ns0;Z)V

    .line 147
    .line 148
    .line 149
    const/16 v2, 0x106

    .line 150
    .line 151
    invoke-virtual {v1, v2, v7}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    iput v5, v1, Landroid/os/Message;->arg1:I

    .line 156
    .line 157
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    new-instance v4, Lׅ/z90;

    .line 165
    .line 166
    invoke-direct {v4, v7, v6, v2}, Lׅ/z90;-><init>(Lׅ/ns0;Lׅ/ns0;Z)V

    .line 167
    .line 168
    .line 169
    const/16 v2, 0x108

    .line 170
    .line 171
    invoke-virtual {v1, v2, v4}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    iput v5, v1, Landroid/os/Message;->arg1:I

    .line 176
    .line 177
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 178
    .line 179
    .line 180
    :goto_2
    iget-object v1, v0, Lׅ/aa0;->B:Ljava/util/HashMap;

    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0}, Lׅ/aa0;->x()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, Lׅ/aa0;->K()V

    .line 189
    .line 190
    .line 191
    iget-object v1, p0, Lׅ/ls0;->X:Ljava/util/ArrayList;

    .line 192
    .line 193
    if-eqz v1, :cond_b

    .line 194
    .line 195
    iget-object v0, v0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    instance-of v2, v0, Lׅ/ks0;

    .line 201
    .line 202
    if-eqz v2, :cond_8

    .line 203
    .line 204
    move-object v3, v0

    .line 205
    check-cast v3, Lׅ/ks0;

    .line 206
    .line 207
    :cond_8
    if-eqz v3, :cond_b

    .line 208
    .line 209
    invoke-virtual {v3, v1}, Lׅ/ks0;->H(Ljava/util/Collection;)V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :cond_9
    iget-boolean v0, p0, Lׅ/ls0;->y:Z

    .line 214
    .line 215
    if-nez v0, :cond_b

    .line 216
    .line 217
    iget-boolean v0, p0, Lׅ/ls0;->у:Z

    .line 218
    .line 219
    if-eqz v0, :cond_a

    .line 220
    .line 221
    goto :goto_3

    .line 222
    :cond_a
    iput-boolean v3, p0, Lׅ/ls0;->у:Z

    .line 223
    .line 224
    if-eqz v2, :cond_b

    .line 225
    .line 226
    const/4 v0, 0x0

    .line 227
    invoke-virtual {v2, v0}, Lׅ/ds0;->x(I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2}, Lׅ/ds0;->A()V

    .line 231
    .line 232
    .line 233
    :cond_b
    :goto_3
    return-void
.end method
