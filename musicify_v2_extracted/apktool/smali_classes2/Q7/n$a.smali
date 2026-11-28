.class public final LQ7/n$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ7/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(LR7/a;Landroid/content/Context;)V
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, LR7/a;->j()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, LR7/a;->getViewCount()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-interface {p1, v0, p0}, Lcom/apple/android/music/model/notifications/NotificationsDB;->updateCurrentUsage(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static c(Lcom/apple/android/music/model/notifications/BannerTargetLocation;LR7/a;Loi/a;Landroidx/lifecycle/C;Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "targetLoc"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    new-instance v0, LQ7/l;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p1, p2, p0, v1}, LQ7/l;-><init>(LR7/a;Loi/a;Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {p3, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    new-instance p2, LQ7/j;

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-direct {p2, p1, p3, p4}, LQ7/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static d(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Landroidx/lifecycle/MutableLiveData;)LAh/e;
    .locals 4

    .line 1
    const-string v0, "targetLoc"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bannerLiveData"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/common/Q0;

    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object v2, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    invoke-static {v1, v2}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, LQ7/m;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-direct {v2, p0, v0, p1, v3}, LQ7/m;-><init>(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lcom/apple/android/music/common/Q0;Landroidx/lifecycle/MutableLiveData;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x3

    .line 44
    invoke-static {v1, v3, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    new-instance p0, LJ4/C2;

    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    invoke-direct {p0, v1, p1}, LJ4/C2;-><init>(Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    new-instance p1, LAh/e;

    .line 54
    .line 55
    invoke-direct {p1, p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-object p1
.end method

.method public static e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;
    .locals 2

    .line 1
    instance-of v0, p0, LR7/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p0, LR7/a;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p0, v1

    .line 10
    :goto_0
    if-eqz p0, :cond_4

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-lez v0, :cond_2

    .line 17
    .line 18
    sget-object v0, LQ7/n;->a:LQ7/n$a;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/g;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    instance-of v0, p0, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    check-cast p0, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    :goto_1
    move-object p0, v1

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :goto_2
    if-nez p0, :cond_3

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_3
    return-object p0

    .line 41
    :cond_4
    :goto_3
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 42
    .line 43
    return-object v1
.end method

.method public static f(LR7/a;I)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/g;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-nez p1, :cond_2

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/16 v0, 0x28

    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    instance-of p1, p0, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    move-object p1, p0

    .line 27
    check-cast p1, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    :goto_0
    if-eqz p1, :cond_1

    .line 32
    .line 33
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerTarget()Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->incrementViewCount()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    sget-object p1, LQ7/n;->a:LQ7/n$a;

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 56
    .line 57
    return-void

    .line 58
    :cond_3
    sget-object p0, LQ7/n;->a:LQ7/n$a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    .line 60
    return-void

    .line 61
    :catch_0
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, LQ7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LQ7/k;

    .line 7
    .line 8
    iget v1, v0, LQ7/k;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LQ7/k;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LQ7/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LQ7/k;-><init>(LQ7/n$a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LQ7/k;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LQ7/k;->d:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x3

    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    if-eq v1, v5, :cond_3

    .line 38
    .line 39
    if-eq v1, v4, :cond_2

    .line 40
    .line 41
    if-ne v1, v3, :cond_1

    .line 42
    .line 43
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object v1, v0, LQ7/k;->a:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_3

    .line 62
    .line 63
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-eqz p0, :cond_6

    .line 88
    .line 89
    sget-object p0, LQb/a;->a:LQb/a;

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    invoke-static {}, LQb/a;->j()Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-nez p0, :cond_5

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 102
    .line 103
    return-object v2

    .line 104
    :cond_6
    :goto_1
    sget-object p0, LQb/a;->a:LQb/a;

    .line 105
    .line 106
    iput v5, v0, LQ7/k;->d:I

    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 112
    .line 113
    sget-object p0, LXj/b;->b:LXj/b;

    .line 114
    .line 115
    new-instance v1, LQb/c;

    .line 116
    .line 117
    const-string v5, "FUSE.UpsellBanner.Subscribe.Long"

    .line 118
    .line 119
    invoke-direct {v1, v5, v2}, LQb/c;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 120
    .line 121
    .line 122
    invoke-static {p0, v1, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-ne p0, p1, :cond_7

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_7
    :goto_2
    check-cast p0, Ljava/lang/String;

    .line 130
    .line 131
    if-eqz p0, :cond_b

    .line 132
    .line 133
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-nez v1, :cond_b

    .line 138
    .line 139
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 140
    .line 141
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    const v1, 0x7f14040d

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    sget-object p0, Lja/a1;->a:Lja/a1;

    .line 153
    .line 154
    iput-object v1, v0, LQ7/k;->a:Ljava/lang/String;

    .line 155
    .line 156
    iput v4, v0, LQ7/k;->d:I

    .line 157
    .line 158
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 166
    .line 167
    sget-object v5, Lja/a1;->u:LO2/e$a;

    .line 168
    .line 169
    invoke-virtual {p0, v5, v4, v0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    if-ne p0, p1, :cond_8

    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_8
    :goto_3
    check-cast p0, Ljava/lang/Boolean;

    .line 177
    .line 178
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 179
    .line 180
    .line 181
    move-result p0

    .line 182
    if-nez p0, :cond_a

    .line 183
    .line 184
    sget-object p0, Lja/a1;->a:Lja/a1;

    .line 185
    .line 186
    iput-object v2, v0, LQ7/k;->a:Ljava/lang/String;

    .line 187
    .line 188
    iput v3, v0, LQ7/k;->d:I

    .line 189
    .line 190
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 191
    .line 192
    .line 193
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    sget-object v1, Lja/a1;->r:LO2/e$a;

    .line 198
    .line 199
    invoke-virtual {p0, v1, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    if-ne p0, p1, :cond_9

    .line 204
    .line 205
    :goto_4
    return-object p1

    .line 206
    :cond_9
    :goto_5
    check-cast p0, Ljava/lang/String;

    .line 207
    .line 208
    if-nez p0, :cond_b

    .line 209
    .line 210
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 211
    .line 212
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    const p1, 0x7f14040e

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    goto :goto_6

    .line 224
    :cond_a
    move-object p0, v1

    .line 225
    :cond_b
    :goto_6
    sget-object p1, LQ7/n;->a:LQ7/n$a;

    .line 226
    .line 227
    return-object p0
.end method
