.class public final LU1/n;
.super LU1/j;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU1/n$a;,
        LU1/n$b;
    }
.end annotation


# instance fields
.field public e:LU1/n$b;

.field public f:I

.field public final g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LU1/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LU1/j;-><init>(LY1/f;)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, LU1/n;->f:I

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LU1/n;->g:Ljava/util/ArrayList;

    .line 14
    .line 15
    return-void
.end method

.method public static k(LO0/i;LU1/g;Loi/l;)LO0/i;
    .locals 1

    .line 1
    new-instance v0, LU1/n$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LU1/n$a;-><init>(LU1/g;Loi/l;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final l()LU1/g;
    .locals 3

    .line 1
    iget-object v0, p0, LU1/n;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget v1, p0, LU1/n;->f:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    iput v2, p0, LU1/n;->f:I

    .line 8
    .line 9
    invoke-static {v1, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LU1/g;

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    new-instance v1, LU1/g;

    .line 18
    .line 19
    iget p0, p0, LU1/n;->f:I

    .line 20
    .line 21
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-direct {v1, p0}, LU1/g;-><init>(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    :cond_0
    return-object v1
.end method

.method public final m()LU1/n$b;
    .locals 1

    .line 1
    iget-object v0, p0, LU1/n;->e:LU1/n$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LU1/n$b;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LU1/n$b;-><init>(LU1/n;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LU1/n;->e:LU1/n$b;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public final n()V
    .locals 1

    .line 1
    iget-object v0, p0, LU1/j;->a:LY1/f;

    .line 2
    .line 3
    iget-object v0, v0, LY1/b;->e:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    iget v0, p0, LU1/j;->c:I

    .line 9
    .line 10
    iput v0, p0, LU1/j;->d:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput v0, p0, LU1/j;->b:I

    .line 14
    .line 15
    iput v0, p0, LU1/n;->f:I

    .line 16
    .line 17
    return-void
.end method
