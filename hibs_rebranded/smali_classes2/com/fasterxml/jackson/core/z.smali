.class public abstract Lcom/fasterxml/jackson/core/z;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a()Lcom/fasterxml/jackson/core/A;
.end method

.method public abstract b()Lcom/fasterxml/jackson/core/A;
.end method

.method public c()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public d()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public abstract e(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/fasterxml/jackson/core/A;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation
.end method

.method public abstract f(Lcom/fasterxml/jackson/core/A;)Lcom/fasterxml/jackson/core/l;
.end method

.method public abstract g(Lcom/fasterxml/jackson/core/i;Lcom/fasterxml/jackson/core/A;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation
.end method
