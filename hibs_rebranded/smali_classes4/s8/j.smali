.class public abstract Ls8/j;
.super Lg8/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lg8/g;"
    }
.end annotation


# instance fields
.field public b:I

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg8/g;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public h(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Ls8/j;->b:I

    .line 6
    .line 7
    invoke-virtual {p1}, Ld8/d;->t()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ls8/j;->l(Ld8/d;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object v0, Le8/a;->d:Le8/a;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ld8/d;->a(Le8/a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, Ls8/j;->c:I

    .line 26
    .line 27
    return-void
.end method

.method public abstract i()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Ls8/j;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public k()I
    .locals 1

    .line 1
    iget v0, p0, Ls8/j;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public abstract l(Ld8/d;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
