.class public final synthetic LAa/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LAa/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const-string v0, "entities"

    .line 2
    .line 3
    const-string v1, "KEY_ITEM_TARGET_TYPE_ORDINAL"

    .line 4
    .line 5
    const-string v2, "targetType"

    .line 6
    .line 7
    iget-object v3, p0, LAa/n;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget p0, p0, LAa/n;->a:I

    .line 10
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast p1, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    check-cast p2, Ljava/util/List;

    .line 20
    .line 21
    check-cast p3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 22
    .line 23
    const-string p0, "entitiesInShelf"

    .line 24
    .line 25
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, Landroid/os/Bundle;

    .line 32
    .line 33
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    invoke-virtual {p0, v1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    check-cast v3, Loi/q;

    .line 44
    .line 45
    invoke-interface {v3, p1, p2, p0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    check-cast p2, Ljava/util/List;

    .line 58
    .line 59
    check-cast p3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 60
    .line 61
    sget p1, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->e:I

    .line 62
    .line 63
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    new-instance p1, Landroid/os/Bundle;

    .line 70
    .line 71
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 75
    .line 76
    .line 77
    move-result p3

    .line 78
    invoke-virtual {p1, v1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    check-cast v3, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;

    .line 82
    .line 83
    invoke-virtual {v3, p0, p2, p1}, LYb/i;->onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V

    .line 84
    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_1
    check-cast p1, Ljava/lang/String;

    .line 90
    .line 91
    check-cast p2, Ljava/lang/String;

    .line 92
    .line 93
    check-cast p3, Ljava/lang/String;

    .line 94
    .line 95
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 96
    .line 97
    const-string p0, "title"

    .line 98
    .line 99
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-string p0, "url"

    .line 103
    .line 104
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    check-cast v3, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 108
    .line 109
    invoke-static {v3}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    new-instance p0, Lkotlin/Pair;

    .line 114
    .line 115
    const-string v0, "webpage_title"

    .line 116
    .line 117
    invoke-direct {p0, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance p1, Lkotlin/Pair;

    .line 121
    .line 122
    const-string v0, "webpage_url"

    .line 123
    .line 124
    invoke-direct {p1, v0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    new-instance p2, Lkotlin/Pair;

    .line 128
    .line 129
    const-string v0, "webpage_javascript"

    .line 130
    .line 131
    invoke-direct {p2, v0, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    filled-new-array {p0, p1, p2}, [Lkotlin/Pair;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    const/4 v7, 0x0

    .line 143
    const/4 v8, 0x0

    .line 144
    const v5, 0x7f0a0b6d

    .line 145
    .line 146
    .line 147
    const/16 v9, 0xc

    .line 148
    .line 149
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 150
    .line 151
    .line 152
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    .line 154
    return-object p0

    .line 155
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 156
    .line 157
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    check-cast p2, Ljava/util/List;

    .line 162
    .line 163
    check-cast p3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 164
    .line 165
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    new-instance p1, Landroid/os/Bundle;

    .line 172
    .line 173
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 177
    .line 178
    .line 179
    move-result p3

    .line 180
    invoke-virtual {p1, v1, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 181
    .line 182
    .line 183
    check-cast v3, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 184
    .line 185
    invoke-static {v3, p0, p2, p1}, Lcom/apple/android/music/room2/PathRoomFragment;->access$onLockupClicked(Lcom/apple/android/music/room2/PathRoomFragment;ILjava/util/List;Landroid/os/Bundle;)V

    .line 186
    .line 187
    .line 188
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    return-object p0

    .line 191
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
