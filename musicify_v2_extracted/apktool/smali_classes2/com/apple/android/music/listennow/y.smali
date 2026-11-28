.class public final synthetic Lcom/apple/android/music/listennow/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/listennow/y;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/listennow/y;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/listennow/y;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/listennow/y;->b:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/listennow/y;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/listennow/y;->b:I

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/listennow/y;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Search2Hint;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/listennow/y;->d:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 15
    .line 16
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->b(Lcom/apple/android/music/mediaapi/models/Search2Hint;Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;ILandroid/view/View;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/listennow/y;->c:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Lcom/apple/android/music/common/S0;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/listennow/y;->d:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    iget p0, p0, Lcom/apple/android/music/listennow/y;->b:I

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-interface {v0, v1, p1, p0, v2}, Lcom/apple/android/music/common/S0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
