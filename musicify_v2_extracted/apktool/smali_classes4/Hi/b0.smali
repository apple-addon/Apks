.class public final LHi/b0;
.super LHi/D;
.source "MusicApp"

# interfaces
.implements LHi/Z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LHi/b0$a;
    }
.end annotation


# static fields
.field public static final k0:LHi/b0$a;

.field public static final synthetic l0:[Lvi/l;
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
.field public final g0:Ltj/l;

.field public final h0:LEi/f0;

.field public final i0:Ltj/j;

.field public j0:LEi/d;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LHi/b0;

    .line 4
    .line 5
    const-string v2, "withDispatchReceiver"

    .line 6
    .line 7
    const-string v3, "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"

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
    sput-object v1, LHi/b0;->l0:[Lvi/l;

    .line 25
    .line 26
    new-instance v0, LHi/b0$a;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    sput-object v0, LHi/b0;->k0:LHi/b0$a;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>(Ltj/l;LEi/f0;LEi/d;LHi/Z;LFi/g;LEi/b$a;LEi/b0;)V
    .locals 7

    .line 1
    sget-object v6, Ldj/h;->e:Ldj/f;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v1, p6

    .line 8
    move-object v4, p7

    .line 9
    invoke-direct/range {v0 .. v6}, LHi/D;-><init>(LEi/b$a;LEi/k;LEi/v;LEi/b0;LFi/g;Ldj/f;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LHi/b0;->g0:Ltj/l;

    .line 13
    .line 14
    iput-object v2, v0, LHi/b0;->h0:LEi/f0;

    .line 15
    .line 16
    invoke-interface {v2}, LEi/A;->X()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    iput-boolean p0, v0, LHi/D;->U:Z

    .line 21
    .line 22
    new-instance p0, LHi/a0;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-direct {p0, v0, p2, p3}, LHi/a0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, p0}, Ltj/l;->b(Loi/a;)Ltj/c$f;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    iput-object p0, v0, LHi/b0;->i0:Ltj/j;

    .line 33
    .line 34
    iput-object p3, v0, LHi/b0;->j0:LEi/d;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final bridge synthetic E(LEi/e;LEi/B;LEi/p;LEi/b$a;)LEi/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LHi/b0;->W0(LEi/e;LEi/B;LEi/p;LEi/b$a;)LHi/Z;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge synthetic L0()LEi/n;
    .locals 0

    .line 1
    invoke-virtual {p0}, LHi/b0;->X0()LHi/Z;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge synthetic M0(LEi/e;LEi/B;LEi/p;LEi/b$a;)LEi/v;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LHi/b0;->W0(LEi/e;LEi/B;LEi/p;LEi/b$a;)LHi/Z;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final N0(LEi/b$a;LEi/k;LEi/v;LEi/b0;LFi/g;Ldj/f;)LHi/D;
    .locals 8

    .line 1
    const-string p3, "newOwner"

    .line 2
    .line 3
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "kind"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "annotations"

    .line 12
    .line 13
    invoke-static {p5, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v6, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 17
    .line 18
    if-eq p1, v6, :cond_0

    .line 19
    .line 20
    sget-object p2, LEi/b$a;->SYNTHESIZED:LEi/b$a;

    .line 21
    .line 22
    :cond_0
    new-instance v0, LHi/b0;

    .line 23
    .line 24
    iget-object v3, p0, LHi/b0;->j0:LEi/d;

    .line 25
    .line 26
    iget-object v1, p0, LHi/b0;->g0:Ltj/l;

    .line 27
    .line 28
    iget-object v2, p0, LHi/b0;->h0:LEi/f0;

    .line 29
    .line 30
    move-object v4, p0

    .line 31
    move-object v7, p4

    .line 32
    move-object v5, p5

    .line 33
    invoke-direct/range {v0 .. v7}, LHi/b0;-><init>(Ltj/l;LEi/f0;LEi/d;LHi/Z;LFi/g;LEi/b$a;LEi/b0;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public final R()LEi/d;
    .locals 0

    .line 1
    iget-object p0, p0, LHi/b0;->j0:LEi/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final W0(LEi/e;LEi/B;LEi/p;LEi/b$a;)LHi/Z;
    .locals 1

    .line 1
    const-string v0, "newOwner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "visibility"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "kind"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Luj/k0;->b:Luj/k0;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LHi/D;->R0(Luj/k0;)LHi/D$a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    iput-object p1, p0, LHi/D$a;->b:LEi/k;

    .line 23
    .line 24
    iput-object p2, p0, LHi/D$a;->c:LEi/B;

    .line 25
    .line 26
    iput-object p3, p0, LHi/D$a;->d:LEi/r;

    .line 27
    .line 28
    iput-object p4, p0, LHi/D$a;->f:LEi/b$a;

    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    iput-boolean p1, p0, LHi/D$a;->m:Z

    .line 32
    .line 33
    iget-object p1, p0, LHi/D$a;->x:LHi/D;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, LHi/D;->O0(LHi/D$a;)LHi/D;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string p1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    .line 40
    .line 41
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast p0, LHi/Z;

    .line 45
    .line 46
    return-object p0
.end method

.method public final X0()LHi/Z;
    .locals 1

    .line 1
    invoke-super {p0}, LHi/D;->a()LEi/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast p0, LHi/Z;

    .line 11
    .line 12
    return-object p0
.end method

.method public final Y0(Luj/k0;)LHi/b0;
    .locals 1

    .line 1
    const-string v0, "substitutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LHi/D;->b(Luj/k0;)LEi/v;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast p1, LHi/b0;

    .line 16
    .line 17
    iget-object v0, p1, LHi/D;->g:Luj/z;

    .line 18
    .line 19
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Luj/k0;->d(Luj/z;)Luj/k0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object p0, p0, LHi/b0;->j0:LEi/d;

    .line 27
    .line 28
    invoke-interface {p0}, LEi/d;->a()LEi/d;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0, v0}, LEi/d;->b(Luj/k0;)LEi/d;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-nez p0, :cond_0

    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    return-object p0

    .line 40
    :cond_0
    iput-object p0, p1, LHi/b0;->j0:LEi/d;

    .line 41
    .line 42
    return-object p1
.end method

.method public final bridge synthetic a()LEi/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LHi/b0;->X0()LHi/Z;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic a()LEi/b;
    .locals 0

    .line 2
    invoke-virtual {p0}, LHi/b0;->X0()LHi/Z;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic a()LEi/k;
    .locals 0

    .line 3
    invoke-virtual {p0}, LHi/b0;->X0()LHi/Z;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic a()LEi/v;
    .locals 0

    .line 4
    invoke-virtual {p0}, LHi/b0;->X0()LHi/Z;

    move-result-object p0

    return-object p0
.end method

.method public final a0()Z
    .locals 0

    .line 1
    iget-object p0, p0, LHi/b0;->j0:LEi/d;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/j;->a0()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final bridge synthetic b(Luj/k0;)LEi/j;
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final bridge synthetic b(Luj/k0;)LEi/l;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LHi/b0;->Y0(Luj/k0;)LHi/b0;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic b(Luj/k0;)LEi/v;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LHi/b0;->Y0(Luj/k0;)LHi/b0;

    move-result-object p0

    return-object p0
.end method

.method public final b0()LEi/e;
    .locals 1

    .line 1
    iget-object p0, p0, LHi/b0;->j0:LEi/d;

    .line 2
    .line 3
    invoke-interface {p0}, LEi/j;->b0()LEi/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getConstructedClass(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final d()LEi/i;
    .locals 0

    .line 1
    iget-object p0, p0, LHi/b0;->h0:LEi/f0;

    return-object p0
.end method

.method public final d()LEi/k;
    .locals 0

    .line 2
    iget-object p0, p0, LHi/b0;->h0:LEi/f0;

    return-object p0
.end method

.method public final getReturnType()Luj/z;
    .locals 0

    .line 1
    iget-object p0, p0, LHi/D;->g:Luj/z;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
