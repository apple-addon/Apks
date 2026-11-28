.class public final LHi/b;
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
    iput p2, p0, LHi/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LHi/b;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget v0, p0, LHi/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LHi/b;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/y;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/y;->B()LEi/e;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, LEi/e;->j0()Lnj/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "getStaticScope(...)"

    .line 19
    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, Lyi/E$c;->DECLARED:Lyi/E$c;

    .line 24
    .line 25
    invoke-virtual {p0, v0, v1}, Lyi/E;->r(Lnj/l;Lyi/E$c;)Ljava/util/Collection;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_0
    iget-object p0, p0, LHi/b;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, LRi/v;

    .line 33
    .line 34
    invoke-virtual {p0}, LRi/L;->a()Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0}, LRi/L;->c()Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/Iterable;

    .line 43
    .line 44
    invoke-static {v0, p0}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :pswitch_1
    new-instance v0, Lnj/h;

    .line 50
    .line 51
    iget-object p0, p0, LHi/b;->b:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, LHi/d;

    .line 54
    .line 55
    invoke-virtual {p0}, LHi/d;->W()Lnj/l;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {v0, p0}, Lnj/h;-><init>(Lnj/l;)V

    .line 60
    .line 61
    .line 62
    return-object v0

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
