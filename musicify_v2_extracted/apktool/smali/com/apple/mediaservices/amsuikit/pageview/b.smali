.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/b;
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
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->c:Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lz0/L;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lz0/L;->v(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LF/L;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, LU/E;

    .line 26
    .line 27
    const-string v0, "$this$LazyColumn"

    .line 28
    .line 29
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, LSb/B3;

    .line 35
    .line 36
    iget-object v1, v0, LSb/B3;->a:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    new-instance v2, LDi/r;

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    invoke-direct {v2, v0, v3}, LDi/r;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    new-instance v3, Lk8/t1;

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p0, Loi/l;

    .line 53
    .line 54
    invoke-direct {v3, v0, p0, v0}, Lk8/t1;-><init>(Ljava/util/List;Loi/l;LSb/B3;)V

    .line 55
    .line 56
    .line 57
    new-instance p0, LH0/h;

    .line 58
    .line 59
    const v0, 0x799532c4

    .line 60
    .line 61
    .line 62
    const/4 v4, 0x1

    .line 63
    invoke-direct {p0, v0, v3, v4}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    invoke-interface {p1, v1, v0, v2, p0}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_1
    check-cast p1, Lz0/S;

    .line 74
    .line 75
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 78
    .line 79
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/b;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p0, Landroid/content/Context;

    .line 82
    .line 83
    invoke-static {v0, p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->b(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Landroid/content/Context;Lz0/S;)Lz0/Q;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
