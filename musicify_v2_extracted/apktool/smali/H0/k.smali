.class public final LH0/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/c1;


# instance fields
.field public final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lz0/c1;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lz0/d1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Set;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lz0/c1;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH0/k;->a:Ljava/util/Set;

    .line 5
    .line 6
    new-instance p1, LB0/c;

    .line 7
    .line 8
    const/16 v0, 0x10

    .line 9
    .line 10
    new-array v0, v0, [Lz0/d1;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {p1, v1, v0}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LH0/k;->b:LB0/c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 5

    .line 1
    iget-object v0, p0, LH0/k;->b:LB0/c;

    .line 2
    .line 3
    iget-object v1, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v0, v0, LB0/c;->c:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v0, :cond_0

    .line 9
    .line 10
    aget-object v3, v1, v2

    .line 11
    .line 12
    check-cast v3, Lz0/d1;

    .line 13
    .line 14
    iget-object v3, v3, Lz0/d1;->a:Lz0/c1;

    .line 15
    .line 16
    iget-object v4, p0, LH0/k;->a:Ljava/util/Set;

    .line 17
    .line 18
    invoke-interface {v4, v3}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-interface {v3}, Lz0/c1;->d()V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 0

    .line 1
    return-void
.end method

.method public final f()V
    .locals 0

    .line 1
    return-void
.end method
