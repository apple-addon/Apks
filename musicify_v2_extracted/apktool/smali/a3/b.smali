.class public final synthetic La3/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, La3/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, La3/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, La3/b;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, La3/b;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, La3/b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, La3/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, La3/b;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, La3/b;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/lang/String;

    .line 13
    .line 14
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 15
    .line 16
    check-cast v2, Lz0/t0;

    .line 17
    .line 18
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/String;

    .line 23
    .line 24
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 25
    .line 26
    check-cast v0, Lz0/t0;

    .line 27
    .line 28
    invoke-static {v1, p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->w1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;Ljava/lang/String;Ljava/lang/String;Lz0/t0;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast p1, Lc3/b$a;

    .line 35
    .line 36
    sget p0, Landroidx/glance/appwidget/action/ActionCallbackBroadcastReceiver;->a:I

    .line 37
    .line 38
    invoke-static {}, Lc3/b$f;->x()Lc3/b$f$a;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 43
    .line 44
    .line 45
    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 46
    .line 47
    check-cast v3, Lc3/b$f;

    .line 48
    .line 49
    check-cast v1, Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v3, v1}, Lc3/b$f;->r(Lc3/b$f;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast v0, LZ2/i;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 60
    .line 61
    check-cast v1, Lc3/b$f;

    .line 62
    .line 63
    iget v0, v0, LZ2/i;->a:I

    .line 64
    .line 65
    invoke-static {v1, v0}, Lc3/b$f;->s(Lc3/b$f;I)V

    .line 66
    .line 67
    .line 68
    check-cast v2, LY2/f;

    .line 69
    .line 70
    iget-object v0, v2, LY2/f;->a:Ljava/util/LinkedHashMap;

    .line 71
    .line 72
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    new-instance v1, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_0

    .line 98
    .line 99
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Ljava/util/Map$Entry;

    .line 104
    .line 105
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    check-cast v3, LY2/c$a;

    .line 110
    .line 111
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iget-object v3, v3, LY2/c$a;->a:Ljava/lang/String;

    .line 116
    .line 117
    new-instance v4, Lkotlin/Pair;

    .line 118
    .line 119
    invoke-direct {v4, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_0
    const/4 v0, 0x0

    .line 127
    new-array v2, v0, [Lkotlin/Pair;

    .line 128
    .line 129
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, [Lkotlin/Pair;

    .line 134
    .line 135
    array-length v2, v1

    .line 136
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, [Lkotlin/Pair;

    .line 141
    .line 142
    invoke-static {v1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    new-instance v2, Lkotlin/Pair;

    .line 147
    .line 148
    const-string v3, "ActionCallbackBroadcastReceiver:parameters"

    .line 149
    .line 150
    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    filled-new-array {v2}, [Lkotlin/Pair;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-static {v1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->writeToParcel(Landroid/os/Parcel;I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v2}, Landroid/os/Parcel;->marshall()[B

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {v2}, Landroid/os/Parcel;->recycle()V

    .line 173
    .line 174
    .line 175
    sget-object v2, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/i$f;

    .line 176
    .line 177
    array-length v2, v1

    .line 178
    invoke-static {v1, v0, v2}, Landroidx/glance/appwidget/protobuf/i;->f([BII)Landroidx/glance/appwidget/protobuf/i$f;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 183
    .line 184
    .line 185
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 186
    .line 187
    check-cast v1, Lc3/b$f;

    .line 188
    .line 189
    invoke-static {v1, v0}, Lc3/b$f;->t(Lc3/b$f;Landroidx/glance/appwidget/protobuf/i$f;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/x$a;->c()Landroidx/glance/appwidget/protobuf/x;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    check-cast p0, Lc3/b$f;

    .line 197
    .line 198
    invoke-virtual {p1}, Landroidx/glance/appwidget/protobuf/x$a;->f()V

    .line 199
    .line 200
    .line 201
    iget-object p1, p1, Landroidx/glance/appwidget/protobuf/x$a;->b:Landroidx/glance/appwidget/protobuf/x;

    .line 202
    .line 203
    check-cast p1, Lc3/b;

    .line 204
    .line 205
    invoke-static {p1, p0}, Lc3/b;->v(Lc3/b;Lc3/b$f;)V

    .line 206
    .line 207
    .line 208
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0

    .line 211
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
