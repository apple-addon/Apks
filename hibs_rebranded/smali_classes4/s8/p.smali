.class public Ls8/p;
.super Lg8/g;
.source "SourceFile"


# instance fields
.field public b:Lt8/s;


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
    invoke-virtual {p1}, Ld8/d;->t()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lt8/s;

    .line 8
    .line 9
    invoke-direct {v0}, Lt8/s;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Ls8/p;->b:Lt8/s;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Ls8/p;->b:Lt8/s;

    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt8/k;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls8/p;->b:Lt8/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lt8/r;->g()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
