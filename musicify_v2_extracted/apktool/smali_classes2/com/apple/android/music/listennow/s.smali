.class public final synthetic Lcom/apple/android/music/listennow/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/M0;

.field public final synthetic b:Lcom/apple/android/music/common/S0;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:I

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/M0;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/s;->a:Lcom/apple/android/music/M0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/s;->b:Lcom/apple/android/music/common/S0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/s;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/listennow/s;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/s;->e:Landroid/os/Bundle;

    .line 13
    .line 14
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
    iget-object v0, p0, Lcom/apple/android/music/listennow/s;->a:Lcom/apple/android/music/M0;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v2, v0, Lcom/apple/android/music/M0;->H:Ljava/lang/String;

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
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v2, v0, Lcom/apple/android/music/M0;->X:Ljava/lang/String;

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object v1, v2

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    :goto_1
    if-eqz v0, :cond_3

    .line 34
    .line 35
    iget-object v1, v0, Lcom/apple/android/music/M0;->Y:Ljava/lang/String;

    .line 36
    .line 37
    :cond_3
    :goto_2
    const v0, 0x7f0a0784

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/listennow/s;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/listennow/s;->e:Landroid/os/Bundle;

    .line 46
    .line 47
    iget-object v2, p0, Lcom/apple/android/music/listennow/s;->b:Lcom/apple/android/music/common/S0;

    .line 48
    .line 49
    iget p0, p0, Lcom/apple/android/music/listennow/s;->d:I

    .line 50
    .line 51
    invoke-interface {v2, v0, p1, p0, v1}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
