.class public final synthetic Lcom/apple/mediaservices/amskit/ageassurance/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;


# direct methods
.method public synthetic constructor <init>(ILoi/a;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/a;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/ageassurance/a;->b:Loi/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amskit/ageassurance/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/a;->b:Loi/a;

    .line 9
    .line 10
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/a;->b:Loi/a;

    .line 17
    .line 18
    check-cast p1, Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;->a(Loi/a;Landroid/content/Context;)LKf/d;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
