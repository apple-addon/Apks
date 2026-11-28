.class public final Lm1/K;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/q<",
        "Lz0/j1<",
        "Lo1/g;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO0/i;


# direct methods
.method public constructor <init>(LO0/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/K;->a:LO0/i;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/j1;

    .line 2
    .line 3
    iget-object p1, p1, Lz0/j1;->a:Lz0/n;

    .line 4
    .line 5
    check-cast p2, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    invoke-interface {p2}, Lz0/n;->m()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    iget-object p0, p0, Lm1/K;->a:LO0/i;

    .line 21
    .line 22
    invoke-static {p0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const p2, 0x1e65194f

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, p2}, Lz0/n;->z(I)V

    .line 30
    .line 31
    .line 32
    sget-object p2, Lo1/g;->I:Lo1/g$a;

    .line 33
    .line 34
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 38
    .line 39
    invoke-static {p0, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    sget-object p2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 47
    .line 48
    invoke-static {p1, p0, p2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Lz0/n;->N()V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
