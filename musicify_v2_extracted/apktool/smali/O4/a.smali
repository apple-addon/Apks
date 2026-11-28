.class public final synthetic LO4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/a;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide v1, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    iget p0, p0, LO4/a;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, LI/p;

    .line 13
    .line 14
    iget p0, p1, LI/p;->a:F

    .line 15
    .line 16
    iget p1, p1, LI/p;->b:F

    .line 17
    .line 18
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    int-to-long v3, p0

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    int-to-long p0, p0

    .line 28
    const/16 v0, 0x20

    .line 29
    .line 30
    shl-long/2addr v3, v0

    .line 31
    and-long/2addr p0, v1

    .line 32
    or-long/2addr p0, v3

    .line 33
    new-instance v0, LU0/c;

    .line 34
    .line 35
    invoke-direct {v0, p0, p1}, LU0/c;-><init>(J)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :pswitch_0
    check-cast p1, Ls6/g$a;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->a(Ls6/g$a;)Lkotlin/Unit;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :pswitch_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->a(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_3
    check-cast p1, LQ7/e;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/apple/android/music/mli/MLIViewModel;->h(LQ7/e;)Lkotlin/Unit;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :pswitch_4
    check-cast p1, Lp0/g0;

    .line 66
    .line 67
    iget-object p0, p1, Lp0/k;->g:Lz1/c;

    .line 68
    .line 69
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 70
    .line 71
    iget-wide v3, p1, Lp0/k;->f:J

    .line 72
    .line 73
    sget v5, Lz1/W;->c:I

    .line 74
    .line 75
    and-long/2addr v3, v1

    .line 76
    long-to-int v3, v3

    .line 77
    invoke-static {v3, p0}, LFi/i;->g(ILjava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    const/4 v3, -0x1

    .line 82
    if-eq p0, v3, :cond_0

    .line 83
    .line 84
    new-instance v0, LE1/h;

    .line 85
    .line 86
    iget-wide v3, p1, Lp0/k;->f:J

    .line 87
    .line 88
    and-long/2addr v1, v3

    .line 89
    long-to-int p1, v1

    .line 90
    sub-int/2addr p0, p1

    .line 91
    const/4 p1, 0x0

    .line 92
    invoke-direct {v0, p1, p0}, LE1/h;-><init>(II)V

    .line 93
    .line 94
    .line 95
    :cond_0
    return-object v0

    .line 96
    :pswitch_5
    check-cast p1, Landroid/content/Context;

    .line 97
    .line 98
    const-string p0, "it"

    .line 99
    .line 100
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    instance-of p0, p1, Landroid/content/ContextWrapper;

    .line 104
    .line 105
    if-eqz p0, :cond_1

    .line 106
    .line 107
    check-cast p1, Landroid/content/ContextWrapper;

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    :cond_1
    return-object v0

    .line 114
    nop

    .line 115
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
