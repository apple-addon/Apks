.class public LP3/a;
.super LG3/u;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP3/a$a;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/core/f;

    invoke-direct {v0}, Lcom/fasterxml/jackson/core/f;-><init>()V

    invoke-direct {p0, v0}, LP3/a;-><init>(Lcom/fasterxml/jackson/core/f;)V

    return-void
.end method

.method public constructor <init>(LP3/a;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LG3/u;-><init>(LG3/u;)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/f;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LG3/u;-><init>(Lcom/fasterxml/jackson/core/f;)V

    return-void
.end method

.method public static V3()LP3/a$a;
    .locals 2

    .line 1
    new-instance v0, LP3/a$a;

    .line 2
    .line 3
    new-instance v1, LP3/a;

    .line 4
    .line 5
    invoke-direct {v1}, LP3/a;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, LP3/a$a;-><init>(LP3/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static W3(Lcom/fasterxml/jackson/core/f;)LP3/a$a;
    .locals 2

    .line 1
    new-instance v0, LP3/a$a;

    .line 2
    .line 3
    new-instance v1, LP3/a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LP3/a;-><init>(Lcom/fasterxml/jackson/core/f;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, LP3/a$a;-><init>(LP3/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public X3()LP3/a;
    .locals 1

    .line 1
    const-class v0, LP3/a;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG3/u;->s(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LP3/a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LP3/a;-><init>(LP3/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public Y3(LB3/e;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LG3/u;->p1(Lcom/fasterxml/jackson/core/l$a;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public Z3(LB3/g;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LG3/u;->o1(Lcom/fasterxml/jackson/core/i$b;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public a4()LP3/a$a;
    .locals 2

    .line 1
    new-instance v0, LP3/a$a;

    .line 2
    .line 3
    invoke-virtual {p0}, LP3/a;->X3()LP3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LP3/a$a;-><init>(LP3/a;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public h()Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic n0()LG3/u;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP3/a;->X3()LP3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    sget-object v0, LI3/l;->a:Lcom/fasterxml/jackson/core/B;

    .line 2
    .line 3
    return-object v0
.end method
