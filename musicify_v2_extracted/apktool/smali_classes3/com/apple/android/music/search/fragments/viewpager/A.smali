.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/A;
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
    iput p2, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->b:I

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
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->a:I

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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->d:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->b:I

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lcom/apple/android/music/common/t0;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p0, v0, p1, v1, v2}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->d:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->c:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, Lcom/airbnb/epoxy/w;

    .line 32
    .line 33
    iget p0, p0, Lcom/apple/android/music/search/fragments/viewpager/A;->b:I

    .line 34
    .line 35
    invoke-static {v1, v0, p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->a(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/view/View;)Z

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
