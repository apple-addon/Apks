.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/d;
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
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/d;->c:Ljava/lang/Object;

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
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/d;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/d;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LO1/l;

    .line 11
    .line 12
    iget-wide v2, p1, LO1/l;->a:J

    .line 13
    .line 14
    const-wide v4, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr v2, v4

    .line 20
    long-to-int p0, v2

    .line 21
    int-to-float p0, p0

    .line 22
    check-cast v1, Lz0/q0;

    .line 23
    .line 24
    invoke-interface {v1, p0}, Lz0/q0;->o(F)V

    .line 25
    .line 26
    .line 27
    const/16 p0, 0x20

    .line 28
    .line 29
    iget-wide v1, p1, LO1/l;->a:J

    .line 30
    .line 31
    shr-long p0, v1, p0

    .line 32
    .line 33
    long-to-int p0, p0

    .line 34
    int-to-float p0, p0

    .line 35
    check-cast v0, Lz0/q0;

    .line 36
    .line 37
    invoke-interface {v0, p0}, Lz0/q0;->o(F)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 44
    .line 45
    sget-object p0, Lw1/H;->a:[Lvi/l;

    .line 46
    .line 47
    sget-object p0, Lw1/D;->t:Lw1/K;

    .line 48
    .line 49
    sget-object v2, Lw1/H;->a:[Lvi/l;

    .line 50
    .line 51
    const/16 v3, 0xb

    .line 52
    .line 53
    aget-object v2, v2, v3

    .line 54
    .line 55
    const/high16 v2, 0x3f800000    # 1.0f

    .line 56
    .line 57
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-interface {p1, p0, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    check-cast v1, Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v1, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 67
    .line 68
    .line 69
    new-instance p0, Lw0/t2;

    .line 70
    .line 71
    check-cast v0, Loi/a;

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-direct {p0, v1, v0}, Lw0/t2;-><init>(ILoi/a;)V

    .line 75
    .line 76
    .line 77
    sget-object v0, Lw1/p;->b:Lw1/K;

    .line 78
    .line 79
    new-instance v1, Lw1/a;

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    invoke-direct {v1, v2, p0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {p1, v0, v1}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_1
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;

    .line 92
    .line 93
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 94
    .line 95
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 96
    .line 97
    invoke-static {v1, v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->e(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;Lcom/apple/mediaservices/amskit/bindings/Expected;)Lkotlin/Unit;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
