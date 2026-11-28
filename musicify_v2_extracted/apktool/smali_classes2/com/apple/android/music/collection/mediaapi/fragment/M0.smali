.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lq7/k;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic d:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lq7/k;ILcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/M0;->a:Lq7/k;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/M0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/M0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/M0;->d:Loi/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/M0;->a:Lq7/k;

    .line 4
    .line 5
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/M0;->b:I

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v0, v0, Lq7/k;->d:Loi/l;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/M0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/M0;->d:Loi/a;

    .line 22
    .line 23
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 27
    .line 28
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DELETE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v8, 0x0

    .line 36
    const-string v5, "contextualAction"

    .line 37
    .line 38
    const/16 v9, 0x1e8

    .line 39
    .line 40
    invoke-static/range {v2 .. v9}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
