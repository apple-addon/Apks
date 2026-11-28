.class public LC/d;
.super LB/c;
.source "SourceFile"


# instance fields
.field public e:F

.field public f:LB/e$b;


# direct methods
.method public constructor <init>(LB/e;LB/e$e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LB/c;-><init>(LB/e;LB/e$e;)V

    .line 2
    .line 3
    .line 4
    const/high16 p1, 0x3f000000    # 0.5f

    .line 5
    .line 6
    iput p1, p0, LC/d;->e:F

    .line 7
    .line 8
    sget-object p1, LB/e$b;->a:LB/e$b;

    .line 9
    .line 10
    iput-object p1, p0, LC/d;->f:LB/e$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public f(F)V
    .locals 0

    .line 1
    iput p1, p0, LC/d;->e:F

    .line 2
    .line 3
    return-void
.end method

.method public g()F
    .locals 1

    .line 1
    iget v0, p0, LC/d;->e:F

    .line 2
    .line 3
    return v0
.end method

.method public h()LB/e$b;
    .locals 1

    .line 1
    sget-object v0, LB/e$b;->a:LB/e$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public i(LB/e$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/d;->f:LB/e$b;

    .line 2
    .line 3
    return-void
.end method
