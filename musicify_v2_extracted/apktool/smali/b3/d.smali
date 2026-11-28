.class public final Lb3/d;
.super Lb3/e;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-direct {p0, v0, v1}, LX2/p;-><init>(II)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LX2/s$a;->a:LX2/s$a;

    .line 7
    .line 8
    iput-object v0, p0, Lb3/e;->d:LX2/s;

    .line 9
    .line 10
    new-instance v0, Lb3/g$b;

    .line 11
    .line 12
    invoke-direct {v0, v1}, Lb3/g$b;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lb3/e;->e:Lb3/g$b;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final b()LX2/k;
    .locals 4

    .line 1
    new-instance v0, Lb3/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lb3/d;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lb3/e;->d:LX2/s;

    .line 7
    .line 8
    iput-object v1, v0, Lb3/e;->d:LX2/s;

    .line 9
    .line 10
    iget-object v1, p0, Lb3/e;->e:Lb3/g$b;

    .line 11
    .line 12
    iput-object v1, v0, Lb3/e;->e:Lb3/g$b;

    .line 13
    .line 14
    iget-object v1, v0, LX2/p;->c:Ljava/util/ArrayList;

    .line 15
    .line 16
    iget-object p0, p0, LX2/p;->c:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v3, 0xa

    .line 21
    .line 22
    invoke-static {p0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, LX2/k;

    .line 44
    .line 45
    invoke-interface {v3}, LX2/k;->b()LX2/k;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 54
    .line 55
    .line 56
    return-object v0
.end method
