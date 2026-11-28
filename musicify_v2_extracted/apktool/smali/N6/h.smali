.class public abstract LN6/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LN6/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN6/h$b;,
        LN6/h$a;
    }
.end annotation


# instance fields
.field public a:LN6/l;

.field public final b:LN6/j;

.field public c:LN6/g$a;

.field public final d:LN6/g$b;

.field public e:LN6/d;

.field public f:Z

.field public final g:Z

.field public final h:I

.field public final i:Z

.field public j:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "LM6/d;",
            ">;"
        }
    .end annotation
.end field

.field public k:LM6/d;

.field public l:Z

.field public final m:Z

.field public final n:Z

.field public o:LN6/h$b;


# direct methods
.method public constructor <init>(LN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;ZZIZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN6/h;->a:LN6/l;

    .line 5
    .line 6
    iput-object p2, p0, LN6/h;->b:LN6/j;

    .line 7
    .line 8
    iput-object p3, p0, LN6/h;->c:LN6/g$a;

    .line 9
    .line 10
    iput-object p4, p0, LN6/h;->d:LN6/g$b;

    .line 11
    .line 12
    iput-object p5, p0, LN6/h;->e:LN6/d;

    .line 13
    .line 14
    iput-boolean p6, p0, LN6/h;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, LN6/h;->g:Z

    .line 17
    .line 18
    iput p8, p0, LN6/h;->h:I

    .line 19
    .line 20
    iput-boolean p9, p0, LN6/h;->i:Z

    .line 21
    .line 22
    iput-boolean p10, p0, LN6/h;->l:Z

    .line 23
    .line 24
    iput-boolean p11, p0, LN6/h;->m:Z

    .line 25
    .line 26
    iput-boolean p12, p0, LN6/h;->n:Z

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LN6/h;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public final b(LN6/g$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/h;->c:LN6/g$a;

    .line 2
    .line 3
    return-void
.end method

.method public final c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LN6/h;->l:Z

    .line 2
    .line 3
    return-void
.end method

.method public final d(LN6/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/h;->a:LN6/l;

    .line 2
    .line 3
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LN6/h;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public final f(LN6/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/h;->e:LN6/d;

    .line 2
    .line 3
    return-void
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final g()LN6/j;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/h;->b:LN6/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDownloadState()LN6/g$a;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/h;->c:LN6/g$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(LM6/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/h;->k:LM6/d;

    .line 2
    .line 3
    return-void
.end method

.method public final j()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LN6/h;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method public final k()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LM6/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LN6/h;->j:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/LinkedList;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final l(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM6/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LN6/h;->j:Ljava/util/LinkedList;

    .line 7
    .line 8
    return-void
.end method
