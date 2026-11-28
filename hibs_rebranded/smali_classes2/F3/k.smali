.class public LF3/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/fasterxml/jackson/core/t;
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public a:Ljava/lang/String;

.field public b:LF3/m;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/t;->L6:LA3/m;

    invoke-virtual {v0}, LA3/m;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LF3/k;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LF3/k;->a:Ljava/lang/String;

    .line 4
    sget-object p1, Lcom/fasterxml/jackson/core/t;->K6:LF3/m;

    iput-object p1, p0, LF3/k;->b:LF3/m;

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
    iget-object v0, p0, LF3/k;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->K3(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public c(Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/k;->b:LF3/m;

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
    return-void
.end method

.method public d(Lcom/fasterxml/jackson/core/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public e(Lcom/fasterxml/jackson/core/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public f(Lcom/fasterxml/jackson/core/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/k;->b:LF3/m;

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
    return-void
.end method

.method public g(Lcom/fasterxml/jackson/core/i;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 p2, 0x5d

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 4
    .line 5
    .line 6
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
    iget-object v0, p0, LF3/k;->b:LF3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LF3/m;->d()C

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF3/k;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public j(Lcom/fasterxml/jackson/core/i;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 p2, 0x7d

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 4
    .line 5
    .line 6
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
    const/16 v0, 0x5b

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/i;->I3(C)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l(LF3/m;)LF3/k;
    .locals 0

    .line 1
    iput-object p1, p0, LF3/k;->b:LF3/m;

    .line 2
    .line 3
    return-object p0
.end method
