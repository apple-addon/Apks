.class public final synthetic Lcom/apple/android/music/radio3/b;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/p<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/lang/Boolean;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const-string v0, "p0"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/radio3/RadioFragment;

    .line 17
    .line 18
    sget v0, Lcom/apple/android/music/radio3/RadioFragment;->c:I

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v4, Landroid/os/Bundle;

    .line 28
    .line 29
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v2, "intent_key_path"

    .line 37
    .line 38
    invoke-virtual {v4, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "key_is_expanded_display_style"

    .line 42
    .line 43
    invoke-virtual {v4, v0, p2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 44
    .line 45
    .line 46
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const v3, 0x7f0a0064

    .line 51
    .line 52
    .line 53
    const/16 v7, 0xc

    .line 54
    .line 55
    const/4 v5, 0x0

    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 58
    .line 59
    .line 60
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 61
    .line 62
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    const/4 v8, 0x0

    .line 77
    const-string v10, "seeAll"

    .line 78
    .line 79
    const-string v9, "button"

    .line 80
    .line 81
    const/4 v11, 0x0

    .line 82
    invoke-virtual/range {v6 .. v11}, Lcom/apple/android/music/common/t0;->y0(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    const/4 v7, 0x0

    .line 87
    const-string v4, "seeAll"

    .line 88
    .line 89
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 90
    .line 91
    .line 92
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0
.end method
