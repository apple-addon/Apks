.class public final synthetic Lcom/apple/android/music/common/actionsheet/lyrics/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/c;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/c;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    iget-object p0, p0, Lq8/w5;->a0:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c(Z)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string p0, "mBinding"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0
.end method
