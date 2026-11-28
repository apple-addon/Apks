.class public final synthetic LZ/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LZ/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LZ/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LZ/k;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LZ/k;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Ljava/lang/String;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolderImpl$createAndInitWebView$1$1;->d(Ljava/lang/String;Lcom/apple/android/svgroupactivities/impl/webview/WebViewHolder$Listener;)Lkotlin/Unit;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 18
    .line 19
    check-cast p1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 20
    .line 21
    invoke-static {v0, p1}, Lcom/apple/android/music/storeapi/stores/CookieStore;->c(Lcom/apple/android/music/storeapi/model/Cookie;Lcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 31
    .line 32
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    check-cast v0, Lcom/apple/android/music/common/MainActivity;

    .line 39
    .line 40
    if-eqz p0, :cond_0

    .line 41
    .line 42
    sget-object p0, LQb/a;->a:LQb/a;

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-static {}, LQb/a;->j()Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-nez p0, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->finish()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivityViewModel;->onConsumptionOnlyResolved()V

    .line 62
    .line 63
    .line 64
    :goto_0
    const/4 p0, 0x0

    .line 65
    return-object p0

    .line 66
    :pswitch_2
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 67
    .line 68
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 69
    .line 70
    invoke-static {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->e(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/medialibrary/results/l;)Landroidx/lifecycle/H;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :pswitch_3
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 76
    .line 77
    check-cast p1, Lkotlin/Pair;

    .line 78
    .line 79
    invoke-static {v0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->s1(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/Pair;)Lkotlin/Unit;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :pswitch_4
    check-cast p1, Ldk/a;

    .line 85
    .line 86
    const-string p0, "$this$buildSerialDescriptor"

    .line 87
    .line 88
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    check-cast v0, Lbk/g;

    .line 92
    .line 93
    iget-object p0, v0, Lbk/g;->e:Ljava/util/LinkedHashMap;

    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_1

    .line 108
    .line 109
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Ljava/util/Map$Entry;

    .line 114
    .line 115
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Ljava/lang/String;

    .line 120
    .line 121
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Lbk/c;

    .line 126
    .line 127
    invoke-interface {v0}, Lbk/j;->getDescriptor()Ldk/e;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const/16 v2, 0xc

    .line 132
    .line 133
    invoke-static {p1, v1, v0, v2}, Ldk/a;->b(Ldk/a;Ljava/lang/String;Ldk/e;I)V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0

    .line 140
    :pswitch_5
    check-cast p1, Ljava/lang/String;

    .line 141
    .line 142
    const-string p0, "it"

    .line 143
    .line 144
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;->f:I

    .line 148
    .line 149
    check-cast v0, Lz0/t0;

    .line 150
    .line 151
    invoke-interface {v0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_6
    check-cast v0, Landroidx/lifecycle/MediatorLiveData;

    .line 158
    .line 159
    invoke-static {v0, p1}, Landroidx/lifecycle/Transformations$switchMap$2;->a(Landroidx/lifecycle/MediatorLiveData;Ljava/lang/Object;)Lkotlin/Unit;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    return-object p0

    .line 164
    :pswitch_7
    check-cast p1, LP0/p;

    .line 165
    .line 166
    invoke-interface {p1}, LP0/p;->b()Ljava/lang/Boolean;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    if-eqz p0, :cond_3

    .line 171
    .line 172
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 173
    .line 174
    .line 175
    move-result p0

    .line 176
    if-eqz p0, :cond_2

    .line 177
    .line 178
    sget-object p0, Ly1/a;->On:Ly1/a;

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_2
    sget-object p0, Ly1/a;->Off:Ly1/a;

    .line 182
    .line 183
    :goto_2
    check-cast v0, Lw1/L;

    .line 184
    .line 185
    invoke-static {v0, p0}, Lw1/H;->q(Lw1/L;Ly1/a;)V

    .line 186
    .line 187
    .line 188
    const/4 p0, 0x1

    .line 189
    goto :goto_3

    .line 190
    :cond_3
    const/4 p0, 0x0

    .line 191
    :goto_3
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    return-object p0

    .line 196
    nop

    .line 197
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
