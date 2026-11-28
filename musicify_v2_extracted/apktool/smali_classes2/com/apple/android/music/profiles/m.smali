.class public final synthetic Lcom/apple/android/music/profiles/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/airbnb/epoxy/r;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public synthetic constructor <init>(Lcom/airbnb/epoxy/r;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/apple/android/music/profiles/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/profiles/m;->b:Lcom/airbnb/epoxy/r;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/profiles/m;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/profiles/m;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/profiles/m;->b:Lcom/airbnb/epoxy/r;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/profiles/m;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 13
    .line 14
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->N(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/profiles/m;->b:Lcom/airbnb/epoxy/r;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/profiles/m;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->C(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/widget/CompoundButton;Z)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
