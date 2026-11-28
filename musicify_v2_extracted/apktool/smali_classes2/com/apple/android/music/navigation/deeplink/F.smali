.class public final Lcom/apple/android/music/navigation/deeplink/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Landroid/widget/PopupWindow;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/navigation/deeplink/F;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/navigation/deeplink/F;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/navigation/deeplink/F;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/navigation/deeplink/F;->a:I

    iput-object p1, p0, Lcom/apple/android/music/navigation/deeplink/F;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/navigation/deeplink/F;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/navigation/deeplink/F;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/navigation/deeplink/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/navigation/deeplink/F;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LEi/b;

    .line 11
    .line 12
    check-cast v1, Lde/f;

    .line 13
    .line 14
    check-cast v0, LEi/b;

    .line 15
    .line 16
    const-string p0, "second"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v0, p1}, Lde/f;->G0(LEi/b;LEi/b;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_0
    check-cast p1, Landroid/view/View;

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 30
    .line 31
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getTranslationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 48
    .line 49
    xor-int/lit8 p0, p0, 0x1

    .line 50
    .line 51
    invoke-static {p0}, Lja/i0;->n(Z)V

    .line 52
    .line 53
    .line 54
    check-cast v1, Landroid/widget/PopupWindow;

    .line 55
    .line 56
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lja/i0;->f()Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_0

    .line 64
    .line 65
    invoke-static {}, Lja/i0;->l()V

    .line 66
    .line 67
    .line 68
    :cond_0
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 69
    .line 70
    iget-object p0, p0, Lq8/X4;->n0:Lq8/T0;

    .line 71
    .line 72
    iget-object p0, p0, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->performClick()Z

    .line 75
    .line 76
    .line 77
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/player/i1;->x()Ljava/util/TreeSet;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0}, Ljava/util/TreeSet;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_1

    .line 88
    .line 89
    iget-object p1, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->X0:Lcom/apple/android/music/player/fragment/K;

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-virtual {p0}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, Ljava/lang/Integer;

    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 112
    .line 113
    .line 114
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0

    .line 117
    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    .line 118
    .line 119
    check-cast v1, Landroidx/lifecycle/H;

    .line 120
    .line 121
    check-cast v0, Lcom/apple/android/music/navigation/deeplink/SongAlbumResolver$queryParentAlbum$2$observer$1;

    .line 122
    .line 123
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 124
    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
