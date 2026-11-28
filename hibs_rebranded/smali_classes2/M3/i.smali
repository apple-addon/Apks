.class public LM3/i;
.super LG3/l;
.source "SourceFile"


# instance fields
.field public final e:LG3/j;


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;)V

    .line 4
    iput-object p3, p0, LM3/i;->e:LG3/j;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p4}, LG3/l;-><init>(Ljava/io/Closeable;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2
    iput-object p3, p0, LM3/i;->e:LG3/j;

    return-void
.end method

.method public static A(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/Throwable;)LM3/i;
    .locals 1

    .line 1
    new-instance v0, LM3/i;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LM3/i;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static z(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)LM3/i;
    .locals 1

    .line 1
    new-instance v0, LM3/i;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LM3/i;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public B()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LM3/i;->e:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method
