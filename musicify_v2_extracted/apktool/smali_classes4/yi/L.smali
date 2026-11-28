.class public final Lyi/L;
.super Lyi/Y;
.source "MusicApp"

# interfaces
.implements Lvi/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyi/L$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lyi/Y<",
        "TT;TV;>;",
        "Lvi/j<",
        "TT;TV;>;"
    }
.end annotation


# instance fields
.field public final M:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lyi/E;LHi/T;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2}, Lyi/Y;-><init>(Lyi/E;LHi/T;)V

    .line 4
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    new-instance p2, Lyi/K;

    invoke-direct {p2, p0}, Lyi/K;-><init>(Lyi/L;)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p1

    iput-object p1, p0, Lyi/L;->M:Ljava/lang/Object;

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
    invoke-direct {p0, p1, p2, p3, p4}, Lyi/Y;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    new-instance p2, Lyi/K;

    invoke-direct {p2, p0}, Lyi/K;-><init>(Lyi/L;)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p1

    iput-object p1, p0, Lyi/L;->M:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final e()Lvi/h$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/L;->M:Ljava/lang/Object;

    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lyi/L$a;

    return-object p0
.end method

.method public final e()Lvi/j$a;
    .locals 0

    .line 2
    iget-object p0, p0, Lyi/L;->M:Ljava/lang/Object;

    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lyi/L$a;

    return-object p0
.end method
