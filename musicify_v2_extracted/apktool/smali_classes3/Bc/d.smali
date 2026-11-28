.class public final synthetic LBc/d;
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
    iput p1, p0, LBc/d;->a:I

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
    .locals 3

    .line 1
    iget p0, p0, LBc/d;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-wide p0, LO1/p;->c:J

    .line 15
    .line 16
    new-instance v0, LO1/p;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1}, LO1/p;-><init>(J)V

    .line 19
    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 23
    .line 24
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast p1, Ljava/util/List;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    check-cast v0, Ljava/lang/Float;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object v0, v1

    .line 41
    :goto_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    sget-object v2, Lz1/H;->y:Lz1/I;

    .line 54
    .line 55
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    iget-object p0, v2, Lz1/I;->b:Loi/l;

    .line 61
    .line 62
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    move-object v1, p0

    .line 67
    check-cast v1, LO1/r;

    .line 68
    .line 69
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-wide p0, v1, LO1/r;->a:J

    .line 73
    .line 74
    invoke-static {p0, p1, v0}, LO1/q;->p(JF)J

    .line 75
    .line 76
    .line 77
    move-result-wide p0

    .line 78
    new-instance v0, LO1/p;

    .line 79
    .line 80
    invoke-direct {v0, p0, p1}, LO1/p;-><init>(J)V

    .line 81
    .line 82
    .line 83
    :goto_1
    return-object v0

    .line 84
    :pswitch_0
    check-cast p1, Lgk/g;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->a(Lgk/g;)Lkotlin/Unit;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :pswitch_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 92
    .line 93
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->o(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector$Companion;->a(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
