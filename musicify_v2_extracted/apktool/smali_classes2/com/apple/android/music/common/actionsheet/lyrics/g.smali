.class public final Lcom/apple/android/music/common/actionsheet/lyrics/g;
.super Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/v;

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/v;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/g;->a:Lcom/apple/android/music/common/actionsheet/v;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/g;->b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Landroid/view/View;I)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    if-eq p2, p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x3

    .line 5
    if-eq p2, p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/g;->a:Lcom/apple/android/music/common/actionsheet/v;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/g;->b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    sget-object p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;->VISIBLE:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->notifyShareLyricsLifetime(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    const-string p0, "mLyricsViewModel"

    .line 30
    .line 31
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    throw p0
.end method
