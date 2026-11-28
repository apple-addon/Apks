.class public final LO0/c$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LO0/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LO0/c;

    invoke-direct {v0}, LO0/c;-><init>()V

    iput-object v0, p0, LO0/c$a;->a:LO0/c;

    return-void
.end method

.method public constructor <init>(LO0/c;)V
    .locals 1
    .param p1    # LO0/c;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, LO0/c;

    invoke-direct {v0, p1}, LO0/c;-><init>(LO0/c;)V

    iput-object v0, p0, LO0/c$a;->a:LO0/c;

    return-void
.end method


# virtual methods
.method public a()LO0/c;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Z)LO0/c$a;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iput-boolean p1, v0, LO0/c;->d:Z

    .line 4
    .line 5
    return-object p0
.end method

.method public c(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->c:[F

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method

.method public d(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->b:[F

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method

.method public e(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->a:[F

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method

.method public f(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->b:[F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method

.method public g(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->a:[F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method

.method public h(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->c:[F

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method

.method public i(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->c:[F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method

.method public j(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->b:[F

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method

.method public k(F)LO0/c$a;
    .locals 2
    .param p1    # F
        .annotation build Lf/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c$a;->a:LO0/c;

    .line 2
    .line 3
    iget-object v0, v0, LO0/c;->a:[F

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    aput p1, v0, v1

    .line 7
    .line 8
    return-object p0
.end method
