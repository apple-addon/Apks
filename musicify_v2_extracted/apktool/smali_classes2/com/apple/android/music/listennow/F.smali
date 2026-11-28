.class public final synthetic Lcom/apple/android/music/listennow/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/r1;

.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lcom/apple/android/music/common/S0;

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/r1;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/F;->a:Lcom/apple/android/music/r1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/F;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/F;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/F;->d:Lcom/apple/android/music/common/S0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/F;->e:Landroid/os/Bundle;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a0788

    .line 2
    .line 3
    .line 4
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->posterItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/listennow/F;->a:Lcom/apple/android/music/r1;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Lcom/apple/android/music/r1;->L:Ljava/lang/String;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    const v1, 0x7f0a0784

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/listennow/F;->b:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/listennow/F;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMetricsKind(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v2, 0x7f0a0783

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/listennow/F;->e:Landroid/os/Bundle;

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/listennow/F;->d:Lcom/apple/android/music/common/S0;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-interface {p0, v1, p1, v2, v0}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
