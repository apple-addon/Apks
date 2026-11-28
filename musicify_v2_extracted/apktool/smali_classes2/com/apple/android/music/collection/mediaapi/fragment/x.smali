.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/airbnb/epoxy/Typed2EpoxyController;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->c:Lcom/airbnb/epoxy/Typed2EpoxyController;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->c:Lcom/airbnb/epoxy/Typed2EpoxyController;

    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/l1;

    .line 7
    .line 8
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->c:Lcom/airbnb/epoxy/Typed2EpoxyController;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;->g(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/l1;Lcom/airbnb/epoxy/l$a;I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/v0;

    .line 21
    .line 22
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/x;->c:Lcom/airbnb/epoxy/Typed2EpoxyController;

    .line 27
    .line 28
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 29
    .line 30
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;Lcom/apple/android/music/v0;Lcom/airbnb/epoxy/l$a;I)V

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
