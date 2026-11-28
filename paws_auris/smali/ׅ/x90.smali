.class public final Lׅ/x90;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public final B:Ljava/util/ArrayList;

.field public final synthetic А:Lׅ/aa0;

.field public final В:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lׅ/aa0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/x90;->А:Lׅ/aa0;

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
    iput-object p1, p0, Lׅ/x90;->В:Ljava/util/ArrayList;

    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/x90;->B:Ljava/util/ArrayList;

    .line 19
    .line 20
    return-void
.end method

.method public static В(Lׅ/js0;ILjava/lang/Object;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/js0;->В:Lׅ/os0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/js0;->B:Lׅ/is0;

    .line 4
    .line 5
    const v2, 0xff00

    .line 6
    .line 7
    .line 8
    and-int/2addr v2, p1

    .line 9
    const/16 v3, 0x100

    .line 10
    .line 11
    if-eq v2, v3, :cond_3

    .line 12
    .line 13
    const/16 p0, 0x200

    .line 14
    .line 15
    if-eq v2, p0, :cond_2

    .line 16
    .line 17
    const/16 p0, 0x300

    .line 18
    .line 19
    if-eq v2, p0, :cond_0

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
    check-cast p2, Lׅ/ss0;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    check-cast p2, Lׅ/ms0;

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
    invoke-virtual {v1}, Lׅ/is0;->B()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_1
    invoke-virtual {v1}, Lׅ/is0;->А()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_2
    invoke-virtual {v1}, Lׅ/is0;->В()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    const/16 v2, 0x108

    .line 55
    .line 56
    const/16 v3, 0x106

    .line 57
    .line 58
    if-eq p1, v2, :cond_6

    .line 59
    .line 60
    if-ne p1, v3, :cond_4

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_4
    const/16 v2, 0x109

    .line 64
    .line 65
    if-eq p1, v2, :cond_5

    .line 66
    .line 67
    const/16 v2, 0x10a

    .line 68
    .line 69
    if-eq p1, v2, :cond_5

    .line 70
    .line 71
    check-cast p2, Lׅ/ns0;

    .line 72
    .line 73
    const/4 v2, 0x0

    .line 74
    goto :goto_1

    .line 75
    :cond_5
    invoke-static {p2}, Lׅ/fw1;->A(Ljava/lang/Object;)Ljava/lang/ClassCastException;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    throw p0

    .line 80
    :cond_6
    :goto_0
    check-cast p2, Lׅ/z90;

    .line 81
    .line 82
    iget-object v2, p2, Lׅ/z90;->B:Lׅ/ns0;

    .line 83
    .line 84
    iget-object p2, p2, Lׅ/z90;->В:Lׅ/ns0;

    .line 85
    .line 86
    move-object v6, v2

    .line 87
    move-object v2, p2

    .line 88
    move-object p2, v6

    .line 89
    :goto_1
    if-eqz p2, :cond_c

    .line 90
    .line 91
    iget v4, p0, Lׅ/js0;->A:I

    .line 92
    .line 93
    and-int/lit8 v4, v4, 0x2

    .line 94
    .line 95
    const/4 v5, 0x1

    .line 96
    if-nez v4, :cond_a

    .line 97
    .line 98
    iget-object p0, p0, Lׅ/js0;->А:Lׅ/hs0;

    .line 99
    .line 100
    invoke-virtual {p2, p0}, Lׅ/ns0;->x(Lׅ/hs0;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-eqz p0, :cond_7

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_7
    invoke-static {}, Lׅ/os0;->А()Lׅ/aa0;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    iget-object p0, p0, Lׅ/aa0;->о:Lׅ/ss0;

    .line 112
    .line 113
    const/4 v4, 0x0

    .line 114
    if-nez p0, :cond_8

    .line 115
    .line 116
    const/4 p0, 0x0

    .line 117
    goto :goto_2

    .line 118
    :cond_8
    iget-boolean p0, p0, Lׅ/ss0;->А:Z

    .line 119
    .line 120
    :goto_2
    if-eqz p0, :cond_9

    .line 121
    .line 122
    invoke-virtual {p2}, Lׅ/ns0;->A()Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-eqz p0, :cond_9

    .line 127
    .line 128
    if-ne p1, v3, :cond_9

    .line 129
    .line 130
    const/4 p0, 0x3

    .line 131
    if-ne p3, p0, :cond_9

    .line 132
    .line 133
    if-eqz v2, :cond_9

    .line 134
    .line 135
    invoke-virtual {v2}, Lׅ/ns0;->A()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    xor-int/2addr v5, p0

    .line 140
    goto :goto_3

    .line 141
    :cond_9
    const/4 v5, 0x0

    .line 142
    :cond_a
    :goto_3
    if-nez v5, :cond_b

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_b
    packed-switch p1, :pswitch_data_1

    .line 146
    .line 147
    .line 148
    goto :goto_4

    .line 149
    :pswitch_3
    invoke-virtual {v1, v2, p2, p3}, Lׅ/is0;->X(Lׅ/ns0;Lׅ/ns0;I)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_4
    invoke-virtual {v1, v2, p2}, Lׅ/is0;->Х(Lׅ/ns0;Lׅ/ns0;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :pswitch_5
    invoke-virtual {v1, v0, p2, p3, v2}, Lׅ/is0;->у(Lׅ/os0;Lׅ/ns0;ILׅ/ns0;)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :pswitch_6
    invoke-virtual {v1, v0, p2, p3}, Lׅ/is0;->K(Lׅ/os0;Lׅ/ns0;I)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :pswitch_7
    invoke-virtual {v1, v0, p2, p3, p2}, Lׅ/is0;->у(Lׅ/os0;Lׅ/ns0;ILׅ/ns0;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :pswitch_8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :pswitch_9
    invoke-virtual {v1}, Lׅ/is0;->Н()V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :pswitch_a
    invoke-virtual {v1, v0, p2}, Lׅ/is0;->х(Lׅ/os0;Lׅ/ns0;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :pswitch_b
    invoke-virtual {v1, v0, p2}, Lׅ/is0;->x(Lׅ/os0;Lׅ/ns0;)V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :pswitch_c
    invoke-virtual {v1, v0, p2}, Lׅ/is0;->A(Lׅ/os0;Lׅ/ns0;)V

    .line 186
    .line 187
    .line 188
    :cond_c
    :goto_4
    return-void

    .line 189
    :pswitch_data_0
    .packed-switch 0x201
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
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
.method public final B(ILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/x90;->В:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/x90;->А:Lׅ/aa0;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/aa0;->x:Ljava/util/ArrayList;

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/aa0;->О:Lׅ/z41;

    .line 8
    .line 9
    iget v4, p1, Landroid/os/Message;->what:I

    .line 10
    .line 11
    iget-object v5, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 12
    .line 13
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 14
    .line 15
    const/16 v6, 0x103

    .line 16
    .line 17
    if-ne v4, v6, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Lׅ/aa0;->Х()Lׅ/ns0;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    iget-object v6, v6, Lׅ/ns0;->А:Ljava/lang/String;

    .line 24
    .line 25
    move-object v7, v5

    .line 26
    check-cast v7, Lׅ/ns0;

    .line 27
    .line 28
    iget-object v7, v7, Lׅ/ns0;->А:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_0

    .line 35
    .line 36
    const/4 v6, 0x1

    .line 37
    invoke-virtual {v1, v6}, Lׅ/aa0;->Р(Z)V

    .line 38
    .line 39
    .line 40
    :cond_0
    const/16 v6, 0x106

    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    iget-object v8, p0, Lׅ/x90;->B:Ljava/util/ArrayList;

    .line 44
    .line 45
    if-eq v4, v6, :cond_2

    .line 46
    .line 47
    const/16 v1, 0x108

    .line 48
    .line 49
    if-eq v4, v1, :cond_1

    .line 50
    .line 51
    packed-switch v4, :pswitch_data_0

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :pswitch_0
    move-object v1, v5

    .line 56
    check-cast v1, Lׅ/ns0;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    if-eq v6, v3, :cond_5

    .line 66
    .line 67
    invoke-virtual {v3, v1}, Lׅ/z41;->К(Lׅ/ns0;)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-ltz v1, :cond_5

    .line 72
    .line 73
    iget-object v3, v3, Lׅ/z41;->p:Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Lׅ/y41;

    .line 80
    .line 81
    invoke-static {v1}, Lׅ/z41;->O(Lׅ/y41;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :pswitch_1
    move-object v1, v5

    .line 86
    check-cast v1, Lׅ/ns0;

    .line 87
    .line 88
    invoke-virtual {v3, v1}, Lׅ/z41;->P(Lׅ/ns0;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :pswitch_2
    move-object v1, v5

    .line 93
    check-cast v1, Lׅ/ns0;

    .line 94
    .line 95
    invoke-virtual {v3, v1}, Lׅ/z41;->Р(Lׅ/ns0;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    move-object v1, v5

    .line 100
    check-cast v1, Lׅ/z90;

    .line 101
    .line 102
    iget-object v6, v1, Lׅ/z90;->B:Lׅ/ns0;

    .line 103
    .line 104
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3, v6}, Lׅ/z41;->Р(Lׅ/ns0;)V

    .line 108
    .line 109
    .line 110
    iget-boolean v1, v1, Lׅ/z90;->А:Z

    .line 111
    .line 112
    if-eqz v1, :cond_5

    .line 113
    .line 114
    invoke-virtual {v3, v6}, Lׅ/z41;->р(Lׅ/ns0;)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_2
    move-object v6, v5

    .line 119
    check-cast v6, Lׅ/z90;

    .line 120
    .line 121
    iget-object v9, v6, Lׅ/z90;->B:Lׅ/ns0;

    .line 122
    .line 123
    iget-boolean v6, v6, Lׅ/z90;->А:Z

    .line 124
    .line 125
    if-eqz v6, :cond_3

    .line 126
    .line 127
    invoke-virtual {v3, v9}, Lׅ/z41;->р(Lׅ/ns0;)V

    .line 128
    .line 129
    .line 130
    :cond_3
    iget-object v1, v1, Lׅ/aa0;->o:Lׅ/ns0;

    .line 131
    .line 132
    if-eqz v1, :cond_5

    .line 133
    .line 134
    invoke-virtual {v9}, Lׅ/ns0;->A()Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_5

    .line 139
    .line 140
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    const/4 v6, 0x0

    .line 145
    :goto_0
    if-ge v6, v1, :cond_4

    .line 146
    .line 147
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    add-int/lit8 v6, v6, 0x1

    .line 152
    .line 153
    check-cast v9, Lׅ/ns0;

    .line 154
    .line 155
    invoke-virtual {v3, v9}, Lׅ/z41;->P(Lׅ/ns0;)V

    .line 156
    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 160
    .line 161
    .line 162
    :cond_5
    :goto_1
    :try_start_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    :goto_2
    add-int/lit8 v1, v1, -0x1

    .line 167
    .line 168
    if-ltz v1, :cond_7

    .line 169
    .line 170
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    check-cast v3, Lׅ/os0;

    .line 181
    .line 182
    if-nez v3, :cond_6

    .line 183
    .line 184
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    goto :goto_2

    .line 188
    :catchall_0
    move-exception p1

    .line 189
    goto :goto_4

    .line 190
    :cond_6
    iget-object v3, v3, Lׅ/os0;->B:Ljava/util/ArrayList;

    .line 191
    .line 192
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    :goto_3
    if-ge v7, v1, :cond_8

    .line 201
    .line 202
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    add-int/lit8 v7, v7, 0x1

    .line 207
    .line 208
    check-cast v2, Lׅ/js0;

    .line 209
    .line 210
    invoke-static {v2, v4, v5, p1}, Lׅ/x90;->В(Lׅ/js0;ILjava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 211
    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_8
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :goto_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 219
    .line 220
    .line 221
    throw p1

    .line 222
    nop

    .line 223
    :pswitch_data_0
    .packed-switch 0x101
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
