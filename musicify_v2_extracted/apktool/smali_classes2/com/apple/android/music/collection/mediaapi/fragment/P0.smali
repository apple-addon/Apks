.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/P0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lp1/a1;

.field public final synthetic b:Loi/a;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lp1/a1;Loi/a;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/P0;->a:Lp1/a1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/P0;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/P0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/P0;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/P0;->d:Lz0/t0;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/P0;->a:Lp1/a1;

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-interface {p0}, Lp1/a1;->b()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/P0;->b:Loi/a;

    .line 35
    .line 36
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 40
    .line 41
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    const/4 v7, 0x0

    .line 45
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/P0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    const-string v5, "Cancel"

    .line 49
    .line 50
    const/16 v8, 0x1ec

    .line 51
    .line 52
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
