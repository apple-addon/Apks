.class public final synthetic Lcom/apple/android/music/library/fragments/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library/fragments/N;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/N;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/N;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/N;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/N;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/library/fragments/N;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Loi/a;

    .line 11
    .line 12
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    check-cast v0, Loi/a;

    .line 16
    .line 17
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    check-cast v1, Ljava/lang/String;

    .line 24
    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v1, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :pswitch_1
    sget p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 33
    .line 34
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->removePinItemFromCache(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
