.class public final LRi/J;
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
    iput p2, p0, LRi/J;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/J;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LRi/J;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LRi/J;->a:I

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
    move-result-object p0

    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v0, p0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_0
    check-cast p1, Ldj/f;

    .line 30
    .line 31
    const-string p0, "name"

    .line 32
    .line 33
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance p0, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    check-cast v0, LRi/L;

    .line 42
    .line 43
    iget-object v1, v0, LRi/L;->g:Ltj/h;

    .line 44
    .line 45
    invoke-interface {v1, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {p0, v1}, LB3/h;->e(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p1, p0}, LRi/L;->n(Ldj/f;Ljava/util/ArrayList;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, LRi/L;->q()LEi/k;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    sget v1, Lgj/h;->a:I

    .line 60
    .line 61
    sget-object v1, LEi/f;->ANNOTATION_CLASS:LEi/f;

    .line 62
    .line 63
    invoke-static {p1, v1}, Lgj/h;->n(LEi/k;LEi/f;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_0

    .line 68
    .line 69
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    iget-object p1, v0, LRi/L;->b:LQi/i;

    .line 75
    .line 76
    iget-object v0, p1, LQi/i;->a:LQi/c;

    .line 77
    .line 78
    iget-object v0, v0, LQi/c;->r:LVi/Y;

    .line 79
    .line 80
    invoke-virtual {v0, p1, p0}, LVi/Y;->c(LQi/i;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    :goto_0
    return-object p0

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
