.class public LG3/s;
.super Lcom/fasterxml/jackson/core/f;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = -0x1L


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LG3/s;-><init>(LG3/u;)V

    return-void
.end method

.method public constructor <init>(LG3/u;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lcom/fasterxml/jackson/core/f;-><init>(Lcom/fasterxml/jackson/core/s;)V

    if-nez p1, :cond_0

    .line 4
    new-instance p1, LG3/u;

    invoke-direct {p1, p0}, LG3/u;-><init>(Lcom/fasterxml/jackson/core/f;)V

    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->N0(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/f;

    :cond_0
    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/f;LG3/u;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/fasterxml/jackson/core/f;-><init>(Lcom/fasterxml/jackson/core/f;Lcom/fasterxml/jackson/core/s;)V

    if-nez p2, :cond_0

    .line 6
    new-instance p1, LG3/u;

    invoke-direct {p1, p0}, LG3/u;-><init>(Lcom/fasterxml/jackson/core/f;)V

    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->N0(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/f;

    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic A0()Lcom/fasterxml/jackson/core/s;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/s;->R0()LG3/u;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public F0(Lz3/c;)Lz3/d;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LG3/s;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->G0(Lz3/c;)Lz3/d;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public final R0()LG3/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->f:Lcom/fasterxml/jackson/core/s;

    .line 2
    .line 3
    check-cast v0, LG3/u;

    .line 4
    .line 5
    return-object v0
.end method

.method public g0()Lcom/fasterxml/jackson/core/f;
    .locals 2

    .line 1
    const-class v0, LG3/s;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->G(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LG3/s;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, LG3/s;-><init>(Lcom/fasterxml/jackson/core/f;LG3/u;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public x()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "JSON"

    .line 2
    .line 3
    return-object v0
.end method
