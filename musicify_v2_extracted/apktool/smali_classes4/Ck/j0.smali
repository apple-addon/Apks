.class public final synthetic LCk/j0;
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
    iput p2, p0, LCk/j0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/j0;->b:Ljava/lang/Object;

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
    .locals 6

    .line 1
    iget v0, p0, LCk/j0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lq0/N;

    .line 7
    .line 8
    new-instance v0, Lq0/M;

    .line 9
    .line 10
    iget-object p0, p0, LCk/j0;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Loi/l;

    .line 13
    .line 14
    invoke-direct {v0, p1, p0}, Lq0/M;-><init>(Lq0/N;Loi/l;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :pswitch_0
    check-cast p1, Li1/x;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-static {p1, v0}, LOc/c;->m(Li1/x;Z)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    iget-object p0, p0, LCk/j0;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lb0/m1;

    .line 28
    .line 29
    invoke-interface {p0, v0, v1}, Lb0/m1;->e(J)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Li1/x;->a()V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iget-object p0, p0, LCk/j0;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Ll0/b1;

    .line 47
    .line 48
    iget-boolean v0, p0, Ll0/b1;->W:Z

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    const/4 v2, 0x1

    .line 52
    if-eqz p1, :cond_0

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Ll0/b1;->y2(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {p0}, Ll0/b1;->u2()V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Ll0/b1;->Q:Ll0/m1;

    .line 64
    .line 65
    iget-object v0, p1, Ll0/m1;->a:Lk0/e;

    .line 66
    .line 67
    iget-object v1, p1, Ll0/m1;->b:Lb0/b1;

    .line 68
    .line 69
    sget-object v3, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 70
    .line 71
    iget-object v4, v0, Lk0/e;->b:Lk0/a;

    .line 72
    .line 73
    invoke-virtual {v4}, Lk0/a;->a()Ll0/n;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Ll0/n;->b()V

    .line 78
    .line 79
    .line 80
    iget-object v4, v0, Lk0/e;->b:Lk0/a;

    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    invoke-virtual {v4, v5}, Lk0/a;->e(Lz1/W;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v4}, Ll0/m1;->l(Lk0/a;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v0, v1, v2, v3}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, Ll0/b1;->Q:Ll0/m1;

    .line 93
    .line 94
    invoke-virtual {p1}, Ll0/m1;->a()V

    .line 95
    .line 96
    .line 97
    :cond_1
    :goto_0
    new-instance p1, LI/Q;

    .line 98
    .line 99
    const/16 v0, 0xb

    .line 100
    .line 101
    invoke-direct {p1, p0, v0}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0, p1}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_2
    iget-object p0, p0, LCk/j0;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 113
    .line 114
    check-cast p1, Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebViewKt;->c(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Ljava/lang/String;)Ljava/io/ByteArrayInputStream;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    new-instance v0, Landroid/os/Bundle;

    .line 124
    .line 125
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 126
    .line 127
    .line 128
    const-string v1, "intent_destination_id"

    .line 129
    .line 130
    const v2, 0x7f0a026a

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 134
    .line 135
    .line 136
    const-string v1, "mediaentity_item_collaborator"

    .line 137
    .line 138
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 139
    .line 140
    .line 141
    iget-object p0, p0, LCk/j0;->b:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 144
    .line 145
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    const-string v1, "collection_item_view"

    .line 154
    .line 155
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 156
    .line 157
    .line 158
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;

    .line 159
    .line 160
    invoke-direct {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorDetailsFragment;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    const-string v0, "collaboratorDetail"

    .line 171
    .line 172
    invoke-virtual {p1, p0, v0}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0

    .line 178
    :pswitch_4
    check-cast p1, LV0/M;

    .line 179
    .line 180
    const-string v0, "$this$graphicsLayer"

    .line 181
    .line 182
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    iget-object p0, p0, LCk/j0;->b:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast p0, LCk/r0;

    .line 188
    .line 189
    invoke-virtual {p0}, LCk/K;->e()J

    .line 190
    .line 191
    .line 192
    move-result-wide v0

    .line 193
    const/16 p0, 0x20

    .line 194
    .line 195
    shr-long/2addr v0, p0

    .line 196
    long-to-int p0, v0

    .line 197
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 198
    .line 199
    .line 200
    move-result p0

    .line 201
    invoke-interface {p1, p0}, LV0/M;->L1(F)V

    .line 202
    .line 203
    .line 204
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object p0

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
