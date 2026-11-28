.class public final Lׅ/or0;
.super Landroid/media/MediaRouter2$TransferCallback;
.source "_"


# instance fields
.field public final B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public constructor <init>(Lׅ/c21;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/or0;->В:I

    .line 1
    invoke-direct {p0}, Landroid/media/MediaRouter2$TransferCallback;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/pr0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/or0;->В:I

    .line 3
    iput-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/media/MediaRouter2$TransferCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStop(Landroid/media/MediaRouter2$RoutingController;)V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/or0;->В:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lׅ/c21;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Lׅ/c21;

    .line 19
    .line 20
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 21
    .line 22
    const-wide/16 v2, 0x3e8

    .line 23
    .line 24
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    iget-object v0, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lׅ/pr0;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    iput-object v2, v0, Lׅ/pr0;->О:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v0, v0, Lׅ/pr0;->К:Landroid/util/ArrayMap;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/util/ArrayMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lׅ/ds0;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Lׅ/pr0;

    .line 48
    .line 49
    iget-object p1, p1, Lׅ/pr0;->у:Lׅ/w90;

    .line 50
    .line 51
    iget-object p1, p1, Lׅ/w90;->В:Lׅ/aa0;

    .line 52
    .line 53
    iget-object v2, p1, Lׅ/aa0;->х:Lׅ/ds0;

    .line 54
    .line 55
    if-ne v0, v2, :cond_0

    .line 56
    .line 57
    invoke-virtual {p1}, Lׅ/aa0;->А()Lׅ/ns0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1}, Lׅ/aa0;->Х()Lׅ/ns0;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-eq v2, v0, :cond_2

    .line 66
    .line 67
    const/4 v2, 0x2

    .line 68
    invoke-virtual {p1, v0, v2, v1}, Lׅ/aa0;->у(Lׅ/ns0;IZ)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    sget p1, Lׅ/aa0;->g:I

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    const-string v1, "onStop: No matching routeController found. routingController="

    .line 78
    .line 79
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const-string v0, "MR2Provider"

    .line 90
    .line 91
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    :cond_2
    :goto_0
    return-void

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onTransfer(Landroid/media/MediaRouter2$RoutingController;Landroid/media/MediaRouter2$RoutingController;)V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/or0;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lׅ/c21;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Lׅ/c21;

    .line 19
    .line 20
    iget-object p1, p1, Lׅ/c21;->у:Lׅ/x8;

    .line 21
    .line 22
    const-wide/16 v0, 0x3e8

    .line 23
    .line 24
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    iget-object v0, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lׅ/pr0;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    iput-object v1, v0, Lׅ/pr0;->О:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v0, v0, Lׅ/pr0;->К:Landroid/util/ArrayMap;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/util/ArrayMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lׅ/pr0;

    .line 43
    .line 44
    iget-object p1, p1, Lׅ/pr0;->y:Landroid/media/MediaRouter2;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/media/MediaRouter2;->getSystemController()Landroid/media/MediaRouter2$RoutingController;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const/4 v0, 0x1

    .line 51
    const/4 v2, 0x3

    .line 52
    if-ne p2, p1, :cond_0

    .line 53
    .line 54
    iget-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, Lׅ/pr0;

    .line 57
    .line 58
    iget-object p1, p1, Lׅ/pr0;->у:Lׅ/w90;

    .line 59
    .line 60
    iget-object p1, p1, Lׅ/w90;->В:Lׅ/aa0;

    .line 61
    .line 62
    invoke-virtual {p1}, Lׅ/aa0;->А()Lׅ/ns0;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p1}, Lׅ/aa0;->Х()Lׅ/ns0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-eq v1, p2, :cond_6

    .line 71
    .line 72
    invoke-virtual {p1, p2, v2, v0}, Lׅ/aa0;->у(Lׅ/ns0;IZ)V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_2

    .line 76
    .line 77
    :cond_0
    invoke-virtual {p2}, Landroid/media/MediaRouter2$RoutingController;->getSelectedRoutes()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_1

    .line 86
    .line 87
    const-string p1, "MR2Provider"

    .line 88
    .line 89
    const-string p2, "Selected routes are empty. This shouldn\'t happen."

    .line 90
    .line 91
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_1
    const/4 v3, 0x0

    .line 96
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-static {p1}, Lׅ/ug;->X(Ljava/lang/Object;)Landroid/media/MediaRoute2Info;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Landroid/media/MediaRoute2Info;->getId()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    new-instance v4, Lׅ/lr0;

    .line 109
    .line 110
    invoke-direct {v4, p2, p1}, Lׅ/lr0;-><init>(Landroid/media/MediaRouter2$RoutingController;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iget-object v5, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v5, Lׅ/pr0;

    .line 116
    .line 117
    iget-object v5, v5, Lׅ/pr0;->К:Landroid/util/ArrayMap;

    .line 118
    .line 119
    invoke-virtual {v5, p2, v4}, Landroid/util/ArrayMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    iget-object v4, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v4, Lׅ/pr0;

    .line 125
    .line 126
    iget-object v4, v4, Lׅ/pr0;->у:Lׅ/w90;

    .line 127
    .line 128
    iget-object v4, v4, Lׅ/w90;->В:Lׅ/aa0;

    .line 129
    .line 130
    iget-object v5, v4, Lׅ/aa0;->y:Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    :cond_2
    :goto_0
    if-ge v3, v6, :cond_4

    .line 137
    .line 138
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    add-int/lit8 v3, v3, 0x1

    .line 143
    .line 144
    check-cast v7, Lׅ/ns0;

    .line 145
    .line 146
    invoke-virtual {v7}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    iget-object v9, v4, Lׅ/aa0;->p:Lׅ/pr0;

    .line 151
    .line 152
    if-eq v8, v9, :cond_3

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_3
    iget-object v8, v7, Lׅ/ns0;->B:Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {p1, v8}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-eqz v8, :cond_2

    .line 162
    .line 163
    move-object v1, v7

    .line 164
    :cond_4
    if-nez v1, :cond_5

    .line 165
    .line 166
    new-instance v0, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    const-string v1, "onSelectRoute: The target RouteInfo is not found for descriptorId="

    .line 169
    .line 170
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    const-string v0, "AxMediaRouter"

    .line 181
    .line 182
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_5
    invoke-virtual {v4, v1, v2, v0}, Lׅ/aa0;->у(Lׅ/ns0;IZ)V

    .line 187
    .line 188
    .line 189
    :goto_1
    iget-object p1, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast p1, Lׅ/pr0;

    .line 192
    .line 193
    invoke-virtual {p1, p2}, Lׅ/pr0;->К(Landroid/media/MediaRouter2$RoutingController;)V

    .line 194
    .line 195
    .line 196
    :cond_6
    :goto_2
    return-void

    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onTransferFailure(Landroid/media/MediaRoute2Info;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/or0;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/media/MediaRouter2$TransferCallback;->onTransferFailure(Landroid/media/MediaRoute2Info;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/or0;->B:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lׅ/pr0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, v0, Lׅ/pr0;->О:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v1, "Transfer failed. requestedRoute="

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v0, "MR2Provider"

    .line 32
    .line 33
    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
