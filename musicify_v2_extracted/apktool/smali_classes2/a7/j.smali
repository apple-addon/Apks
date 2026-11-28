.class public final synthetic La7/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, La7/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, La7/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, La7/j;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, La7/j;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, La7/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, La7/j;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;

    .line 17
    .line 18
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 19
    .line 20
    invoke-static {v1, v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ServiceMultiPlatterViewKt;->c(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;I)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 26
    .line 27
    sget p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->k:I

    .line 28
    .line 29
    const-string p0, "storeConfig"

    .line 30
    .line 31
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v1, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->r1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast v0, Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCode(Ljava/lang/String;)V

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
        :pswitch_0
    .end packed-switch
.end method
