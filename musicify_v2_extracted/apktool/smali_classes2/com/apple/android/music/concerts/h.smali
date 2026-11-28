.class public final synthetic Lcom/apple/android/music/concerts/h;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;

    .line 11
    .line 12
    sget v0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->g:I

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 18
    .line 19
    const-string v1, "requireContext(...)"

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-static {p1, v3, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    instance-of v0, p1, Lcom/apple/android/music/model/RadioStation;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    move-object v3, p1

    .line 34
    check-cast v3, Lcom/apple/android/music/model/RadioStation;

    .line 35
    .line 36
    :cond_0
    if-eqz v3, :cond_3

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->e:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v3, p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    invoke-static {p0, v3, p1}, Lcom/apple/android/music/player/L0;->G(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-static {p1, v3, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    instance-of v0, p1, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    move-object v3, p1

    .line 64
    check-cast v3, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 65
    .line 66
    :cond_2
    if-eqz v3, :cond_3

    .line 67
    .line 68
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->e:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v3, p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sget-object p1, LF9/a;->h:LF9/a;

    .line 74
    .line 75
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p1, p0, v3}, Lcom/apple/android/music/player/L0;->q(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
