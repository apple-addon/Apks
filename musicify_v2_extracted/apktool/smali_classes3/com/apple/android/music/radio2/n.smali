.class public final synthetic Lcom/apple/android/music/radio2/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/StationEvent;

.field public final synthetic b:Lcom/apple/android/music/common/S0;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/RadioStation;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/RadioStation;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/n;->a:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/n;->b:Lcom/apple/android/music/common/S0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/n;->c:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/radio2/n;->d:I

    .line 11
    .line 12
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
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->card:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/radio2/n;->a:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/StationEvent;->getCurator()Lcom/apple/android/music/mediaapi/models/Curator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/radio2/n;->b:Lcom/apple/android/music/common/S0;

    .line 17
    .line 18
    iget v3, p0, Lcom/apple/android/music/radio2/n;->d:I

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v2, v0, p1, v3, v1}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/radio2/n;->c:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 26
    .line 27
    invoke-interface {v2, p0, p1, v3, v1}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
