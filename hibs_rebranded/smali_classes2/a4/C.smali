.class public La4/C;
.super Lcom/fasterxml/jackson/core/o;
.source "SourceFile"


# instance fields
.field public final f:Lcom/fasterxml/jackson/core/o;

.field public final g:Lcom/fasterxml/jackson/core/j;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, -0x1

    .line 2
    invoke-direct {p0, v0, v1}, Lcom/fasterxml/jackson/core/o;-><init>(II)V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, La4/C;->f:Lcom/fasterxml/jackson/core/o;

    .line 4
    sget-object v0, Lcom/fasterxml/jackson/core/j;->g:Lcom/fasterxml/jackson/core/j;

    iput-object v0, p0, La4/C;->g:Lcom/fasterxml/jackson/core/j;

    return-void
.end method

.method public constructor <init>(La4/C;II)V
    .locals 0

    .line 18
    invoke-direct {p0, p2, p3}, Lcom/fasterxml/jackson/core/o;-><init>(II)V

    .line 19
    iput-object p1, p0, La4/C;->f:Lcom/fasterxml/jackson/core/o;

    .line 20
    iget-object p1, p1, La4/C;->g:Lcom/fasterxml/jackson/core/j;

    iput-object p1, p0, La4/C;->g:Lcom/fasterxml/jackson/core/j;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/o;Lcom/fasterxml/jackson/core/j;)V
    .locals 1

    .line 13
    invoke-direct {p0, p1}, Lcom/fasterxml/jackson/core/o;-><init>(Lcom/fasterxml/jackson/core/o;)V

    .line 14
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->e()Lcom/fasterxml/jackson/core/o;

    move-result-object v0

    iput-object v0, p0, La4/C;->f:Lcom/fasterxml/jackson/core/o;

    .line 15
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->b()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, La4/C;->h:Ljava/lang/String;

    .line 16
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->c()Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, La4/C;->i:Ljava/lang/Object;

    .line 17
    iput-object p2, p0, La4/C;->g:Lcom/fasterxml/jackson/core/j;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/o;Ljava/lang/Object;)V
    .locals 1

    .line 5
    invoke-direct {p0, p1}, Lcom/fasterxml/jackson/core/o;-><init>(Lcom/fasterxml/jackson/core/o;)V

    .line 6
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->e()Lcom/fasterxml/jackson/core/o;

    move-result-object v0

    iput-object v0, p0, La4/C;->f:Lcom/fasterxml/jackson/core/o;

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->b()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, La4/C;->h:Ljava/lang/String;

    .line 8
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/o;->c()Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, La4/C;->i:Ljava/lang/Object;

    .line 9
    instance-of v0, p1, LB3/d;

    if-eqz v0, :cond_0

    .line 10
    check-cast p1, LB3/d;

    .line 11
    invoke-virtual {p1, p2}, LB3/d;->f(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/j;

    move-result-object p1

    iput-object p1, p0, La4/C;->g:Lcom/fasterxml/jackson/core/j;

    goto :goto_0

    .line 12
    :cond_0
    sget-object p1, Lcom/fasterxml/jackson/core/j;->g:Lcom/fasterxml/jackson/core/j;

    iput-object p1, p0, La4/C;->g:Lcom/fasterxml/jackson/core/j;

    :goto_0
    return-void
.end method

.method public static t(Lcom/fasterxml/jackson/core/o;)La4/C;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    new-instance p0, La4/C;

    .line 4
    .line 5
    invoke-direct {p0}, La4/C;-><init>()V

    .line 6
    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance v0, La4/C;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p0, v1}, La4/C;-><init>(Lcom/fasterxml/jackson/core/o;Lcom/fasterxml/jackson/core/j;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La4/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, La4/C;->i:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Lcom/fasterxml/jackson/core/o;
    .locals 1

    .line 1
    iget-object v0, p0, La4/C;->f:Lcom/fasterxml/jackson/core/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Z
    .locals 1

    .line 1
    iget-object v0, p0, La4/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public p(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, La4/C;->i:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public r()La4/C;
    .locals 3

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 6
    .line 7
    new-instance v0, La4/C;

    .line 8
    .line 9
    const/4 v2, -0x1

    .line 10
    invoke-direct {v0, p0, v1, v2}, La4/C;-><init>(La4/C;II)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public s()La4/C;
    .locals 3

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 6
    .line 7
    new-instance v0, La4/C;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, -0x1

    .line 11
    invoke-direct {v0, p0, v1, v2}, La4/C;-><init>(La4/C;II)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public u()La4/C;
    .locals 3

    .line 1
    iget-object v0, p0, La4/C;->f:Lcom/fasterxml/jackson/core/o;

    .line 2
    .line 3
    instance-of v1, v0, La4/C;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, La4/C;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    new-instance v0, La4/C;

    .line 13
    .line 14
    invoke-direct {v0}, La4/C;-><init>()V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    new-instance v1, La4/C;

    .line 19
    .line 20
    iget-object v2, p0, La4/C;->g:Lcom/fasterxml/jackson/core/j;

    .line 21
    .line 22
    invoke-direct {v1, v0, v2}, La4/C;-><init>(Lcom/fasterxml/jackson/core/o;Lcom/fasterxml/jackson/core/j;)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method

.method public v(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    iput-object p1, p0, La4/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public w()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 6
    .line 7
    return-void
.end method
