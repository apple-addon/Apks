.class public LE/a;
.super LE/g;
.source "SourceFile"


# direct methods
.method public constructor <init>(LE/m;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LE/g;-><init>(LE/m;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public f(LE/f;)V
    .locals 1

    .line 1
    iget-object p1, p0, LE/f;->d:LE/m;

    .line 2
    .line 3
    move-object v0, p1

    .line 4
    check-cast v0, LE/l;

    .line 5
    .line 6
    iget-object v0, v0, LE/l;->k:LE/f;

    .line 7
    .line 8
    iget-object p1, p1, LE/m;->b:LD/e;

    .line 9
    .line 10
    invoke-virtual {p1}, LD/e;->q()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput p1, v0, LE/f;->f:I

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, LE/f;->j:Z

    .line 18
    .line 19
    return-void
.end method
