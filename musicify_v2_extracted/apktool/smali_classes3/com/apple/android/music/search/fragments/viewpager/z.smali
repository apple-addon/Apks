.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/z;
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
    iput p2, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->b:I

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
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->a:I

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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->d:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->b:I

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lcom/apple/android/music/common/t0;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->d:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->c:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lcom/airbnb/epoxy/w;

    .line 31
    .line 32
    iget p0, p0, Lcom/apple/android/music/search/fragments/viewpager/z;->b:I

    .line 33
    .line 34
    invoke-static {v1, v0, p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->d(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/view/View;)V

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
