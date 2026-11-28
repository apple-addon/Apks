.class public Lcom/apple/android/music/common/t0;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/S0;


# static fields
.field public static final synthetic Y:I


# instance fields
.field public final T:Lai/t;

.field public U:Ljava/util/LinkedHashMap;

.field public V:Ljava/lang/String;

.field public W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public X:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lp7/a;)V
    .locals 1

    .line 1
    const-string v0, "ctx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LSa/g;

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    invoke-direct {p1, p2}, LSa/g;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/common/t0;->T:Lai/t;

    .line 20
    .line 21
    return-void
.end method

.method public static final w0(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/model/CollectionItemView;Lgi/c;)Ljava/io/Serializable;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, Lcom/apple/android/music/common/n0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p2

    .line 9
    check-cast v0, Lcom/apple/android/music/common/n0;

    .line 10
    .line 11
    iget v1, v0, Lcom/apple/android/music/common/n0;->c:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lcom/apple/android/music/common/n0;->c:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/n0;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/n0;-><init>(Lcom/apple/android/music/common/t0;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/common/n0;->a:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, Lcom/apple/android/music/common/n0;->c:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    const/4 v4, 0x0

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_2

    .line 44
    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    if-eqz p1, :cond_7

    .line 57
    .line 58
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    const/16 v2, 0xf

    .line 63
    .line 64
    if-ne p2, v2, :cond_7

    .line 65
    .line 66
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    if-eqz p2, :cond_7

    .line 71
    .line 72
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_3

    .line 77
    .line 78
    goto/16 :goto_3

    .line 79
    .line 80
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const-string v2, "getUrl(...)"

    .line 89
    .line 90
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {p2, p1, v3}, Lcom/apple/android/music/utils/c1;->a(Landroid/content/Context;Landroid/net/Uri;Z)LM9/s$a;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget-object p1, p1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 102
    .line 103
    const-string p2, "is_store_page_intent"

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    invoke-virtual {p1, p2, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 107
    .line 108
    .line 109
    move-result p2

    .line 110
    if-nez p2, :cond_7

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    instance-of p2, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 117
    .line 118
    if-eqz p2, :cond_4

    .line 119
    .line 120
    check-cast p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_4
    move-object p0, v4

    .line 124
    :goto_1
    if-eqz p0, :cond_7

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-eqz p0, :cond_7

    .line 131
    .line 132
    new-instance p2, Lcom/apple/android/music/common/o0;

    .line 133
    .line 134
    const/4 v2, 0x0

    .line 135
    invoke-direct {p2, p0, v2}, Lcom/apple/android/music/common/o0;-><init>(Ljava/lang/Object;I)V

    .line 136
    .line 137
    .line 138
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 139
    .line 140
    new-instance v5, Lcom/apple/android/music/common/p0;

    .line 141
    .line 142
    invoke-direct {v5, p2}, Lcom/apple/android/music/common/p0;-><init>(Lcom/apple/android/music/common/o0;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v2, v5}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 150
    .line 151
    const-class v5, Lcom/apple/android/music/room/MultiRoomVM;

    .line 152
    .line 153
    invoke-virtual {v2, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    new-instance v5, Lcom/apple/android/music/common/q0;

    .line 158
    .line 159
    const/4 v6, 0x0

    .line 160
    invoke-direct {v5, p2, v6}, Lcom/apple/android/music/common/q0;-><init>(Ljava/lang/Object;I)V

    .line 161
    .line 162
    .line 163
    new-instance v6, Lcom/apple/android/music/common/r0;

    .line 164
    .line 165
    invoke-direct {v6, p2}, Lcom/apple/android/music/common/r0;-><init>(Lai/k;)V

    .line 166
    .line 167
    .line 168
    new-instance v7, Lcom/apple/android/music/common/s0;

    .line 169
    .line 170
    invoke-direct {v7, p0, p2}, Lcom/apple/android/music/common/s0;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Lai/k;)V

    .line 171
    .line 172
    .line 173
    invoke-static {p0, v2, v5, v6, v7}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    check-cast p2, Lcom/apple/android/music/room/MultiRoomVM;

    .line 182
    .line 183
    const-string v2, "url"

    .line 184
    .line 185
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {p2, p1}, Lcom/apple/android/music/room/MultiRoomVM;->setRoomUrl(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 193
    .line 194
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    check-cast p0, Lcom/apple/android/music/room/MultiRoomVM;

    .line 202
    .line 203
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/MultiRoomVM;->loadData(Landroidx/lifecycle/H;)V

    .line 204
    .line 205
    .line 206
    invoke-static {p1}, Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    iput v3, v0, Lcom/apple/android/music/common/n0;->c:I

    .line 211
    .line 212
    invoke-static {p0, v0}, Lcom/apple/android/music/library3/Q0;->x(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    if-ne p2, v1, :cond_5

    .line 217
    .line 218
    return-object v1

    .line 219
    :cond_5
    :goto_2
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 220
    .line 221
    if-eqz p2, :cond_6

    .line 222
    .line 223
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    if-eqz p0, :cond_6

    .line 228
    .line 229
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    move-object v4, p0

    .line 234
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 235
    .line 236
    :cond_6
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    :cond_7
    :goto_3
    return-object v4
.end method

.method public static x0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/LinkedHashMap;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lkotlin/Pair;

    .line 6
    .line 7
    const-string v2, "kind"

    .line 8
    .line 9
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lkotlin/Pair;

    .line 13
    .line 14
    const-string v2, "locationType"

    .line 15
    .line 16
    invoke-direct {v0, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialCard()Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;->getExplanation()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getExplanation()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    :cond_1
    new-instance v2, Lkotlin/Pair;

    .line 36
    .line 37
    const-string v3, "heading"

    .line 38
    .line 39
    invoke-direct {v2, v3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getDescription()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :cond_2
    new-instance p0, Lkotlin/Pair;

    .line 53
    .line 54
    const-string v3, "description"

    .line 55
    .line 56
    invoke-direct {p0, v3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    filled-new-array {v1, v0, v2, p0}, [Lkotlin/Pair;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-eqz p2, :cond_3

    .line 68
    .line 69
    const-string p1, "name"

    .line 70
    .line 71
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    :cond_3
    if-eqz p3, :cond_4

    .line 75
    .line 76
    const-string p1, "id"

    .line 77
    .line 78
    invoke-interface {p0, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    :cond_4
    return-object p0
.end method

.method public static z0([Lcom/apple/android/music/mediaapi/models/MediaEntity;[Ljava/lang/String;Z)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    array-length p1, p1

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne p1, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    if-eqz p2, :cond_1

    .line 10
    .line 11
    :goto_0
    if-eqz p0, :cond_5

    .line 12
    .line 13
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    if-eqz p0, :cond_5

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_1
    if-eqz p0, :cond_5

    .line 27
    .line 28
    array-length p1, p0

    .line 29
    move p2, v0

    .line 30
    move v1, p2

    .line 31
    :goto_1
    if-ge p2, p1, :cond_4

    .line 32
    .line 33
    aget-object v2, p0, p2

    .line 34
    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eq v1, v2, :cond_3

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_3
    :goto_2
    add-int/lit8 p2, p2, 0x1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    return v1

    .line 53
    :cond_5
    :goto_3
    return v0
.end method


# virtual methods
.method public final A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "item"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v2, 0x3

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v1, v2, :cond_1a

    .line 15
    .line 16
    const/4 v2, 0x4

    .line 17
    const-string v4, "titleOfPage"

    .line 18
    .line 19
    const-string v5, "key_profile_id"

    .line 20
    .line 21
    if-eq v1, v2, :cond_11

    .line 22
    .line 23
    const/16 v2, 0xd

    .line 24
    .line 25
    if-eq v1, v2, :cond_d

    .line 26
    .line 27
    const/16 v2, 0x25

    .line 28
    .line 29
    const/16 v8, 0x36

    .line 30
    .line 31
    if-eq v1, v2, :cond_9

    .line 32
    .line 33
    const/16 v2, 0x30

    .line 34
    .line 35
    if-eq v1, v2, :cond_0

    .line 36
    .line 37
    if-eq v1, v8, :cond_9

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    new-instance v0, Ljava/lang/Throwable;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    const-string v2, "room"

    .line 68
    .line 69
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 74
    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_1

    .line 82
    .line 83
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    move-object v1, v7

    .line 91
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    const-string v4, "contents"

    .line 96
    .line 97
    if-eqz v2, :cond_2

    .line 98
    .line 99
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 104
    .line 105
    if-eqz v2, :cond_2

    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    if-eqz v2, :cond_2

    .line 112
    .line 113
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    if-eqz v2, :cond_2

    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    goto :goto_1

    .line 124
    :cond_2
    move-object v2, v7

    .line 125
    :goto_1
    if-eqz v1, :cond_8

    .line 126
    .line 127
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    if-eqz v5, :cond_3

    .line 132
    .line 133
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 138
    .line 139
    if-eqz v4, :cond_3

    .line 140
    .line 141
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    goto :goto_2

    .line 146
    :cond_3
    move-object v4, v7

    .line 147
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    if-eqz v5, :cond_4

    .line 152
    .line 153
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getResourceTypes()[Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getNext()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    if-eqz v5, :cond_5

    .line 162
    .line 163
    move v5, v0

    .line 164
    goto :goto_3

    .line 165
    :cond_5
    move v5, v3

    .line 166
    :goto_3
    invoke-static {v4, v7, v5}, Lcom/apple/android/music/common/t0;->z0([Lcom/apple/android/music/mediaapi/models/MediaEntity;[Ljava/lang/String;Z)I

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getNext()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-static {v5}, Lcom/apple/android/music/utils/q0;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    move-object v7, v1

    .line 179
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getNext()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    if-eqz v7, :cond_6

    .line 188
    .line 189
    move v3, v0

    .line 190
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    move-object v7, v5

    .line 195
    new-instance v5, Landroid/os/Bundle;

    .line 196
    .line 197
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 198
    .line 199
    .line 200
    const-string v8, "KEY_INCLUDE_RELATIONSHIPS"

    .line 201
    .line 202
    invoke-virtual {v5, v8, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 203
    .line 204
    .line 205
    const-string v0, "KEY_RECOMMENDATION_ID"

    .line 206
    .line 207
    invoke-virtual {v5, v0, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    if-eqz v7, :cond_7

    .line 211
    .line 212
    const-string v0, "KEY_PAGINATION_OFFSET"

    .line 213
    .line 214
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    invoke-virtual {v5, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 219
    .line 220
    .line 221
    :cond_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 222
    .line 223
    const/4 v7, 0x0

    .line 224
    move-object v0, p0

    .line 225
    move v2, v3

    .line 226
    move-object v3, v6

    .line 227
    move-object v6, p2

    .line 228
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/common/t0;->C0(Ljava/lang/String;ZLjava/lang/String;ILandroid/os/Bundle;Landroid/view/View;Z)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 237
    .line 238
    .line 239
    invoke-static {}, LXa/c;->e()Z

    .line 240
    .line 241
    .line 242
    move-result v9

    .line 243
    if-eqz v9, :cond_19

    .line 244
    .line 245
    iget-object v9, p0, Lcom/apple/android/music/common/t0;->V:Ljava/lang/String;

    .line 246
    .line 247
    invoke-static {p1, v9, v7, v7}, Lcom/apple/android/music/common/t0;->x0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/LinkedHashMap;

    .line 248
    .line 249
    .line 250
    move-result-object v9

    .line 251
    iput-object v9, p0, Lcom/apple/android/music/common/t0;->U:Ljava/util/LinkedHashMap;

    .line 252
    .line 253
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 254
    .line 255
    .line 256
    move-result v9

    .line 257
    if-ne v9, v8, :cond_a

    .line 258
    .line 259
    move v3, v0

    .line 260
    :cond_a
    const-string v8, "intent_destination_id"

    .line 261
    .line 262
    const v9, 0x7f0a0096

    .line 263
    .line 264
    .line 265
    invoke-static {v9, v8}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 266
    .line 267
    .line 268
    move-result-object v8

    .line 269
    if-nez v3, :cond_b

    .line 270
    .line 271
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    invoke-virtual {v8, v5, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    :cond_b
    const-string v3, "intent_key_is_top_level_activity"

    .line 279
    .line 280
    invoke-virtual {v8, v3, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-virtual {v8, v4, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    new-instance v0, LM9/s$a;

    .line 291
    .line 292
    invoke-direct {v0, v8}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {p1, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    if-eqz v3, :cond_c

    .line 300
    .line 301
    invoke-virtual {p0, v0, v3, p2}, Lcom/apple/android/music/common/r;->Z(LM9/s$a;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V

    .line 302
    .line 303
    .line 304
    return-void

    .line 305
    :cond_c
    invoke-static {p2, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 306
    .line 307
    .line 308
    return-void

    .line 309
    :cond_d
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 310
    .line 311
    invoke-virtual {v0}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    const-string v4, "seeAll"

    .line 316
    .line 317
    invoke-static {p1, v0, v4, v4}, Lcom/apple/android/music/common/t0;->x0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/LinkedHashMap;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    iput-object v0, p0, Lcom/apple/android/music/common/t0;->U:Ljava/util/LinkedHashMap;

    .line 322
    .line 323
    invoke-virtual {p1, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 328
    .line 329
    .line 330
    move-result-object v5

    .line 331
    invoke-virtual {p0, v3, v0}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-static {v5, v0, v4, v3}, Lcom/apple/android/music/metrics/b;->K(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    const v2, 0x7f0a0073

    .line 343
    .line 344
    .line 345
    const/4 v4, 0x0

    .line 346
    move-object v5, p2

    .line 347
    move-object v3, v0

    .line 348
    move-object v0, p0

    .line 349
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/t0;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    if-eqz v0, :cond_e

    .line 358
    .line 359
    iget-object v0, v1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 360
    .line 361
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    invoke-virtual {v2}, Lcom/apple/android/music/common/activity/BaseActivity;->getMetricPageType()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    const-string v3, "pageType"

    .line 370
    .line 371
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    :cond_e
    iget-object v0, v1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 375
    .line 376
    const-string v2, "sectionName"

    .line 377
    .line 378
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    iget-object v2, v1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 390
    .line 391
    const-string v3, "recoID"

    .line 392
    .line 393
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 397
    .line 398
    if-eqz v0, :cond_f

    .line 399
    .line 400
    move-object v7, p1

    .line 401
    check-cast v7, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 402
    .line 403
    :cond_f
    if-eqz v7, :cond_10

    .line 404
    .line 405
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getRecommendationKind()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    const-string v3, "recently-played"

    .line 410
    .line 411
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v0

    .line 415
    const-string v4, "intent_key_media_api_force_refresh"

    .line 416
    .line 417
    invoke-virtual {v2, v4, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getRecommendationKind()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result v0

    .line 428
    const-string v3, "intent_key_enable_animation"

    .line 429
    .line 430
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 431
    .line 432
    .line 433
    :cond_10
    invoke-static {p2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    iget-object v6, v1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 438
    .line 439
    const/4 v7, 0x0

    .line 440
    const/4 v8, 0x0

    .line 441
    const v5, 0x7f0a0073

    .line 442
    .line 443
    .line 444
    const/16 v9, 0xc

    .line 445
    .line 446
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 447
    .line 448
    .line 449
    return-void

    .line 450
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    if-eqz v1, :cond_12

    .line 455
    .line 456
    const-string v9, "collaborators"

    .line 457
    .line 458
    invoke-interface {v1, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 463
    .line 464
    if-eqz v1, :cond_12

    .line 465
    .line 466
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 467
    .line 468
    .line 469
    move-result-object v1

    .line 470
    goto :goto_4

    .line 471
    :cond_12
    move-object v1, v7

    .line 472
    :goto_4
    if-eqz v1, :cond_17

    .line 473
    .line 474
    array-length v9, v1

    .line 475
    if-nez v9, :cond_13

    .line 476
    .line 477
    move v9, v0

    .line 478
    goto :goto_5

    .line 479
    :cond_13
    move v9, v3

    .line 480
    :goto_5
    xor-int/2addr v9, v0

    .line 481
    if-ne v9, v0, :cond_17

    .line 482
    .line 483
    array-length v2, v1

    .line 484
    if-ne v2, v0, :cond_15

    .line 485
    .line 486
    invoke-static {v3, v1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v2

    .line 490
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 491
    .line 492
    if-eqz v2, :cond_14

    .line 493
    .line 494
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    if-eqz v2, :cond_14

    .line 499
    .line 500
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLightSocialProfile()Z

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    if-ne v2, v0, :cond_14

    .line 505
    .line 506
    goto/16 :goto_6

    .line 507
    .line 508
    :cond_14
    new-instance v8, Landroid/os/Bundle;

    .line 509
    .line 510
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 511
    .line 512
    .line 513
    aget-object v0, v1, v3

    .line 514
    .line 515
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    invoke-virtual {v8, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    aget-object v0, v1, v3

    .line 523
    .line 524
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v0

    .line 528
    invoke-virtual {v8, v4, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    invoke-static {p2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 532
    .line 533
    .line 534
    move-result-object v6

    .line 535
    const/4 v9, 0x0

    .line 536
    const/4 v10, 0x0

    .line 537
    const v7, 0x7f0a0096

    .line 538
    .line 539
    .line 540
    const/16 v11, 0xc

    .line 541
    .line 542
    invoke-static/range {v6 .. v11}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 543
    .line 544
    .line 545
    return-void

    .line 546
    :cond_15
    new-instance v2, Landroid/os/Bundle;

    .line 547
    .line 548
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 549
    .line 550
    .line 551
    const-string v0, "collection_item_view"

    .line 552
    .line 553
    invoke-virtual {p1, v7, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 554
    .line 555
    .line 556
    move-result-object v1

    .line 557
    invoke-virtual {v2, v0, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    if-eqz v0, :cond_16

    .line 565
    .line 566
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 567
    .line 568
    .line 569
    move-result-wide v0

    .line 570
    const-string v3, "medialibrary_pid"

    .line 571
    .line 572
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 573
    .line 574
    .line 575
    :cond_16
    invoke-static {p2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 576
    .line 577
    .line 578
    move-result-object v0

    .line 579
    const/4 v3, 0x0

    .line 580
    const/4 v4, 0x0

    .line 581
    const v1, 0x7f0a026a

    .line 582
    .line 583
    .line 584
    const/16 v5, 0xc

    .line 585
    .line 586
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 587
    .line 588
    .line 589
    return-void

    .line 590
    :cond_17
    invoke-virtual {p1, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.Playlist"

    .line 595
    .line 596
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    check-cast v0, Lcom/apple/android/music/model/Playlist;

    .line 600
    .line 601
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getPlaylistCuratorType()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object v1

    .line 605
    sget-object v4, Lcom/apple/android/music/model/PlaylistCollectionItem;->EXTERNAL:Ljava/lang/String;

    .line 606
    .line 607
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    move-result v1

    .line 611
    if-eqz v1, :cond_18

    .line 612
    .line 613
    new-instance v1, Lcom/apple/android/music/model/Curator;

    .line 614
    .line 615
    invoke-direct {v1}, Lcom/apple/android/music/model/Curator;-><init>()V

    .line 616
    .line 617
    .line 618
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCuratorId()Ljava/lang/String;

    .line 619
    .line 620
    .line 621
    move-result-object v4

    .line 622
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCuratorUrl()Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object v4

    .line 629
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getSubTitle()Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v4

    .line 636
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 637
    .line 638
    .line 639
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 640
    .line 641
    .line 642
    move-result-wide v4

    .line 643
    invoke-virtual {v1, v4, v5}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 644
    .line 645
    .line 646
    invoke-virtual {p0, v1, p2, v3, v7}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 647
    .line 648
    .line 649
    return-void

    .line 650
    :cond_18
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getPlaylistCuratorType()Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v1

    .line 654
    sget-object v4, Lcom/apple/android/music/model/PlaylistCollectionItem;->EDITORIAL:Ljava/lang/String;

    .line 655
    .line 656
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 657
    .line 658
    .line 659
    move-result v1

    .line 660
    if-eqz v1, :cond_19

    .line 661
    .line 662
    new-instance v1, Lcom/apple/android/music/model/Editor;

    .line 663
    .line 664
    invoke-direct {v1}, Lcom/apple/android/music/model/Editor;-><init>()V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCuratorId()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v4

    .line 671
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCuratorUrl()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v4

    .line 678
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getSubTitle()Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v4

    .line 685
    invoke-virtual {v1, v4}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 689
    .line 690
    .line 691
    move-result-wide v4

    .line 692
    invoke-virtual {v1, v4, v5}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {p0, v1, p2, v3, v7}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 696
    .line 697
    .line 698
    :cond_19
    :goto_6
    return-void

    .line 699
    :cond_1a
    invoke-virtual {p1, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 700
    .line 701
    .line 702
    move-result-object v1

    .line 703
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.model.Album"

    .line 704
    .line 705
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 706
    .line 707
    .line 708
    check-cast v1, Lcom/apple/android/music/model/Album;

    .line 709
    .line 710
    new-instance v4, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 711
    .line 712
    invoke-direct {v4}, Lcom/apple/android/music/model/ArtistCollectionItem;-><init>()V

    .line 713
    .line 714
    .line 715
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v5

    .line 719
    invoke-virtual {v4, v5}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 723
    .line 724
    .line 725
    move-result-wide v10

    .line 726
    invoke-virtual {v4, v10, v11}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {v1}, Lcom/apple/android/music/model/Album;->getArtistUrl()Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v5

    .line 733
    invoke-virtual {v4, v5}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistName()Ljava/lang/String;

    .line 737
    .line 738
    .line 739
    move-result-object v1

    .line 740
    invoke-virtual {v4, v1}, Lcom/apple/android/music/model/ArtistCollectionItem;->setTitle(Ljava/lang/String;)V

    .line 741
    .line 742
    .line 743
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v1

    .line 747
    if-nez v1, :cond_1f

    .line 748
    .line 749
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v1

    .line 753
    const-string v5, "getTitle(...)"

    .line 754
    .line 755
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 756
    .line 757
    .line 758
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 759
    .line 760
    .line 761
    move-result-object v5

    .line 762
    if-eqz v5, :cond_1b

    .line 763
    .line 764
    const-string v8, "artists"

    .line 765
    .line 766
    invoke-interface {v5, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 767
    .line 768
    .line 769
    move-result v5

    .line 770
    if-ne v5, v0, :cond_1b

    .line 771
    .line 772
    goto :goto_9

    .line 773
    :cond_1b
    move-object v5, p1

    .line 774
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Album;

    .line 775
    .line 776
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Album;->getTrackEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 777
    .line 778
    .line 779
    move-result-object v6

    .line 780
    if-eqz v6, :cond_1e

    .line 781
    .line 782
    array-length v8, v6

    .line 783
    move v10, v3

    .line 784
    :goto_7
    if-ge v10, v8, :cond_1e

    .line 785
    .line 786
    aget-object v11, v6, v10

    .line 787
    .line 788
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 789
    .line 790
    .line 791
    move-result-object v12

    .line 792
    instance-of v12, v12, Lcom/apple/android/music/mediaapi/models/internals/SongLibraryAttributes;

    .line 793
    .line 794
    if-eqz v12, :cond_1d

    .line 795
    .line 796
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 797
    .line 798
    .line 799
    move-result-object v12

    .line 800
    if-eqz v12, :cond_1c

    .line 801
    .line 802
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v12

    .line 806
    goto :goto_8

    .line 807
    :cond_1c
    move-object v12, v7

    .line 808
    :goto_8
    invoke-virtual {v1, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 809
    .line 810
    .line 811
    move-result v12

    .line 812
    if-eqz v12, :cond_1d

    .line 813
    .line 814
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 815
    .line 816
    .line 817
    move-result-object v0

    .line 818
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes"

    .line 819
    .line 820
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 821
    .line 822
    .line 823
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/SongLibraryAttributes;

    .line 824
    .line 825
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getArtistId()Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v0

    .line 829
    goto :goto_a

    .line 830
    :cond_1d
    add-int/2addr v10, v0

    .line 831
    goto :goto_7

    .line 832
    :cond_1e
    :goto_9
    move-object v0, v7

    .line 833
    :goto_a
    invoke-virtual {v4, v0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 834
    .line 835
    .line 836
    :cond_1f
    invoke-virtual {p0, v4, p2, v3, v7}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 837
    .line 838
    .line 839
    return-void
.end method

.method public final A0(Ljava/lang/String;ZILandroid/os/Bundle;Loi/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "ZI",
            "Landroid/os/Bundle;",
            "Loi/l<",
            "-",
            "Landroid/os/Bundle;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/t0;->T:Lai/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LAh/a;

    .line 8
    .line 9
    invoke-virtual {v1}, LAh/a;->d()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    if-eqz p2, :cond_1

    .line 20
    .line 21
    invoke-static {p3}, Lcom/apple/android/music/data/storeplatform/ContentTypeToMediaLibraryEntityType;->mapContentTypeToEntityType(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {p2, p1}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-static {p3}, Lcom/apple/android/music/data/storeplatform/ContentTypeToMediaLibraryEntityType;->mapContentTypeToEntityType(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    sget-object p3, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 35
    .line 36
    new-instance v2, LM6/d;

    .line 37
    .line 38
    invoke-direct {v2, p2, p3, p1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    move-object p1, v2

    .line 42
    :goto_0
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 43
    .line 44
    const/4 p2, 0x0

    .line 45
    invoke-virtual {v1, p1, p2}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1, p2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance p2, Lcom/apple/android/music/common/t0$a;

    .line 58
    .line 59
    invoke-direct {p2, p4, p5, p0}, Lcom/apple/android/music/common/t0$a;-><init>(Landroid/os/Bundle;Loi/l;Lcom/apple/android/music/common/t0;)V

    .line 60
    .line 61
    .line 62
    new-instance p3, Lcom/apple/android/music/common/t0$b;

    .line 63
    .line 64
    invoke-direct {p3, p0}, Lcom/apple/android/music/common/t0$b;-><init>(Lcom/apple/android/music/common/t0;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2, p3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, LAh/a;

    .line 76
    .line 77
    invoke-virtual {p1, p0}, LAh/a;->c(LAh/b;)Z

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final B0(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 9

    .line 1
    const-string v0, "extraSection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    if-eqz v0, :cond_4

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 21
    .line 22
    .line 23
    if-nez p4, :cond_0

    .line 24
    .line 25
    new-instance p4, Landroid/os/Bundle;

    .line 26
    .line 27
    invoke-direct {p4}, Landroid/os/Bundle;-><init>()V

    .line 28
    .line 29
    .line 30
    move-object v6, p4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 33
    .line 34
    invoke-direct {v0, p4}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 35
    .line 36
    .line 37
    move-object v6, v0

    .line 38
    :goto_0
    const-string p4, "profileViewRelationShipKey"

    .line 39
    .line 40
    invoke-virtual {v6, p4, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget p3, p0, Lcom/apple/android/music/common/r;->y:I

    .line 44
    .line 45
    const/4 p4, 0x1

    .line 46
    add-int/2addr p3, p4

    .line 47
    const-string v0, "intent_key_fragments_to_pop"

    .line 48
    .line 49
    invoke-virtual {v6, v0, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1}, Lcom/apple/android/music/utils/q0;->a(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    if-eqz p3, :cond_1

    .line 57
    .line 58
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result p3

    .line 62
    const-string v0, "KEY_PAGINATION_OFFSET"

    .line 63
    .line 64
    invoke-virtual {v6, v0, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getHref()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    const/4 v0, 0x0

    .line 76
    if-eqz p3, :cond_2

    .line 77
    .line 78
    move v3, p4

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move v3, v0

    .line 81
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eqz p1, :cond_3

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    move p4, v0

    .line 97
    :goto_2
    const/4 p1, 0x0

    .line 98
    invoke-static {p3, p1, p4}, Lcom/apple/android/music/common/t0;->z0([Lcom/apple/android/music/mediaapi/models/MediaEntity;[Ljava/lang/String;Z)I

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    const/4 v8, 0x0

    .line 103
    move-object v1, p0

    .line 104
    move-object v7, p2

    .line 105
    invoke-virtual/range {v1 .. v8}, Lcom/apple/android/music/common/t0;->C0(Ljava/lang/String;ZLjava/lang/String;ILandroid/os/Bundle;Landroid/view/View;Z)V

    .line 106
    .line 107
    .line 108
    :cond_4
    return-void
.end method

.method public final C0(Ljava/lang/String;ZLjava/lang/String;ILandroid/os/Bundle;Landroid/view/View;Z)V
    .locals 6

    .line 1
    new-instance v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-direct {v3, p4}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v3, p3}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v3, p1}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 p3, 0x0

    .line 17
    invoke-virtual {p0, p3, v3}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    const-string p4, "seeAll"

    .line 22
    .line 23
    invoke-static {p1, v3, p4, p3}, Lcom/apple/android/music/metrics/b;->K(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "collabroom_playlist_pid"

    .line 27
    .line 28
    invoke-virtual {p5, p1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 29
    .line 30
    .line 31
    move-result-wide p3

    .line 32
    const-wide/16 v0, 0x0

    .line 33
    .line 34
    cmp-long p1, p3, v0

    .line 35
    .line 36
    if-lez p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const v2, 0x7f0a006d

    .line 43
    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    move-object v0, p0

    .line 47
    move-object v5, p6

    .line 48
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/t0;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    goto :goto_2

    .line 53
    :cond_0
    move-object v0, p0

    .line 54
    move-object v5, p6

    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz p2, :cond_1

    .line 60
    .line 61
    const p0, 0x7f0a0083

    .line 62
    .line 63
    .line 64
    :goto_0
    move v2, p0

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    if-eqz p7, :cond_2

    .line 67
    .line 68
    const p0, 0x7f0a0064

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    const p0, 0x7f0a0084

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :goto_1
    const/4 v4, 0x0

    .line 77
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/t0;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    :goto_2
    iget-object p1, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 82
    .line 83
    invoke-virtual {p1, p5}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    iget-object p1, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p2}, Lcom/apple/android/music/common/activity/BaseActivity;->getMetricPageType()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    const-string p3, "pageType"

    .line 103
    .line 104
    invoke-virtual {p1, p3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :cond_3
    iget-object v2, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 108
    .line 109
    const-string p0, "intent_destination_id"

    .line 110
    .line 111
    const p1, 0x7f0a02f3

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, p0, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    invoke-static {v5}, Lcom/apple/android/music/library3/librarypin/p;->g(Landroid/view/View;)Landroidx/fragment/app/o;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const/4 v3, 0x0

    .line 127
    const/4 v4, 0x0

    .line 128
    const/16 v5, 0xc

    .line 129
    .line 130
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public final D0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/HashMap;ILandroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/util/Map$Entry;

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-virtual {p0, p1, v0, p3, p4}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final E0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILandroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/util/Map$Entry;

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/Number;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0, p3, p4}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/apple/android/music/common/r;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    instance-of p2, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 8
    .line 9
    const/4 p3, 0x0

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p0, p3

    .line 16
    :goto_0
    if-eqz p0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getRecommendationKind()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string p2, "recently-played"

    .line 23
    .line 24
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    const-string p3, "recently_played"

    .line 31
    .line 32
    :cond_1
    const-string p0, "playActivityFeatureNameSuffix"

    .line 33
    .line 34
    iget-object p2, p1, LM9/s$a;->a:Landroid/os/Bundle;

    .line 35
    .line 36
    invoke-virtual {p2, p0, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-object p1
.end method

.method public final L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/r;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/apple/android/music/common/t0;->U:Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    if-eqz p2, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    move-object v2, v1

    .line 24
    check-cast v2, Ljava/util/Map;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 27
    .line 28
    if-eq v2, v3, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v1, 0x0

    .line 32
    :goto_0
    check-cast v1, Ljava/util/Map;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-interface {v1, p2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-object p1
.end method

.method public final M(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 7

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v6, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/common/r;->N(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    iget-object p1, v0, Lcom/apple/android/music/common/t0;->U:Ljava/util/LinkedHashMap;

    .line 13
    .line 14
    if-eqz p1, :cond_3

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_1

    .line 25
    .line 26
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    move-object p4, p3

    .line 31
    check-cast p4, Ljava/util/Map;

    .line 32
    .line 33
    iget-object v1, v0, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 34
    .line 35
    if-eq p4, v1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 p3, 0x0

    .line 39
    :goto_0
    check-cast p3, Ljava/util/Map;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_3

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    check-cast p2, Ljava/util/Map$Entry;

    .line 60
    .line 61
    if-eqz p3, :cond_2

    .line 62
    .line 63
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p4

    .line 67
    invoke-interface {p3, p4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p4

    .line 71
    if-nez p4, :cond_2

    .line 72
    .line 73
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p4

    .line 77
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-interface {p3, p4, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    return-object p0
.end method

.method public final a(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/t0;->V:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, p1, v0}, Lcom/apple/android/music/common/r;->c0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;Ljava/lang/Integer;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/SocialUpsell;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/models/SocialUpsell;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/SocialUpsell;->isFriendsUpsell()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p3, p2, p1}, Lcom/apple/android/music/common/r;->n(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    return-void
.end method

.method public j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v6, p4

    .line 10
    .line 11
    const-string v2, "item"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v2, "view"

    .line 17
    .line 18
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v8, 0x0

    .line 26
    const/16 v5, 0x34

    .line 27
    .line 28
    const/16 v7, 0x25

    .line 29
    .line 30
    const/16 v9, 0x1b

    .line 31
    .line 32
    const-string v10, "KEY_RECOMMENDATION_ID"

    .line 33
    .line 34
    if-eq v2, v9, :cond_13

    .line 35
    .line 36
    const/16 v11, 0x1e

    .line 37
    .line 38
    if-eq v2, v11, :cond_13

    .line 39
    .line 40
    const/16 v11, 0x21

    .line 41
    .line 42
    if-eq v2, v11, :cond_13

    .line 43
    .line 44
    if-eq v2, v7, :cond_13

    .line 45
    .line 46
    const/16 v11, 0x2a

    .line 47
    .line 48
    if-eq v2, v11, :cond_13

    .line 49
    .line 50
    const/16 v11, 0x30

    .line 51
    .line 52
    if-eq v2, v11, :cond_4

    .line 53
    .line 54
    if-eq v2, v5, :cond_13

    .line 55
    .line 56
    const/16 v11, 0x39

    .line 57
    .line 58
    if-eq v2, v11, :cond_13

    .line 59
    .line 60
    packed-switch v2, :pswitch_data_0

    .line 61
    .line 62
    .line 63
    packed-switch v2, :pswitch_data_1

    .line 64
    .line 65
    .line 66
    packed-switch v2, :pswitch_data_2

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    new-instance v0, Ljava/lang/Throwable;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_0
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/SocialUpsell;

    .line 92
    .line 93
    if-eqz v2, :cond_3

    .line 94
    .line 95
    move-object v2, v1

    .line 96
    check-cast v2, Lcom/apple/android/music/mediaapi/models/SocialUpsell;

    .line 97
    .line 98
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/SocialUpsell;->isFriendsUpsell()Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_3

    .line 103
    .line 104
    new-instance v1, Ljava/util/HashMap;

    .line 105
    .line 106
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    const v3, 0x7f14058e

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    const-string v3, "title"

    .line 121
    .line 122
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    new-instance v9, Lcom/apple/android/music/figarometrics/events/ClickEvent;

    .line 126
    .line 127
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    if-eqz v2, :cond_0

    .line 132
    .line 133
    move-object v10, v2

    .line 134
    goto :goto_0

    .line 135
    :cond_0
    move-object v10, v8

    .line 136
    :goto_0
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 137
    .line 138
    sget-object v12, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 139
    .line 140
    const/4 v15, 0x0

    .line 141
    const/4 v13, 0x0

    .line 142
    const/4 v14, 0x0

    .line 143
    move-object/from16 v16, v1

    .line 144
    .line 145
    invoke-direct/range {v9 .. v16}, Lcom/apple/android/music/figarometrics/events/ClickEvent;-><init>(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v9}, Lcom/apple/android/music/figarometrics/events/Event;->getEventData()Ljava/util/HashMap;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    const-string v2, "getEventData(...)"

    .line 153
    .line 154
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v2, "actiongetContext()"

    .line 158
    .line 159
    const-string v3, "FriendsForYouCTA"

    .line 160
    .line 161
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 165
    .line 166
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v1, v9}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    const-string v2, "getContext(...)"

    .line 178
    .line 179
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    if-eqz v0, :cond_1

    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_1
    move-object v0, v8

    .line 190
    :goto_1
    if-eqz v0, :cond_2

    .line 191
    .line 192
    invoke-interface {v0}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    if-eqz v0, :cond_2

    .line 197
    .line 198
    const-string v2, "pageContext"

    .line 199
    .line 200
    invoke-static {v2, v0}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    :cond_2
    const/4 v0, 0x4

    .line 205
    const v2, 0x7f0a0a0e

    .line 206
    .line 207
    .line 208
    invoke-static {v1, v2, v8, v0}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 217
    .line 218
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    new-instance v0, Ljava/lang/Throwable;

    .line 226
    .line 227
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 231
    .line 232
    .line 233
    return-void

    .line 234
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    if-eqz v2, :cond_5

    .line 239
    .line 240
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    goto :goto_2

    .line 249
    :cond_5
    move-object v2, v8

    .line 250
    :goto_2
    if-nez v2, :cond_6

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_6
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    const/16 v7, 0x1e9

    .line 258
    .line 259
    if-ne v5, v7, :cond_9

    .line 260
    .line 261
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    const v2, 0x7f0a0813

    .line 266
    .line 267
    .line 268
    if-ne v1, v2, :cond_15

    .line 269
    .line 270
    if-eqz v6, :cond_7

    .line 271
    .line 272
    const-string v1, "KEY_CONTENT_ITEM"

    .line 273
    .line 274
    invoke-virtual {v6, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    goto :goto_3

    .line 279
    :cond_7
    move-object v1, v8

    .line 280
    :goto_3
    instance-of v2, v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 281
    .line 282
    if-eqz v2, :cond_8

    .line 283
    .line 284
    move-object v8, v1

    .line 285
    check-cast v8, Lcom/apple/android/music/model/CollectionItemView;

    .line 286
    .line 287
    :cond_8
    if-eqz v8, :cond_15

    .line 288
    .line 289
    const-string v1, "intent_destination_id"

    .line 290
    .line 291
    const v2, 0x7f0a071e

    .line 292
    .line 293
    .line 294
    invoke-static {v2, v1}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    const-string v5, "key_multiply_radio_upcoming_shows"

    .line 299
    .line 300
    invoke-virtual {v6, v5}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    invoke-virtual {v2, v5, v6}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 305
    .line 306
    .line 307
    const-string v5, "key_multiply_radio_station_id"

    .line 308
    .line 309
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    invoke-virtual {v2, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    const-string v5, "titleOfPage"

    .line 317
    .line 318
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v6

    .line 322
    invoke-virtual {v2, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    const v5, 0x7f0a02f3

    .line 326
    .line 327
    .line 328
    invoke-virtual {v2, v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    invoke-static {v3, v1, v2}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 333
    .line 334
    .line 335
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    const-string v2, "station"

    .line 340
    .line 341
    invoke-static {v2, v1}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 342
    .line 343
    .line 344
    move-result-object v15

    .line 345
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 346
    .line 347
    .line 348
    move-result-object v9

    .line 349
    sget-object v10, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 350
    .line 351
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 352
    .line 353
    invoke-virtual {v0, v4, v8}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 354
    .line 355
    .line 356
    move-result-object v14

    .line 357
    const-string v12, "fullSchedule"

    .line 358
    .line 359
    const/4 v13, 0x0

    .line 360
    invoke-static/range {v9 .. v15}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 361
    .line 362
    .line 363
    return-void

    .line 364
    :cond_9
    :goto_4
    const/16 v5, 0x18a

    .line 365
    .line 366
    if-nez v2, :cond_a

    .line 367
    .line 368
    goto :goto_5

    .line 369
    :cond_a
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 370
    .line 371
    .line 372
    move-result v7

    .line 373
    const/16 v9, 0x140

    .line 374
    .line 375
    if-eq v7, v9, :cond_f

    .line 376
    .line 377
    :goto_5
    if-nez v2, :cond_b

    .line 378
    .line 379
    goto :goto_6

    .line 380
    :cond_b
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 381
    .line 382
    .line 383
    move-result v7

    .line 384
    const/16 v9, 0x13d

    .line 385
    .line 386
    if-eq v7, v9, :cond_f

    .line 387
    .line 388
    :goto_6
    if-nez v2, :cond_c

    .line 389
    .line 390
    goto :goto_7

    .line 391
    :cond_c
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 392
    .line 393
    .line 394
    move-result v7

    .line 395
    if-eq v7, v5, :cond_f

    .line 396
    .line 397
    :goto_7
    if-nez v2, :cond_d

    .line 398
    .line 399
    goto :goto_8

    .line 400
    :cond_d
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 401
    .line 402
    .line 403
    move-result v7

    .line 404
    const/16 v9, 0x182

    .line 405
    .line 406
    if-ne v7, v9, :cond_e

    .line 407
    .line 408
    goto :goto_9

    .line 409
    :cond_e
    :goto_8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 414
    .line 415
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    new-instance v0, Ljava/lang/Throwable;

    .line 426
    .line 427
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 431
    .line 432
    .line 433
    return-void

    .line 434
    :cond_f
    :goto_9
    if-eqz v6, :cond_10

    .line 435
    .line 436
    invoke-virtual {v6, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v7

    .line 440
    goto :goto_a

    .line 441
    :cond_10
    move-object v7, v8

    .line 442
    :goto_a
    new-instance v9, Lcom/apple/android/music/common/actionsheet/J$a;

    .line 443
    .line 444
    invoke-direct {v9}, Lcom/apple/android/music/common/actionsheet/J$a;-><init>()V

    .line 445
    .line 446
    .line 447
    iput-object v7, v9, Lcom/apple/android/music/common/actionsheet/J$a;->g:Ljava/lang/String;

    .line 448
    .line 449
    invoke-virtual {v9}, Lcom/apple/android/music/common/actionsheet/J$a;->a()Lcom/apple/android/music/common/actionsheet/J;

    .line 450
    .line 451
    .line 452
    move-result-object v7

    .line 453
    move-object v9, v2

    .line 454
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 455
    .line 456
    .line 457
    move-result-object v2

    .line 458
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    if-nez v9, :cond_12

    .line 463
    .line 464
    :cond_11
    move-object v5, v7

    .line 465
    goto :goto_b

    .line 466
    :cond_12
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 467
    .line 468
    .line 469
    move-result v9

    .line 470
    if-ne v9, v5, :cond_11

    .line 471
    .line 472
    if-eqz v1, :cond_11

    .line 473
    .line 474
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 475
    .line 476
    .line 477
    move-result-object v9

    .line 478
    new-instance v0, Lcom/apple/android/music/common/t0$c;

    .line 479
    .line 480
    move-object v5, v7

    .line 481
    const/4 v7, 0x0

    .line 482
    move-object/from16 v1, p0

    .line 483
    .line 484
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/common/t0$c;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 485
    .line 486
    .line 487
    const/4 v1, 0x3

    .line 488
    invoke-static {v9, v8, v8, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 489
    .line 490
    .line 491
    return-void

    .line 492
    :goto_b
    invoke-virtual {v0, v2, v3, v4, v5}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 493
    .line 494
    .line 495
    return-void

    .line 496
    :cond_13
    :pswitch_1
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 497
    .line 498
    .line 499
    move-result v2

    .line 500
    const/4 v11, 0x1

    .line 501
    if-eq v2, v7, :cond_14

    .line 502
    .line 503
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 504
    .line 505
    .line 506
    move-result v2

    .line 507
    if-ne v2, v5, :cond_16

    .line 508
    .line 509
    :cond_14
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 510
    .line 511
    .line 512
    move-result-object v2

    .line 513
    if-eqz v2, :cond_16

    .line 514
    .line 515
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLightSocialProfile()Z

    .line 516
    .line 517
    .line 518
    move-result v2

    .line 519
    if-ne v2, v11, :cond_16

    .line 520
    .line 521
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 525
    .line 526
    .line 527
    move-result-object v0

    .line 528
    if-eqz v0, :cond_15

    .line 529
    .line 530
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLightSocialProfile()Z

    .line 531
    .line 532
    .line 533
    :cond_15
    return-void

    .line 534
    :cond_16
    if-nez v6, :cond_17

    .line 535
    .line 536
    new-instance v2, Landroid/os/Bundle;

    .line 537
    .line 538
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 539
    .line 540
    .line 541
    goto :goto_c

    .line 542
    :cond_17
    move-object v2, v6

    .line 543
    :goto_c
    invoke-virtual {v2, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v5

    .line 547
    if-eqz v5, :cond_18

    .line 548
    .line 549
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 550
    .line 551
    .line 552
    move-result v5

    .line 553
    if-nez v5, :cond_1a

    .line 554
    .line 555
    :cond_18
    iget-object v5, v0, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 556
    .line 557
    if-eqz v5, :cond_19

    .line 558
    .line 559
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v5

    .line 563
    goto :goto_d

    .line 564
    :cond_19
    move-object v5, v8

    .line 565
    :goto_d
    invoke-virtual {v2, v10, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    :cond_1a
    iget-object v5, v0, Lcom/apple/android/music/common/t0;->V:Ljava/lang/String;

    .line 569
    .line 570
    invoke-static {v1, v5, v8, v8}, Lcom/apple/android/music/common/t0;->x0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/LinkedHashMap;

    .line 571
    .line 572
    .line 573
    move-result-object v5

    .line 574
    iput-object v5, v0, Lcom/apple/android/music/common/t0;->U:Ljava/util/LinkedHashMap;

    .line 575
    .line 576
    invoke-static {v1}, LC9/G;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 577
    .line 578
    .line 579
    move-result v5

    .line 580
    if-eqz v5, :cond_1b

    .line 581
    .line 582
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v5

    .line 586
    if-nez v5, :cond_1c

    .line 587
    .line 588
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v5

    .line 592
    if-nez v5, :cond_1c

    .line 593
    .line 594
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v5

    .line 598
    goto :goto_e

    .line 599
    :cond_1b
    move-object v5, v8

    .line 600
    :cond_1c
    :goto_e
    instance-of v7, v1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 601
    .line 602
    if-eqz v7, :cond_1d

    .line 603
    .line 604
    move-object v7, v1

    .line 605
    check-cast v7, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 606
    .line 607
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 608
    .line 609
    .line 610
    move-result v7

    .line 611
    if-eqz v7, :cond_1d

    .line 612
    .line 613
    const-string v7, "launchMode"

    .line 614
    .line 615
    invoke-virtual {v2, v7, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 616
    .line 617
    .line 618
    :cond_1d
    if-eqz v5, :cond_20

    .line 619
    .line 620
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 621
    .line 622
    .line 623
    move-result v7

    .line 624
    if-nez v7, :cond_1e

    .line 625
    .line 626
    goto :goto_10

    .line 627
    :cond_1e
    move-object v7, v5

    .line 628
    new-instance v5, Lcom/apple/android/music/common/m0;

    .line 629
    .line 630
    invoke-direct {v5, v1, v0, v3, v4}, Lcom/apple/android/music/common/m0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Landroid/view/View;I)V

    .line 631
    .line 632
    .line 633
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    move-result-object v3

    .line 637
    if-eqz v3, :cond_1f

    .line 638
    .line 639
    goto :goto_f

    .line 640
    :cond_1f
    const/4 v11, 0x0

    .line 641
    :goto_f
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 642
    .line 643
    .line 644
    move-result v3

    .line 645
    move-object v4, v2

    .line 646
    move-object v1, v7

    .line 647
    move v2, v11

    .line 648
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/t0;->A0(Ljava/lang/String;ZILandroid/os/Bundle;Loi/l;)V

    .line 649
    .line 650
    .line 651
    return-void

    .line 652
    :cond_20
    :goto_10
    iget-object v5, v0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 653
    .line 654
    if-eqz v5, :cond_22

    .line 655
    .line 656
    invoke-interface {v5}, LZ6/f;->getItemCount()I

    .line 657
    .line 658
    .line 659
    move-result v5

    .line 660
    if-le v5, v4, :cond_22

    .line 661
    .line 662
    iget-object v5, v0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 663
    .line 664
    invoke-interface {v5, v4}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 665
    .line 666
    .line 667
    move-result-object v5

    .line 668
    if-eqz v5, :cond_21

    .line 669
    .line 670
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 671
    .line 672
    .line 673
    move-result-object v5

    .line 674
    goto :goto_11

    .line 675
    :cond_21
    move-object v5, v8

    .line 676
    :goto_11
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v7

    .line 680
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 681
    .line 682
    .line 683
    move-result v5

    .line 684
    if-eqz v5, :cond_22

    .line 685
    .line 686
    iget-object v2, v0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 687
    .line 688
    invoke-interface {v2, v4}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 689
    .line 690
    .line 691
    move-result-object v2

    .line 692
    goto :goto_12

    .line 693
    :cond_22
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    :goto_12
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 698
    .line 699
    .line 700
    move-result v1

    .line 701
    if-ne v1, v9, :cond_23

    .line 702
    .line 703
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 704
    .line 705
    .line 706
    move-result-object v1

    .line 707
    invoke-virtual {v0, v2, v3, v1}, Lcom/apple/android/music/common/r;->c0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;Ljava/lang/Integer;)V

    .line 708
    .line 709
    .line 710
    return-void

    .line 711
    :cond_23
    if-eqz v6, :cond_24

    .line 712
    .line 713
    invoke-virtual {v6, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v8

    .line 717
    :cond_24
    new-instance v1, Lcom/apple/android/music/common/actionsheet/J$a;

    .line 718
    .line 719
    invoke-direct {v1}, Lcom/apple/android/music/common/actionsheet/J$a;-><init>()V

    .line 720
    .line 721
    .line 722
    iput-object v8, v1, Lcom/apple/android/music/common/actionsheet/J$a;->g:Ljava/lang/String;

    .line 723
    .line 724
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/J$a;->a()Lcom/apple/android/music/common/actionsheet/J;

    .line 725
    .line 726
    .line 727
    move-result-object v1

    .line 728
    invoke-virtual {v0, v2, v3, v4, v1}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 729
    .line 730
    .line 731
    return-void

    .line 732
    nop

    .line 733
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    :pswitch_data_1
    .packed-switch 0x9
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    :pswitch_data_2
    .packed-switch 0xe
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public p0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/t0;->X:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/common/t0;->X:Z

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 10

    .line 1
    const-string v1, "item"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "view"

    .line 7
    .line 8
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-nez p4, :cond_0

    .line 12
    .line 13
    new-instance v1, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v1, p4

    .line 20
    :goto_0
    const-string v2, "KEY_RECOMMENDATION_ID"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const/4 v6, 0x0

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_3

    .line 34
    .line 35
    :cond_1
    iget-object v7, p0, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    if-eqz v7, :cond_2

    .line 38
    .line 39
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-object v7, v6

    .line 45
    :goto_1
    invoke-virtual {v1, v2, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    instance-of v2, v2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 53
    .line 54
    if-eqz v2, :cond_4

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes"

    .line 61
    .line 62
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 66
    .line 67
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getArtistId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    const-string v7, "KEY_ARTIST_ID"

    .line 72
    .line 73
    invoke-virtual {v1, v7, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_4
    invoke-static {p1}, LC9/G;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_6

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-nez v2, :cond_5

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    if-nez v2, :cond_5

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    :cond_5
    move-object v8, v2

    .line 99
    goto :goto_2

    .line 100
    :cond_6
    move-object v8, v6

    .line 101
    :goto_2
    if-eqz p4, :cond_7

    .line 102
    .line 103
    const-string v2, "ARGS_METRICS_TARGET_ID"

    .line 104
    .line 105
    invoke-virtual {p4, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    :cond_7
    new-instance v0, Lcom/apple/android/music/common/actionsheet/J$a;

    .line 110
    .line 111
    invoke-direct {v0}, Lcom/apple/android/music/common/actionsheet/J$a;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-object v6, v0, Lcom/apple/android/music/common/actionsheet/J$a;->f:Ljava/lang/String;

    .line 115
    .line 116
    const-string v2, "key_multiply_radio_upcoming_shows"

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/J$a;->h:Ljava/io/Serializable;

    .line 123
    .line 124
    const-string v2, "is_song_credits"

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    iput-boolean v2, v0, Lcom/apple/android/music/common/actionsheet/J$a;->i:Z

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/J$a;->a()Lcom/apple/android/music/common/actionsheet/J;

    .line 133
    .line 134
    .line 135
    move-result-object v7

    .line 136
    new-instance v2, Lcom/apple/android/music/common/l0;

    .line 137
    .line 138
    move-object v3, p0

    .line 139
    move-object v4, p1

    .line 140
    move-object v5, p2

    .line 141
    move v6, p3

    .line 142
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/common/l0;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 143
    .line 144
    .line 145
    if-eqz v8, :cond_8

    .line 146
    .line 147
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_9

    .line 152
    .line 153
    :cond_8
    move-object v6, v1

    .line 154
    goto :goto_4

    .line 155
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    const/4 v9, 0x1

    .line 160
    if-eqz v0, :cond_a

    .line 161
    .line 162
    move v4, v9

    .line 163
    goto :goto_3

    .line 164
    :cond_a
    const/4 v0, 0x0

    .line 165
    move v4, v0

    .line 166
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    move-object v6, v1

    .line 171
    move-object v7, v2

    .line 172
    move-object v3, v8

    .line 173
    move-object v2, p0

    .line 174
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/common/t0;->A0(Ljava/lang/String;ZILandroid/os/Bundle;Loi/l;)V

    .line 175
    .line 176
    .line 177
    return v9

    .line 178
    :goto_4
    invoke-virtual {v2, v6}, Lcom/apple/android/music/common/l0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Ljava/lang/Boolean;

    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    return v0
.end method

.method public final u(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xd

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/16 v1, 0x25

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object p1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 18
    .line 19
    invoke-virtual {p1, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p0}, Lvi/d;->i()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    new-instance p0, Ljava/lang/Throwable;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v1, 0x0

    .line 50
    :goto_0
    const-string v2, "KEY_RECOMMENDATION_ID"

    .line 51
    .line 52
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p3, p2, p1}, Lcom/apple/android/music/common/r;->y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final y0(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2, p3, p4, p5}, Lcom/apple/android/music/metrics/b;->g(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/t0;->U:Ljava/util/LinkedHashMap;

    .line 21
    .line 22
    if-eqz p1, :cond_3

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-eqz p3, :cond_2

    .line 33
    .line 34
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    move-object p4, p3

    .line 39
    check-cast p4, Ljava/util/Map;

    .line 40
    .line 41
    iget-object p5, p0, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 42
    .line 43
    if-eq p4, p5, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/4 p3, 0x0

    .line 47
    :goto_0
    check-cast p3, Ljava/util/Map;

    .line 48
    .line 49
    if-eqz p3, :cond_3

    .line 50
    .line 51
    invoke-interface {p3, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    return-object v0
.end method
