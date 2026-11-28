.class public LM3/c;
.super LM3/f;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 9
    invoke-direct {p0, p1, p2, p4}, LM3/f;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Class;)V

    .line 10
    iput-object p3, p0, LM3/c;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/j;Ljava/lang/Object;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/fasterxml/jackson/core/j;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1, p2}, LM3/f;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Lcom/fasterxml/jackson/core/j;)V

    .line 3
    iput-object p3, p0, LM3/c;->f:Ljava/lang/Object;

    .line 4
    iput-object p4, p0, LM3/f;->e:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, v0, p1}, LM3/f;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V

    .line 7
    iput-object p2, p0, LM3/c;->f:Ljava/lang/Object;

    .line 8
    iput-object p3, p0, LM3/f;->e:Ljava/lang/Class;

    return-void
.end method

.method public static E(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)LM3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)",
            "LM3/c;"
        }
    .end annotation

    .line 1
    new-instance v0, LM3/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, LM3/c;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public F()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LM3/c;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
