.class public final LWi/k;
.super LWi/j$a;
.source "MusicApp"


# instance fields
.field public final b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ldj/f;",
            "Lij/g<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final synthetic c:LWi/j;

.field public final synthetic d:LEi/e;

.field public final synthetic e:Ldj/b;

.field public final synthetic f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LFi/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:LEi/b0;


# direct methods
.method public constructor <init>(LWi/j;LEi/e;Ldj/b;Ljava/util/List;LEi/b0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWi/j;",
            "LEi/e;",
            "Ldj/b;",
            "Ljava/util/List<",
            "LFi/b;",
            ">;",
            "LEi/b0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWi/k;->c:LWi/j;

    .line 2
    .line 3
    iput-object p2, p0, LWi/k;->d:LEi/e;

    .line 4
    .line 5
    iput-object p3, p0, LWi/k;->e:Ldj/b;

    .line 6
    .line 7
    iput-object p4, p0, LWi/k;->f:Ljava/util/List;

    .line 8
    .line 9
    iput-object p5, p0, LWi/k;->g:LEi/b0;

    .line 10
    .line 11
    invoke-direct {p0, p1}, LWi/j$a;-><init>(LWi/j;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LWi/k;->b:Ljava/util/HashMap;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    iget-object v0, p0, LWi/k;->b:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v1, p0, LWi/k;->c:LWi/j;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, LWi/k;->e:Ldj/b;

    .line 9
    .line 10
    const-string v3, "arguments"

    .line 11
    .line 12
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, LAi/b;->b:Ldj/b;

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ldj/b;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/4 v4, 0x0

    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const-string v3, "value"

    .line 26
    .line 27
    invoke-static {v3}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    instance-of v5, v3, Lij/t;

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    if-eqz v5, :cond_1

    .line 39
    .line 40
    check-cast v3, Lij/t;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move-object v3, v6

    .line 44
    :goto_0
    if-nez v3, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    iget-object v3, v3, Lij/g;->a:Ljava/lang/Object;

    .line 48
    .line 49
    instance-of v5, v3, Lij/t$a$b;

    .line 50
    .line 51
    if-eqz v5, :cond_3

    .line 52
    .line 53
    move-object v6, v3

    .line 54
    check-cast v6, Lij/t$a$b;

    .line 55
    .line 56
    :cond_3
    if-nez v6, :cond_4

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    iget-object v3, v6, Lij/t$a$b;->a:Lij/f;

    .line 60
    .line 61
    iget-object v3, v3, Lij/f;->a:Ldj/b;

    .line 62
    .line 63
    invoke-virtual {v1, v3}, LWi/f;->o(Ldj/b;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    :goto_1
    if-eqz v4, :cond_5

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_5
    invoke-virtual {v1, v2}, LWi/f;->o(Ldj/b;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_6

    .line 75
    .line 76
    :goto_2
    return-void

    .line 77
    :cond_6
    new-instance v1, LFi/c;

    .line 78
    .line 79
    iget-object v2, p0, LWi/k;->d:LEi/e;

    .line 80
    .line 81
    invoke-interface {v2}, LEi/e;->m()Luj/H;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    iget-object v3, p0, LWi/k;->g:LEi/b0;

    .line 86
    .line 87
    invoke-direct {v1, v2, v0, v3}, LFi/c;-><init>(Luj/H;Ljava/util/Map;LEi/b0;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, p0, LWi/k;->f:Ljava/util/List;

    .line 91
    .line 92
    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    return-void
.end method
