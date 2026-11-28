.class public final synthetic Lcom/apple/android/music/listennow/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/N0;

.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lcom/apple/android/music/common/S0;

.field public final synthetic e:I

.field public final synthetic f:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/N0;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/u;->a:Lcom/apple/android/music/N0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/u;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/u;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/u;->d:Lcom/apple/android/music/common/S0;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/listennow/u;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/listennow/u;->f:Landroid/os/Bundle;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a0788

    .line 2
    .line 3
    .line 4
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->powerSwooshItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/listennow/u;->a:Lcom/apple/android/music/N0;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v2, v0, Lcom/apple/android/music/N0;->y:Ljava/lang/String;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v2, v1

    .line 18
    :goto_0
    const v3, 0x7f0a0785

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v3, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v1, v0, Lcom/apple/android/music/N0;->Q:Ljava/lang/String;

    .line 27
    .line 28
    :cond_1
    const v0, 0x7f0a0784

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/listennow/u;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/listennow/u;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    invoke-static {v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMetricsKind(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const v2, 0x7f0a0783

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/listennow/u;->f:Landroid/os/Bundle;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/apple/android/music/listennow/u;->d:Lcom/apple/android/music/common/S0;

    .line 51
    .line 52
    iget p0, p0, Lcom/apple/android/music/listennow/u;->e:I

    .line 53
    .line 54
    invoke-interface {v2, v1, p1, p0, v0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
