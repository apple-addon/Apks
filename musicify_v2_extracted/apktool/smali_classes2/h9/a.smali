.class public final Lh9/a;
.super Lh9/c;
.source "MusicApp"


# virtual methods
.method public final F(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "view"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v1, p0

    .line 18
    move v3, p1

    .line 19
    move-object v6, p2

    .line 20
    move-object v2, p3

    .line 21
    move-object v4, p4

    .line 22
    invoke-virtual/range {v1 .. v6}, Lh9/c;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance p1, LM9/s$a;

    .line 27
    .line 28
    iget-object p0, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 29
    .line 30
    const-string p2, "getFragmentBundle(...)"

    .line 31
    .line 32
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string p2, "intent_destination_id"

    .line 36
    .line 37
    const p3, 0x7f0a06c8

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    const-string p3, "intent_key_library_detail_title"

    .line 48
    .line 49
    invoke-virtual {p0, p3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    if-nez p2, :cond_0

    .line 57
    .line 58
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    :cond_0
    const-string p3, "artwork_url"

    .line 63
    .line 64
    invoke-virtual {p0, p3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string p2, "intent_key_show_albums_for_type"

    .line 68
    .line 69
    const/4 p3, 0x6

    .line 70
    invoke-virtual {p0, p2, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 71
    .line 72
    .line 73
    const-string p2, "intent_key_show_albums"

    .line 74
    .line 75
    const/4 p3, 0x1

    .line 76
    invoke-virtual {p0, p2, p3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p1, p0}, LM9/s$a;-><init>(Landroid/os/Bundle;)V

    .line 80
    .line 81
    .line 82
    return-object p1
.end method
