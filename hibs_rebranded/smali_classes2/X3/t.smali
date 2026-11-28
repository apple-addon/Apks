.class public LX3/t;
.super LY3/d;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final m:La4/s;


# direct methods
.method public constructor <init>(LX3/t;LX3/i;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, LY3/d;-><init>(LY3/d;LX3/i;)V

    .line 4
    iget-object p1, p1, LX3/t;->m:La4/s;

    iput-object p1, p0, LX3/t;->m:La4/s;

    return-void
.end method

.method public constructor <init>(LX3/t;LX3/i;Ljava/lang/Object;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3}, LY3/d;-><init>(LY3/d;LX3/i;Ljava/lang/Object;)V

    .line 6
    iget-object p1, p1, LX3/t;->m:La4/s;

    iput-object p1, p0, LX3/t;->m:La4/s;

    return-void
.end method

.method public constructor <init>(LX3/t;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/t;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 7
    invoke-direct {p0, p1, p2}, LY3/d;-><init>(LY3/d;Ljava/util/Set;)V

    .line 8
    iget-object p1, p1, LX3/t;->m:La4/s;

    iput-object p1, p0, LX3/t;->m:La4/s;

    return-void
.end method

.method public constructor <init>(LY3/d;La4/s;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LY3/d;-><init>(LY3/d;La4/s;)V

    .line 2
    iput-object p2, p0, LX3/t;->m:La4/s;

    return-void
.end method


# virtual methods
.method public E()LY3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public K(Ljava/lang/Object;)LY3/d;
    .locals 2

    .line 1
    new-instance v0, LX3/t;

    .line 2
    .line 3
    iget-object v1, p0, LY3/d;->i:LX3/i;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1, p1}, LX3/t;-><init>(LX3/t;LX3/i;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public L(Ljava/util/Set;)LY3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "LY3/d;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/t;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LX3/t;-><init>(LX3/t;Ljava/util/Set;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public N(LX3/i;)LY3/d;
    .locals 1

    .line 1
    new-instance v0, LX3/t;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LX3/t;-><init>(LX3/t;LX3/i;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public isUnwrappingSerializer()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->H1(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, p1, p2, p3, v0}, LY3/d;->C(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, LY3/d;->g:Ljava/lang/Object;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->I(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LG3/D;->h:LG3/D;

    .line 2
    .line 3
    invoke-virtual {p3, v0}, LG3/E;->y0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`"

    .line 14
    .line 15
    invoke-virtual {p3, v0, v1}, LG3/e;->A(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->H1(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LY3/d;->i:LX3/i;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2, p3, p4}, LY3/d;->B(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    iget-object p4, p0, LY3/d;->g:Ljava/lang/Object;

    .line 30
    .line 31
    if-eqz p4, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->I(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, LY3/d;->H(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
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
    const-string v1, "UnwrappingBeanSerializer for "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LY3/M;->handledType()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public unwrappingSerializer(La4/s;)LG3/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La4/s;",
            ")",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/t;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LX3/t;-><init>(LY3/d;La4/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic withFilterId(Ljava/lang/Object;)LG3/o;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LX3/t;->K(Ljava/lang/Object;)LY3/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
