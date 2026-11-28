.class public final synthetic LXa/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LXa/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LXa/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LXa/a;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, LXa/a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LXa/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LXa/a;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Loi/a;

    .line 11
    .line 12
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 16
    .line 17
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 18
    .line 19
    const/4 v10, 0x0

    .line 20
    const/4 v11, 0x0

    .line 21
    move-object v2, v0

    .line 22
    check-cast v2, LN8/q;

    .line 23
    .line 24
    const-string v5, "LocationFilter"

    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v9, 0x0

    .line 30
    const/16 v12, 0x3f0

    .line 31
    .line 32
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 39
    .line 40
    check-cast v1, Lz0/t0;

    .line 41
    .line 42
    invoke-interface {v1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 46
    .line 47
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 48
    .line 49
    move-object v2, v0

    .line 50
    check-cast v2, LN8/q;

    .line 51
    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v11, 0x0

    .line 54
    const-string v5, "Close"

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v9, 0x0

    .line 60
    const/16 v12, 0x3f0

    .line 61
    .line 62
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_1
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 69
    .line 70
    check-cast v0, Lz0/t0;

    .line 71
    .line 72
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 77
    .line 78
    check-cast v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 79
    .line 80
    if-nez p0, :cond_0

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_0
    const/4 v0, 0x0

    .line 84
    const/4 v2, 0x0

    .line 85
    invoke-virtual {p0, v0, v2}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-nez p0, :cond_1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getShortUrl()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-nez v0, :cond_2

    .line 97
    .line 98
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    :cond_2
    if-eqz v0, :cond_4

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-nez v0, :cond_3

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    invoke-virtual {v1, p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->C1(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_4
    :goto_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    if-nez v0, :cond_5

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_5
    iget-object v2, v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->f:LJh/b;

    .line 123
    .line 124
    if-eqz v2, :cond_6

    .line 125
    .line 126
    invoke-static {v2}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 127
    .line 128
    .line 129
    :cond_6
    const/4 v2, 0x1

    .line 130
    invoke-static {v0, p0, v2}, LW7/c;->a(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)Lzh/g;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    new-instance v2, Lcom/apple/android/music/collection2/fragment/A;

    .line 135
    .line 136
    invoke-direct {v2, v1, p0}, Lcom/apple/android/music/collection2/fragment/A;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Lcom/apple/android/music/collection2/fragment/B;->a:Lcom/apple/android/music/collection2/fragment/B;

    .line 140
    .line 141
    invoke-virtual {v0, v2, p0}, Lzh/g;->a(LDh/e;LDh/e;)LJh/b;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    iput-object p0, v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->f:LJh/b;

    .line 146
    .line 147
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object p0

    .line 150
    :pswitch_2
    new-instance v2, LXa/b$a;

    .line 151
    .line 152
    move-object v4, v0

    .line 153
    check-cast v4, LXa/b;

    .line 154
    .line 155
    const-string v7, "lookupVisibleProfiles()V"

    .line 156
    .line 157
    const/4 v8, 0x0

    .line 158
    const/4 v3, 0x0

    .line 159
    const-class v5, LXa/b;

    .line 160
    .line 161
    const-string v6, "lookupVisibleProfiles"

    .line 162
    .line 163
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 164
    .line 165
    .line 166
    const-string p0, "owner"

    .line 167
    .line 168
    check-cast v1, Landroidx/lifecycle/C;

    .line 169
    .line 170
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    move-object v5, v2

    .line 174
    move-object v2, v1

    .line 175
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 176
    .line 177
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 178
    .line 179
    .line 180
    new-instance v0, Lcom/apple/android/music/utils/W0;

    .line 181
    .line 182
    const-wide/16 v3, 0x1f4

    .line 183
    .line 184
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/utils/W0;-><init>(Lkotlin/jvm/internal/F;Landroidx/lifecycle/C;JLoi/a;)V

    .line 185
    .line 186
    .line 187
    return-object v0

    .line 188
    nop

    .line 189
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
