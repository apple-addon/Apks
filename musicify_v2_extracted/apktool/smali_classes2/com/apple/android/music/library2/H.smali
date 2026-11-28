.class public final Lcom/apple/android/music/library2/H;
.super LA5/b;
.source "MusicApp"


# instance fields
.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation
.end field

.field public final m:Landroidx/lifecycle/d0;

.field public final n:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Ljava/util/List;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, LA5/b;-><init>(Landroidx/fragment/app/o;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 5
    .line 6
    sget-object p2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 7
    .line 8
    const-class v0, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/apple/android/music/common/actionsheet/lyrics/i;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/common/actionsheet/lyrics/i;-><init>(Landroidx/fragment/app/o;I)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lcom/apple/android/music/common/actionsheet/lyrics/j;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    invoke-direct {v2, p1, v3}, Lcom/apple/android/music/common/actionsheet/lyrics/j;-><init>(Landroidx/fragment/app/o;I)V

    .line 24
    .line 25
    .line 26
    new-instance v3, Lcom/apple/android/music/library2/E;

    .line 27
    .line 28
    invoke-direct {v3, p1}, Lcom/apple/android/music/library2/E;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/library2/H;->m:Landroidx/lifecycle/d0;

    .line 36
    .line 37
    const-class v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 38
    .line 39
    invoke-virtual {p2, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    new-instance v0, Lcom/apple/android/music/library2/F;

    .line 44
    .line 45
    invoke-direct {v0, p1}, Lcom/apple/android/music/library2/F;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Lcom/apple/android/music/common/o0;

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/common/o0;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    new-instance v2, Lcom/apple/android/music/library2/G;

    .line 55
    .line 56
    invoke-direct {v2, p1}, Lcom/apple/android/music/library2/G;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p1, p2, v0, v1, v2}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, Lcom/apple/android/music/library2/H;->n:Landroidx/lifecycle/d0;

    .line 64
    .line 65
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final e(I)J
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    int-to-long p0, p0

    .line 18
    return-wide p0
.end method

.method public final x(J)Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 2
    .line 3
    check-cast p0, Ljava/lang/Iterable;

    .line 4
    .line 5
    instance-of v0, p0, Ljava/util/Collection;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    check-cast v0, Ljava/util/Collection;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    int-to-long v0, v0

    .line 44
    cmp-long v0, v0, p1

    .line 45
    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 51
    return p0
.end method

.method public final y(I)Landroidx/fragment/app/o;
    .locals 6

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/library2/H;->m:Landroidx/lifecycle/d0;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 19
    .line 20
    const-string v3, "intent_key_library_add_music"

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    if-eq v1, v2, :cond_0

    .line 24
    .line 25
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v0, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    :cond_1
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 33
    .line 34
    const-string v5, "intent_key_library_downloaded_music"

    .line 35
    .line 36
    if-eq v1, v2, :cond_3

    .line 37
    .line 38
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 39
    .line 40
    if-ne v1, v2, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/4 v1, 0x0

    .line 44
    invoke-virtual {v0, v5, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    :goto_0
    invoke-virtual {v0, v5, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/library2/H;->n:Landroidx/lifecycle/d0;

    .line 52
    .line 53
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 58
    .line 59
    const/16 v2, 0x20

    .line 60
    .line 61
    const-class v5, LJ9/a;

    .line 62
    .line 63
    invoke-virtual {v1, v2, v5}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, LJ9/a;

    .line 68
    .line 69
    if-eqz v1, :cond_4

    .line 70
    .line 71
    invoke-virtual {v0, v3, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v1}, LJ9/a;->numOfItems()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    const-string v2, "intent_key_playlist_track_count"

    .line 79
    .line 80
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 81
    .line 82
    .line 83
    :cond_4
    const-string v1, "num"

    .line 84
    .line 85
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 89
    .line 90
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 97
    .line 98
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 105
    .line 106
    if-ne p1, p0, :cond_5

    .line 107
    .line 108
    new-instance p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 109
    .line 110
    invoke-direct {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 114
    .line 115
    .line 116
    return-object p0

    .line 117
    :cond_5
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->PINS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 118
    .line 119
    if-ne p1, p0, :cond_6

    .line 120
    .line 121
    new-instance p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 122
    .line 123
    invoke-direct {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 127
    .line 128
    .line 129
    return-object p0

    .line 130
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 135
    .line 136
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    const-string v1, "getString(...)"

    .line 149
    .line 150
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 154
    .line 155
    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    const-string v1, "toUpperCase(...)"

    .line 160
    .line 161
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    const-string v1, "intent_key_library_detail_title"

    .line 165
    .line 166
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    const-string p1, "intent_key_library_detail_pagetype_position"

    .line 170
    .line 171
    invoke-virtual {v0, p1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 172
    .line 173
    .line 174
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 175
    .line 176
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-ne p0, p1, :cond_7

    .line 181
    .line 182
    new-instance p0, Lcom/apple/android/music/library/fragments/Y;

    .line 183
    .line 184
    invoke-direct {p0}, Lcom/apple/android/music/library/fragments/Y;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 188
    .line 189
    .line 190
    return-object p0

    .line 191
    :cond_7
    new-instance p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 192
    .line 193
    invoke-direct {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 197
    .line 198
    .line 199
    return-object p0
.end method
