.class public Lyi/Y;
.super Lyi/a0;
.source "MusicApp"

# interfaces
.implements Lvi/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyi/Y$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lyi/a0<",
        "TV;>;",
        "Lvi/n<",
        "TT;TV;>;"
    }
.end annotation


# instance fields
.field public final H:Ljava/lang/Object;

.field public final L:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lyi/E;LHi/T;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2}, Lyi/a0;-><init>(Lyi/E;LHi/T;)V

    .line 5
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    new-instance p2, LDi/i;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, LDi/i;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p2

    iput-object p2, p0, Lyi/Y;->H:Ljava/lang/Object;

    .line 6
    new-instance p2, LDi/j;

    const/4 v0, 0x2

    invoke-direct {p2, p0, v0}, LDi/j;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p1

    iput-object p1, p0, Lyi/Y;->L:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lyi/a0;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    new-instance p2, LDi/i;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, LDi/i;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p2

    iput-object p2, p0, Lyi/Y;->H:Ljava/lang/Object;

    .line 3
    new-instance p2, LDi/j;

    const/4 p3, 0x2

    invoke-direct {p2, p0, p3}, LDi/j;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p1

    iput-object p1, p0, Lyi/Y;->L:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TV;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyi/Y;->H:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lyi/Y$a;

    .line 8
    .line 9
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lyi/p;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final getDelegate(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lyi/Y;->L:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/reflect/Member;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Lyi/a0;->w(Ljava/lang/reflect/Member;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getGetter()Lvi/l$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/Y;->H:Ljava/lang/Object;

    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lyi/Y$a;

    return-object p0
.end method

.method public final getGetter()Lvi/n$a;
    .locals 0

    .line 2
    iget-object p0, p0, Lyi/Y;->H:Ljava/lang/Object;

    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lyi/Y$a;

    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lyi/Y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final y()Lyi/a0$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/Y;->H:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lyi/Y$a;

    .line 8
    .line 9
    return-object p0
.end method
