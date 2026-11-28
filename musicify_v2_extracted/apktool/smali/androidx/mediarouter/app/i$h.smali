.class public final Landroidx/mediarouter/app/i$h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/i;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/mediarouter/app/i$h;->a:Landroidx/mediarouter/app/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p0, p0, Landroidx/mediarouter/app/i$h;->a:Landroidx/mediarouter/app/i;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    const v1, 0x1020019

    .line 9
    .line 10
    .line 11
    if-eq p1, v1, :cond_7

    .line 12
    .line 13
    const v2, 0x102001a

    .line 14
    .line 15
    .line 16
    if-ne p1, v2, :cond_0

    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    const v1, 0x7f0a07e2

    .line 21
    .line 22
    .line 23
    if-ne p1, v1, :cond_5

    .line 24
    .line 25
    iget-object p1, p0, Landroidx/mediarouter/app/i;->u0:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 26
    .line 27
    if-eqz p1, :cond_6

    .line 28
    .line 29
    iget-object v1, p0, Landroidx/mediarouter/app/i;->w0:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 30
    .line 31
    if-eqz v1, :cond_6

    .line 32
    .line 33
    iget v2, v1, Landroid/support/v4/media/session/PlaybackStateCompat;->a:I

    .line 34
    .line 35
    const/4 v3, 0x3

    .line 36
    const/4 v4, 0x0

    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move v0, v4

    .line 41
    :goto_0
    const-wide/16 v2, 0x0

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-wide v5, v1, Landroid/support/v4/media/session/PlaybackStateCompat;->e:J

    .line 46
    .line 47
    const-wide/16 v7, 0x202

    .line 48
    .line 49
    and-long/2addr v5, v7

    .line 50
    cmp-long v5, v5, v2

    .line 51
    .line 52
    if-eqz v5, :cond_2

    .line 53
    .line 54
    iget-object p1, p1, Landroid/support/v4/media/session/MediaControllerCompat;->a:Landroid/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21;

    .line 55
    .line 56
    iget-object p1, p1, Landroid/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21;->a:Landroid/media/session/MediaController;

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/media/session/MediaController;->getTransportControls()Landroid/media/session/MediaController$TransportControls;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Landroid/media/session/MediaController$TransportControls;->pause()V

    .line 63
    .line 64
    .line 65
    const v4, 0x7f14071d

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    if-eqz v0, :cond_3

    .line 70
    .line 71
    iget-wide v5, v1, Landroid/support/v4/media/session/PlaybackStateCompat;->e:J

    .line 72
    .line 73
    const-wide/16 v7, 0x1

    .line 74
    .line 75
    and-long/2addr v5, v7

    .line 76
    cmp-long v5, v5, v2

    .line 77
    .line 78
    if-eqz v5, :cond_3

    .line 79
    .line 80
    iget-object p1, p1, Landroid/support/v4/media/session/MediaControllerCompat;->a:Landroid/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21;

    .line 81
    .line 82
    iget-object p1, p1, Landroid/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21;->a:Landroid/media/session/MediaController;

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/media/session/MediaController;->getTransportControls()Landroid/media/session/MediaController$TransportControls;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Landroid/media/session/MediaController$TransportControls;->stop()V

    .line 89
    .line 90
    .line 91
    const v4, 0x7f14071f

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    if-nez v0, :cond_4

    .line 96
    .line 97
    iget-wide v0, v1, Landroid/support/v4/media/session/PlaybackStateCompat;->e:J

    .line 98
    .line 99
    const-wide/16 v5, 0x204

    .line 100
    .line 101
    and-long/2addr v0, v5

    .line 102
    cmp-long v0, v0, v2

    .line 103
    .line 104
    if-eqz v0, :cond_4

    .line 105
    .line 106
    iget-object p1, p1, Landroid/support/v4/media/session/MediaControllerCompat;->a:Landroid/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21;

    .line 107
    .line 108
    iget-object p1, p1, Landroid/support/v4/media/session/MediaControllerCompat$MediaControllerImplApi21;->a:Landroid/media/session/MediaController;

    .line 109
    .line 110
    invoke-virtual {p1}, Landroid/media/session/MediaController;->getTransportControls()Landroid/media/session/MediaController$TransportControls;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1}, Landroid/media/session/MediaController$TransportControls;->play()V

    .line 115
    .line 116
    .line 117
    const v4, 0x7f14071e

    .line 118
    .line 119
    .line 120
    :cond_4
    :goto_1
    iget-object p1, p0, Landroidx/mediarouter/app/i;->P0:Landroid/view/accessibility/AccessibilityManager;

    .line 121
    .line 122
    if-eqz p1, :cond_6

    .line 123
    .line 124
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_6

    .line 129
    .line 130
    if-eqz v4, :cond_6

    .line 131
    .line 132
    const/16 v0, 0x4000

    .line 133
    .line 134
    invoke-static {v0}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    iget-object v1, p0, Landroidx/mediarouter/app/i;->k:Landroid/content/Context;

    .line 139
    .line 140
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    const-class v1, Landroidx/mediarouter/app/i$h;

    .line 148
    .line 149
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    iget-object p0, p0, Landroidx/mediarouter/app/i;->k:Landroid/content/Context;

    .line 161
    .line 162
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-interface {v1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityManager;->sendAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_5
    const v0, 0x7f0a07e0

    .line 174
    .line 175
    .line 176
    if-ne p1, v0, :cond_6

    .line 177
    .line 178
    invoke-virtual {p0}, Lk/r;->dismiss()V

    .line 179
    .line 180
    .line 181
    :cond_6
    return-void

    .line 182
    :cond_7
    :goto_2
    iget-object v2, p0, Landroidx/mediarouter/app/i;->j:LN4/m$g;

    .line 183
    .line 184
    invoke-virtual {v2}, LN4/m$g;->g()Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    if-eqz v2, :cond_9

    .line 189
    .line 190
    if-ne p1, v1, :cond_8

    .line 191
    .line 192
    const/4 v0, 0x2

    .line 193
    :cond_8
    iget-object p1, p0, Landroidx/mediarouter/app/i;->g:LN4/m;

    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    invoke-static {v0}, LN4/m;->m(I)V

    .line 199
    .line 200
    .line 201
    :cond_9
    invoke-virtual {p0}, Lk/r;->dismiss()V

    .line 202
    .line 203
    .line 204
    return-void
.end method
