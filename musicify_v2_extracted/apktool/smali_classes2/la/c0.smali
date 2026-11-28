.class public final synthetic Lla/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles2/ArtistFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles2/ArtistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/c0;->a:Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 8
    .line 9
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    check-cast p4, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    sget v0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 18
    .line 19
    const-string v0, "entity"

    .line 20
    .line 21
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lla/c0;->a:Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->isAddMusicMode()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p2, 0x0

    .line 48
    :goto_0
    invoke-static {p2, p1}, Lcom/apple/android/music/profiles2/ArtistFragment;->w1(Ljava/lang/String;I)Ljava/util/Map;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    iput-object p1, p2, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 57
    .line 58
    new-instance p1, Landroid/os/Bundle;

    .line 59
    .line 60
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getRecommendationId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    const-string v0, "KEY_RECOMMENDATION_ID"

    .line 72
    .line 73
    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->v1()Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p2, p3, p0, p4, p1}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 85
    .line 86
    .line 87
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0
.end method
