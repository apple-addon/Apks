.class public final synthetic LSb/d6;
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
    iput p2, p0, LSb/d6;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/d6;->b:Ljava/lang/String;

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
    iget v0, p0, LSb/d6;->a:I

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
    iget-object p0, p0, LSb/d6;->b:Ljava/lang/String;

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
    iget-object p0, p0, LSb/d6;->b:Ljava/lang/String;

    .line 26
    .line 27
    check-cast p1, Lo5/a;

    .line 28
    .line 29
    const-string v0, "_connection"

    .line 30
    .line 31
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v0, "UPDATE workspec SET run_attempt_count=0 WHERE id=?"

    .line 35
    .line 36
    invoke-interface {p1, v0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x1

    .line 41
    :try_start_0
    invoke-interface {v0, v1, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v0}, Lo5/c;->H0()Z

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, LD0/n;->g(Lo5/a;)I

    .line 48
    .line 49
    .line 50
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 52
    .line 53
    .line 54
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :catchall_0
    move-exception p0

    .line 60
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :pswitch_1
    check-cast p1, Lw1/L;

    .line 65
    .line 66
    const-string v0, "$this$semantics"

    .line 67
    .line 68
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-static {p1, v0}, Lw1/H;->n(Lw1/L;I)V

    .line 73
    .line 74
    .line 75
    iget-object p0, p0, LSb/d6;->b:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {p0, p1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 78
    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
