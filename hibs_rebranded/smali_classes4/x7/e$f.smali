.class public Lx7/e$f;
.super Lx7/e$d;
.source "SourceFile"

# interfaces
.implements Lr7/A;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public n:Z

.field public o:Z

.field public p:Ls7/a;

.field public final synthetic q:Lx7/e;


# direct methods
.method public constructor <init>(Lx7/e;Lx7/e$h;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx7/e$f;->q:Lx7/e;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, Lx7/e$d;-><init>(Lx7/e$h;J)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lx7/e$d;->l:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public N(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lx7/e$d;->N(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lx7/e$f;->n:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lx7/e$f;->n:Z

    .line 11
    .line 12
    iget-object v0, p0, Lx7/e$f;->p:Ls7/a;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lx7/e$f;->o:Z

    .line 3
    .line 4
    return-void
.end method

.method public end()V
    .locals 0

    .line 1
    return-void
.end method

.method public getClosedCallback()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/e$f;->p:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/e$f;->q:Lx7/e;

    .line 2
    .line 3
    invoke-static {v0}, Lx7/e;->i(Lx7/e;)Lr7/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getWriteableCallback()Ls7/j;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx7/e$f;->o:Z

    .line 2
    .line 3
    return v0
.end method

.method public setClosedCallback(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx7/e$f;->p:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public setWriteableCallback(Ls7/j;)V
    .locals 0

    .line 1
    return-void
.end method

.method public write(Lr7/G;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
