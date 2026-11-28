.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/O0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O0;->d:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O0;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/O0;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, LU/E;

    .line 14
    .line 15
    const-string p0, "$this$LazyRow"

    .line 16
    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v3, Lcom/apple/android/music/replayinapp/r$c;

    .line 21
    .line 22
    iget-object p0, v3, Lcom/apple/android/music/replayinapp/r$c;->a:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    new-instance v5, Lcom/apple/android/music/replayinapp/p$d;

    .line 29
    .line 30
    invoke-direct {v5, p0}, Lcom/apple/android/music/replayinapp/p$d;-><init>(Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    new-instance v6, Lcom/apple/android/music/replayinapp/p$e;

    .line 34
    .line 35
    check-cast v2, Lwa/B0;

    .line 36
    .line 37
    check-cast v1, Loi/l;

    .line 38
    .line 39
    invoke-direct {v6, p0, v2, v1, v3}, Lcom/apple/android/music/replayinapp/p$e;-><init>(Ljava/util/List;Lwa/B0;Loi/l;Lcom/apple/android/music/replayinapp/r$c;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, LH0/h;

    .line 43
    .line 44
    const v1, 0x799532c4

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-direct {p0, v1, v6, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, v4, v0, v5, p0}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 60
    .line 61
    const-string p0, "entity"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const/4 p0, 0x0

    .line 67
    check-cast v3, LT0/o;

    .line 68
    .line 69
    invoke-interface {v3, p0}, LT0/o;->x(Z)V

    .line 70
    .line 71
    .line 72
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;

    .line 73
    .line 74
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->getItemPreviewed()Lz0/t0;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    invoke-virtual {v2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->playPreviewForEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 85
    .line 86
    .line 87
    if-ne p0, p1, :cond_0

    .line 88
    .line 89
    sget-object p0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PAUSE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 90
    .line 91
    :goto_0
    move-object v4, p0

    .line 92
    goto :goto_1

    .line 93
    :cond_0
    sget-object p0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PREVIEW:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :goto_1
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    move-object v2, v1

    .line 103
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    invoke-static {p1, v3, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->z1(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    const-string v5, ""

    .line 113
    .line 114
    const/4 v8, 0x0

    .line 115
    const/16 v9, 0x168

    .line 116
    .line 117
    invoke-static/range {v2 .. v9}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 118
    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
