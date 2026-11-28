.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/controls/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;


# direct methods
.method public synthetic constructor <init>(ILoi/a;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;->b:Loi/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;->b:Loi/a;

    .line 7
    .line 8
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0

    .line 14
    :pswitch_0
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;->b:Loi/a;

    .line 15
    .line 16
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->h(Loi/a;)Lkotlin/Unit;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/g;->b:Loi/a;

    .line 22
    .line 23
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSScaffoldKt;->a(Loi/a;)Lkotlin/Unit;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
