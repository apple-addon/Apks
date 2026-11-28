.class public final LZ/i;
.super LK/V;
.source "MusicApp"


# instance fields
.field public p0:Z

.field public q0:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final r0:LK/L0;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ZLQ/k;ZZLw1/l;Loi/l;)V
    .locals 8

    .line 1
    new-instance v7, LZ/h;

    invoke-direct {v7, p6, p1}, LZ/h;-><init>(Loi/l;Z)V

    const/4 v2, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p2

    move v3, p3

    move v4, p4

    move-object v6, p5

    .line 2
    invoke-direct/range {v0 .. v7}, LK/c;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 3
    iput-boolean p1, v0, LZ/i;->p0:Z

    .line 4
    iput-object p6, v0, LZ/i;->q0:Loi/l;

    .line 5
    new-instance p0, LK/L0;

    const/4 p1, 0x2

    invoke-direct {p0, v0, p1}, LK/L0;-><init>(Ljava/lang/Object;I)V

    iput-object p0, v0, LZ/i;->r0:LK/L0;

    return-void
.end method


# virtual methods
.method public final u2(Lw1/L;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LZ/i;->p0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ly1/a;->On:Ly1/a;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Ly1/a;->Off:Ly1/a;

    .line 9
    .line 10
    :goto_0
    invoke-static {p1, v0}, Lw1/H;->q(Lw1/L;Ly1/a;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, LP0/m$a;->b:LP0/e;

    .line 14
    .line 15
    invoke-static {p1, v0}, Lw1/H;->g(Lw1/L;LP0/e;)V

    .line 16
    .line 17
    .line 18
    iget-boolean p0, p0, LZ/i;->p0:Z

    .line 19
    .line 20
    new-instance v0, LP0/g;

    .line 21
    .line 22
    invoke-static {p0}, Landroid/view/autofill/AutofillValue;->forToggle(Z)Landroid/view/autofill/AutofillValue;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-direct {v0, p0}, LP0/g;-><init>(Landroid/view/autofill/AutofillValue;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0}, Lw1/H;->j(Lw1/L;LP0/g;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LC9/k;

    .line 33
    .line 34
    const/4 v0, 0x4

    .line 35
    invoke-direct {p0, p1, v0}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1, p0}, Lw1/H;->d(Lw1/L;Loi/l;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
