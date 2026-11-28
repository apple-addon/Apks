.class public final Lcom/apple/android/music/library/fragments/z;
.super Lh9/c;
.source "MusicApp"


# instance fields
.field public final synthetic d0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/library/fragments/z;->d0:I

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lh9/c;-><init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final C0(Lcom/apple/android/music/model/CollectionItemView;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "intent_destination_id"

    .line 2
    .line 3
    const v1, 0x7f0a06c8

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "intent_key_library_detail_title"

    .line 14
    .line 15
    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "intent_key_show_albums"

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    const-string v0, "intent_key_show_albums_for_type"

    .line 25
    .line 26
    iget v1, p0, Lcom/apple/android/music/library/fragments/z;->d0:I

    .line 27
    .line 28
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    instance-of v0, p1, Lcom/apple/android/music/model/TvSeason;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    move-object v0, p1

    .line 36
    check-cast v0, Lcom/apple/android/music/model/TvSeason;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, "intent_key_library_see_more_title"

    .line 43
    .line 44
    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/model/Composer;

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    const-string v0, "intent_key_filter_by_composer"

    .line 52
    .line 53
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 54
    .line 55
    .line 56
    move-result-wide v1

    .line 57
    invoke-virtual {p2, v0, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/r;->C(Landroid/os/Bundle;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    const/16 v0, 0x21

    .line 72
    .line 73
    const-string v1, "intent_key_library_detail_pagetype_position"

    .line 74
    .line 75
    if-eq p0, v0, :cond_4

    .line 76
    .line 77
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    const/16 p1, 0x1a

    .line 82
    .line 83
    if-ne p0, p1, :cond_3

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    invoke-virtual {p2, v1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_4
    :goto_0
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    invoke-virtual {p2, v1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v2, p1

    .line 4
    move-object v5, p2

    .line 5
    move-object v1, p3

    .line 6
    move-object v3, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lh9/c;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance p1, LM9/s$a;

    .line 12
    .line 13
    iget-object p0, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-virtual {v0, v3, p0}, Lcom/apple/android/music/library/fragments/z;->C0(Lcom/apple/android/music/model/CollectionItemView;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p1, p0}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public final F(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v2, p1

    .line 4
    move-object v5, p2

    .line 5
    move-object v1, p3

    .line 6
    move-object v3, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lh9/c;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance p1, LM9/s$a;

    .line 12
    .line 13
    iget-object p0, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-virtual {v0, v3, p0}, Lcom/apple/android/music/library/fragments/z;->C0(Lcom/apple/android/music/model/CollectionItemView;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p1, p0}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method
