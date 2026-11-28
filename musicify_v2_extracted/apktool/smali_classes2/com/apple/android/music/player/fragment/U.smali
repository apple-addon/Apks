.class public final Lcom/apple/android/music/player/fragment/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/views/VocalAttenuationControl$c;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/U;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V
    .locals 10

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/U;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q1()LN8/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$q;->a:[I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    aget p1, v1, p1

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "NowPlaying"

    .line 17
    .line 18
    if-eq p1, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq p1, v1, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    sget-object p1, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->OFF:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 25
    .line 26
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->h2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 30
    .line 31
    move-object p1, v2

    .line 32
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->TOGGLE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 35
    .line 36
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 37
    .line 38
    iget-object p0, v0, LN8/e;->d:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {p1, p0}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    const/4 v7, 0x0

    .line 45
    const-string v8, "vocalAttenuation"

    .line 46
    .line 47
    const-string v3, "disableVocalAttenuation"

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    const/4 v5, 0x0

    .line 51
    const/4 v6, 0x0

    .line 52
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    move-object p1, v2

    .line 57
    sget-object v1, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->ON:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 58
    .line 59
    invoke-static {p0, v1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->h2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 63
    .line 64
    iget-object v1, v1, Lq8/X4;->p0:Lq8/T0;

    .line 65
    .line 66
    iget-object v1, v1, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/view/View;->performClick()Z

    .line 69
    .line 70
    .line 71
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 72
    .line 73
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->TOGGLE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 76
    .line 77
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 78
    .line 79
    iget-object p0, v0, LN8/e;->d:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {p1, p0}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    const/4 v7, 0x0

    .line 86
    const-string v8, "vocalAttenuation"

    .line 87
    .line 88
    const-string v3, "enableVocalAttenuation"

    .line 89
    .line 90
    const/4 v4, 0x0

    .line 91
    const/4 v5, 0x0

    .line 92
    const/4 v6, 0x0

    .line 93
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public final b(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V
    .locals 10

    .line 1
    sget-object v0, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->DRAGGING:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/U;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->q1()LN8/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 12
    .line 13
    iget-object p1, p1, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->getSliderValue()F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/high16 v1, 0x42c80000    # 100.0f

    .line 20
    .line 21
    mul-float/2addr p1, v1

    .line 22
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 31
    .line 32
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->slider:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 33
    .line 34
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADJUST:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 37
    .line 38
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->Z:Z

    .line 39
    .line 40
    iget-object p0, v0, LN8/e;->d:Ljava/lang/String;

    .line 41
    .line 42
    const-string p1, "NowPlaying"

    .line 43
    .line 44
    invoke-static {p1, p0}, LN8/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    const/4 v7, 0x0

    .line 49
    const-string v8, "vocalAttenuation"

    .line 50
    .line 51
    const/4 v4, 0x0

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v6, 0x0

    .line 54
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    return-void
.end method
