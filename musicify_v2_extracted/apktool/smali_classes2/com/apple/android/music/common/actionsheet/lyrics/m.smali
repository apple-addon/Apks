.class public final synthetic Lcom/apple/android/music/common/actionsheet/lyrics/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

.field public final synthetic c:Lq8/xc;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;Lq8/xc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/m;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/m;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/m;->c:Lq8/xc;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/m;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->access$getMLineStateViewModel$p(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;)Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v6, p0, Lcom/apple/android/music/common/actionsheet/lyrics/m;->b:Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/m;->c:Lq8/xc;

    .line 17
    .line 18
    iget-boolean v2, p0, Lq8/xc;->g0:Z

    .line 19
    .line 20
    const/4 v4, 0x4

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->toggleSelectedLine$default(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;IZZILjava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object p0, v7

    .line 33
    :goto_0
    invoke-static {p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;)Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->lyricLine:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 38
    .line 39
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_1

    .line 46
    .line 47
    sget-object p0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DESELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 51
    .line 52
    :goto_1
    invoke-virtual {v6}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {p1, v0, p0, v1, v7}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method
