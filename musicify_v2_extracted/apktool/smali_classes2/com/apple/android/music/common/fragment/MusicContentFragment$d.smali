.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/x$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/fragment/MusicContentFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/MusicContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$d;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/B;",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x6

    .line 3
    const-string v2, "mediaController"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "args"

    .line 9
    .line 10
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p2, LJ4/r4;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$d;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    const v4, 0x4459f3f3

    .line 23
    .line 24
    .line 25
    if-eq v2, v4, :cond_a

    .line 26
    .line 27
    const v4, 0x53de3675

    .line 28
    .line 29
    .line 30
    if-eq v2, v4, :cond_4

    .line 31
    .line 32
    const p3, 0x5bae19e1

    .line 33
    .line 34
    .line 35
    if-eq v2, p3, :cond_0

    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :cond_0
    const-string p3, "com.apple.android.music.playback.event.EVENT_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 40
    .line 41
    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-nez p2, :cond_1

    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    instance-of p3, p2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 54
    .line 55
    if-eqz p3, :cond_2

    .line 56
    .line 57
    move-object v3, p2

    .line 58
    check-cast v3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 59
    .line 60
    :cond_2
    if-eqz v3, :cond_3

    .line 61
    .line 62
    new-instance p0, LC2/a;

    .line 63
    .line 64
    invoke-direct {p0, p1, v1}, LC2/a;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, p0}, Lcom/apple/android/music/common/activity/BaseActivity;->H0(LDh/e;)V

    .line 68
    .line 69
    .line 70
    goto/16 :goto_0

    .line 71
    .line 72
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    goto/16 :goto_0

    .line 80
    .line 81
    :cond_4
    const-string p1, "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"

    .line 82
    .line 83
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_5

    .line 88
    .line 89
    goto/16 :goto_0

    .line 90
    .line 91
    :cond_5
    const-string p1, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_TYPE"

    .line 92
    .line 93
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    const-string p2, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_CONTAINER_TYPE"

    .line 98
    .line 99
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result p2

    .line 103
    const-string v2, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE"

    .line 104
    .line 105
    invoke-virtual {p3, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    const/4 v4, 0x2

    .line 110
    if-ne v2, v4, :cond_e

    .line 111
    .line 112
    if-eq p2, v1, :cond_e

    .line 113
    .line 114
    const-string v1, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_ITEM_TYPE"

    .line 115
    .line 116
    invoke-virtual {p3, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result p3

    .line 120
    invoke-static {p2, p3}, Lcom/apple/android/music/playback/queue/UtilsKt;->convertTypesForQueueItemsAdded(II)I

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    const/4 p3, 0x3

    .line 125
    const-string v1, "binding"

    .line 126
    .line 127
    if-eq p1, p3, :cond_8

    .line 128
    .line 129
    const/16 p3, 0xa

    .line 130
    .line 131
    if-eq p1, p3, :cond_6

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 135
    .line 136
    if-eqz p1, :cond_7

    .line 137
    .line 138
    sget-object p3, LW7/d$c;->ADDED_TO_QUEUE:LW7/d$c;

    .line 139
    .line 140
    new-instance v1, LGf/m;

    .line 141
    .line 142
    invoke-direct {v1, p0, v0}, LGf/m;-><init>(Ljava/lang/Object;I)V

    .line 143
    .line 144
    .line 145
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 146
    .line 147
    invoke-static {p0, p2, p3, v1}, LW7/d;->e(Landroid/view/View;ILW7/d$c;Landroid/view/View$OnClickListener;)V

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw v3

    .line 155
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->a:Lq8/Q4;

    .line 156
    .line 157
    if-eqz p1, :cond_9

    .line 158
    .line 159
    sget-object p3, LW7/d$c;->PLAY_NEXT:LW7/d$c;

    .line 160
    .line 161
    new-instance v1, LD9/b;

    .line 162
    .line 163
    invoke-direct {v1, p0, v0}, LD9/b;-><init>(Ljava/lang/Object;I)V

    .line 164
    .line 165
    .line 166
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 167
    .line 168
    invoke-static {p0, p2, p3, v1}, LW7/d;->e(Landroid/view/View;ILW7/d$c;Landroid/view/View$OnClickListener;)V

    .line 169
    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_9
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw v3

    .line 176
    :cond_a
    const-string p1, "com.apple.android.music.playback.event.EVENT_QUEUE_REPLACE_EXCEPTION"

    .line 177
    .line 178
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-nez p1, :cond_b

    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_b
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    instance-of p2, p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 190
    .line 191
    if-eqz p2, :cond_c

    .line 192
    .line 193
    move-object v3, p1

    .line 194
    check-cast v3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 195
    .line 196
    :cond_c
    if-eqz v3, :cond_d

    .line 197
    .line 198
    const-string p0, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 199
    .line 200
    const-class p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 201
    .line 202
    invoke-static {p3, p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->j(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    check-cast p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 207
    .line 208
    if-eqz p0, :cond_e

    .line 209
    .line 210
    const-string p1, "com.apple.android.music.playback.event.EXTRA_QUEUE_REPLACE_REMAINING_COUNT"

    .line 211
    .line 212
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    new-instance p2, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;

    .line 217
    .line 218
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 219
    .line 220
    .line 221
    invoke-static {v3, p2}, Lcom/apple/android/music/player/L0;->S(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;)Lcom/apple/android/music/commerce/fragments/b;

    .line 222
    .line 223
    .line 224
    goto :goto_0

    .line 225
    :cond_d
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    :cond_e
    :goto_0
    const/4 p0, 0x0

    .line 233
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    return-object p0
.end method

.method public final l(LJ4/B;)V
    .locals 0

    .line 1
    const-string p0, "controller"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 7
    .line 8
    invoke-virtual {p1, p0}, LJ4/B;->m(Lz3/F$c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final u(LJ4/B;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "extras"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$d;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    instance-of v0, p2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    check-cast p2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p2, 0x0

    .line 37
    :goto_0
    if-eqz p2, :cond_1

    .line 38
    .line 39
    new-instance v0, LAa/f;

    .line 40
    .line 41
    const/4 v1, 0x6

    .line 42
    invoke-direct {v0, p0, v1}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->M0(Loi/a;Z)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method
