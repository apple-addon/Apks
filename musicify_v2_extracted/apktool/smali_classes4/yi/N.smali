.class public final Lyi/N;
.super Lyi/Z;
.source "MusicApp"

# interfaces
.implements Lvi/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyi/N$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D:",
        "Ljava/lang/Object;",
        "E:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lyi/Z<",
        "TD;TE;TV;>;",
        "Lvi/h;"
    }
.end annotation


# instance fields
.field public final M:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lyi/E;LHi/T;)V
    .locals 1

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "descriptor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lyi/Z;-><init>(Lyi/E;LHi/T;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lai/m;->PUBLICATION:Lai/m;

    .line 15
    .line 16
    new-instance p2, Lyi/M;

    .line 17
    .line 18
    invoke-direct {p2, p0}, Lyi/M;-><init>(Lyi/N;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lyi/N;->M:Ljava/lang/Object;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final e()Lvi/h$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/N;->M:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lyi/N$a;

    .line 8
    .line 9
    return-object p0
.end method
