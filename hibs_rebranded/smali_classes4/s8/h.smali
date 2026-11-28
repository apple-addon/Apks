.class public Ls8/h;
.super Ls8/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/j<",
        "Lt8/i;",
        ">;"
    }
.end annotation


# instance fields
.field public d:Lt8/g;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls8/j;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt8/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls8/h;->d:Lt8/g;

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

.method public l(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lt8/g;

    .line 2
    .line 3
    invoke-direct {v0}, Lt8/g;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Ls8/h;->d:Lt8/g;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 9
    .line 10
    .line 11
    return-void
.end method
