.class public abstract LG3/g;
.super LG3/e;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final b:LJ3/o;

.field public final c:LJ3/p;

.field public final d:LG3/f;

.field public final e:I

.field public final f:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public transient g:Lcom/fasterxml/jackson/core/l;

.field public final h:LG3/i;

.field public transient i:La4/c;

.field public transient j:La4/u;

.field public transient k:Ljava/text/DateFormat;

.field public transient l:LI3/e;

.field public m:La4/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La4/r<",
            "LG3/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LG3/g;)V
    .locals 1

    .line 30
    invoke-direct {p0}, LG3/e;-><init>()V

    .line 31
    new-instance v0, LJ3/o;

    invoke-direct {v0}, LJ3/o;-><init>()V

    iput-object v0, p0, LG3/g;->b:LJ3/o;

    .line 32
    iget-object v0, p1, LG3/g;->c:LJ3/p;

    iput-object v0, p0, LG3/g;->c:LJ3/p;

    .line 33
    iget-object v0, p1, LG3/g;->d:LG3/f;

    iput-object v0, p0, LG3/g;->d:LG3/f;

    .line 34
    iget v0, p1, LG3/g;->e:I

    iput v0, p0, LG3/g;->e:I

    .line 35
    iget-object p1, p1, LG3/g;->f:Ljava/lang/Class;

    iput-object p1, p0, LG3/g;->f:Ljava/lang/Class;

    const/4 p1, 0x0

    .line 36
    iput-object p1, p0, LG3/g;->h:LG3/i;

    return-void
.end method

.method public constructor <init>(LG3/g;LG3/f;Lcom/fasterxml/jackson/core/l;LG3/i;)V
    .locals 1

    .line 21
    invoke-direct {p0}, LG3/e;-><init>()V

    .line 22
    iget-object v0, p1, LG3/g;->b:LJ3/o;

    iput-object v0, p0, LG3/g;->b:LJ3/o;

    .line 23
    iget-object p1, p1, LG3/g;->c:LJ3/p;

    iput-object p1, p0, LG3/g;->c:LJ3/p;

    .line 24
    iput-object p2, p0, LG3/g;->d:LG3/f;

    .line 25
    invoke-virtual {p2}, LG3/f;->N0()I

    move-result p1

    iput p1, p0, LG3/g;->e:I

    .line 26
    invoke-virtual {p2}, LI3/j;->k()Ljava/lang/Class;

    move-result-object p1

    iput-object p1, p0, LG3/g;->f:Ljava/lang/Class;

    .line 27
    iput-object p3, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 28
    iput-object p4, p0, LG3/g;->h:LG3/i;

    .line 29
    invoke-virtual {p2}, LI3/j;->m()LI3/e;

    move-result-object p1

    iput-object p1, p0, LG3/g;->l:LI3/e;

    return-void
.end method

.method public constructor <init>(LG3/g;LJ3/p;)V
    .locals 1

    .line 12
    invoke-direct {p0}, LG3/e;-><init>()V

    .line 13
    iget-object v0, p1, LG3/g;->b:LJ3/o;

    iput-object v0, p0, LG3/g;->b:LJ3/o;

    .line 14
    iput-object p2, p0, LG3/g;->c:LJ3/p;

    .line 15
    iget-object p2, p1, LG3/g;->d:LG3/f;

    iput-object p2, p0, LG3/g;->d:LG3/f;

    .line 16
    iget p2, p1, LG3/g;->e:I

    iput p2, p0, LG3/g;->e:I

    .line 17
    iget-object p2, p1, LG3/g;->f:Ljava/lang/Class;

    iput-object p2, p0, LG3/g;->f:Ljava/lang/Class;

    .line 18
    iget-object p2, p1, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    iput-object p2, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 19
    iget-object p2, p1, LG3/g;->h:LG3/i;

    iput-object p2, p0, LG3/g;->h:LG3/i;

    .line 20
    iget-object p1, p1, LG3/g;->l:LI3/e;

    iput-object p1, p0, LG3/g;->l:LI3/e;

    return-void
.end method

.method public constructor <init>(LJ3/p;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LG3/g;-><init>(LJ3/p;LJ3/o;)V

    return-void
.end method

.method public constructor <init>(LJ3/p;LJ3/o;)V
    .locals 1

    .line 3
    invoke-direct {p0}, LG3/e;-><init>()V

    .line 4
    const-string v0, "Cannot pass null DeserializerFactory"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p1, p0, LG3/g;->c:LJ3/p;

    if-nez p2, :cond_0

    .line 5
    new-instance p2, LJ3/o;

    invoke-direct {p2}, LJ3/o;-><init>()V

    .line 6
    :cond_0
    iput-object p2, p0, LG3/g;->b:LJ3/o;

    const/4 p1, 0x0

    .line 7
    iput p1, p0, LG3/g;->e:I

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, LG3/g;->d:LG3/f;

    .line 9
    iput-object p1, p0, LG3/g;->h:LG3/i;

    .line 10
    iput-object p1, p0, LG3/g;->f:Ljava/lang/Class;

    .line 11
    iput-object p1, p0, LG3/g;->l:LI3/e;

    return-void
.end method


# virtual methods
.method public abstract A0(LO3/a;Ljava/lang/Object;)LG3/p;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public final C0()La4/u;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/g;->j:La4/u;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, La4/u;

    .line 6
    .line 7
    invoke-direct {v0}, La4/u;-><init>()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, LG3/g;->j:La4/u;

    .line 13
    .line 14
    :goto_0
    return-object v0
.end method

.method public bridge synthetic D(Ljava/lang/Object;Ljava/lang/Object;)LG3/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LG3/g;->i1(Ljava/lang/Object;Ljava/lang/Object;)LG3/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public D0(Ljava/lang/Class;)LG3/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/l;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, p1, v0}, LG3/g;->E0(Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;)LG3/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public E(Ljava/lang/Class;Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            ")Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p2, :cond_2

    .line 3
    .line 4
    invoke-virtual {p1, p2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Class;->isPrimitive()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-static {p1}, La4/h;->u0(Ljava/lang/Class;)Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x0

    .line 29
    :cond_2
    :goto_0
    return v0
.end method

.method public E0(Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;)LG3/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/fasterxml/jackson/core/p;",
            ")",
            "LG3/l;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v1, v1, [Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object p1, v1, v2

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    aput-object p2, v1, p1

    .line 15
    .line 16
    const-string p1, "Cannot deserialize instance of %s out of %s token"

    .line 17
    .line 18
    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {v0, p1}, LG3/l;->n(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)LG3/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public abstract F()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJ3/w;
        }
    .end annotation
.end method

.method public F0(Ljava/lang/String;)LG3/l;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, LG3/l;->n(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)LG3/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public G(Ljava/util/Date;)Ljava/util/Calendar;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/g;->t()Ljava/util/TimeZone;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public varargs G0(Ljava/lang/String;[Ljava/lang/Object;)LG3/l;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, LG3/l;->n(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)LG3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final H(Ljava/lang/Class;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/j;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    return-object p1
.end method

.method public H0(LG3/j;Ljava/lang/String;)LG3/l;
    .locals 3

    .line 1
    const-string v0, "Missing type id when trying to resolve subtype of %s"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object p1, v1, v2

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 14
    .line 15
    invoke-virtual {p0, v0, p2}, LG3/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-static {v1, p2, p1, v0}, LM3/e;->E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/String;)LM3/e;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public abstract I(LO3/a;Ljava/lang/Object;)LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "Ljava/lang/Object;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public I0(Ljava/lang/String;)Ljava/util/Date;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, LG3/g;->W()Ljava/text/DateFormat;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 6
    .line 7
    .line 8
    move-result-object p1
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object p1

    .line 10
    :catch_0
    move-exception v0

    .line 11
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    invoke-static {v0}, La4/h;->o(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v2, 0x2

    .line 18
    new-array v2, v2, [Ljava/lang/Object;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    aput-object p1, v2, v3

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    aput-object v0, v2, p1

    .line 25
    .line 26
    const-string p1, "Failed to parse Date value \'%s\': %s"

    .line 27
    .line 28
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v1
.end method

.method public J0(Lcom/fasterxml/jackson/core/l;LG3/d;LG3/j;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/d;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p2}, LG3/g;->M(LG3/j;LG3/d;)LG3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p3}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p2}, La4/h;->c0(La4/t;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const/4 v0, 0x2

    .line 16
    new-array v0, v0, [Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    aput-object p1, v0, v1

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    aput-object p2, v0, p1

    .line 23
    .line 24
    const-string p1, "Could not find JsonDeserializer for type %s (via property %s)"

    .line 25
    .line 26
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p3, p1}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_0
    invoke-virtual {v0, p1, p0}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public K(Ljava/lang/Class;)LG3/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/l;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Unexpected end-of-input when trying to deserialize a "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, p1, v1}, LM3/f;->A(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Ljava/lang/String;)LM3/f;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public K0(Lcom/fasterxml/jackson/core/l;LG3/d;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/d;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/g;->u()LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p3}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p0, p1, p2, p3}, LG3/g;->J0(Lcom/fasterxml/jackson/core/l;LG3/d;LG3/j;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public L(Ljava/lang/String;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/g;->u()LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LZ3/n;->e0(Ljava/lang/String;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public L0(Lcom/fasterxml/jackson/core/l;)LG3/m;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->J()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, LG3/g;->Z()LV3/n;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, LV3/n;->l()LG3/m;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, LG3/g;->Z()LV3/n;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, LV3/n;->n()LV3/t;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 36
    .line 37
    const-class v1, LG3/m;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, LG3/g;->R(LG3/j;)LG3/k;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, p1, p0}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, LG3/m;

    .line 52
    .line 53
    return-object p1
.end method

.method public final M(LG3/j;LG3/d;)LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "LG3/d;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->b:LJ3/o;

    .line 2
    .line 3
    iget-object v1, p0, LG3/g;->c:LJ3/p;

    .line 4
    .line 5
    invoke-virtual {v0, p0, v1, p1}, LJ3/o;->o(LG3/g;LJ3/p;LG3/j;)LG3/k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0, p2, p1}, LG3/g;->h0(LG3/k;LG3/d;LG3/j;)LG3/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public M0(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LG3/g;->R(LG3/j;)LG3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v2, "Could not find JsonDeserializer for type "

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-static {p2}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p0, p2, v1}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {v0, p1, p0}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public final N(Ljava/lang/Object;LG3/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->h:LG3/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, La4/h;->i(Ljava/lang/Object;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "No \'injectableValues\' configured, cannot inject value with id [%s]"

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    new-array v2, v2, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    aput-object p1, v2, v3

    .line 16
    .line 17
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v0, v1}, LG3/e;->A(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, LG3/g;->h:LG3/i;

    .line 25
    .line 26
    invoke-virtual {v0, p1, p0, p2, p3}, LG3/i;->a(Ljava/lang/Object;LG3/g;LG3/d;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public N0(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/g;->u()LZ3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2}, LG3/g;->M0(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final O(LG3/j;LG3/d;)LG3/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->b:LJ3/o;

    .line 2
    .line 3
    iget-object v1, p0, LG3/g;->c:LJ3/p;

    .line 4
    .line 5
    invoke-virtual {v0, p0, v1, p1}, LJ3/o;->n(LG3/g;LJ3/p;LG3/j;)LG3/p;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    instance-of v0, p1, LJ3/j;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p1, LJ3/j;

    .line 14
    .line 15
    invoke-interface {p1, p0, p2}, LJ3/j;->a(LG3/g;LG3/d;)LG3/p;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    return-object p1
.end method

.method public O0(LG3/k;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/k<",
            "*>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/g;->c0(LG3/k;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    return-object p1
.end method

.method public final P(LG3/j;)LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->b:LJ3/o;

    .line 2
    .line 3
    iget-object v1, p0, LG3/g;->c:LJ3/p;

    .line 4
    .line 5
    invoke-virtual {v0, p0, v1, p1}, LJ3/o;->o(LG3/g;LJ3/p;LG3/j;)LG3/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public varargs P0(LG3/c;LO3/s;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/c;",
            "LO3/s;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-static {p2}, La4/h;->c0(La4/t;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    invoke-virtual {p1}, LG3/c;->x()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "Invalid definition for property %s (of type %s): %s"

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    new-array v2, v2, [Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object p4, v2, v3

    .line 24
    .line 25
    const/4 p4, 0x1

    .line 26
    aput-object v0, v2, p4

    .line 27
    .line 28
    const/4 p4, 0x2

    .line 29
    aput-object p3, v2, p4

    .line 30
    .line 31
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    iget-object p4, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 36
    .line 37
    invoke-static {p4, p3, p1, p2}, LM3/b;->B(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/c;LO3/s;)LM3/b;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    throw p1
.end method

.method public abstract Q(Ljava/lang/Object;Lv3/L;Lv3/N;)LK3/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lv3/L<",
            "*>;",
            "Lv3/N;",
            ")",
            "LK3/z;"
        }
    .end annotation
.end method

.method public varargs Q0(LG3/c;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/c;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, LG3/c;->x()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-static {p3}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    const-string v0, "Invalid type definition for type %s: %s"

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    new-array v1, v1, [Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    aput-object p3, v1, v2

    .line 20
    .line 21
    const/4 p3, 0x1

    .line 22
    aput-object p2, v1, p3

    .line 23
    .line 24
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iget-object p3, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-static {p3, p2, p1, v0}, LM3/b;->B(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/c;LO3/s;)LM3/b;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    throw p1
.end method

.method public final R(LG3/j;)LG3/k;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->b:LJ3/o;

    .line 2
    .line 3
    iget-object v1, p0, LG3/g;->c:LJ3/p;

    .line 4
    .line 5
    invoke-virtual {v0, p0, v1, p1}, LJ3/o;->o(LG3/g;LJ3/p;LG3/j;)LG3/k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    invoke-virtual {p0, v0, v1, p1}, LG3/g;->h0(LG3/k;LG3/d;LG3/j;)LG3/k;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, LG3/g;->c:LJ3/p;

    .line 18
    .line 19
    iget-object v3, p0, LG3/g;->d:LG3/f;

    .line 20
    .line 21
    invoke-virtual {v2, v3, p1}, LJ3/p;->l(LG3/f;LG3/j;)LS3/e;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, v1}, LS3/e;->g(LG3/d;)LS3/e;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v1, LK3/B;

    .line 32
    .line 33
    invoke-direct {v1, p1, v0}, LK3/B;-><init>(LS3/e;LG3/k;)V

    .line 34
    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_1
    return-object v0
.end method

.method public varargs R0(LG3/d;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/d;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-interface {p1}, LG3/d;->getType()LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    :goto_0
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0, p3, p2}, LM3/f;->z(Lcom/fasterxml/jackson/core/l;LG3/j;Ljava/lang/String;)LM3/f;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-interface {p1}, LG3/d;->e()LO3/h;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    if-eqz p3, :cond_1

    .line 28
    .line 29
    invoke-virtual {p3}, LO3/h;->o()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-interface {p1}, LG3/d;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p2, p3, p1}, LG3/l;->v(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    throw p2
.end method

.method public final S()La4/c;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->i:La4/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, La4/c;

    .line 6
    .line 7
    invoke-direct {v0}, La4/c;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LG3/g;->i:La4/c;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LG3/g;->i:La4/c;

    .line 13
    .line 14
    return-object v0
.end method

.method public varargs S0(LG3/j;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/j;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-static {p3, p1, p2}, LM3/f;->z(Lcom/fasterxml/jackson/core/l;LG3/j;Ljava/lang/String;)LM3/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    throw p1
.end method

.method public final T()Lcom/fasterxml/jackson/core/a;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->n()Lcom/fasterxml/jackson/core/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public varargs T0(LG3/k;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/k<",
            "*>;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p1}, LG3/k;->handledType()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p3, p1, p2}, LM3/f;->A(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Ljava/lang/String;)LM3/f;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    throw p1
.end method

.method public U()LG3/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public varargs U0(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2, p3}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-static {p3, p1, p2}, LM3/f;->A(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Ljava/lang/String;)LM3/f;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    throw p1
.end method

.method public V()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->m:La4/r;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, La4/r;->d()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LG3/j;

    .line 12
    .line 13
    :goto_0
    return-object v0
.end method

.method public varargs V0(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, LG3/l;->n(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)LG3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    throw p1
.end method

.method public W()Ljava/text/DateFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->k:Ljava/text/DateFormat;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 7
    .line 8
    invoke-virtual {v0}, LI3/i;->q()Ljava/text/DateFormat;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/text/DateFormat;->clone()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/text/DateFormat;

    .line 17
    .line 18
    iput-object v0, p0, LG3/g;->k:Ljava/text/DateFormat;

    .line 19
    .line 20
    return-object v0
.end method

.method public varargs W0(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x0

    .line 6
    const-string v0, "No content to map due to end-of-input"

    .line 7
    .line 8
    invoke-static {p1, p2, v0}, LM3/f;->z(Lcom/fasterxml/jackson/core/l;LG3/j;Ljava/lang/String;)LM3/f;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    throw p1
.end method

.method public final X()I
    .locals 1

    .line 1
    iget v0, p0, LG3/g;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public varargs X0(LG3/j;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/j;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, LG3/g;->Z0(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public Y()LJ3/p;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->c:LJ3/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Z()LV3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public varargs Z0(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    invoke-static {p4, p1, p3}, LM3/f;->A(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Ljava/lang/String;)LM3/f;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p3, p1, p2}, LG3/l;->v(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    throw p3
.end method

.method public a1(Ljava/lang/Class;Lcom/fasterxml/jackson/core/l;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/fasterxml/jackson/core/l;",
            "Lcom/fasterxml/jackson/core/p;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object p3, v1, v2

    .line 10
    .line 11
    const/4 p3, 0x1

    .line 12
    aput-object v0, v1, p3

    .line 13
    .line 14
    const-string p3, "Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`"

    .line 15
    .line 16
    invoke-static {p3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-static {p2, p1, p3}, LM3/f;->A(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Ljava/lang/String;)LM3/f;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    throw p1
.end method

.method public final b0()Lcom/fasterxml/jackson/core/l;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public b1(Ljava/lang/Object;Ljava/lang/String;LG3/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, LG3/h;->g:LG3/h;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/g;->z0(LG3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p3}, LG3/k;->getKnownPropertyNames()Ljava/util/Collection;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    :goto_0
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 18
    .line 19
    invoke-static {v0, p1, p2, p3}, LM3/h;->H(Lcom/fasterxml/jackson/core/l;Ljava/lang/Object;Ljava/lang/String;Ljava/util/Collection;)LM3/h;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    throw p1

    .line 24
    :cond_1
    return-void
.end method

.method public c0(LG3/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    sget-object v0, LG3/q;->E:LG3/q;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/g;->w(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, LG3/k;->handledType()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x1

    .line 23
    new-array v1, v1, [Ljava/lang/Object;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    aput-object v0, v1, v2

    .line 27
    .line 28
    const-string v0, "Invalid configuration: values of type %s cannot be merged"

    .line 29
    .line 30
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1, v0, p1}, LM3/b;->C(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)LM3/b;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    throw p1
.end method

.method public c1(LK3/s;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LK3/s;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-static {p2}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p1, LK3/s;->b:LG3/y;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v1, v1, [Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object p2, v1, v2

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    aput-object v0, v1, p2

    .line 15
    .line 16
    const-string p2, "No Object Id found for an instance of %s, to assign to property \'%s\'"

    .line 17
    .line 18
    invoke-static {p2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-object p1, p1, LK3/s;->f:LJ3/v;

    .line 23
    .line 24
    new-array v0, v2, [Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2, v0}, LG3/g;->R0(LG3/d;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public d0(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            "Ljava/lang/Throwable;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->P0()La4/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, La4/r;->d()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LJ3/n;

    .line 14
    .line 15
    invoke-virtual {v1, p0, p1, p2, p3}, LJ3/n;->a(LG3/g;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, LJ3/n;->a:Ljava/lang/Object;

    .line 20
    .line 21
    if-eq v1, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1, v1}, LG3/g;->E(Ljava/lang/Class;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_0
    invoke-virtual {p0, p1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {p1}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {v1}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/4 v4, 0x2

    .line 43
    new-array v4, v4, [Ljava/lang/Object;

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    aput-object v3, v4, v5

    .line 47
    .line 48
    const/4 v3, 0x1

    .line 49
    aput-object v1, v4, v3

    .line 50
    .line 51
    const-string v1, "DeserializationProblemHandler.handleInstantiationProblem() for type %s returned value of type %s"

    .line 52
    .line 53
    invoke-static {v1, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p0, v2, v1}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-virtual {v0}, La4/r;->c()La4/r;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-static {p3}, La4/h;->o0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 66
    .line 67
    .line 68
    sget-object p2, LG3/h;->r:LG3/h;

    .line 69
    .line 70
    invoke-virtual {p0, p2}, LG3/g;->z0(LG3/h;)Z

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    if-nez p2, :cond_3

    .line 75
    .line 76
    invoke-static {p3}, La4/h;->p0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 77
    .line 78
    .line 79
    :cond_3
    invoke-virtual {p0, p1, p3}, LG3/g;->y0(Ljava/lang/Class;Ljava/lang/Throwable;)LG3/l;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    throw p1
.end method

.method public varargs d1(LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    invoke-virtual {p0, p4, p1, p2, p3}, LG3/g;->o1(Lcom/fasterxml/jackson/core/l;LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;)LG3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    throw p1
.end method

.method public varargs e0(Ljava/lang/Class;LJ3/y;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LJ3/y;",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    if-nez p3, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    :cond_0
    invoke-virtual {p0, p4, p5}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    iget-object p5, p0, LG3/g;->d:LG3/f;

    .line 15
    .line 16
    invoke-virtual {p5}, LG3/f;->P0()La4/r;

    .line 17
    .line 18
    .line 19
    move-result-object p5

    .line 20
    :goto_0
    if-eqz p5, :cond_3

    .line 21
    .line 22
    invoke-virtual {p5}, La4/r;->d()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, LJ3/n;

    .line 27
    .line 28
    move-object v4, p0

    .line 29
    move-object v5, p1

    .line 30
    move-object v6, p2

    .line 31
    move-object v7, p3

    .line 32
    move-object v8, p4

    .line 33
    invoke-virtual/range {v3 .. v8}, LJ3/n;->b(LG3/g;Ljava/lang/Class;LJ3/y;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    sget-object v4, LJ3/n;->a:Ljava/lang/Object;

    .line 38
    .line 39
    if-eq v3, v4, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0, p1, v3}, LG3/g;->E(Ljava/lang/Class;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    return-object v3

    .line 48
    :cond_1
    invoke-virtual {p0, p1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-static {p1}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-static {v3}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    new-array v6, v1, [Ljava/lang/Object;

    .line 61
    .line 62
    aput-object v5, v6, v2

    .line 63
    .line 64
    aput-object v3, v6, v0

    .line 65
    .line 66
    const-string v3, "DeserializationProblemHandler.handleMissingInstantiator() for type %s returned value of type %s"

    .line 67
    .line 68
    invoke-static {v3, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {p0, v4, v3}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-virtual {p5}, La4/r;->c()La4/r;

    .line 76
    .line 77
    .line 78
    move-result-object p5

    .line 79
    goto :goto_0

    .line 80
    :cond_3
    if-eqz p2, :cond_4

    .line 81
    .line 82
    invoke-virtual {p2}, LJ3/y;->k()Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-nez p2, :cond_4

    .line 87
    .line 88
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    new-array p3, v1, [Ljava/lang/Object;

    .line 93
    .line 94
    aput-object p2, p3, v2

    .line 95
    .line 96
    aput-object p4, p3, v0

    .line 97
    .line 98
    const-string p2, "Cannot construct instance of %s (no Creators, like default construct, exist): %s"

    .line 99
    .line 100
    invoke-static {p2, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-virtual {p0, p1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p0, p1, p2}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    return-object p1

    .line 113
    :cond_4
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    new-array p3, v1, [Ljava/lang/Object;

    .line 118
    .line 119
    aput-object p2, p3, v2

    .line 120
    .line 121
    aput-object p4, p3, v0

    .line 122
    .line 123
    const-string p2, "Cannot construct instance of %s (although at least one Creator exists): %s"

    .line 124
    .line 125
    invoke-static {p2, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    new-array p3, v2, [Ljava/lang/Object;

    .line 130
    .line 131
    invoke-virtual {p0, p1, p2, p3}, LG3/g;->U0(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    return-object p1
.end method

.method public varargs e1(LG3/k;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;",
            "Lcom/fasterxml/jackson/core/p;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    invoke-virtual {p1}, LG3/k;->handledType()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p4, p1, p2, p3}, LG3/g;->q1(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;)LG3/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    throw p1
.end method

.method public f0(LG3/j;LS3/f;Ljava/lang/String;)LG3/j;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->P0()La4/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {v0}, La4/r;->d()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LJ3/n;

    .line 14
    .line 15
    invoke-virtual {v1, p0, p1, p2, p3}, LJ3/n;->d(LG3/g;LG3/j;LS3/f;Ljava/lang/String;)LG3/j;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    const-class p2, Ljava/lang/Void;

    .line 22
    .line 23
    invoke-virtual {v1, p2}, LG3/j;->k(Ljava/lang/Class;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    const/4 p3, 0x0

    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    return-object p3

    .line 31
    :cond_0
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {v1, p2}, LG3/j;->Y(Ljava/lang/Class;)Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v0, "problem handler tried to resolve into non-subtype: "

    .line 48
    .line 49
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p0, p1, p3, p2}, LG3/g;->v(LG3/j;Ljava/lang/String;Ljava/lang/String;)LG3/l;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    throw p1

    .line 68
    :cond_2
    invoke-virtual {v0}, La4/r;->c()La4/r;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    invoke-virtual {p0, p1, p3}, LG3/g;->H0(LG3/j;Ljava/lang/String;)LG3/l;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    throw p1
.end method

.method public varargs f1(Lcom/fasterxml/jackson/core/l;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0, p1, p2, p3}, LG3/g;->p1(Lcom/fasterxml/jackson/core/l;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;)LG3/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    throw p1
.end method

.method public g0(LG3/k;LG3/d;LG3/j;)LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;",
            "LG3/d;",
            "LG3/j;",
            ")",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LJ3/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, La4/r;

    .line 6
    .line 7
    iget-object v1, p0, LG3/g;->m:La4/r;

    .line 8
    .line 9
    invoke-direct {v0, p3, v1}, La4/r;-><init>(Ljava/lang/Object;La4/r;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LG3/g;->m:La4/r;

    .line 13
    .line 14
    :try_start_0
    check-cast p1, LJ3/i;

    .line 15
    .line 16
    invoke-interface {p1, p0, p2}, LJ3/i;->a(LG3/g;LG3/d;)LG3/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    iget-object p2, p0, LG3/g;->m:La4/r;

    .line 21
    .line 22
    invoke-virtual {p2}, La4/r;->c()La4/r;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iput-object p2, p0, LG3/g;->m:La4/r;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    iget-object p2, p0, LG3/g;->m:La4/r;

    .line 31
    .line 32
    invoke-virtual {p2}, La4/r;->c()La4/r;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iput-object p2, p0, LG3/g;->m:La4/r;

    .line 37
    .line 38
    throw p1

    .line 39
    :cond_0
    :goto_0
    return-object p1
.end method

.method public varargs g1(Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/fasterxml/jackson/core/p;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0}, LG3/g;->b0()Lcom/fasterxml/jackson/core/l;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    invoke-virtual {p0, p4, p1, p2, p3}, LG3/g;->q1(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;)LG3/l;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    throw p1
.end method

.method public h0(LG3/k;LG3/d;LG3/j;)LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;",
            "LG3/d;",
            "LG3/j;",
            ")",
            "LG3/k<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LJ3/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, La4/r;

    .line 6
    .line 7
    iget-object v1, p0, LG3/g;->m:La4/r;

    .line 8
    .line 9
    invoke-direct {v0, p3, v1}, La4/r;-><init>(Ljava/lang/Object;La4/r;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LG3/g;->m:La4/r;

    .line 13
    .line 14
    :try_start_0
    check-cast p1, LJ3/i;

    .line 15
    .line 16
    invoke-interface {p1, p0, p2}, LJ3/i;->a(LG3/g;LG3/d;)LG3/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    iget-object p2, p0, LG3/g;->m:La4/r;

    .line 21
    .line 22
    invoke-virtual {p2}, La4/r;->c()La4/r;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iput-object p2, p0, LG3/g;->m:La4/r;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    iget-object p2, p0, LG3/g;->m:La4/r;

    .line 31
    .line 32
    invoke-virtual {p2}, La4/r;->c()La4/r;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iput-object p2, p0, LG3/g;->m:La4/r;

    .line 37
    .line 38
    throw p1

    .line 39
    :cond_0
    :goto_0
    return-object p1
.end method

.method public final h1(La4/u;)V
    .locals 2

    .line 1
    iget-object v0, p0, LG3/g;->j:La4/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, La4/u;->h()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, LG3/g;->j:La4/u;

    .line 10
    .line 11
    invoke-virtual {v1}, La4/u;->h()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-lt v0, v1, :cond_1

    .line 16
    .line 17
    :cond_0
    iput-object p1, p0, LG3/g;->j:La4/u;

    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public i0(LG3/j;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    const/4 v0, 0x0

    .line 6
    new-array v5, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v3, p2

    .line 12
    invoke-virtual/range {v0 .. v5}, LG3/g;->j0(LG3/j;Lcom/fasterxml/jackson/core/p;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public i1(Ljava/lang/Object;Ljava/lang/Object;)LG3/g;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->l:LI3/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LI3/e;->c(Ljava/lang/Object;Ljava/lang/Object;)LI3/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, LG3/g;->l:LI3/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public varargs j0(LG3/j;Lcom/fasterxml/jackson/core/p;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-virtual {p0, p4, p5}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    iget-object p5, p0, LG3/g;->d:LG3/f;

    .line 9
    .line 10
    invoke-virtual {p5}, LG3/f;->P0()La4/r;

    .line 11
    .line 12
    .line 13
    move-result-object p5

    .line 14
    :goto_0
    if-eqz p5, :cond_2

    .line 15
    .line 16
    invoke-virtual {p5}, La4/r;->d()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, LJ3/n;

    .line 21
    .line 22
    move-object v4, p0

    .line 23
    move-object v5, p1

    .line 24
    move-object v6, p2

    .line 25
    move-object v7, p3

    .line 26
    move-object v8, p4

    .line 27
    invoke-virtual/range {v3 .. v8}, LJ3/n;->e(LG3/g;LG3/j;Lcom/fasterxml/jackson/core/p;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    sget-object v4, LJ3/n;->a:Ljava/lang/Object;

    .line 32
    .line 33
    if-eq v3, v4, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {p0, v4, v3}, LG3/g;->E(Ljava/lang/Class;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    return-object v3

    .line 46
    :cond_0
    invoke-static {p1}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-static {v3}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    new-array v5, v0, [Ljava/lang/Object;

    .line 55
    .line 56
    aput-object v4, v5, v2

    .line 57
    .line 58
    aput-object v3, v5, v1

    .line 59
    .line 60
    const-string v3, "DeserializationProblemHandler.handleUnexpectedToken() for type %s returned value of type %s"

    .line 61
    .line 62
    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {p0, p1, v3}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    :cond_1
    invoke-virtual {p5}, La4/r;->c()La4/r;

    .line 70
    .line 71
    .line 72
    move-result-object p5

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    if-nez p4, :cond_4

    .line 75
    .line 76
    if-nez p2, :cond_3

    .line 77
    .line 78
    invoke-static {p1}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    new-array p3, v1, [Ljava/lang/Object;

    .line 83
    .line 84
    aput-object p2, p3, v2

    .line 85
    .line 86
    const-string p2, "Unexpected end-of-input when binding data into %s"

    .line 87
    .line 88
    invoke-static {p2, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p4

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    invoke-static {p1}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p3

    .line 97
    new-array p4, v0, [Ljava/lang/Object;

    .line 98
    .line 99
    aput-object p3, p4, v2

    .line 100
    .line 101
    aput-object p2, p4, v1

    .line 102
    .line 103
    const-string p2, "Cannot deserialize instance of %s out of %s token"

    .line 104
    .line 105
    invoke-static {p2, p4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    :cond_4
    :goto_1
    new-array p2, v2, [Ljava/lang/Object;

    .line 110
    .line 111
    invoke-virtual {p0, p1, p4, p2}, LG3/g;->S0(LG3/j;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    const/4 p1, 0x0

    .line 115
    return-object p1
.end method

.method public j1(LG3/j;Ljava/lang/String;Ljava/lang/String;)LG3/l;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p1}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object p2, v1, v2

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    aput-object v0, v1, p2

    .line 13
    .line 14
    const-string p2, "Could not resolve type id \'%s\' into a subtype of %s"

    .line 15
    .line 16
    invoke-static {p2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p0, p2, p3}, LG3/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget-object p3, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 25
    .line 26
    invoke-static {p3, p1, p2}, LM3/f;->z(Lcom/fasterxml/jackson/core/l;LG3/j;Ljava/lang/String;)LM3/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public k0(Ljava/lang/Class;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/fasterxml/jackson/core/l;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 p1, 0x0

    .line 10
    new-array v5, p1, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v0, p0

    .line 14
    move-object v3, p2

    .line 15
    invoke-virtual/range {v0 .. v5}, LG3/g;->j0(LG3/j;Lcom/fasterxml/jackson/core/p;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public k1(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)LG3/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "LG3/l;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, p2}, LG3/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x3

    .line 12
    new-array v3, v3, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    aput-object v1, v3, v4

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    aput-object v2, v3, v1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    aput-object p3, v3, v1

    .line 22
    .line 23
    const-string p3, "Cannot deserialize Map key of type %s from String %s: %s"

    .line 24
    .line 25
    invoke-static {p3, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-static {v0, p3, p2, p1}, LM3/c;->E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)LM3/c;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public varargs l0(Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/fasterxml/jackson/core/p;",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    move-object v0, p0

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move-object v5, p5

    .line 10
    invoke-virtual/range {v0 .. v5}, LG3/g;->j0(LG3/j;Lcom/fasterxml/jackson/core/p;Lcom/fasterxml/jackson/core/l;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public l1(Ljava/lang/Object;Ljava/lang/Class;)LG3/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/l;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    invoke-static {p2}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {p1}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x2

    .line 12
    new-array v3, v3, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    aput-object v1, v3, v4

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    aput-object v2, v3, v1

    .line 19
    .line 20
    const-string v1, "Cannot deserialize value of type %s from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type %s: incompatible types"

    .line 21
    .line 22
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-static {v0, v1, p1, p2}, LM3/c;->E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)LM3/c;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public m0(Lcom/fasterxml/jackson/core/l;LG3/k;Ljava/lang/Object;Ljava/lang/String;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/k<",
            "*>;",
            "Ljava/lang/Object;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->P0()La4/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, La4/r;->d()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    move-object v3, v2

    .line 15
    check-cast v3, LJ3/n;

    .line 16
    .line 17
    move-object v4, p0

    .line 18
    move-object v5, p1

    .line 19
    move-object v6, p2

    .line 20
    move-object v7, p3

    .line 21
    move-object v8, p4

    .line 22
    invoke-virtual/range {v3 .. v8}, LJ3/n;->g(LG3/g;Lcom/fasterxml/jackson/core/l;LG3/k;Ljava/lang/Object;Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    return v1

    .line 29
    :cond_0
    invoke-virtual {v0}, La4/r;->c()La4/r;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    sget-object v0, LG3/h;->g:LG3/h;

    .line 35
    .line 36
    invoke-virtual {p0, v0}, LG3/g;->z0(LG3/h;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_2
    if-nez p2, :cond_3

    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-virtual {p2}, LG3/k;->getKnownPropertyNames()Ljava/util/Collection;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_1
    iget-object p2, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 55
    .line 56
    invoke-static {p2, p3, p4, p1}, LM3/h;->H(Lcom/fasterxml/jackson/core/l;Ljava/lang/Object;Ljava/lang/String;Ljava/util/Collection;)LM3/h;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    throw p1
.end method

.method public m1(Ljava/lang/Number;Ljava/lang/Class;Ljava/lang/String;)LG3/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Number;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "LG3/l;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    invoke-static {p2}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x3

    .line 12
    new-array v3, v3, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    aput-object v1, v3, v4

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    aput-object v2, v3, v1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    aput-object p3, v3, v1

    .line 22
    .line 23
    const-string p3, "Cannot deserialize value of type %s from number %s: %s"

    .line 24
    .line 25
    invoke-static {p3, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-static {v0, p3, p1, p2}, LM3/c;->E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)LM3/c;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final n()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->f:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public n0(LG3/j;Ljava/lang/String;LS3/f;Ljava/lang/String;)LG3/j;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->P0()La4/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    invoke-virtual {v0}, La4/r;->d()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    move-object v3, v2

    .line 15
    check-cast v3, LJ3/n;

    .line 16
    .line 17
    move-object v4, p0

    .line 18
    move-object v5, p1

    .line 19
    move-object v6, p2

    .line 20
    move-object v7, p3

    .line 21
    move-object v8, p4

    .line 22
    invoke-virtual/range {v3 .. v8}, LJ3/n;->h(LG3/g;LG3/j;Ljava/lang/String;LS3/f;Ljava/lang/String;)LG3/j;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    const-class p3, Ljava/lang/Void;

    .line 29
    .line 30
    invoke-virtual {v2, p3}, LG3/j;->k(Ljava/lang/Class;)Z

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    if-eqz p3, :cond_0

    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_0
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    invoke-virtual {v2, p3}, LG3/j;->Y(Ljava/lang/Class;)Z

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    if-eqz p3, :cond_1

    .line 46
    .line 47
    return-object v2

    .line 48
    :cond_1
    new-instance p3, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string p4, "problem handler tried to resolve into non-subtype: "

    .line 54
    .line 55
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-static {v2}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p4

    .line 62
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {p0, p1, p2, p3}, LG3/g;->v(LG3/j;Ljava/lang/String;Ljava/lang/String;)LG3/l;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    throw p1

    .line 74
    :cond_2
    invoke-virtual {v0}, La4/r;->c()La4/r;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    sget-object p3, LG3/h;->j:LG3/h;

    .line 80
    .line 81
    invoke-virtual {p0, p3}, LG3/g;->z0(LG3/h;)Z

    .line 82
    .line 83
    .line 84
    move-result p3

    .line 85
    if-nez p3, :cond_4

    .line 86
    .line 87
    return-object v1

    .line 88
    :cond_4
    invoke-virtual {p0, p1, p2, p4}, LG3/g;->v(LG3/j;Ljava/lang/String;Ljava/lang/String;)LG3/l;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    throw p1
.end method

.method public n1(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)LG3/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "LG3/l;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1}, LG3/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x3

    .line 10
    new-array v2, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    aput-object v0, v2, v3

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    aput-object v1, v2, v0

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    aput-object p3, v2, v0

    .line 20
    .line 21
    const-string p3, "Cannot deserialize value of type %s from String %s: %s"

    .line 22
    .line 23
    invoke-static {p3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 28
    .line 29
    invoke-static {v0, p3, p1, p2}, LM3/c;->E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)LM3/c;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final o()LG3/b;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->l()LG3/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public varargs o0(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    iget-object p4, p0, LG3/g;->d:LG3/f;

    .line 6
    .line 7
    invoke-virtual {p4}, LG3/f;->P0()La4/r;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    :goto_0
    if-eqz p4, :cond_3

    .line 12
    .line 13
    invoke-virtual {p4}, La4/r;->d()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LJ3/n;

    .line 18
    .line 19
    invoke-virtual {v0, p0, p1, p2, p3}, LJ3/n;->i(LG3/g;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, LJ3/n;->a:Ljava/lang/Object;

    .line 24
    .line 25
    if-eq v0, v1, :cond_2

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    if-eqz p3, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-static {p1}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    invoke-static {v0}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p4

    .line 44
    const/4 v0, 0x2

    .line 45
    new-array v0, v0, [Ljava/lang/Object;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    aput-object p3, v0, v1

    .line 49
    .line 50
    const/4 p3, 0x1

    .line 51
    aput-object p4, v0, p3

    .line 52
    .line 53
    const-string p3, "DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s"

    .line 54
    .line 55
    invoke-static {p3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-virtual {p0, p2, p1, p3}, LG3/g;->n1(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)LG3/l;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    throw p1

    .line 64
    :cond_1
    :goto_1
    return-object v0

    .line 65
    :cond_2
    invoke-virtual {p4}, La4/r;->c()La4/r;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    invoke-virtual {p0, p1, p2, p3}, LG3/g;->k1(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)LG3/l;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    throw p1
.end method

.method public o1(Lcom/fasterxml/jackson/core/l;LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;)LG3/l;
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object v0, v1, v2

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    aput-object p3, v1, v0

    .line 13
    .line 14
    const-string p3, "Unexpected token (%s), expected %s"

    .line 15
    .line 16
    invoke-static {p3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p0, p3, p4}, LG3/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-static {p1, p2, p3}, LM3/f;->z(Lcom/fasterxml/jackson/core/l;LG3/j;Ljava/lang/String;)LM3/f;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->l:LI3/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/e;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public p1(Lcom/fasterxml/jackson/core/l;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;)LG3/l;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, p2, p3}, LG3/g;->o1(Lcom/fasterxml/jackson/core/l;LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;)LG3/l;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public bridge synthetic q()LI3/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/g;->U()LG3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public q0(LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->P0()La4/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {v0}, La4/r;->d()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, LJ3/n;

    .line 18
    .line 19
    invoke-virtual {v2, p0, p1, p2, p3}, LJ3/n;->j(LG3/g;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, LJ3/n;->a:Ljava/lang/Object;

    .line 24
    .line 25
    if-eq v2, v3, :cond_2

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-static {p1}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {v2}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    const/4 v0, 0x2

    .line 45
    new-array v0, v0, [Ljava/lang/Object;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    aput-object p1, v0, v1

    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    aput-object p2, v0, p1

    .line 52
    .line 53
    const-string p1, "DeserializationProblemHandler.handleWeirdNativeValue() for type %s returned value of type %s"

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {p3, p1}, LG3/l;->n(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)LG3/l;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    throw p1

    .line 64
    :cond_1
    :goto_1
    return-object v2

    .line 65
    :cond_2
    invoke-virtual {v0}, La4/r;->c()La4/r;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    invoke-virtual {p0, p2, v1}, LG3/g;->l1(Ljava/lang/Object;Ljava/lang/Class;)LG3/l;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    throw p1
.end method

.method public q1(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;)LG3/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/fasterxml/jackson/core/p;",
            "Ljava/lang/String;",
            ")",
            "LG3/l;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object v0, v1, v2

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    aput-object p3, v1, v0

    .line 13
    .line 14
    const-string p3, "Unexpected token (%s), expected %s"

    .line 15
    .line 16
    invoke-static {p3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p0, p3, p4}, LG3/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-static {p1, p2, p3}, LM3/f;->A(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Ljava/lang/String;)LM3/f;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final r(Ljava/lang/Class;)Lv3/n$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->v(Ljava/lang/Class;)Lv3/n$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public varargs r0(Ljava/lang/Class;Ljava/lang/Number;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Number;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    iget-object p4, p0, LG3/g;->d:LG3/f;

    .line 6
    .line 7
    invoke-virtual {p4}, LG3/f;->P0()La4/r;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    :goto_0
    if-eqz p4, :cond_2

    .line 12
    .line 13
    invoke-virtual {p4}, La4/r;->d()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LJ3/n;

    .line 18
    .line 19
    invoke-virtual {v0, p0, p1, p2, p3}, LJ3/n;->k(LG3/g;Ljava/lang/Class;Ljava/lang/Number;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, LJ3/n;->a:Ljava/lang/Object;

    .line 24
    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p1, v0}, LG3/g;->E(Ljava/lang/Class;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    if-eqz p3, :cond_0

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_0
    invoke-static {p1}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-static {v0}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p4

    .line 42
    const/4 v0, 0x2

    .line 43
    new-array v0, v0, [Ljava/lang/Object;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    aput-object p3, v0, v1

    .line 47
    .line 48
    const/4 p3, 0x1

    .line 49
    aput-object p4, v0, p3

    .line 50
    .line 51
    const-string p3, "DeserializationProblemHandler.handleWeirdNumberValue() for type %s returned value of type %s"

    .line 52
    .line 53
    invoke-virtual {p0, p3, v0}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-virtual {p0, p2, p1, p3}, LG3/g;->m1(Ljava/lang/Number;Ljava/lang/Class;Ljava/lang/String;)LG3/l;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    throw p1

    .line 62
    :cond_1
    invoke-virtual {p4}, La4/r;->c()La4/r;

    .line 63
    .line 64
    .line 65
    move-result-object p4

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-virtual {p0, p2, p1, p3}, LG3/g;->m1(Ljava/lang/Number;Ljava/lang/Class;Ljava/lang/String;)LG3/l;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    throw p1
.end method

.method public s()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->G()Ljava/util/Locale;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public varargs s0(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3, p4}, LG3/e;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    iget-object p4, p0, LG3/g;->d:LG3/f;

    .line 6
    .line 7
    invoke-virtual {p4}, LG3/f;->P0()La4/r;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    :goto_0
    if-eqz p4, :cond_2

    .line 12
    .line 13
    invoke-virtual {p4}, La4/r;->d()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LJ3/n;

    .line 18
    .line 19
    invoke-virtual {v0, p0, p1, p2, p3}, LJ3/n;->l(LG3/g;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, LJ3/n;->a:Ljava/lang/Object;

    .line 24
    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p1, v0}, LG3/g;->E(Ljava/lang/Class;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    if-eqz p3, :cond_0

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_0
    invoke-static {p1}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-static {v0}, La4/h;->B(Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p4

    .line 42
    const/4 v0, 0x2

    .line 43
    new-array v0, v0, [Ljava/lang/Object;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    aput-object p3, v0, v1

    .line 47
    .line 48
    const/4 p3, 0x1

    .line 49
    aput-object p4, v0, p3

    .line 50
    .line 51
    const-string p3, "DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s"

    .line 52
    .line 53
    invoke-static {p3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-virtual {p0, p2, p1, p3}, LG3/g;->n1(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)LG3/l;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    throw p1

    .line 62
    :cond_1
    invoke-virtual {p4}, La4/r;->c()La4/r;

    .line 63
    .line 64
    .line 65
    move-result-object p4

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-virtual {p0, p2, p1, p3}, LG3/g;->n1(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)LG3/l;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    throw p1
.end method

.method public t()Ljava/util/TimeZone;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->L()Ljava/util/TimeZone;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final u()LZ3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->M()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final u0(I)Z
    .locals 1

    .line 1
    iget v0, p0, LG3/g;->e:I

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public v(LG3/j;Ljava/lang/String;Ljava/lang/String;)LG3/l;
    .locals 3

    .line 1
    invoke-static {p1}, La4/h;->N(LG3/j;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object p2, v1, v2

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v0, v1, v2

    .line 13
    .line 14
    const-string v0, "Could not resolve type id \'%s\' as a subtype of %s"

    .line 15
    .line 16
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    invoke-virtual {p0, v0, p3}, LG3/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    invoke-static {v1, p3, p1, p2}, LM3/e;->E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/String;)LM3/e;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final v0(I)Z
    .locals 1

    .line 1
    iget v0, p0, LG3/g;->e:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public final w(LG3/q;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/g;->d:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->T(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public w0(LG3/j;Ljava/util/concurrent/atomic/AtomicReference;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;)Z"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LG3/g;->b:LJ3/o;

    .line 2
    .line 3
    iget-object v1, p0, LG3/g;->c:LJ3/p;

    .line 4
    .line 5
    invoke-virtual {v0, p0, v1, p1}, LJ3/o;->q(LG3/g;LJ3/p;LG3/j;)Z

    .line 6
    .line 7
    .line 8
    move-result p1
    :try_end_0
    .catch LG3/l; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return p1

    .line 10
    :catch_0
    move-exception p1

    .line 11
    goto :goto_0

    .line 12
    :catch_1
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :goto_0
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    throw p1

    .line 21
    :goto_1
    if-eqz p2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_2
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method public x0(Ljava/lang/Class;Ljava/lang/String;)LG3/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "LG3/l;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x2

    .line 8
    new-array v2, v2, [Ljava/lang/Object;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    aput-object v1, v2, v3

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    aput-object p2, v2, v1

    .line 15
    .line 16
    const-string p2, "Cannot construct instance of %s: %s"

    .line 17
    .line 18
    invoke-static {p2, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p0, p1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {v0, p2, p1}, LM3/i;->z(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)LM3/i;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public y0(Ljava/lang/Class;Ljava/lang/Throwable;)LG3/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Throwable;",
            ")",
            "LG3/l;"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const-string v0, "N/A"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {p2}, La4/h;->o(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_1
    :goto_0
    invoke-static {p1}, La4/h;->d0(Ljava/lang/Class;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x2

    .line 25
    new-array v2, v2, [Ljava/lang/Object;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    aput-object v1, v2, v3

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    aput-object v0, v2, v1

    .line 32
    .line 33
    const-string v0, "Cannot construct instance of %s, problem: %s"

    .line 34
    .line 35
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, LG3/g;->H(Ljava/lang/Class;)LG3/j;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {v1, v0, p1, p2}, LM3/i;->A(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/Throwable;)LM3/i;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/j;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/g;->g:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    invoke-static {v0, p2, p1}, LM3/b;->C(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)LM3/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    throw p1
.end method

.method public final z0(LG3/h;)Z
    .locals 1

    .line 1
    iget v0, p0, LG3/g;->e:I

    .line 2
    .line 3
    invoke-virtual {p1}, LG3/h;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    and-int/2addr p1, v0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method
