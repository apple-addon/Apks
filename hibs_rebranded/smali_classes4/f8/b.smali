.class public Lf8/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le8/d;
.implements Le8/c;


# instance fields
.field public a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lf8/b;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ld8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public b(Ld8/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public c(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "MaximumCount"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/d;->q(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lf8/b;->a:I

    .line 8
    .line 9
    return-void
.end method

.method public d(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Le8/a;->d:Le8/a;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lf8/b;->g()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public e(Ld8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public f(Ld8/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public g()I
    .locals 1

    .line 1
    iget v0, p0, Lf8/b;->a:I

    .line 2
    .line 3
    return v0
.end method
