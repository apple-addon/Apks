.class public final Lik/c;
.super Lde/f;
.source "MusicApp"


# instance fields
.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lvi/d<",
            "*>;+",
            "Lik/a;",
            ">;",
            "Ljava/util/Map<",
            "Lvi/d<",
            "*>;+",
            "Ljava/util/Map<",
            "Lvi/d<",
            "*>;+",
            "Lbk/c<",
            "*>;>;>;",
            "Ljava/util/Map<",
            "Lvi/d<",
            "*>;+",
            "Loi/l<",
            "*+",
            "Lbk/j<",
            "*>;>;>;",
            "Ljava/util/Map<",
            "Lvi/d<",
            "*>;+",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lbk/c<",
            "*>;>;>;",
            "Ljava/util/Map<",
            "Lvi/d<",
            "*>;+",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "+",
            "Lbk/b<",
            "*>;>;>;Z)V"
        }
    .end annotation

    .line 1
    const-string p6, "class2ContextualFactory"

    .line 2
    .line 3
    invoke-static {p1, p6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p6, "polyBase2Serializers"

    .line 7
    .line 8
    invoke-static {p2, p6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p6, "polyBase2DefaultSerializerProvider"

    .line 12
    .line 13
    invoke-static {p3, p6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p6, "polyBase2NamedSerializers"

    .line 17
    .line 18
    invoke-static {p4, p6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p6, "polyBase2DefaultDeserializerProvider"

    .line 22
    .line 23
    invoke-static {p5, p6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/16 p6, 0x14

    .line 27
    .line 28
    invoke-direct {p0, p6}, Lde/f;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lik/c;->b:Ljava/lang/Object;

    .line 32
    .line 33
    iput-object p2, p0, Lik/c;->c:Ljava/lang/Object;

    .line 34
    .line 35
    iput-object p3, p0, Lik/c;->d:Ljava/lang/Object;

    .line 36
    .line 37
    iput-object p4, p0, Lik/c;->e:Ljava/lang/Object;

    .line 38
    .line 39
    iput-object p5, p0, Lik/c;->f:Ljava/lang/Object;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final Q0(Lvi/d;Ljava/util/List;)Lbk/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lvi/d<",
            "TT;>;",
            "Ljava/util/List<",
            "+",
            "Lbk/c<",
            "*>;>;)",
            "Lbk/c<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "kClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeArgumentsSerializers"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lik/c;->b:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lik/a;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lik/a;->a(Ljava/util/List;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object p0, p1

    .line 28
    :goto_0
    if-eqz p0, :cond_1

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    return-object p1
.end method

.method public final R0(Ljava/lang/String;Lvi/d;)Lbk/b;
    .locals 2

    .line 1
    const-string v0, "baseClass"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lik/c;->e:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Map;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lbk/c;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v0, v1

    .line 25
    :goto_0
    if-eqz v0, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move-object v0, v1

    .line 29
    :goto_1
    if-eqz v0, :cond_2

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_2
    iget-object p0, p0, Lik/c;->f:Ljava/lang/Object;

    .line 33
    .line 34
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const/4 p2, 0x1

    .line 39
    invoke-static {p2, p0}, Lkotlin/jvm/internal/J;->e(ILjava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_3

    .line 44
    .line 45
    check-cast p0, Loi/l;

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move-object p0, v1

    .line 49
    :goto_2
    if-eqz p0, :cond_4

    .line 50
    .line 51
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Lbk/b;

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_4
    return-object v1
.end method

.method public final S0(Lvi/d;Ljava/lang/Object;)Lbk/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lvi/d<",
            "-TT;>;TT;)",
            "Lbk/j<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "baseClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Lvi/d;->c(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_3

    .line 19
    :cond_0
    iget-object v0, p0, Lik/c;->c:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/util/Map;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 34
    .line 35
    invoke-virtual {v3, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lbk/c;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object v0, v1

    .line 47
    :goto_0
    if-eqz v0, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-object v0, v1

    .line 51
    :goto_1
    if-eqz v0, :cond_3

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_3
    iget-object p0, p0, Lik/c;->d:Ljava/lang/Object;

    .line 55
    .line 56
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const/4 p1, 0x1

    .line 61
    invoke-static {p1, p0}, Lkotlin/jvm/internal/J;->e(ILjava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    check-cast p0, Loi/l;

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    move-object p0, v1

    .line 71
    :goto_2
    if-eqz p0, :cond_5

    .line 72
    .line 73
    invoke-interface {p0, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    check-cast p0, Lbk/j;

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_5
    :goto_3
    return-object v1
.end method
