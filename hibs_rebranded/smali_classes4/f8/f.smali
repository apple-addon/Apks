.class public Lf8/f;
.super Lf8/b;
.source "SourceFile"


# instance fields
.field public b:I

.field public c:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, v0}, Lf8/f;-><init>(III)V

    return-void
.end method

.method public constructor <init>(III)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lf8/b;-><init>(I)V

    .line 4
    iput p2, p0, Lf8/f;->b:I

    .line 5
    iput p3, p0, Lf8/f;->c:I

    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lf8/b;->b(Ld8/e;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Le8/a;->d:Le8/a;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lf8/f;->i()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lf8/f;->h()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public e(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lf8/b;->e(Ld8/d;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Le8/a;->d:Le8/a;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "Offset"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ld8/d;->q(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lf8/f;->b:I

    .line 16
    .line 17
    const-string v0, "ActualCount"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ld8/d;->q(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lf8/f;->c:I

    .line 24
    .line 25
    return-void
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lf8/f;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget v0, p0, Lf8/f;->b:I

    .line 2
    .line 3
    return v0
.end method
