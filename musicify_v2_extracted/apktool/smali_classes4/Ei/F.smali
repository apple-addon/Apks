.class public final LEi/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LEi/F;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LEi/F;->b:Ljava/lang/Object;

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
    iget v0, p0, LEi/F;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p0, p0, LEi/F;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lqj/N;

    .line 15
    .line 16
    iget-object p0, p0, Lqj/N;->a:Lqj/n;

    .line 17
    .line 18
    iget-object v0, p0, Lqj/n;->b:Laj/c;

    .line 19
    .line 20
    invoke-static {v0, p1}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-boolean v0, p1, Ldj/b;->c:Z

    .line 25
    .line 26
    iget-object p0, p0, Lqj/n;->a:Lqj/l;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lqj/l;->b(Ldj/b;)LEi/e;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p0, p0, Lqj/l;->b:LEi/D;

    .line 36
    .line 37
    invoke-static {p0, p1}, LEi/u;->b(LEi/D;Ldj/b;)LEi/h;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_0
    return-object p0

    .line 42
    :pswitch_0
    check-cast p1, LVi/Z$a$a;

    .line 43
    .line 44
    const-string v0, "$this$function"

    .line 45
    .line 46
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 50
    .line 51
    filled-new-array {v0}, [LVi/h;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object p0, p0, LEi/F;->b:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1, p0, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 60
    .line 61
    .line 62
    filled-new-array {v0}, [LVi/h;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 67
    .line 68
    .line 69
    sget-object v0, LVi/Q;->a:LVi/h;

    .line 70
    .line 71
    filled-new-array {v0}, [LVi/h;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0

    .line 81
    :pswitch_1
    check-cast p1, Ldj/c;

    .line 82
    .line 83
    const-string v0, "fqName"

    .line 84
    .line 85
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance v0, LHi/u;

    .line 89
    .line 90
    iget-object p0, p0, LEi/F;->b:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p0, LEi/H;

    .line 93
    .line 94
    iget-object p0, p0, LEi/H;->b:LEi/D;

    .line 95
    .line 96
    invoke-direct {v0, p0, p1}, LHi/u;-><init>(LEi/D;Ldj/c;)V

    .line 97
    .line 98
    .line 99
    return-object v0

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
