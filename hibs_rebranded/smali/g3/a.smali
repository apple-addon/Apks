.class public Lg3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg3/f;
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "Ljava/lang/Object;",
        "T:",
        "Ljava/lang/Object;",
        "Z:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lg3/f<",
        "TA;TT;TZ;TR;>;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# instance fields
.field public final a:Lg3/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg3/f<",
            "TA;TT;TZ;TR;>;"
        }
    .end annotation
.end field

.field public b:LM2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/e<",
            "Ljava/io/File;",
            "TZ;>;"
        }
    .end annotation
.end field

.field public c:LM2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/e<",
            "TT;TZ;>;"
        }
    .end annotation
.end field

.field public d:LM2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/f<",
            "TZ;>;"
        }
    .end annotation
.end field

.field public e:Ld3/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld3/f<",
            "TZ;TR;>;"
        }
    .end annotation
.end field

.field public f:LM2/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/b<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lg3/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg3/f<",
            "TA;TT;TZ;TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg3/a;->a:Lg3/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()LM2/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/b<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg3/a;->f:LM2/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lg3/a;->a:Lg3/f;

    .line 7
    .line 8
    invoke-interface {v0}, Lg3/b;->a()LM2/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public b()Ld3/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ld3/f<",
            "TZ;TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg3/a;->e:Ld3/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lg3/a;->a:Lg3/f;

    .line 7
    .line 8
    invoke-interface {v0}, Lg3/f;->b()Ld3/f;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public c()LM2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/f<",
            "TZ;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg3/a;->d:LM2/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lg3/a;->a:Lg3/f;

    .line 7
    .line 8
    invoke-interface {v0}, Lg3/b;->c()LM2/f;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lg3/a;->g()Lg3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()LM2/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/e<",
            "TT;TZ;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg3/a;->c:LM2/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lg3/a;->a:Lg3/f;

    .line 7
    .line 8
    invoke-interface {v0}, Lg3/b;->d()LM2/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public e()LM2/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LM2/e<",
            "Ljava/io/File;",
            "TZ;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg3/a;->b:LM2/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lg3/a;->a:Lg3/f;

    .line 7
    .line 8
    invoke-interface {v0}, Lg3/b;->e()LM2/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public f()LT2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/l<",
            "TA;TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg3/a;->a:Lg3/f;

    .line 2
    .line 3
    invoke-interface {v0}, Lg3/f;->f()LT2/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g()Lg3/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg3/a<",
            "TA;TT;TZ;TR;>;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lg3/a;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Ljava/lang/RuntimeException;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public h(LM2/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "Ljava/io/File;",
            "TZ;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg3/a;->b:LM2/e;

    .line 2
    .line 3
    return-void
.end method

.method public i(LM2/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/f<",
            "TZ;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg3/a;->d:LM2/f;

    .line 2
    .line 3
    return-void
.end method

.method public j(LM2/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/e<",
            "TT;TZ;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg3/a;->c:LM2/e;

    .line 2
    .line 3
    return-void
.end method

.method public k(LM2/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg3/a;->f:LM2/b;

    .line 2
    .line 3
    return-void
.end method

.method public l(Ld3/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld3/f<",
            "TZ;TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lg3/a;->e:Ld3/f;

    .line 2
    .line 3
    return-void
.end method
