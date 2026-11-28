.class public Lcom/fasterxml/jackson/core/k;
.super Lcom/fasterxml/jackson/core/exc/b;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x2L


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/fasterxml/jackson/core/exc/b;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Lcom/fasterxml/jackson/core/j;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/fasterxml/jackson/core/exc/b;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Lcom/fasterxml/jackson/core/j;)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Lcom/fasterxml/jackson/core/j;Ljava/lang/Throwable;)V
    .locals 0

    .line 6
    invoke-direct {p0, p2, p3, p4}, Lcom/fasterxml/jackson/core/exc/b;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lcom/fasterxml/jackson/core/exc/b;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/fasterxml/jackson/core/exc/b;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;Ljava/lang/Throwable;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/fasterxml/jackson/core/exc/b;-><init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic e()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/k;->f()Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public f()Lcom/fasterxml/jackson/core/l;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/fasterxml/jackson/core/exc/b;->f()Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public g()LF3/l;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/fasterxml/jackson/core/exc/b;->g()LF3/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/fasterxml/jackson/core/exc/b;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/fasterxml/jackson/core/exc/b;->h()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic i(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/exc/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/k;->k(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j(LF3/l;)Lcom/fasterxml/jackson/core/exc/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/k;->l(LF3/l;)Lcom/fasterxml/jackson/core/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public k(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/k;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/exc/b;->b:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public l(LF3/l;)Lcom/fasterxml/jackson/core/k;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/exc/b;->c:LF3/l;

    .line 2
    .line 3
    return-object p0
.end method
