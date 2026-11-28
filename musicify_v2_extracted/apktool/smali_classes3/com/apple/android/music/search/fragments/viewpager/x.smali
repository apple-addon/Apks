.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Lcom/airbnb/epoxy/r;


# direct methods
.method public synthetic constructor <init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->d:Lcom/airbnb/epoxy/r;

    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput p1, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->c:I

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->d:Lcom/airbnb/epoxy/r;

    iput p1, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->c:I

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->c:I

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->d:Lcom/airbnb/epoxy/r;

    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    invoke-static {v1, p0, v0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->G(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/widget/CompoundButton;Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->c:I

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/x;->d:Lcom/airbnb/epoxy/r;

    .line 23
    .line 24
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 25
    .line 26
    invoke-static {v1, p0, v0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;ILandroid/widget/CompoundButton;Z)V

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
