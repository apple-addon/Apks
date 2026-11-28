.class public final Lcom/apple/android/music/common/fragment/y$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

.field public final synthetic b:Z

.field public final synthetic c:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/NavHostContainerFragment;ZLNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/y$a;->a:Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/common/fragment/y$a;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/fragment/y$a;->c:LNj/G;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Iterable;

    .line 4
    .line 5
    new-instance p2, Ljava/util/ArrayList;

    .line 6
    .line 7
    const/16 v0, 0xa

    .line 8
    .line 9
    invoke-static {p1, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, LO4/s;

    .line 32
    .line 33
    iget-object v2, v0, LO4/s;->b:LO4/G;

    .line 34
    .line 35
    iget-object v2, v2, LO4/G;->b:LR4/o;

    .line 36
    .line 37
    iget v2, v2, LR4/o;->e:I

    .line 38
    .line 39
    iget-object v0, v0, LO4/s;->h:LR4/c;

    .line 40
    .line 41
    invoke-virtual {v0}, LR4/c;->a()Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sget v3, Lda/a;->a:I

    .line 46
    .line 47
    const-string v3, "new"

    .line 48
    .line 49
    const-string v4, ""

    .line 50
    .line 51
    sparse-switch v2, :sswitch_data_0

    .line 52
    .line 53
    .line 54
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    goto/16 :goto_2

    .line 68
    .line 69
    :sswitch_0
    const-string v1, "search"

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :sswitch_1
    const-string v1, "radio"

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :sswitch_2
    move-object v1, v3

    .line 76
    goto :goto_2

    .line 77
    :sswitch_3
    const-string v1, "library"

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :sswitch_4
    const-string v1, "home"

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :sswitch_5
    const-string v1, "credits_detail"

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :sswitch_6
    const-string v1, "Replay"

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :sswitch_7
    const/4 v2, -0x1

    .line 90
    if-eqz v0, :cond_0

    .line 91
    .line 92
    const-string v3, "intent_key_library_detail_pagetype_position"

    .line 93
    .line 94
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    goto :goto_1

    .line 103
    :cond_0
    move-object v0, v1

    .line 104
    :goto_1
    if-eqz v0, :cond_1

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-eq v3, v2, :cond_1

    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibrarySections;->getPlayActivityFeatureName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    goto :goto_2

    .line 125
    :sswitch_8
    move-object v1, v4

    .line 126
    goto :goto_2

    .line 127
    :sswitch_9
    const-string v1, "apple_curator"

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :sswitch_a
    const-string v1, "concert_detail"

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :sswitch_b
    const-string v1, "artist_detail"

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :sswitch_c
    const-string v1, "top_charts"

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :sswitch_d
    const-string v1, "profile"

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :sswitch_e
    const-string v1, "playlist_detail"

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :sswitch_f
    const-string v1, "multi_room"

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :sswitch_10
    const-string v1, "room"

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :sswitch_11
    const-string v1, "album_detail"

    .line 152
    .line 153
    :cond_1
    :goto_2
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    goto/16 :goto_0

    .line 157
    .line 158
    :cond_2
    sget p1, Lda/a;->a:I

    .line 159
    .line 160
    new-instance v2, Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    :cond_3
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    if-eqz p2, :cond_5

    .line 174
    .line 175
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    check-cast p2, Ljava/lang/String;

    .line 180
    .line 181
    if-eqz p2, :cond_3

    .line 182
    .line 183
    invoke-static {p2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_4

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_4
    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_5
    const/4 v5, 0x0

    .line 195
    const/4 v6, 0x0

    .line 196
    const-string v3, " / "

    .line 197
    .line 198
    const/4 v4, 0x0

    .line 199
    const/16 v7, 0x3e

    .line 200
    .line 201
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    iget-object p2, p0, Lcom/apple/android/music/common/fragment/y$a;->a:Lcom/apple/android/music/common/fragment/NavHostContainerFragment;

    .line 206
    .line 207
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    instance-of v0, p2, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 212
    .line 213
    if-eqz v0, :cond_6

    .line 214
    .line 215
    check-cast p2, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_6
    move-object p2, v1

    .line 219
    :goto_4
    if-eqz p2, :cond_7

    .line 220
    .line 221
    iput-object p1, p2, Lcom/apple/android/music/common/activity/TopNavigationActivity;->W0:Ljava/lang/String;

    .line 222
    .line 223
    :cond_7
    iget-boolean p1, p0, Lcom/apple/android/music/common/fragment/y$a;->b:Z

    .line 224
    .line 225
    if-eqz p1, :cond_8

    .line 226
    .line 227
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/y$a;->c:LNj/G;

    .line 228
    .line 229
    const-string p1, "cancelling after receiving first value"

    .line 230
    .line 231
    invoke-static {p0, p1, v1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 232
    .line 233
    .line 234
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 235
    .line 236
    return-object p0

    .line 237
    :sswitch_data_0
    .sparse-switch
        0x7f0a0058 -> :sswitch_11
        0x7f0a0059 -> :sswitch_11
        0x7f0a0064 -> :sswitch_10
        0x7f0a006c -> :sswitch_2
        0x7f0a006d -> :sswitch_10
        0x7f0a0073 -> :sswitch_10
        0x7f0a007e -> :sswitch_f
        0x7f0a0083 -> :sswitch_10
        0x7f0a0084 -> :sswitch_10
        0x7f0a0085 -> :sswitch_e
        0x7f0a0089 -> :sswitch_10
        0x7f0a0096 -> :sswitch_d
        0x7f0a0097 -> :sswitch_8
        0x7f0a009b -> :sswitch_c
        0x7f0a009c -> :sswitch_10
        0x7f0a0108 -> :sswitch_b
        0x7f0a0299 -> :sswitch_a
        0x7f0a029a -> :sswitch_8
        0x7f0a02cc -> :sswitch_9
        0x7f0a0666 -> :sswitch_8
        0x7f0a066c -> :sswitch_8
        0x7f0a06c8 -> :sswitch_7
        0x7f0a06d6 -> :sswitch_8
        0x7f0a083a -> :sswitch_8
        0x7f0a0926 -> :sswitch_8
        0x7f0a0930 -> :sswitch_8
        0x7f0a0940 -> :sswitch_6
        0x7f0a0942 -> :sswitch_6
        0x7f0a0947 -> :sswitch_8
        0x7f0a0982 -> :sswitch_8
        0x7f0a0a07 -> :sswitch_8
        0x7f0a0a08 -> :sswitch_8
        0x7f0a0a0b -> :sswitch_8
        0x7f0a0a0d -> :sswitch_8
        0x7f0a0a0e -> :sswitch_8
        0x7f0a0a0f -> :sswitch_8
        0x7f0a0a10 -> :sswitch_8
        0x7f0a0a11 -> :sswitch_8
        0x7f0a0a12 -> :sswitch_8
        0x7f0a0a14 -> :sswitch_5
        0x7f0a0b02 -> :sswitch_4
        0x7f0a0b03 -> :sswitch_3
        0x7f0a0b04 -> :sswitch_2
        0x7f0a0b05 -> :sswitch_1
        0x7f0a0b06 -> :sswitch_0
    .end sparse-switch
.end method
