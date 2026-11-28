.class public final LW/f0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW/f0$a;,
        LW/f0$b;,
        LW/f0$c;
    }
.end annotation


# instance fields
.field public final a:LW/G0;

.field public final b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LW/A0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LAd/c;

.field public d:LW/D0;

.field public e:I

.field public f:I

.field public g:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LAd/c;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LAd/c;-><init>(I)V

    iput-object v0, p0, LW/f0;->c:LAd/c;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, LW/f0;->e:I

    .line 4
    iput v0, p0, LW/f0;->f:I

    return-void
.end method

.method public constructor <init>(LW/G0;Loi/l;)V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW/G0;",
            "Loi/l<",
            "-",
            "LW/A0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0}, LW/f0;-><init>()V

    .line 6
    iput-object p1, p0, LW/f0;->a:LW/G0;

    .line 7
    iput-object p2, p0, LW/f0;->b:Loi/l;

    return-void
.end method


# virtual methods
.method public final a(IJZLoi/l;)LW/f0$b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJZ",
            "Loi/l<",
            "-",
            "LW/f0$c;",
            "Lkotlin/Unit;",
            ">;)",
            "LW/f0$b;"
        }
    .end annotation

    .line 1
    iget-object v1, p0, LW/f0;->d:LW/D0;

    .line 2
    .line 3
    if-eqz v1, :cond_3

    .line 4
    .line 5
    new-instance v0, LW/D0$a;

    .line 6
    .line 7
    iget-object v6, v1, LW/D0;->c:LW/G0;

    .line 8
    .line 9
    instance-of v7, v6, LW/I0;

    .line 10
    .line 11
    if-eqz v7, :cond_0

    .line 12
    .line 13
    move-object v2, v6

    .line 14
    check-cast v2, LW/I0;

    .line 15
    .line 16
    :goto_0
    move-object v4, v2

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    iget-object v3, p0, LW/f0;->c:LAd/c;

    .line 21
    .line 22
    move v2, p1

    .line 23
    move-object v5, p5

    .line 24
    invoke-direct/range {v0 .. v5}, LW/D0$a;-><init>(LW/D0;ILAd/c;LW/I0;Loi/l;)V

    .line 25
    .line 26
    .line 27
    new-instance p0, LO1/a;

    .line 28
    .line 29
    invoke-direct {p0, p2, p3}, LO1/a;-><init>(J)V

    .line 30
    .line 31
    .line 32
    iput-object p0, v0, LW/D0$a;->e:LO1/a;

    .line 33
    .line 34
    if-eqz v7, :cond_2

    .line 35
    .line 36
    if-eqz p4, :cond_1

    .line 37
    .line 38
    check-cast v6, LW/I0;

    .line 39
    .line 40
    invoke-interface {v6, v0}, LW/I0;->c(LW/D0$a;)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    check-cast v6, LW/I0;

    .line 45
    .line 46
    invoke-interface {v6, v0}, LW/I0;->b(LW/D0$a;)V

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    invoke-interface {v6, v0}, LW/G0;->a(LW/D0$a;)V

    .line 51
    .line 52
    .line 53
    :goto_2
    int-to-long p0, v2

    .line 54
    const-string p2, "compose:lazy:schedule_prefetch:index"

    .line 55
    .line 56
    invoke-static {p2, p0, p1}, Landroid/os/Trace;->setCounter(Ljava/lang/String;J)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_3
    sget-object p0, LW/f;->a:LW/f;

    .line 61
    .line 62
    return-object p0
.end method
