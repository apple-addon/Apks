.class public final LM0/f;
.super LM0/g;
.source "MusicApp"


# instance fields
.field public final e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public f:I


# direct methods
.method public constructor <init>(JLM0/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LM0/l;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, LM0/g;-><init>(JLM0/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LM0/f;->e:Loi/l;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput p1, p0, LM0/f;->f:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LM0/g;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LM0/f;->l()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, LM0/g;->c()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final e()Loi/l;
    .locals 0

    .line 1
    iget-object p0, p0, LM0/f;->e:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final i()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final k()V
    .locals 1

    .line 1
    iget v0, p0, LM0/f;->f:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, LM0/f;->f:I

    .line 6
    .line 7
    return-void
.end method

.method public final l()V
    .locals 1

    .line 1
    iget v0, p0, LM0/f;->f:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, LM0/f;->f:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LM0/g;->a()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final m()V
    .locals 0

    .line 1
    return-void
.end method

.method public final n(LM0/w;)V
    .locals 0

    .line 1
    sget-object p0, LM0/n;->a:LCk/J;

    .line 2
    .line 3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 4
    .line 5
    const-string p1, "Cannot modify a state object in a read-only snapshot"

    .line 6
    .line 7
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    throw p0
.end method

.method public final u(Loi/l;)LM0/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)",
            "LM0/g;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, LM0/n;->c(LM0/g;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM0/d;

    .line 5
    .line 6
    iget-wide v1, p0, LM0/g;->b:J

    .line 7
    .line 8
    iget-object v3, p0, LM0/g;->a:LM0/l;

    .line 9
    .line 10
    const/4 v4, 0x1

    .line 11
    iget-object v5, p0, LM0/f;->e:Loi/l;

    .line 12
    .line 13
    invoke-static {p1, v5, v4}, LM0/n;->k(Loi/l;Loi/l;Z)Loi/l;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    move-object v5, p0

    .line 18
    invoke-direct/range {v0 .. v5}, LM0/d;-><init>(JLM0/l;Loi/l;LM0/g;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method
