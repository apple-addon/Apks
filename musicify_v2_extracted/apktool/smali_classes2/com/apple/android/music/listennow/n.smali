.class public final synthetic Lcom/apple/android/music/listennow/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/listennow/n;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/listennow/n;->d:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/listennow/n;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput p3, p0, Lcom/apple/android/music/listennow/n;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/listennow/n;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/listennow/n;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p2, p0, Lcom/apple/android/music/listennow/n;->d:Ljava/lang/Object;

    iput p3, p0, Lcom/apple/android/music/listennow/n;->c:I

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/listennow/n;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/listennow/n;->d:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 9
    .line 10
    iget v1, p0, Lcom/apple/android/music/listennow/n;->c:I

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/listennow/n;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    invoke-static {p0, v0, v1, p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;ILandroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/listennow/n;->d:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lcom/apple/android/music/common/S0;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/listennow/n;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    iget p0, p0, Lcom/apple/android/music/listennow/n;->c:I

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-interface {v0, v1, p1, p0, v2}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
