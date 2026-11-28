.class public LM3/b;
.super LG3/l;
.source "SourceFile"


# instance fields
.field public final e:LG3/j;

.field public transient f:LG3/c;

.field public transient g:LO3/s;


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/c;LO3/s;)V
    .locals 0

    .line 13
    invoke-direct {p0, p1, p2}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;)V

    if-nez p3, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p3}, LG3/c;->E()LG3/j;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LM3/b;->e:LG3/j;

    .line 15
    iput-object p3, p0, LM3/b;->f:LG3/c;

    .line 16
    iput-object p4, p0, LM3/b;->g:LO3/s;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/j;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;)V

    .line 6
    iput-object p3, p0, LM3/b;->e:LG3/j;

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, LM3/b;->f:LG3/c;

    .line 8
    iput-object p1, p0, LM3/b;->g:LO3/s;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/c;LO3/s;)V
    .locals 0

    .line 9
    invoke-direct {p0, p1, p2}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;)V

    if-nez p3, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p3}, LG3/c;->E()LG3/j;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LM3/b;->e:LG3/j;

    .line 11
    iput-object p3, p0, LM3/b;->f:LG3/c;

    .line 12
    iput-object p4, p0, LM3/b;->g:LO3/s;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;)V

    .line 2
    iput-object p3, p0, LM3/b;->e:LG3/j;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, LM3/b;->f:LG3/c;

    .line 4
    iput-object p1, p0, LM3/b;->g:LO3/s;

    return-void
.end method

.method public static A(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/j;)LM3/b;
    .locals 1

    .line 1
    new-instance v0, LM3/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LM3/b;-><init>(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static B(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/c;LO3/s;)LM3/b;
    .locals 1

    .line 1
    new-instance v0, LM3/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LM3/b;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/c;LO3/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static C(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)LM3/b;
    .locals 1

    .line 1
    new-instance v0, LM3/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LM3/b;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static z(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/c;LO3/s;)LM3/b;
    .locals 1

    .line 1
    new-instance v0, LM3/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LM3/b;-><init>(Lcom/fasterxml/jackson/core/i;Ljava/lang/String;LG3/c;LO3/s;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public D()LG3/c;
    .locals 1

    .line 1
    iget-object v0, p0, LM3/b;->f:LG3/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public E()LO3/s;
    .locals 1

    .line 1
    iget-object v0, p0, LM3/b;->g:LO3/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public F()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LM3/b;->e:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method
