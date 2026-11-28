.class public Ly3/c;
.super Ly3/d;
.source "SourceFile"


# instance fields
.field public final b:Lcom/fasterxml/jackson/core/m;


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/m;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ly3/d;-><init>()V

    .line 3
    iput-object p1, p0, Ly3/c;->b:Lcom/fasterxml/jackson/core/m;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/fasterxml/jackson/core/m;->j(Ljava/lang/String;)Lcom/fasterxml/jackson/core/m;

    move-result-object p1

    invoke-direct {p0, p1}, Ly3/c;-><init>(Lcom/fasterxml/jackson/core/m;)V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly3/c;->b:Lcom/fasterxml/jackson/core/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/m;->s()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d()Ly3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public e()Ly3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public h(I)Ly3/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ly3/c;->b:Lcom/fasterxml/jackson/core/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/m;->q(I)Lcom/fasterxml/jackson/core/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/m;->s()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    sget-object p1, Ly3/d;->a:Ly3/d;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_1
    new-instance v0, Ly3/c;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Ly3/c;-><init>(Lcom/fasterxml/jackson/core/m;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public q(Ljava/lang/String;)Ly3/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ly3/c;->b:Lcom/fasterxml/jackson/core/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/m;->r(Ljava/lang/String;)Lcom/fasterxml/jackson/core/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/m;->s()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    sget-object p1, Ly3/d;->a:Ly3/d;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_1
    new-instance v0, Ly3/c;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Ly3/c;-><init>(Lcom/fasterxml/jackson/core/m;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[JsonPointerFilter at: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Ly3/c;->b:Lcom/fasterxml/jackson/core/m;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "]"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
