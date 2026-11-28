.class public final synthetic Lcom/apple/android/music/radio2/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/RadioStation;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/RadioStation;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/p;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/p;->b:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/radio2/p;->c:I

    .line 9
    .line 10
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
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->card:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/radio2/p;->b:Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iget-object v2, p0, Lcom/apple/android/music/radio2/p;->a:Lcom/apple/android/music/common/S0;

    .line 13
    .line 14
    iget p0, p0, Lcom/apple/android/music/radio2/p;->c:I

    .line 15
    .line 16
    invoke-interface {v2, v0, p1, p0, v1}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
