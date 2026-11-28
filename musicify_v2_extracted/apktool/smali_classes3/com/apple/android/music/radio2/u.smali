.class public final synthetic Lcom/apple/android/music/radio2/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic c:Lcom/apple/android/music/common/S0;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(ILcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/radio2/RadioEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/radio2/u;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/apple/android/music/radio2/u;->b:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/radio2/u;->c:Lcom/apple/android/music/common/S0;

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/radio2/u;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/radio2/u;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isLive()Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-eqz v1, :cond_1

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/radio2/u;->b:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 28
    .line 29
    invoke-static {v1, v0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->access$createGalileoStationLongClickExtras(Lcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 v1, 0x0

    .line 35
    :goto_1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, Lcom/apple/android/music/radio2/u;->c:Lcom/apple/android/music/common/S0;

    .line 39
    .line 40
    iget p0, p0, Lcom/apple/android/music/radio2/u;->d:I

    .line 41
    .line 42
    invoke-interface {v2, v0, p1, p0, v1}, Lcom/apple/android/music/common/S0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0
.end method
