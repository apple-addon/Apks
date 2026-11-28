.class public Ls8/z;
.super Lg8/g;
.source "SourceFile"


# instance fields
.field public b:Lt8/A;

.field public c:Lt8/A;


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
    new-instance v0, Lt8/A;

    .line 2
    .line 3
    invoke-direct {v0}, Lt8/A;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Ls8/z;->b:Lt8/A;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 9
    .line 10
    .line 11
    new-instance v0, Lt8/A;

    .line 12
    .line 13
    invoke-direct {v0}, Lt8/A;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Ls8/z;->c:Lt8/A;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ld8/d;->u(Le8/d;)Le8/d;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public i()Lt8/A;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/z;->b:Lt8/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Lt8/A;
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/z;->c:Lt8/A;

    .line 2
    .line 3
    return-object v0
.end method
