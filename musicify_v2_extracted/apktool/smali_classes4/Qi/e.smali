.class public final LQi/e;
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
    iput p2, p0, LQi/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LQi/e;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LQi/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LQi/e;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, LVi/Z$a$a;

    .line 9
    .line 10
    const-string p0, "$this$function"

    .line 11
    .line 12
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, LVi/Q;->b:LVi/h;

    .line 16
    .line 17
    filled-new-array {p0}, [LVi/h;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 24
    .line 25
    .line 26
    filled-new-array {p0}, [LVi/h;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p1, v0, p0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 31
    .line 32
    .line 33
    sget-object p0, LVi/Q;->a:LVi/h;

    .line 34
    .line 35
    filled-new-array {p0}, [LVi/h;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p1, v0, p0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_0
    check-cast p1, LUi/a;

    .line 46
    .line 47
    const-string p0, "annotation"

    .line 48
    .line 49
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, LOi/d;->a:Ldj/f;

    .line 53
    .line 54
    check-cast v0, LQi/f;

    .line 55
    .line 56
    iget-object p0, v0, LQi/f;->a:LQi/i;

    .line 57
    .line 58
    iget-boolean v0, v0, LQi/f;->c:Z

    .line 59
    .line 60
    invoke-static {p0, p1, v0}, LOi/d;->b(LQi/i;LUi/a;Z)LPi/g;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
