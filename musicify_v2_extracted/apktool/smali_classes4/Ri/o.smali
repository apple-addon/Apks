.class public final LRi/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Lnj/m;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lnj/m;I)V
    .locals 0

    .line 1
    iput p3, p0, LRi/o;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/o;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LRi/o;->c:Lnj/m;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LRi/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRi/o;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lsj/q$b;

    .line 9
    .line 10
    iget-object v0, v0, Lsj/q$b;->a:Ljava/util/LinkedHashMap;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object p0, p0, LRi/o;->c:Lnj/m;

    .line 17
    .line 18
    check-cast p0, Lsj/q;

    .line 19
    .line 20
    invoke-virtual {p0}, Lsj/q;->o()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/lang/Iterable;

    .line 25
    .line 26
    invoke-static {v0, p0}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :pswitch_0
    iget-object v0, p0, LRi/o;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, LQi/i;

    .line 34
    .line 35
    iget-object v1, v0, LQi/i;->a:LQi/c;

    .line 36
    .line 37
    iget-object p0, p0, LRi/o;->c:Lnj/m;

    .line 38
    .line 39
    check-cast p0, LRi/v;

    .line 40
    .line 41
    iget-object p0, p0, LRi/v;->n:LEi/e;

    .line 42
    .line 43
    iget-object v1, v1, LQi/c;->x:Llj/d;

    .line 44
    .line 45
    invoke-interface {v1, p0, v0}, Llj/d;->c(LEi/e;LQi/i;)Ljava/util/ArrayList;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
