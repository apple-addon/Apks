.class public final synthetic LX8/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V
    .locals 0

    .line 1
    iput p4, p0, LX8/S;->a:I

    iput-object p1, p0, LX8/S;->d:Ljava/lang/Object;

    iput-object p2, p0, LX8/S;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput p3, p0, LX8/S;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LX8/S;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX8/S;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p2, p0, LX8/S;->d:Ljava/lang/Object;

    iput p3, p0, LX8/S;->c:I

    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget v0, p0, LX8/S;->a:I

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
    iget-object v0, p0, LX8/S;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget v1, p0, LX8/S;->c:I

    .line 12
    .line 13
    iget-object p0, p0, LX8/S;->d:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lcom/apple/android/music/common/S0;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-interface {p0, v0, p1, v1, v2}, Lcom/apple/android/music/common/S0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :pswitch_0
    iget v0, p0, LX8/S;->c:I

    .line 24
    .line 25
    iget-object v1, p0, LX8/S;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    iget-object p0, p0, LX8/S;->d:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 30
    .line 31
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;ILandroid/view/View;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :pswitch_1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LX8/S;->d:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Lcom/apple/android/music/common/t0;

    .line 42
    .line 43
    iget-object v1, p0, LX8/S;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 44
    .line 45
    iget p0, p0, LX8/S;->c:I

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-virtual {v0, v1, p1, p0, v2}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
