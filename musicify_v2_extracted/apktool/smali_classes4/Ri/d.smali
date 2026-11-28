.class public final LRi/d;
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
    iput p2, p0, LRi/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/d;->b:Ljava/lang/Object;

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
    .locals 6

    .line 1
    iget v0, p0, LRi/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRi/d;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lsj/j;

    .line 9
    .line 10
    invoke-static {p0}, LEi/k0;->g(LEi/i;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    iget-object p0, p0, LRi/d;->b:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, LRi/e;

    .line 18
    .line 19
    iget-object v0, p0, LRi/e;->c:LRi/z;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    sget-object v1, LRi/z;->H:[Lvi/l;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    aget-object v1, v1, v2

    .line 28
    .line 29
    iget-object v0, v0, LRi/z;->k:Ltj/i;

    .line 30
    .line 31
    invoke-static {v0, v1}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/util/Map;

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Iterable;

    .line 42
    .line 43
    new-instance v1, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, LWi/u;

    .line 63
    .line 64
    iget-object v4, p0, LRi/e;->b:LQi/i;

    .line 65
    .line 66
    iget-object v4, v4, LQi/i;->a:LQi/c;

    .line 67
    .line 68
    iget-object v5, p0, LRi/e;->c:LRi/z;

    .line 69
    .line 70
    iget-object v4, v4, LQi/c;->d:LWi/m;

    .line 71
    .line 72
    invoke-virtual {v4, v5, v3}, LWi/m;->a(LEi/I;LWi/u;)Lsj/t;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    if-eqz v3, :cond_0

    .line 77
    .line 78
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    invoke-static {v1}, LCj/a;->b(Ljava/util/ArrayList;)LDj/d;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    new-array v0, v2, [Lnj/l;

    .line 87
    .line 88
    invoke-virtual {p0, v0}, LDj/d;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, [Lnj/l;

    .line 93
    .line 94
    return-object p0

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
