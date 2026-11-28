.class public LEb/c;
.super Lvb/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "LEb/d;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public M0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W0([BI)I
    .locals 2

    .line 1
    const-wide/16 v0, 0x4

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 p2, p2, 0x2

    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x4

    .line 14
    return p1
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LEb/c;->e1(Ldb/d;Lvb/c;)LEb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)LEb/d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "LEb/d;",
            ">;)",
            "LEb/d;"
        }
    .end annotation

    .line 1
    new-instance p2, LEb/d;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, LEb/d;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public size()I
    .locals 1

    .line 1
    const/16 v0, 0x44

    .line 2
    .line 3
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
