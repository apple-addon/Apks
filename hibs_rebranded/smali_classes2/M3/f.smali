.class public LM3/f;
.super LG3/l;
.source "SourceFile"


# instance fields
.field public e:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, LM3/f;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1, p2}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;)V

    .line 7
    invoke-static {p3}, La4/h;->j0(LG3/j;)Ljava/lang/Class;

    move-result-object p1

    iput-object p1, p0, LM3/f;->e:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Lcom/fasterxml/jackson/core/j;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;Lcom/fasterxml/jackson/core/j;)V

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p2}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;)V

    .line 5
    iput-object p3, p0, LM3/f;->e:Ljava/lang/Class;

    return-void
.end method

.method public static A(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Ljava/lang/String;)LM3/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "LM3/f;"
        }
    .end annotation

    .line 1
    new-instance v0, LM3/f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, LM3/f;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static B(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)LM3/f;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, p1}, LM3/f;->A(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;Ljava/lang/String;)LM3/f;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static z(Lcom/fasterxml/jackson/core/l;LG3/j;Ljava/lang/String;)LM3/f;
    .locals 1

    .line 1
    new-instance v0, LM3/f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, LM3/f;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public C()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM3/f;->e:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public D(LG3/j;)LM3/f;
    .locals 0

    .line 1
    invoke-virtual {p1}, LG3/j;->g()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LM3/f;->e:Ljava/lang/Class;

    .line 6
    .line 7
    return-object p0
.end method
