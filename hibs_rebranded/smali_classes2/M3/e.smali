.class public LM3/e;
.super LM3/f;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final f:LG3/j;

.field public final g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM3/f;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LM3/e;->f:LG3/j;

    .line 5
    .line 6
    iput-object p4, p0, LM3/e;->g:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/String;)LM3/e;
    .locals 1

    .line 1
    new-instance v0, LM3/e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LM3/e;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;LG3/j;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public F()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LM3/e;->f:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public G()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM3/e;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
