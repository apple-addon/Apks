.class public final synthetic Lcom/apple/android/music/listennow/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/S0;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/apple/android/music/listennow/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/listennow/q;->b:Lcom/apple/android/music/common/S0;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/listennow/q;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/listennow/q;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/listennow/q;->b:Lcom/apple/android/music/common/S0;

    .line 10
    .line 11
    check-cast v0, Lcom/apple/android/music/common/t0;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/listennow/q;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v0, p0, p1, v1, v2}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/listennow/q;->b:Lcom/apple/android/music/common/S0;

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/listennow/q;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    check-cast p0, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 29
    .line 30
    invoke-interface {v0, p0, p1}, Lcom/apple/android/music/common/S0;->A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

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
