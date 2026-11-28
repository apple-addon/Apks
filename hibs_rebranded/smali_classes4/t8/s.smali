.class public Lt8/s;
.super Lt8/r;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lt8/r<",
        "Lt8/k;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lt8/r;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic i()Le8/d;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/rmi/UnmarshalException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lt8/s;->j()Lt8/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public j()Lt8/k;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/rmi/UnmarshalException;
        }
    .end annotation

    .line 1
    new-instance v0, Lt8/k;

    .line 2
    .line 3
    invoke-direct {v0}, Lt8/k;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
