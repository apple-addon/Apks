.class public final Lcom/apple/android/music/common/activity/PlayerActivity$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/x$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/activity/PlayerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$k;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 3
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
    const-string v0, "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"

    .line 2
    .line 3
    iget-object p2, p2, LJ4/r4;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$k;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    const-string p1, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_TYPE"

    .line 14
    .line 15
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const-string p2, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_CONTAINER_TYPE"

    .line 20
    .line 21
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    const-string v0, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE"

    .line 26
    .line 27
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v2, 0x2

    .line 32
    if-ne v0, v2, :cond_5

    .line 33
    .line 34
    const/4 v0, 0x6

    .line 35
    if-eq p2, v0, :cond_5

    .line 36
    .line 37
    const-string v0, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_ITEM_TYPE"

    .line 38
    .line 39
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    invoke-static {p2, p3}, Lcom/apple/android/music/playback/queue/UtilsKt;->convertTypesForQueueItemsAdded(II)I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    const/4 p3, 0x3

    .line 48
    if-eq p1, p3, :cond_1

    .line 49
    .line 50
    const/16 p3, 0xa

    .line 51
    .line 52
    if-eq p1, p3, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    sget-object p3, LW7/d$c;->ADDED_TO_QUEUE:LW7/d$c;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/common/activity/PlayerActivity$k$a;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$k$a;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity$k;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1, p2, p3, v0}, LW7/d;->e(Landroid/view/View;ILW7/d$c;Landroid/view/View$OnClickListener;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    sget-object p3, LW7/d$c;->PLAY_NEXT:LW7/d$c;

    .line 75
    .line 76
    new-instance v0, Lcom/apple/android/music/common/activity/PlayerActivity$k$b;

    .line 77
    .line 78
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/PlayerActivity$k$b;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity$k;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p1, p2, p3, v0}, LW7/d;->e(Landroid/view/View;ILW7/d$c;Landroid/view/View$OnClickListener;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    const-string p0, "com.apple.android.music.playback.event.EVENT_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 86
    .line 87
    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-eqz p0, :cond_3

    .line 92
    .line 93
    sget-object p0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 94
    .line 95
    new-instance p0, LG8/p;

    .line 96
    .line 97
    const/4 p2, 0x4

    .line 98
    invoke-direct {p0, p1, p2}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/activity/BaseActivity;->H0(LDh/e;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    const-string p0, "com.apple.android.music.playback.event.EVENT_QUEUE_REPLACE_EXCEPTION"

    .line 106
    .line 107
    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    if-eqz p0, :cond_5

    .line 112
    .line 113
    const-string p0, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 114
    .line 115
    invoke-virtual {p3, p0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    check-cast p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 120
    .line 121
    const-string p1, "com.apple.android.music.playback.event.EXTRA_QUEUE_REPLACE_REMAINING_COUNT"

    .line 122
    .line 123
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-eqz p0, :cond_5

    .line 128
    .line 129
    iget-object p2, v1, Lcom/apple/android/music/common/activity/PlayerActivity;->j1:Lcom/apple/android/music/commerce/fragments/b;

    .line 130
    .line 131
    iget-object p3, v1, Lcom/apple/android/music/common/activity/PlayerActivity;->k1:Lcom/apple/android/music/common/activity/PlayerActivity$d;

    .line 132
    .line 133
    if-eqz p2, :cond_4

    .line 134
    .line 135
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {p2, p3}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 140
    .line 141
    .line 142
    iget-object p2, v1, Lcom/apple/android/music/common/activity/PlayerActivity;->j1:Lcom/apple/android/music/commerce/fragments/b;

    .line 143
    .line 144
    invoke-virtual {p2}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V

    .line 145
    .line 146
    .line 147
    :cond_4
    new-instance p2, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;

    .line 148
    .line 149
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 150
    .line 151
    .line 152
    invoke-static {v1, p2}, Lcom/apple/android/music/player/L0;->S(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;)Lcom/apple/android/music/commerce/fragments/b;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    iput-object p0, v1, Lcom/apple/android/music/common/activity/PlayerActivity;->j1:Lcom/apple/android/music/commerce/fragments/b;

    .line 157
    .line 158
    if-eqz p0, :cond_5

    .line 159
    .line 160
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p0, p3}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 165
    .line 166
    .line 167
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 168
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    return-object p0
.end method

.method public final u(LJ4/B;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 2
    .line 3
    const-string p1, "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    new-instance p2, LN5/T;

    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    invoke-direct {p2, p0, v0}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$k;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 22
    .line 23
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->M0(Loi/a;Z)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
