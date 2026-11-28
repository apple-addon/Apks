.class public final synthetic LU5/p;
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
    iput p2, p0, LU5/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/p;->b:Ljava/lang/String;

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
    iget v0, p0, LU5/p;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    const-string v0, "$this$semantics"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {p1, v0}, Lw1/H;->n(Lw1/L;I)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LU5/p;->b:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Lw1/L;

    .line 26
    .line 27
    iget-object p0, p0, LU5/p;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_1
    check-cast p1, Lw1/L;

    .line 36
    .line 37
    const-string v0, "$this$semantics"

    .line 38
    .line 39
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, p0, LU5/p;->b:Ljava/lang/String;

    .line 43
    .line 44
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_2
    iget-object p0, p0, LU5/p;->b:Ljava/lang/String;

    .line 51
    .line 52
    check-cast p1, Lo5/a;

    .line 53
    .line 54
    const-string v0, "_connection"

    .line 55
    .line 56
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v0, "DELETE FROM SystemIdInfo where work_spec_id=?"

    .line 60
    .line 61
    invoke-interface {p1, v0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const/4 v0, 0x1

    .line 66
    :try_start_0
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :catchall_0
    move-exception p0

    .line 79
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 80
    .line 81
    .line 82
    throw p0

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
