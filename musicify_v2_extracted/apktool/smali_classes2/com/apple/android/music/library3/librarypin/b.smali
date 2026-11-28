.class public final synthetic Lcom/apple/android/music/library3/librarypin/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Landroid/content/Context;Loi/a;Lz0/t0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/library3/librarypin/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/b;->d:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/b;->b:Landroid/content/Context;

    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/b;->c:Loi/a;

    iput-object p4, p0, Lcom/apple/android/music/library3/librarypin/b;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/library3/librarypin/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/b;->c:Loi/a;

    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/b;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/b;->b:Landroid/content/Context;

    iput-object p4, p0, Lcom/apple/android/music/library3/librarypin/b;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/library3/librarypin/b;->e:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/library3/librarypin/b;->c:Loi/a;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/library3/librarypin/b;->d:Ljava/lang/Object;

    .line 7
    .line 8
    iget v4, p0, Lcom/apple/android/music/library3/librarypin/b;->a:I

    .line 9
    .line 10
    packed-switch v4, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v3, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 14
    .line 15
    invoke-virtual {v3}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->i1()Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->GridItemButton:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 22
    .line 23
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 24
    .line 25
    new-instance v0, Lkotlin/Pair;

    .line 26
    .line 27
    const-string v1, "title"

    .line 28
    .line 29
    const-string v3, "Done"

    .line 30
    .line 31
    invoke-direct {v0, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 39
    .line 40
    .line 41
    move-result-object v11

    .line 42
    const/4 v9, 0x0

    .line 43
    const/4 v10, 0x0

    .line 44
    iget-object v5, p0, Lcom/apple/android/music/library3/librarypin/b;->b:Landroid/content/Context;

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    check-cast v1, Lz0/t0;

    .line 55
    .line 56
    invoke-static {v1, v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->g1(Lz0/t0;Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->fetchUserProfile(Z)V

    .line 64
    .line 65
    .line 66
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_0
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    const-string v2, "mediaEntity"

    .line 73
    .line 74
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string v2, "context"

    .line 80
    .line 81
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/b;->b:Landroid/content/Context;

    .line 82
    .line 83
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    const/4 v4, 0x6

    .line 96
    check-cast v1, Lcom/apple/android/music/library/model/LibraryState;

    .line 97
    .line 98
    if-ne v3, v4, :cond_1

    .line 99
    .line 100
    invoke-static {v2, v0, p0, v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->h(Lcom/apple/android/music/model/CollectionItemView;ZLandroid/content/Context;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->c(Lcom/apple/android/music/library/model/LibraryState;)LF9/a;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sget v1, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 109
    .line 110
    const-string v1, "library / pins"

    .line 111
    .line 112
    const/4 v3, 0x0

    .line 113
    invoke-static {v2, v0, p0, v3, v1}, Lcom/apple/android/music/player/L0;->K(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
