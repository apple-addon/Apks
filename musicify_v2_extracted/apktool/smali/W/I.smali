.class public final synthetic LW/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILW/L;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LW/I;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LW/I;->c:Ljava/lang/Object;

    iput p1, p0, LW/I;->b:I

    iput-object p3, p0, LW/I;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LW/I;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW/I;->c:Ljava/lang/Object;

    iput-object p2, p0, LW/I;->d:Ljava/lang/Object;

    iput p3, p0, LW/I;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LW/I;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LW/I;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Loi/a;

    .line 17
    .line 18
    iget v1, p0, LW/I;->b:I

    .line 19
    .line 20
    iget-object p0, p0, LW/I;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 23
    .line 24
    invoke-static {p0, v0, v1, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->d(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_0
    and-int/lit8 v0, p2, 0x3

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x1

    .line 34
    if-eq v0, v1, :cond_0

    .line 35
    .line 36
    move v0, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v0, v2

    .line 39
    :goto_0
    and-int/2addr p2, v3

    .line 40
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-eqz p2, :cond_1

    .line 45
    .line 46
    iget-object p2, p0, LW/I;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p2, LW/L;

    .line 49
    .line 50
    iget v0, p0, LW/I;->b:I

    .line 51
    .line 52
    iget-object p0, p0, LW/I;->d:Ljava/lang/Object;

    .line 53
    .line 54
    invoke-interface {p2, v0, p0, p1, v2}, LW/L;->h(ILjava/lang/Object;Lz0/n;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 59
    .line 60
    .line 61
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
