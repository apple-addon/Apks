.class public final synthetic Lfb/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Lcom/airbnb/epoxy/r;


# direct methods
.method public synthetic constructor <init>(Lcom/airbnb/epoxy/r;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V
    .locals 0

    .line 1
    iput p4, p0, Lfb/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lfb/b;->d:Lcom/airbnb/epoxy/r;

    .line 4
    .line 5
    iput-object p2, p0, Lfb/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iput p3, p0, Lfb/b;->c:I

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
    .locals 2

    .line 1
    iget v0, p0, Lfb/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lfb/b;->c:I

    .line 7
    .line 8
    iget-object v1, p0, Lfb/b;->d:Lcom/airbnb/epoxy/r;

    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 11
    .line 12
    iget-object p0, p0, Lfb/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->z(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lfb/b;->d:Lcom/airbnb/epoxy/r;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;

    .line 21
    .line 22
    iget-object v1, p0, Lfb/b;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    iget p0, p0, Lfb/b;->c:I

    .line 25
    .line 26
    invoke-static {v0, v1, p0, p1}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->h(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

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
