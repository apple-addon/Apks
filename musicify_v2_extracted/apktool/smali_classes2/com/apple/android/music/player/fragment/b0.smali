.class public final Lcom/apple/android/music/player/fragment/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Landroid/view/View;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/PopupWindow;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Landroid/widget/PopupWindow;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/b0;->b:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/b0;->a:Landroid/widget/PopupWindow;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/b0;->b:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getPronunciationSelectedLiveResult()Landroidx/lifecycle/H;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 22
    .line 23
    xor-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    invoke-static {v0}, Lja/i0;->m(Z)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/b0;->a:Landroid/widget/PopupWindow;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lja/i0;->f()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_0

    .line 38
    .line 39
    invoke-static {}, Lja/i0;->l()V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 43
    .line 44
    iget-object p0, p0, Lq8/X4;->n0:Lq8/T0;

    .line 45
    .line 46
    iget-object p0, p0, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->performClick()Z

    .line 49
    .line 50
    .line 51
    iget-object p0, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/player/i1;->x()Ljava/util/TreeSet;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Ljava/util/TreeSet;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_1

    .line 62
    .line 63
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->X0:Lcom/apple/android/music/player/fragment/K;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Ljava/lang/Integer;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0}, Ljava/util/TreeSet;->last()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Ljava/lang/Integer;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/player/fragment/K;->b(II)V

    .line 86
    .line 87
    .line 88
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0
.end method
