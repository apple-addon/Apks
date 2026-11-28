.class public Ld8/e;
.super Ld8/g;
.source "SourceFile"


# instance fields
.field public c:I


# direct methods
.method public constructor <init>(Ljava/io/OutputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ld8/g;-><init>(Ljava/io/OutputStream;)V

    .line 2
    .line 3
    .line 4
    const/high16 p1, 0x20000

    .line 5
    .line 6
    iput p1, p0, Ld8/e;->c:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public r(I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Ld8/g;->n(I)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Ld8/g;->n(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Ld8/g;->n(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public s(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ld8/g;->q(I)V

    .line 3
    .line 4
    .line 5
    int-to-short v1, p1

    .line 6
    shl-int/lit8 v1, v1, 0x1

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Ld8/g;->q(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ld8/e;->v()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ld8/g;->n(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ld8/g;->n(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ld8/g;->n(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public t(Le8/c;)Le8/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Le8/c;",
            ">(TT;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p0}, Le8/c;->d(Ld8/e;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Le8/c;->b(Ld8/e;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1, p0}, Le8/c;->f(Ld8/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public u()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ld8/g;->n(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public v()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ld8/e;->c:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    iput v1, p0, Ld8/e;->c:I

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ld8/g;->n(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public w(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ld8/e;->u()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-virtual {p0}, Ld8/e;->v()V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1
.end method
