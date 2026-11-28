.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/V0;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/V0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/V0;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/V0;->b:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/V0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/V0;->a:I

    .line 6
    .line 7
    check-cast p1, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;

    .line 19
    .line 20
    invoke-static {v1, v0, p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;->k(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView;ILz0/n;I)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    check-cast v1, Loi/a;

    .line 30
    .line 31
    invoke-static {v1, v0, p1, p0}, Lcom/apple/applemediaservices/onboardingkit/PrivacyBottomSheetTopBarKt;->b(Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 40
    .line 41
    or-int/lit8 p0, v0, 0x1

    .line 42
    .line 43
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 48
    .line 49
    invoke-virtual {v1, p1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->u1(Lz0/n;I)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
