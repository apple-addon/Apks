.class public final synthetic Lcb/k1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcb/k1;->a:I

    iput-object p3, p0, Lcb/k1;->b:Ljava/lang/Object;

    iput-object p4, p0, Lcb/k1;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcb/k1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/k1;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcb/k1;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcb/k1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x7

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, Lcb/k1;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 21
    .line 22
    iget-object p0, p0, Lcb/k1;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Loi/l;

    .line 25
    .line 26
    invoke-static {v0, p0, p1, p2}, Lwa/v;->f(Lcom/apple/android/music/mediaapi/models/MusicSummaries;Loi/l;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    const/16 p2, 0x31

    .line 40
    .line 41
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iget-object v0, p0, Lcb/k1;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Lg0/B;

    .line 48
    .line 49
    iget-object p0, p0, Lcb/k1;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Landroid/graphics/drawable/Icon;

    .line 52
    .line 53
    invoke-virtual {v0, p0, p1, p2}, Lg0/B;->b(Landroid/graphics/drawable/Icon;Lz0/n;I)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_1
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 60
    .line 61
    check-cast p2, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 62
    .line 63
    iget-object v0, p0, Lcb/k1;->b:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, Lcom/apple/mediaservices/amskit/AMSKit;

    .line 66
    .line 67
    iget-object p0, p0, Lcb/k1;->c:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, LQj/j0;

    .line 70
    .line 71
    invoke-static {v0, p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;->a(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :pswitch_2
    check-cast p1, Lz0/n;

    .line 77
    .line 78
    check-cast p2, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    const/4 p2, 0x1

    .line 84
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    iget-object v0, p0, Lcb/k1;->b:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v0, Ljava/lang/String;

    .line 91
    .line 92
    iget-object p0, p0, Lcb/k1;->c:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast p0, Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {v0, p0, p1, p2}, Lcb/l1;->c(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
