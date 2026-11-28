.class public final Lyi/H;
.super Lyi/p;
.source "MusicApp"

# interfaces
.implements Lkotlin/jvm/internal/i;
.implements Lvi/g;
.implements Loi/a;
.implements Loi/l;
.implements Loi/b;
.implements Loi/c;
.implements Loi/d;
.implements Loi/e;
.implements Loi/f;
.implements Loi/g;
.implements Loi/h;
.implements Loi/i;
.implements Loi/j;
.implements Loi/k;
.implements Loi/p;
.implements Loi/m;
.implements Loi/n;
.implements Loi/o;
.implements Loi/q;
.implements Loi/r;
.implements Loi/s;
.implements Loi/t;
.implements Loi/u;
.implements Loi/v;
.implements Loi/w;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lyi/p<",
        "Ljava/lang/Object;",
        ">;",
        "Lkotlin/jvm/internal/i<",
        "Ljava/lang/Object;",
        ">;",
        "Lvi/g<",
        "Ljava/lang/Object;",
        ">;",
        "Loi/a;",
        "Loi/l;",
        "Loi/b;",
        "Loi/c;",
        "Loi/d;",
        "Loi/e;",
        "Loi/f;",
        "Loi/g;",
        "Loi/h;",
        "Loi/i;",
        "Loi/j;",
        "Loi/k;",
        "Loi/p;",
        "Loi/m;",
        "Loi/n;",
        "Loi/o;",
        "Loi/q;",
        "Loi/r;",
        "Loi/s;",
        "Loi/t;",
        "Loi/u;",
        "Loi/v;",
        "Loi/w;"
    }
.end annotation


# static fields
.field public static final synthetic y:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final g:Lyi/E;

.field public final h:Ljava/lang/String;

.field public final j:Ljava/lang/Object;

.field public final k:Lyi/j0$a;

.field public final l:Ljava/lang/Object;

.field public final x:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, Lyi/H;

    .line 4
    .line 5
    const-string v2, "descriptor"

    .line 6
    .line 7
    const-string v3, "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x1

    .line 20
    new-array v1, v1, [Lvi/l;

    .line 21
    .line 22
    aput-object v0, v1, v4

    .line 23
    .line 24
    sput-object v1, Lyi/H;->y:[Lvi/l;

    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Lyi/E;LEi/v;)V
    .locals 7

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-interface {p2}, LEi/k;->getName()Ldj/f;

    move-result-object v0

    invoke-virtual {v0}, Ldj/f;->e()Ljava/lang/String;

    move-result-object v3

    const-string v0, "asString(...)"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    invoke-static {p2}, Lyi/n0;->c(LEi/v;)Lyi/j;

    move-result-object v0

    invoke-virtual {v0}, Lyi/j;->a()Ljava/lang/String;

    move-result-object v4

    .line 10
    sget-object v6, Lkotlin/jvm/internal/c;->NO_RECEIVER:Ljava/lang/Object;

    move-object v1, p0

    move-object v2, p1

    move-object v5, p2

    .line 11
    invoke-direct/range {v1 .. v6}, Lyi/H;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;LEi/v;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;LEi/v;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lyi/p;-><init>()V

    .line 2
    iput-object p1, p0, Lyi/H;->g:Lyi/E;

    .line 3
    iput-object p3, p0, Lyi/H;->h:Ljava/lang/String;

    .line 4
    iput-object p5, p0, Lyi/H;->j:Ljava/lang/Object;

    .line 5
    new-instance p1, Lyi/F;

    invoke-direct {p1, p0, p2}, Lyi/F;-><init>(Lyi/H;Ljava/lang/String;)V

    invoke-static {p4, p1}, Lyi/j0;->a(LEi/b;Loi/a;)Lyi/j0$a;

    move-result-object p1

    iput-object p1, p0, Lyi/H;->k:Lyi/j0$a;

    .line 6
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    new-instance p2, Lyi/G;

    invoke-direct {p2, p0}, Lyi/G;-><init>(Lyi/H;)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p2

    iput-object p2, p0, Lyi/H;->l:Ljava/lang/Object;

    .line 7
    new-instance p2, Luj/b0;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, Luj/b0;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p1

    iput-object p1, p0, Lyi/H;->x:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    invoke-static {p1}, Lyi/p0;->b(Ljava/lang/Object;)Lyi/H;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v1, p0, Lyi/H;->g:Lyi/E;

    .line 10
    .line 11
    iget-object v2, p1, Lyi/H;->g:Lyi/E;

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lyi/H;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p1}, Lyi/H;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    iget-object v1, p0, Lyi/H;->h:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v2, p1, Lyi/H;->h:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    iget-object p0, p0, Lyi/H;->j:Ljava/lang/Object;

    .line 44
    .line 45
    iget-object p1, p1, Lyi/H;->j:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_1

    .line 52
    .line 53
    const/4 p0, 0x1

    .line 54
    return p0

    .line 55
    :cond_1
    return v0
.end method

.method public final getArity()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/H;->n()Lzi/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LGj/r;->f(Lzi/h;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/k;->getName()Ldj/f;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ldj/f;->e()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "asString(...)"

    .line 14
    .line 15
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lyi/H;->g:Lyi/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    invoke-virtual {p0}, Lyi/H;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    mul-int/lit8 v1, v1, 0x1f

    .line 19
    .line 20
    iget-object p0, p0, Lyi/H;->h:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    add-int/2addr p0, v1

    .line 27
    return p0
.end method

.method public final invoke()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    .line 1
    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p0, v0}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 3
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 4
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 5
    filled-new-array {p1, p2, p3, p4}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p0, p1}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final isExternal()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/A;->isExternal()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isInfix()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/v;->isInfix()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isInline()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/v;->isInline()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isOperator()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/v;->isOperator()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isSuspend()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LEi/v;->isSuspend()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final j(Ljava/lang/String;Ljava/lang/Boolean;LN/d;Ljava/lang/Object;Ljava/lang/Object;Lz0/n;Ljava/lang/Integer;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 2
    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move-object v6, p6

    .line 9
    move-object v7, p7

    .line 10
    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    filled-new-array {p1, p2, p3, p4, p5}, [Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final n()Lzi/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzi/h<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyi/H;->l:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lzi/h;

    .line 8
    .line 9
    return-object p0
.end method

.method public final o()Lyi/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/H;->g:Lyi/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Lzi/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzi/h<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyi/H;->x:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lzi/h;

    .line 8
    .line 9
    return-object p0
.end method

.method public final bridge synthetic r()LEi/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lyi/m0;->a:Lfj/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lyi/m0;->b(LEi/v;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final u()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lyi/H;->j:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v0, Lkotlin/jvm/internal/c;->NO_RECEIVER:Ljava/lang/Object;

    .line 4
    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final v(Ljava/lang/reflect/Constructor;LEi/v;Z)Lzi/i;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Constructor<",
            "*>;",
            "LEi/v;",
            "Z)",
            "Lzi/i<",
            "Ljava/lang/reflect/Constructor<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lyi/H;->j:Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "getGenericParameterTypes(...)"

    .line 4
    .line 5
    const-string v2, "getDeclaringClass(...)"

    .line 6
    .line 7
    const-string v3, "constructor"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    if-nez p3, :cond_9

    .line 11
    .line 12
    instance-of p3, p2, LEi/d;

    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    check-cast p2, LEi/d;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p2, v4

    .line 20
    :goto_0
    if-nez p2, :cond_1

    .line 21
    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_1
    invoke-interface {p2}, LEi/A;->getVisibility()LEi/r;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-static {p3}, LEi/q;->e(LEi/r;)Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-eqz p3, :cond_2

    .line 33
    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :cond_2
    invoke-interface {p2}, LEi/j;->b0()LEi/e;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    const-string v5, "getConstructedClass(...)"

    .line 41
    .line 42
    invoke-static {p3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p3}, Lgj/j;->f(LEi/k;)Z

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    if-eqz p3, :cond_3

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_3
    invoke-interface {p2}, LEi/j;->b0()LEi/e;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-static {p3}, Lgj/h;->q(LEi/k;)Z

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    if-eqz p3, :cond_4

    .line 62
    .line 63
    goto/16 :goto_2

    .line 64
    .line 65
    :cond_4
    invoke-interface {p2}, LEi/a;->g()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    const-string p3, "getValueParameters(...)"

    .line 70
    .line 71
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    check-cast p2, Ljava/lang/Iterable;

    .line 75
    .line 76
    instance-of p3, p2, Ljava/util/Collection;

    .line 77
    .line 78
    if-eqz p3, :cond_5

    .line 79
    .line 80
    move-object p3, p2

    .line 81
    check-cast p3, Ljava/util/Collection;

    .line 82
    .line 83
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    if-eqz p3, :cond_5

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    :cond_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    if-eqz p3, :cond_9

    .line 99
    .line 100
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    check-cast p3, LEi/n0;

    .line 105
    .line 106
    invoke-interface {p3}, LEi/m0;->getType()Luj/z;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    const-string v5, "getType(...)"

    .line 111
    .line 112
    invoke-static {p3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-static {p3}, LM5/c;->f(Luj/z;)Z

    .line 116
    .line 117
    .line 118
    move-result p3

    .line 119
    if-eqz p3, :cond_6

    .line 120
    .line 121
    invoke-virtual {p0}, Lyi/H;->u()Z

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    if-eqz p2, :cond_7

    .line 126
    .line 127
    new-instance p2, Lzi/i$a;

    .line 128
    .line 129
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-static {v0, p0}, LFd/d;->c(Ljava/lang/Object;LEi/b;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-direct {p2, p1, p0}, Lzi/i$a;-><init>(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    return-object p2

    .line 141
    :cond_7
    new-instance p0, Lzi/i$b;

    .line 142
    .line 143
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    .line 154
    .line 155
    .line 156
    move-result-object p3

    .line 157
    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    array-length v0, p3

    .line 161
    const/4 v1, 0x0

    .line 162
    const/4 v2, 0x1

    .line 163
    if-gt v0, v2, :cond_8

    .line 164
    .line 165
    new-array p3, v1, [Ljava/lang/reflect/Type;

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_8
    array-length v0, p3

    .line 169
    sub-int/2addr v0, v2

    .line 170
    invoke-static {p3, v1, v0}, Lla/f0;->n([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    :goto_1
    check-cast p3, [Ljava/lang/reflect/Type;

    .line 175
    .line 176
    invoke-direct {p0, p1, p2, v4, p3}, Lzi/i;-><init>(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;)V

    .line 177
    .line 178
    .line 179
    return-object p0

    .line 180
    :cond_9
    :goto_2
    invoke-virtual {p0}, Lyi/H;->u()Z

    .line 181
    .line 182
    .line 183
    move-result p2

    .line 184
    if-eqz p2, :cond_a

    .line 185
    .line 186
    new-instance p2, Lzi/i$c;

    .line 187
    .line 188
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-static {v0, p0}, LFd/d;->c(Ljava/lang/Object;LEi/b;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-direct {p2, p1, p0}, Lzi/i$c;-><init>(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    return-object p2

    .line 200
    :cond_a
    new-instance p0, Lzi/i$d;

    .line 201
    .line 202
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getDeclaringClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    move-result-object p3

    .line 216
    invoke-virtual {p3}, Ljava/lang/Class;->getDeclaringClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    if-eqz v0, :cond_b

    .line 221
    .line 222
    invoke-virtual {p3}, Ljava/lang/Class;->getModifiers()I

    .line 223
    .line 224
    .line 225
    move-result p3

    .line 226
    invoke-static {p3}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 227
    .line 228
    .line 229
    move-result p3

    .line 230
    if-nez p3, :cond_b

    .line 231
    .line 232
    move-object v4, v0

    .line 233
    :cond_b
    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    .line 234
    .line 235
    .line 236
    move-result-object p3

    .line 237
    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    invoke-direct {p0, p1, p2, v4, p3}, Lzi/i;-><init>(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;)V

    .line 241
    .line 242
    .line 243
    return-object p0
.end method

.method public final w(Ljava/lang/reflect/Method;Z)Lzi/i$g;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lyi/H;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Lzi/i$g$c;

    .line 8
    .line 9
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, LEi/a;->L()LEi/X;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Lyi/H;->j:Ljava/lang/Object;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1}, LEi/m0;->getType()Luj/z;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-static {v1}, Lgj/j;->c(Luj/z;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v3, 0x1

    .line 32
    if-ne v1, v3, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v4, "getParameterTypes(...)"

    .line 39
    .line 40
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ljava/lang/Class;

    .line 48
    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Class;->isInterface()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-ne v1, v3, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {p0}, Lyi/H;->x()LEi/v;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-static {v2, p0}, LFd/d;->c(Ljava/lang/Object;LEi/b;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    :goto_0
    invoke-direct {v0, p1, p2, v2}, Lzi/i$g$c;-><init>(Ljava/lang/reflect/Method;ZLjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_1
    new-instance p0, Lzi/i$g$g;

    .line 71
    .line 72
    invoke-direct {p0, p1}, Lzi/i$g$g;-><init>(Ljava/lang/reflect/Method;)V

    .line 73
    .line 74
    .line 75
    return-object p0
.end method

.method public final x()LEi/v;
    .locals 2

    .line 1
    sget-object v0, Lyi/H;->y:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, Lyi/H;->k:Lyi/j0$a;

    .line 7
    .line 8
    invoke-virtual {p0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "getValue(...)"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p0, LEi/v;

    .line 18
    .line 19
    return-object p0
.end method
