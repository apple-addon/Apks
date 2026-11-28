.class public final LH/O;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/q<",
        "Lm1/d0;",
        "Lm1/Z;",
        "LO1/a;",
        "Lm1/b0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;LI/C0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;",
            "LI/C0<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/O;->a:Loi/l;

    .line 2
    .line 3
    iput-object p2, p0, LH/O;->b:LI/C0;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lm1/d0;

    .line 2
    .line 3
    check-cast p2, Lm1/Z;

    .line 4
    .line 5
    check-cast p3, LO1/a;

    .line 6
    .line 7
    iget-wide v0, p3, LO1/a;->a:J

    .line 8
    .line 9
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p1}, Lm1/v;->k0()Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    const-wide v0, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    const/16 v2, 0x20

    .line 23
    .line 24
    if-eqz p3, :cond_0

    .line 25
    .line 26
    iget-object p3, p0, LH/O;->b:LI/C0;

    .line 27
    .line 28
    iget-object p3, p3, LI/C0;->d:Lz0/C0;

    .line 29
    .line 30
    invoke-virtual {p3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    iget-object p0, p0, LH/O;->a:Loi/l;

    .line 35
    .line 36
    invoke-interface {p0, p3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_0

    .line 47
    .line 48
    const-wide/16 v3, 0x0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget p0, p2, Lm1/y0;->a:I

    .line 52
    .line 53
    iget p3, p2, Lm1/y0;->b:I

    .line 54
    .line 55
    int-to-long v3, p0

    .line 56
    shl-long/2addr v3, v2

    .line 57
    int-to-long v5, p3

    .line 58
    and-long/2addr v5, v0

    .line 59
    or-long/2addr v3, v5

    .line 60
    :goto_0
    shr-long v5, v3, v2

    .line 61
    .line 62
    long-to-int p0, v5

    .line 63
    and-long/2addr v0, v3

    .line 64
    long-to-int p3, v0

    .line 65
    new-instance v0, LH/N;

    .line 66
    .line 67
    invoke-direct {v0, p2}, LH/N;-><init>(Lm1/y0;)V

    .line 68
    .line 69
    .line 70
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 71
    .line 72
    invoke-interface {p1, p0, p3, p2, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method
