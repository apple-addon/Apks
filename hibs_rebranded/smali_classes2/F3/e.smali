.class public LF3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/fasterxml/jackson/core/t;
.implements LF3/f;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF3/e$a;,
        LF3/e$c;,
        LF3/e$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/fasterxml/jackson/core/t;",
        "LF3/f<",
        "LF3/e;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final h:LA3/m;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public a:LF3/e$b;

.field public b:LF3/e$b;

.field public final c:Lcom/fasterxml/jackson/core/u;

.field public d:Z

.field public transient e:I

.field public f:LF3/m;

.field public g:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA3/m;

    .line 2
    .line 3
    const-string v1, " "

    .line 4
    .line 5
    invoke-direct {v0, v1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LF3/e;->h:LA3/m;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    sget-object v0, LF3/e;->h:LA3/m;

    invoke-direct {p0, v0}, LF3/e;-><init>(Lcom/fasterxml/jackson/core/u;)V

    return-void
.end method

.method public constructor <init>(LF3/e;)V
    .locals 1

    .line 10
    iget-object v0, p1, LF3/e;->c:Lcom/fasterxml/jackson/core/u;

    invoke-direct {p0, p1, v0}, LF3/e;-><init>(LF3/e;Lcom/fasterxml/jackson/core/u;)V

    return-void
.end method

.method public constructor <init>(LF3/e;Lcom/fasterxml/jackson/core/u;)V
    .locals 1

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    sget-object v0, LF3/e$a;->b:LF3/e$a;

    iput-object v0, p0, LF3/e;->a:LF3/e$b;

    .line 13
    sget-object v0, LF3/d;->f:LF3/d;

    iput-object v0, p0, LF3/e;->b:LF3/e$b;

    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, LF3/e;->d:Z

    .line 15
    iget-object v0, p1, LF3/e;->a:LF3/e$b;

    iput-object v0, p0, LF3/e;->a:LF3/e$b;

    .line 16
    iget-object v0, p1, LF3/e;->b:LF3/e$b;

    iput-object v0, p0, LF3/e;->b:LF3/e$b;

    .line 17
    iget-boolean v0, p1, LF3/e;->d:Z

    iput-boolean v0, p0, LF3/e;->d:Z

    .line 18
    iget v0, p1, LF3/e;->e:I

    iput v0, p0, LF3/e;->e:I

    .line 19
    iget-object v0, p1, LF3/e;->f:LF3/m;

    iput-object v0, p0, LF3/e;->f:LF3/m;

    .line 20
    iget-object p1, p1, LF3/e;->g:Ljava/lang/String;

    iput-object p1, p0, LF3/e;->g:Ljava/lang/String;

    .line 21
    iput-object p2, p0, LF3/e;->c:Lcom/fasterxml/jackson/core/u;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/u;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    sget-object v0, LF3/e$a;->b:LF3/e$a;

    iput-object v0, p0, LF3/e;->a:LF3/e$b;

    .line 6
    sget-object v0, LF3/d;->f:LF3/d;

    iput-object v0, p0, LF3/e;->b:LF3/e$b;

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LF3/e;->d:Z

    .line 8
    iput-object p1, p0, LF3/e;->c:Lcom/fasterxml/jackson/core/u;

    .line 9
    sget-object p1, Lcom/fasterxml/jackson/core/t;->K6:LF3/m;

    invoke-virtual {p0, p1}, LF3/e;->t(LF3/m;)LF3/e;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, LA3/m;

    invoke-direct {v0, p1}, LA3/m;-><init>(Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-direct {p0, p1}, LF3/e;-><init>(Lcom/fasterxml/jackson/core/u;)V

    return-void
.end method


# virtual methods
.method public a(Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x7b

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LF3/e;->b:LF3/e$b;

    .line 7
    .line 8
    invoke-interface {p1}, LF3/e$b;->isInline()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget p1, p0, LF3/e;->e:I

    .line 15
    .line 16
    add-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    iput p1, p0, LF3/e;->e:I

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public b(Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/e;->c:Lcom/fasterxml/jackson/core/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->J3(Lcom/fasterxml/jackson/core/u;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public c(Lcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/e;->f:LF3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LF3/m;->b()C

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LF3/e;->a:LF3/e$b;

    .line 11
    .line 12
    iget v1, p0, LF3/e;->e:I

    .line 13
    .line 14
    invoke-interface {v0, p1, v1}, LF3/e$b;->a(Lcom/fasterxml/jackson/core/i;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public d(Lcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/e;->b:LF3/e$b;

    .line 2
    .line 3
    iget v1, p0, LF3/e;->e:I

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, LF3/e$b;->a(Lcom/fasterxml/jackson/core/i;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(Lcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/e;->a:LF3/e$b;

    .line 2
    .line 3
    iget v1, p0, LF3/e;->e:I

    .line 4
    .line 5
    invoke-interface {v0, p1, v1}, LF3/e$b;->a(Lcom/fasterxml/jackson/core/i;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f(Lcom/fasterxml/jackson/core/i;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/e;->f:LF3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LF3/m;->c()C

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LF3/e;->b:LF3/e$b;

    .line 11
    .line 12
    iget v1, p0, LF3/e;->e:I

    .line 13
    .line 14
    invoke-interface {v0, p1, v1}, LF3/e$b;->a(Lcom/fasterxml/jackson/core/i;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public g(Lcom/fasterxml/jackson/core/i;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/e;->a:LF3/e$b;

    .line 2
    .line 3
    invoke-interface {v0}, LF3/e$b;->isInline()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LF3/e;->e:I

    .line 10
    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    iput v0, p0, LF3/e;->e:I

    .line 14
    .line 15
    :cond_0
    if-lez p2, :cond_1

    .line 16
    .line 17
    iget-object p2, p0, LF3/e;->a:LF3/e$b;

    .line 18
    .line 19
    iget v0, p0, LF3/e;->e:I

    .line 20
    .line 21
    invoke-interface {p2, p1, v0}, LF3/e$b;->a(Lcom/fasterxml/jackson/core/i;I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/16 p2, 0x20

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 28
    .line 29
    .line 30
    :goto_0
    const/16 p2, 0x5d

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public h(Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LF3/e;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LF3/e;->g:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->K3(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, LF3/e;->f:LF3/m;

    .line 12
    .line 13
    invoke-virtual {v0}, LF3/m;->d()C

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public bridge synthetic i()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LF3/e;->m()LF3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public j(Lcom/fasterxml/jackson/core/i;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/e;->b:LF3/e$b;

    .line 2
    .line 3
    invoke-interface {v0}, LF3/e$b;->isInline()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LF3/e;->e:I

    .line 10
    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    iput v0, p0, LF3/e;->e:I

    .line 14
    .line 15
    :cond_0
    if-lez p2, :cond_1

    .line 16
    .line 17
    iget-object p2, p0, LF3/e;->b:LF3/e$b;

    .line 18
    .line 19
    iget v0, p0, LF3/e;->e:I

    .line 20
    .line 21
    invoke-interface {p2, p1, v0}, LF3/e$b;->a(Lcom/fasterxml/jackson/core/i;I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/16 p2, 0x20

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 28
    .line 29
    .line 30
    :goto_0
    const/16 p2, 0x7d

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public k(Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/e;->a:LF3/e$b;

    .line 2
    .line 3
    invoke-interface {v0}, LF3/e$b;->isInline()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LF3/e;->e:I

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    iput v0, p0, LF3/e;->e:I

    .line 14
    .line 15
    :cond_0
    const/16 v0, 0x5b

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public l(Z)LF3/e;
    .locals 1

    .line 1
    iget-boolean v0, p0, LF3/e;->d:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LF3/e;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LF3/e;-><init>(LF3/e;)V

    .line 9
    .line 10
    .line 11
    iput-boolean p1, v0, LF3/e;->d:Z

    .line 12
    .line 13
    return-object v0
.end method

.method public m()LF3/e;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LF3/e;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, LF3/e;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LF3/e;-><init>(LF3/e;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "Failed `createInstance()`: "

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, " does not override method; it has to"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v0
.end method

.method public n(LF3/e$b;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LF3/e$c;->a:LF3/e$c;

    .line 4
    .line 5
    :cond_0
    iput-object p1, p0, LF3/e;->a:LF3/e$b;

    .line 6
    .line 7
    return-void
.end method

.method public o(LF3/e$b;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LF3/e$c;->a:LF3/e$c;

    .line 4
    .line 5
    :cond_0
    iput-object p1, p0, LF3/e;->b:LF3/e$b;

    .line 6
    .line 7
    return-void
.end method

.method public p(LF3/e$b;)LF3/e;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LF3/e$c;->a:LF3/e$c;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, LF3/e;->a:LF3/e$b;

    .line 6
    .line 7
    if-ne v0, p1, :cond_1

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_1
    new-instance v0, LF3/e;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LF3/e;-><init>(LF3/e;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LF3/e;->a:LF3/e$b;

    .line 16
    .line 17
    return-object v0
.end method

.method public q(LF3/e$b;)LF3/e;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, LF3/e$c;->a:LF3/e$c;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, LF3/e;->b:LF3/e$b;

    .line 6
    .line 7
    if-ne v0, p1, :cond_1

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_1
    new-instance v0, LF3/e;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LF3/e;-><init>(LF3/e;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LF3/e;->b:LF3/e$b;

    .line 16
    .line 17
    return-object v0
.end method

.method public r(Lcom/fasterxml/jackson/core/u;)LF3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LF3/e;->c:Lcom/fasterxml/jackson/core/u;

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, LF3/e;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1}, LF3/e;-><init>(LF3/e;Lcom/fasterxml/jackson/core/u;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    :goto_0
    return-object p0
.end method

.method public s(Ljava/lang/String;)LF3/e;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, LA3/m;

    .line 6
    .line 7
    invoke-direct {v0, p1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object p1, v0

    .line 11
    :goto_0
    invoke-virtual {p0, p1}, LF3/e;->r(Lcom/fasterxml/jackson/core/u;)LF3/e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public t(LF3/m;)LF3/e;
    .locals 2

    .line 1
    iput-object p1, p0, LF3/e;->f:LF3/m;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, " "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LF3/m;->d()C

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LF3/e;->g:Ljava/lang/String;

    .line 28
    .line 29
    return-object p0
.end method

.method public u()LF3/e;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LF3/e;->l(Z)LF3/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public v()LF3/e;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LF3/e;->l(Z)LF3/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method
