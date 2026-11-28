.class public final synthetic Lcom/apple/android/music/listennow/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/listennow/B;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/listennow/B;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/listennow/B;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/listennow/B;->b:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/listennow/B;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/listennow/B;->d:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/listennow/B;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/airbnb/epoxy/w;

    .line 13
    .line 14
    iget p0, p0, Lcom/apple/android/music/listennow/B;->b:I

    .line 15
    .line 16
    invoke-static {v1, v0, p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->c(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;ILandroid/view/View;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :pswitch_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/listennow/B;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    iget v1, p0, Lcom/apple/android/music/listennow/B;->b:I

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/listennow/B;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Lcom/apple/android/music/common/S0;

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-interface {p0, v0, p1, v1, v2}, Lcom/apple/android/music/common/S0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
