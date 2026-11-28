.class public final synthetic Lcom/apple/android/music/radio2/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/Link;

.field public final synthetic b:Lcom/apple/android/music/common/S0;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/Link;Lcom/apple/android/music/common/S0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/r;->a:Lcom/apple/android/music/mediaapi/models/Link;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/r;->b:Lcom/apple/android/music/common/S0;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/radio2/r;->c:I

    .line 9
    .line 10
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
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->menuItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 5
    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lkotlin/Pair;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/radio2/r;->a:Lcom/apple/android/music/mediaapi/models/Link;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, "genre"

    .line 18
    .line 19
    invoke-direct {v0, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    const v2, 0x7f0a0782

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Link;->toMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x0

    .line 33
    iget-object v2, p0, Lcom/apple/android/music/radio2/r;->b:Lcom/apple/android/music/common/S0;

    .line 34
    .line 35
    iget p0, p0, Lcom/apple/android/music/radio2/r;->c:I

    .line 36
    .line 37
    invoke-interface {v2, v0, p1, p0, v1}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
