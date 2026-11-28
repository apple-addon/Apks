.class public final LS1/f;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/t0;


# direct methods
.method public constructor <init>(Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/f;->a:Lz0/t0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 v0, p2, 0x3

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x2

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    move v0, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

    .line 19
    :goto_0
    and-int/2addr p2, v3

    .line 20
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 33
    .line 34
    if-ne v0, v2, :cond_1

    .line 35
    .line 36
    sget-object v0, LS1/e;->a:LS1/e;

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    check-cast v0, Loi/l;

    .line 42
    .line 43
    invoke-static {p2, v1, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    iget-object p0, p0, LS1/f;->a:Lz0/t0;

    .line 48
    .line 49
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Loi/p;

    .line 54
    .line 55
    invoke-static {p2, p0, p1, v1}, LS1/j;->b(LO0/i;Loi/p;Lz0/n;I)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    invoke-interface {p1}, Lz0/n;->I()V

    .line 60
    .line 61
    .line 62
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
