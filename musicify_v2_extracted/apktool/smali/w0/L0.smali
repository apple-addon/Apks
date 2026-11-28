.class public final synthetic Lw0/L0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, Lw0/L0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lw0/L0;->b:Ljava/lang/String;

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
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lw0/L0;->b:Ljava/lang/String;

    .line 3
    .line 4
    iget p0, p0, Lw0/L0;->a:I

    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    const-string p0, "$this$semantics"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v0}, Lw1/H;->n(Lw1/L;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    invoke-static {v1, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x5

    .line 29
    invoke-static {p1, p0}, Lw1/H;->n(Lw1/L;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_1
    new-instance p0, Lz1/c;

    .line 36
    .line 37
    invoke-direct {p0, v1}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 41
    .line 42
    sget-object v1, Lw1/D;->B:Lw1/K;

    .line 43
    .line 44
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-interface {p1, v1, p0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1, v0}, Lw1/H;->n(Lw1/L;I)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
