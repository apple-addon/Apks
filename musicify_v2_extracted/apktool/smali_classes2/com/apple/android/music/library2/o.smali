.class public final synthetic Lcom/apple/android/music/library2/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

.field public final synthetic b:Lcom/apple/android/music/library2/I;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Lcom/apple/android/music/library2/a;

.field public final synthetic f:LQ7/e;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/o;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library2/o;->b:Lcom/apple/android/music/library2/I;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library2/o;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library2/o;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library2/o;->e:Lcom/apple/android/music/library2/a;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/library2/o;->f:LQ7/e;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    sget v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library2/o;->a:Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->z1()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/library2/o;->b:Lcom/apple/android/music/library2/I;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-interface {v0, v1, v1}, Lcom/apple/android/music/library2/J;->T(ZZ)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, v2, Lcom/apple/android/music/library2/I;->a:Ljava/lang/String;

    .line 21
    .line 22
    :cond_0
    iget-object v1, v0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget-object v5, p0, Lcom/apple/android/music/library2/o;->e:Lcom/apple/android/music/library2/a;

    .line 27
    .line 28
    iget-object v6, p0, Lcom/apple/android/music/library2/o;->f:LQ7/e;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/apple/android/music/library2/o;->c:Ljava/util/List;

    .line 31
    .line 32
    iget-object v4, p0, Lcom/apple/android/music/library2/o;->d:Ljava/util/List;

    .line 33
    .line 34
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_3

    .line 42
    .line 43
    sget-object v1, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/library2/J$a;->b:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    const/4 v2, 0x1

    .line 55
    if-ne p0, v2, :cond_3

    .line 56
    .line 57
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_3

    .line 71
    .line 72
    instance-of p0, v0, Lcom/apple/android/music/library2/b;

    .line 73
    .line 74
    if-nez p0, :cond_3

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 77
    .line 78
    .line 79
    new-instance v5, Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string p0, "intent_key_library_downloaded_music"

    .line 85
    .line 86
    invoke-virtual {v5, p0, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const-string v2, "intent_key_library_detail_title"

    .line 104
    .line 105
    invoke-virtual {v5, v2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string p0, "intent_key_library_detail_pagetype_position"

    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-virtual {v5, p0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    const v4, 0x7f0a0071

    .line 122
    .line 123
    .line 124
    const/16 v8, 0xc

    .line 125
    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v7, 0x0

    .line 128
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 129
    .line 130
    .line 131
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method
