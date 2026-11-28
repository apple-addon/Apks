.class public LX3/a;
.super LW3/t;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final u:Ljava/lang/String;


# direct methods
.method public constructor <init>(LX3/a;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, LW3/t;-><init>(LW3/t;)V

    .line 6
    iget-object p1, p1, LX3/a;->u:Ljava/lang/String;

    iput-object p1, p0, LX3/a;->u:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LO3/s;La4/b;LG3/j;)V
    .locals 6

    .line 4
    invoke-virtual {p2}, LO3/s;->m()Lv3/u$b;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, LX3/a;-><init>(Ljava/lang/String;LO3/s;La4/b;LG3/j;Lv3/u$b;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LO3/s;La4/b;LG3/j;Lv3/u$b;)V
    .locals 9

    .line 1
    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v7, p5

    .line 2
    invoke-direct/range {v0 .. v8}, LW3/t;-><init>(LO3/s;La4/b;LG3/j;LG3/o;LS3/h;LG3/j;Lv3/u$b;[Ljava/lang/Class;)V

    .line 3
    iput-object p1, p0, LX3/a;->u:Ljava/lang/String;

    return-void
.end method

.method public static X(Ljava/lang/String;LO3/s;La4/b;LG3/j;)LX3/a;
    .locals 1

    .line 1
    new-instance v0, LX3/a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LX3/a;-><init>(Ljava/lang/String;LO3/s;La4/b;LG3/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public V(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LX3/a;->u:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p3, p1}, LG3/E;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public W(LI3/i;LO3/b;LO3/s;LG3/j;)LW3/t;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/b;",
            "LO3/s;",
            "LG3/j;",
            ")",
            "LW3/t;"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string p2, "Should not be called on this type"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
