.class public final Lyi/J;
.super Lyi/X;
.source "MusicApp"

# interfaces
.implements Lvi/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyi/J$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lyi/X<",
        "TV;>;",
        "Lvi/i<",
        "TV;>;"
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

    .line 1
    invoke-direct {p0, p1, p2}, Lyi/X;-><init>(Lyi/E;LHi/T;)V

    .line 2
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    new-instance p2, Lyi/I;

    invoke-direct {p2, p0}, Lyi/I;-><init>(Lyi/J;)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p1

    iput-object p1, p0, Lyi/J;->M:Ljava/lang/Object;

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

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lyi/X;-><init>(Lyi/E;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    new-instance p2, Lyi/I;

    invoke-direct {p2, p0}, Lyi/I;-><init>(Lyi/J;)V

    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    move-result-object p1

    iput-object p1, p0, Lyi/J;->M:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final e()Lvi/h$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/J;->M:Ljava/lang/Object;

    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lyi/J$a;

    return-object p0
.end method

.method public final e()Lvi/i$a;
    .locals 0

    .line 2
    iget-object p0, p0, Lyi/J;->M:Ljava/lang/Object;

    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lyi/J$a;

    return-object p0
.end method
