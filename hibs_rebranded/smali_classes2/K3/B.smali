.class public final LK3/B;
.super LG3/k;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LG3/k<",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LS3/e;

.field public final b:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS3/e;LG3/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS3/e;",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LG3/k;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/B;->a:LS3/e;

    .line 5
    .line 6
    iput-object p2, p0, LK3/B;->b:LG3/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/B;->b:LG3/k;

    iget-object v1, p0, LK3/B;->a:LS3/e;

    invoke-virtual {v0, p1, p2, v1}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    iget-object v0, p0, LK3/B;->b:LG3/k;

    invoke-virtual {v0, p1, p2, p3}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string p2, "Type-wrapped deserializer\'s deserializeWithType should never get called"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public getDelegatee()LG3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/B;->b:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->getDelegatee()LG3/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getEmptyValue(LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/B;->b:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/k;->getEmptyValue(LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getKnownPropertyNames()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/B;->b:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->getKnownPropertyNames()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getNullValue(LG3/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/B;->b:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/k;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public handledType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK3/B;->b:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/k;->handledType()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public supportsUpdate(LG3/f;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LK3/B;->b:LG3/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/k;->supportsUpdate(LG3/f;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
