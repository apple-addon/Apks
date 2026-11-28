.class public LGa/e;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# instance fields
.field public final T:Z

.field public final U:Ljava/util/BitSet;

.field public final V:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;Z)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/util/BitSet;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, v1}, Ljava/util/BitSet;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LGa/e;->U:Ljava/util/BitSet;

    .line 16
    .line 17
    iput-boolean p2, p0, LGa/e;->T:Z

    .line 18
    .line 19
    iput-object p1, p0, LGa/e;->V:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    if-eqz p1, :cond_5

    .line 4
    .line 5
    iget-object p1, p0, LGa/e;->U:Ljava/util/BitSet;

    .line 6
    .line 7
    const/16 v0, 0x23

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1, p4}, Ljava/util/BitSet;->get(I)Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-nez p2, :cond_5

    .line 17
    .line 18
    invoke-virtual {p1, p4}, Ljava/util/BitSet;->set(I)V

    .line 19
    .line 20
    .line 21
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 22
    .line 23
    if-eqz p3, :cond_5

    .line 24
    .line 25
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-ne p1, v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 36
    .line 37
    invoke-static {p3}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 p2, -0x1

    .line 42
    invoke-interface {p0, p1, v1, p2}, LJ9/a;->E(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-virtual {p1, p4}, Ljava/util/BitSet;->get(I)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_3

    .line 51
    .line 52
    invoke-virtual {p1, p4}, Ljava/util/BitSet;->clear(I)V

    .line 53
    .line 54
    .line 55
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 56
    .line 57
    if-eqz p3, :cond_5

    .line 58
    .line 59
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-ne p1, v0, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 70
    .line 71
    invoke-static {p3}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-interface {p0, p1, v1}, LJ9/a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    invoke-virtual {p1, p4}, Ljava/util/BitSet;->clear(I)V

    .line 80
    .line 81
    .line 82
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 83
    .line 84
    if-eqz p3, :cond_5

    .line 85
    .line 86
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-ne p1, v0, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 97
    .line 98
    invoke-static {p3}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-interface {p0, p1, v1}, LJ9/a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    :goto_0
    return-void
.end method

.method public final i0(LZ6/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 2
    .line 3
    return-void
.end method

.method public final l0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final m(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, p1}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, LGa/e;->U:Ljava/util/BitSet;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/util/BitSet;->get(I)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public final m0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LGa/e;->T:Z

    .line 2
    .line 3
    return p0
.end method

.method public final n0(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x6

    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/r;->n0(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0

    .line 40
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 41
    return p0
.end method

.method public final w0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 9

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, Lgc/d;->i(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 41
    .line 42
    const-string v1, "addTo"

    .line 43
    .line 44
    const-string v2, "Library"

    .line 45
    .line 46
    invoke-static {v1, v2}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 51
    .line 52
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADD:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 53
    .line 54
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const/4 v7, 0x0

    .line 59
    const-string v8, "swipeMenu"

    .line 60
    .line 61
    const/4 v4, 0x0

    .line 62
    const/4 v5, 0x0

    .line 63
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {p1, p0}, LF9/o;->a(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final x0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    if-nez v4, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const-string p0, ""

    .line 65
    .line 66
    :goto_0
    const-string p1, "titleOfPage"

    .line 67
    .line 68
    invoke-static {p1, p0}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    sget-object p0, Lcom/apple/android/music/navigation/deeplink/e;->a:Lcom/apple/android/music/navigation/deeplink/e;

    .line 77
    .line 78
    const-string p0, "uri"

    .line 79
    .line 80
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v4}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    new-instance v2, Lcom/apple/android/music/navigation/deeplink/g;

    .line 88
    .line 89
    const/4 v7, 0x0

    .line 90
    const/4 v5, 0x0

    .line 91
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/navigation/deeplink/g;-><init>(Landroid/net/Uri;Landroidx/fragment/app/t;ZLandroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 92
    .line 93
    .line 94
    const/4 p1, 0x3

    .line 95
    const/4 v0, 0x0

    .line 96
    invoke-static {p0, v0, v0, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 97
    .line 98
    .line 99
    :cond_3
    :goto_1
    return-void
.end method

.method public final y0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILGa/f;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    move/from16 v1, p3

    .line 8
    .line 9
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/16 v4, 0x8

    .line 14
    .line 15
    const/16 v6, 0x1b

    .line 16
    .line 17
    const/16 v7, 0x2a

    .line 18
    .line 19
    const/16 v8, 0x21

    .line 20
    .line 21
    const/16 v9, 0x1e

    .line 22
    .line 23
    const/16 v10, 0xe

    .line 24
    .line 25
    const/16 v11, 0xc

    .line 26
    .line 27
    const/16 v12, 0xb

    .line 28
    .line 29
    if-eq v2, v4, :cond_1

    .line 30
    .line 31
    const/16 v4, 0x9

    .line 32
    .line 33
    if-eq v2, v4, :cond_0

    .line 34
    .line 35
    if-eq v2, v12, :cond_1

    .line 36
    .line 37
    if-eq v2, v11, :cond_1

    .line 38
    .line 39
    if-eq v2, v10, :cond_0

    .line 40
    .line 41
    if-eq v2, v9, :cond_1

    .line 42
    .line 43
    if-eq v2, v8, :cond_1

    .line 44
    .line 45
    const/16 v4, 0x25

    .line 46
    .line 47
    if-eq v2, v4, :cond_1

    .line 48
    .line 49
    if-eq v2, v7, :cond_0

    .line 50
    .line 51
    const/16 v4, 0x2d

    .line 52
    .line 53
    if-eq v2, v4, :cond_1

    .line 54
    .line 55
    const/16 v4, 0x1a

    .line 56
    .line 57
    if-eq v2, v4, :cond_1

    .line 58
    .line 59
    if-eq v2, v6, :cond_1

    .line 60
    .line 61
    packed-switch v2, :pswitch_data_0

    .line 62
    .line 63
    .line 64
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 65
    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    :pswitch_0
    sget-object v2, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->play:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    :pswitch_1
    sget-object v2, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->select:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 73
    .line 74
    :goto_0
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    iget-object v14, v0, LGa/e;->V:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 79
    .line 80
    const/4 v15, 0x1

    .line 81
    const/4 v13, 0x0

    .line 82
    if-eq v4, v15, :cond_10

    .line 83
    .line 84
    const/4 v15, 0x2

    .line 85
    if-eq v4, v15, :cond_10

    .line 86
    .line 87
    const/4 v15, 0x6

    .line 88
    if-eq v4, v15, :cond_d

    .line 89
    .line 90
    iget-boolean v15, v0, LGa/e;->T:Z

    .line 91
    .line 92
    if-eq v4, v6, :cond_b

    .line 93
    .line 94
    if-eq v4, v9, :cond_b

    .line 95
    .line 96
    if-eq v4, v8, :cond_9

    .line 97
    .line 98
    if-eq v4, v12, :cond_8

    .line 99
    .line 100
    if-eq v4, v11, :cond_8

    .line 101
    .line 102
    if-eq v4, v10, :cond_10

    .line 103
    .line 104
    const/16 v6, 0xf

    .line 105
    .line 106
    if-eq v4, v6, :cond_5

    .line 107
    .line 108
    const/16 v2, 0x12

    .line 109
    .line 110
    if-eq v4, v2, :cond_11

    .line 111
    .line 112
    const/16 v2, 0x13

    .line 113
    .line 114
    if-eq v4, v2, :cond_11

    .line 115
    .line 116
    const/16 v2, 0x16

    .line 117
    .line 118
    if-eq v4, v2, :cond_3

    .line 119
    .line 120
    const/16 v2, 0x17

    .line 121
    .line 122
    if-eq v4, v2, :cond_2

    .line 123
    .line 124
    const/16 v2, 0x29

    .line 125
    .line 126
    if-eq v4, v2, :cond_11

    .line 127
    .line 128
    if-eq v4, v7, :cond_10

    .line 129
    .line 130
    const/4 v2, 0x0

    .line 131
    invoke-virtual {v0, v3, v5, v1, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 132
    .line 133
    .line 134
    goto/16 :goto_4

    .line 135
    .line 136
    :cond_2
    sget-object v2, Lja/i0;->a:Lja/i0;

    .line 137
    .line 138
    invoke-static {}, Lja/i0;->h()Lja/E0;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 143
    .line 144
    sget-object v6, Lja/i0;->f:LO2/e$a;

    .line 145
    .line 146
    invoke-virtual {v2, v6, v4}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1, v5, v3}, Lcom/apple/android/music/common/r;->n(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 150
    .line 151
    .line 152
    goto/16 :goto_4

    .line 153
    .line 154
    :cond_3
    instance-of v0, v5, Landroid/widget/LinearLayout;

    .line 155
    .line 156
    if-eqz v0, :cond_4

    .line 157
    .line 158
    sget-object v2, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->recent:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_4
    sget-object v2, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->hint:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 162
    .line 163
    instance-of v0, v14, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 164
    .line 165
    if-eqz v0, :cond_5

    .line 166
    .line 167
    move-object v0, v14

    .line 168
    check-cast v0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 169
    .line 170
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    :cond_5
    :goto_1
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-ne v0, v6, :cond_6

    .line 178
    .line 179
    sget-object v2, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->trending:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 180
    .line 181
    :cond_6
    instance-of v0, v3, Lcom/apple/android/music/model/SearchHint;

    .line 182
    .line 183
    if-eqz v0, :cond_7

    .line 184
    .line 185
    new-instance v0, Landroid/os/Bundle;

    .line 186
    .line 187
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-static {v5, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->e(Landroid/view/View;Landroid/os/Bundle;)V

    .line 191
    .line 192
    .line 193
    const v1, 0x7f0a0947

    .line 194
    .line 195
    .line 196
    invoke-static {v5, v1, v0}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_7
    if-eqz v2, :cond_11

    .line 201
    .line 202
    sget-object v0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 203
    .line 204
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    goto/16 :goto_4

    .line 208
    .line 209
    :cond_8
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    const/4 v4, 0x0

    .line 214
    const v2, 0x7f0a02cc

    .line 215
    .line 216
    .line 217
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v5, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 222
    .line 223
    .line 224
    goto/16 :goto_4

    .line 225
    .line 226
    :cond_9
    if-eqz v15, :cond_a

    .line 227
    .line 228
    instance-of v2, v3, Lcom/apple/android/music/model/BaseShow;

    .line 229
    .line 230
    if-eqz v2, :cond_a

    .line 231
    .line 232
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-virtual {v0, v3, v1, v13, v5}, Lcom/apple/android/music/common/r;->g0(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;ZLandroid/view/View;)V

    .line 237
    .line 238
    .line 239
    goto/16 :goto_4

    .line 240
    .line 241
    :cond_a
    const/4 v2, 0x0

    .line 242
    invoke-virtual {v0, v3, v5, v1, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 243
    .line 244
    .line 245
    goto/16 :goto_4

    .line 246
    .line 247
    :cond_b
    iget-object v2, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 248
    .line 249
    if-nez v2, :cond_11

    .line 250
    .line 251
    if-eqz v15, :cond_c

    .line 252
    .line 253
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    new-array v1, v13, [Landroid/util/Pair;

    .line 258
    .line 259
    invoke-static {v3, v0, v1}, Lcom/apple/android/music/player/L0;->u(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;[Landroid/util/Pair;)V

    .line 260
    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_c
    const/4 v2, 0x0

    .line 264
    invoke-virtual {v0, v3, v5, v1, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_d
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    move-object v2, v3

    .line 273
    check-cast v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 274
    .line 275
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->isStrictLibraryInstance()Z

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    if-eqz v2, :cond_e

    .line 280
    .line 281
    move-object/from16 v2, p4

    .line 282
    .line 283
    iget-boolean v2, v2, LGa/f;->a:Z

    .line 284
    .line 285
    if-eqz v2, :cond_e

    .line 286
    .line 287
    const/4 v4, 0x0

    .line 288
    const v2, 0x7f0a06c8

    .line 289
    .line 290
    .line 291
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    iget-object v2, v0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 300
    .line 301
    const-string v3, "intent_key_library_detail_title"

    .line 302
    .line 303
    invoke-virtual {v2, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    const-string v1, "intent_key_show_albums"

    .line 307
    .line 308
    const/4 v3, 0x1

    .line 309
    invoke-virtual {v2, v1, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 310
    .line 311
    .line 312
    const-string v1, "intent_key_show_albums_for_type"

    .line 313
    .line 314
    invoke-virtual {v2, v1, v15}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 315
    .line 316
    .line 317
    move-object/from16 v5, p2

    .line 318
    .line 319
    goto :goto_3

    .line 320
    :cond_e
    iget-object v2, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 321
    .line 322
    if-eqz v2, :cond_f

    .line 323
    .line 324
    invoke-static/range {p2 .. p2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->d(Landroid/view/View;)Z

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    if-eqz v2, :cond_f

    .line 329
    .line 330
    const v2, 0x7f0a040f

    .line 331
    .line 332
    .line 333
    goto :goto_2

    .line 334
    :cond_f
    const v2, 0x7f0a0108

    .line 335
    .line 336
    .line 337
    :goto_2
    const/4 v4, 0x0

    .line 338
    move-object/from16 v3, p1

    .line 339
    .line 340
    move-object/from16 v5, p2

    .line 341
    .line 342
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    :goto_3
    invoke-static {v5, v0}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 347
    .line 348
    .line 349
    goto :goto_4

    .line 350
    :cond_10
    iget-object v1, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 351
    .line 352
    if-nez v1, :cond_11

    .line 353
    .line 354
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    new-array v1, v13, [Landroid/util/Pair;

    .line 359
    .line 360
    invoke-static {v3, v0, v1}, Lcom/apple/android/music/player/L0;->u(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;[Landroid/util/Pair;)V

    .line 361
    .line 362
    .line 363
    :cond_11
    :goto_4
    invoke-virtual {v14}, Lcom/apple/android/music/common/BaseActivityFragment;->dismissKeyboard()V

    .line 364
    .line 365
    .line 366
    return-void

    .line 367
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    new-instance v0, LGa/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LGa/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LGa/f;

    .line 7
    .line 8
    iget-boolean v0, v0, LGa/f$a;->a:Z

    .line 9
    .line 10
    invoke-direct {v1, v0}, LGa/f;-><init>(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p3, p2, p1, v1}, LGa/e;->y0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILGa/f;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
