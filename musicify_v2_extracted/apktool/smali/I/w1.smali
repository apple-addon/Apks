.class public final LI/w1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/n1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "LI/s;",
        ">",
        "Ljava/lang/Object;",
        "LI/n1<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:LI/B;

.field public final d:LI/p1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/p1<",
            "TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IILI/B;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LI/w1;->a:I

    .line 5
    .line 6
    iput p2, p0, LI/w1;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LI/w1;->c:LI/B;

    .line 9
    .line 10
    new-instance v0, LI/p1;

    .line 11
    .line 12
    new-instance v1, LI/J;

    .line 13
    .line 14
    invoke-direct {v1, p1, p2, p3}, LI/J;-><init>(IILI/B;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1}, LI/p1;-><init>(LI/F;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LI/w1;->d:LI/p1;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, LI/w1;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, LI/w1;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public final h(JLI/s;LI/s;LI/s;)LI/s;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LI/w1;->d:LI/p1;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, LI/p1;->h(JLI/s;LI/s;LI/s;)LI/s;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final i(JLI/s;LI/s;LI/s;)LI/s;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LI/w1;->d:LI/p1;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p5}, LI/p1;->i(JLI/s;LI/s;LI/s;)LI/s;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
