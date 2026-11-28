.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/L0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lq7/k;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public synthetic constructor <init>(Lq7/k;ILcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Loi/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->a:Lq7/k;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->a:Lq7/k;

    .line 4
    .line 5
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->b:I

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v0, v0, Lq7/k;->c:Loi/p;

    .line 14
    .line 15
    invoke-interface {v0, v1, v2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->d:Loi/a;

    .line 24
    .line 25
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 29
    .line 30
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/L0;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    :goto_0
    move-object v7, p0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const/4 p0, 0x0

    .line 43
    goto :goto_0

    .line 44
    :goto_1
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    const-string v6, "contextualAction"

    .line 47
    .line 48
    const/16 v10, 0x1e8

    .line 49
    .line 50
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0
.end method
