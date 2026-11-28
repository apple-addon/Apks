.class public final LEi/L;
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
    iput p2, p0, LEi/L;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LEi/L;->b:Ljava/lang/Object;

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
    const-string v0, "it"

    .line 2
    .line 3
    iget-object v1, p0, LEi/L;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LEi/L;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, LYi/p;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast v1, Lqj/N;

    .line 16
    .line 17
    iget-object p0, v1, Lqj/N;->a:Lqj/n;

    .line 18
    .line 19
    iget-object p0, p0, Lqj/n;->d:Laj/g;

    .line 20
    .line 21
    invoke-static {p1, p0}, Laj/f;->a(LYi/p;Laj/g;)LYi/p;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 27
    .line 28
    new-instance p0, Ljava/lang/RuntimeException;

    .line 29
    .line 30
    const-string p1, "The request was cancelled"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast v1, LNj/l;

    .line 36
    .line 37
    invoke-virtual {v1, p0}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_1
    check-cast p1, LVi/Z$a$a;

    .line 44
    .line 45
    const-string p0, "$this$function"

    .line 46
    .line 47
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sget-object p0, LVi/Q;->b:LVi/h;

    .line 51
    .line 52
    sget-object v0, LVi/Q;->c:LVi/h;

    .line 53
    .line 54
    filled-new-array {p0, v0}, [LVi/h;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast v1, Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p1, v1, p0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :pswitch_2
    check-cast p1, Ldj/c;

    .line 67
    .line 68
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, p1, Ldj/c;->a:Ldj/d;

    .line 72
    .line 73
    invoke-virtual {p0}, Ldj/d;->c()Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_0

    .line 78
    .line 79
    invoke-virtual {p1}, Ldj/c;->b()Ldj/c;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast v1, Ldj/c;

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Ldj/c;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz p0, :cond_0

    .line 90
    .line 91
    const/4 p0, 0x1

    .line 92
    goto :goto_0

    .line 93
    :cond_0
    const/4 p0, 0x0

    .line 94
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
