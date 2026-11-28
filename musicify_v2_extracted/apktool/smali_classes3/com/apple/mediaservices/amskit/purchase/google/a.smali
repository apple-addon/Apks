.class public final synthetic Lcom/apple/mediaservices/amskit/purchase/google/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "newVal"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lz0/t0;

    .line 16
    .line 17
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->d:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Lz0/t0;

    .line 34
    .line 35
    invoke-interface {v1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Loi/l;

    .line 41
    .line 42
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_0
    check-cast p1, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/a;->d:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 61
    .line 62
    invoke-static {v1, v0, p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->b(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
