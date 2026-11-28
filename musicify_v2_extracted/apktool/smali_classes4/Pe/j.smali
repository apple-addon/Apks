.class public final LPe/j;
.super LLe/e;
.source "MusicApp"


# instance fields
.field public final f:LVe/l;

.field public final g:LPe/D;


# direct methods
.method public constructor <init>(LVe/l;LPe/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LLe/e;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LPe/j;->f:LVe/l;

    .line 5
    .line 6
    iput-object p2, p0, LPe/j;->g:LPe/D;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final N0(LLe/b;)V
    .locals 1

    .line 1
    iget-object p1, p1, LLe/b;->a:Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object p0, p0, LPe/j;->f:LVe/l;

    .line 5
    .line 6
    invoke-static {p1, v0, p0}, LC3/b;->m(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;LVe/l;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object p0, p0, LPe/j;->g:LPe/D;

    .line 2
    .line 3
    iget-object v0, p0, LPe/D;->b:LPe/h;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-boolean v1, v0, LPe/k;->a:Z

    .line 7
    .line 8
    iget-object v0, p0, LPe/D;->c:LPe/g;

    .line 9
    .line 10
    iget-object v1, p0, LPe/D;->a:LPe/a;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, LPe/a;->f(LPe/g;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LPe/D;->d:LEe/f;

    .line 16
    .line 17
    iget-object p0, p0, LEe/f;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LVe/l;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
