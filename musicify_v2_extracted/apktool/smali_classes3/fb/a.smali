.class public final synthetic Lfb/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/airbnb/epoxy/Typed2EpoxyController;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/airbnb/epoxy/Typed2EpoxyController;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lfb/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lfb/a;->b:Lcom/airbnb/epoxy/Typed2EpoxyController;

    .line 4
    .line 5
    iput-object p2, p0, Lfb/a;->c:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, Lfb/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lfb/a;->b:Lcom/airbnb/epoxy/Typed2EpoxyController;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 9
    .line 10
    iget-object p0, p0, Lfb/a;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 13
    .line 14
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->r(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lfb/a;->b:Lcom/airbnb/epoxy/Typed2EpoxyController;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;

    .line 21
    .line 22
    iget-object p0, p0, Lfb/a;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 25
    .line 26
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->b(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
