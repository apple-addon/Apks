.class public abstract LV3/b;
.super LG3/m;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LG3/m;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract hashCode()I
.end method

.method public i()Lcom/fasterxml/jackson/core/l$b;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public abstract j(Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation
.end method

.method public j1(I)LG3/m;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x1

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    const-string p1, "Node of type `%s` has no indexed values"

    .line 16
    .line 17
    invoke-virtual {p0, p1, v0}, LG3/m;->S(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LG3/m;

    .line 22
    .line 23
    return-object p1
.end method

.method public k1(Ljava/lang/String;)LG3/m;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x1

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    const-string p1, "Node of type `%s` has no fields"

    .line 16
    .line 17
    invoke-virtual {p0, p1, v0}, LG3/m;->S(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, LG3/m;

    .line 22
    .line 23
    return-object p1
.end method

.method public abstract l()Lcom/fasterxml/jackson/core/p;
.end method

.method public abstract n(Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation
.end method

.method public o(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/l;
    .locals 1

    .line 1
    new-instance v0, LV3/z;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LV3/z;-><init>(LG3/m;Lcom/fasterxml/jackson/core/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public p1()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, LV3/k;->b(LG3/m;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q()Lcom/fasterxml/jackson/core/l;
    .locals 1

    .line 1
    new-instance v0, LV3/z;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LV3/z;-><init>(LG3/m;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, LV3/k;->c(LG3/m;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public writeReplace()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {p0}, LV3/s;->a(Ljava/lang/Object;)LV3/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final x0(Ljava/lang/String;)LG3/m;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/m;->y0(Ljava/lang/String;)LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, LV3/q;->t1()LV3/q;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    return-object p1
.end method
