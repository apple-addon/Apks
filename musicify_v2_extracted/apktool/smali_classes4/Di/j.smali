.class public final LDi/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LDi/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LDi/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LDi/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LDi/j;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lyi/Y;

    .line 9
    .line 10
    invoke-virtual {v0}, Lyi/a0;->v()Ljava/lang/reflect/Member;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast v0, Lnj/q;

    .line 16
    .line 17
    iget-object p0, v0, Lnj/q;->b:Lsj/j;

    .line 18
    .line 19
    invoke-static {p0}, Lgj/g;->f(LHi/d;)LHi/X;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget-object v0, v0, Lnj/q;->b:Lsj/j;

    .line 24
    .line 25
    invoke-static {v0}, Lgj/g;->g(LHi/d;)LHi/X;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x2

    .line 30
    new-array v1, v1, [LEi/a0;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    aput-object p0, v1, v2

    .line 34
    .line 35
    const/4 p0, 0x1

    .line 36
    aput-object v0, v1, p0

    .line 37
    .line 38
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :pswitch_1
    check-cast v0, LDi/k;

    .line 44
    .line 45
    iget-object p0, v0, LDi/k;->f:LDi/i;

    .line 46
    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0}, LDi/i;->invoke()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, LDi/k$b;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    iput-object v1, v0, LDi/k;->f:LDi/i;

    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 60
    .line 61
    const-string v0, "JvmBuiltins instance has not been initialized properly"

    .line 62
    .line 63
    invoke-direct {p0, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
