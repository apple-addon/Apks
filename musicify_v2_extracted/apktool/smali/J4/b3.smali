.class public final synthetic LJ4/b3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/c3;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:LJ4/q2$e;


# direct methods
.method public synthetic constructor <init>(LJ4/c3;ILjava/util/List;LJ4/q2$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/b3;->a:LJ4/c3;

    .line 5
    .line 6
    iput p2, p0, LJ4/b3;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LJ4/b3;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/b3;->d:LJ4/q2$e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/b3;->a:LJ4/c3;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/c3;->c:LJ4/a3;

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    iget v2, p0, LJ4/b3;->b:I

    .line 7
    .line 8
    iget-object v3, p0, LJ4/b3;->c:Ljava/util/List;

    .line 9
    .line 10
    if-ne v2, v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v0, LJ4/a3;->f:LJ4/G2;

    .line 13
    .line 14
    iget-object v1, v1, LJ4/G2;->t:LJ4/n4;

    .line 15
    .line 16
    invoke-virtual {v1, v3}, LJ4/n4;->c0(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v1, v0, LJ4/a3;->f:LJ4/G2;

    .line 21
    .line 22
    iget-object v1, v1, LJ4/G2;->t:LJ4/n4;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v3}, LJ4/n4;->V(ILjava/util/List;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v0, v0, LJ4/a3;->f:LJ4/G2;

    .line 28
    .line 29
    new-instance v1, Landroid/util/SparseBooleanArray;

    .line 30
    .line 31
    invoke-direct {v1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    const/16 v3, 0x14

    .line 36
    .line 37
    invoke-virtual {v1, v3, v2}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 38
    .line 39
    .line 40
    new-instance v2, Lz3/F$a;

    .line 41
    .line 42
    new-instance v3, Lz3/q;

    .line 43
    .line 44
    invoke-direct {v3, v1}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v2, v3}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, LJ4/b3;->d:LJ4/q2$e;

    .line 51
    .line 52
    invoke-virtual {v0, p0, v2}, LJ4/G2;->w(LJ4/q2$e;Lz3/F$a;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
