.class public final Lcom/apple/android/music/library/fragments/b0;
.super Lh9/c;
.source "MusicApp"


# instance fields
.field public final synthetic d0:Ljava/lang/String;

.field public final synthetic e0:Lcom/apple/android/music/library/fragments/Y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/Y;Landroid/content/Context;Lf9/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/b0;->e0:Lcom/apple/android/music/library/fragments/Y;

    .line 2
    .line 3
    iput-object p4, p0, Lcom/apple/android/music/library/fragments/b0;->d0:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p2, p3, p1, p1}, Lh9/c;-><init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final F(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    const v2, 0x7f0a06c8

    .line 3
    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-object v5, p2

    .line 7
    move-object v1, p3

    .line 8
    move-object v3, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lh9/c;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object p1, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 14
    .line 15
    const-string p2, "intent_key_library_detail_title"

    .line 16
    .line 17
    iget-object p3, v0, Lcom/apple/android/music/library/fragments/b0;->d0:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p2, "intent_key_show_albums"

    .line 23
    .line 24
    const/4 p3, 0x1

    .line 25
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string p2, "intent_key_library_see_more_title"

    .line 29
    .line 30
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p2, v0, Lcom/apple/android/music/library/fragments/b0;->e0:Lcom/apple/android/music/library/fragments/Y;

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    const-string p3, "intent_key_library_downloaded_music"

    .line 44
    .line 45
    invoke-virtual {p1, p3, p2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    sget-object p2, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 49
    .line 50
    invoke-virtual {p2}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    const-string p3, "intent_key_library_detail_pagetype_position"

    .line 55
    .line 56
    invoke-virtual {p1, p3, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    return-object p0
.end method
