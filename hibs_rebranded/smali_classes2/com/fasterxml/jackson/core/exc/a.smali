.class public Lcom/fasterxml/jackson/core/exc/a;
.super Lcom/fasterxml/jackson/core/exc/b;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final d:Lcom/fasterxml/jackson/core/p;

.field public final e:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Lcom/fasterxml/jackson/core/p;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/String;",
            "Lcom/fasterxml/jackson/core/p;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/fasterxml/jackson/core/exc/b;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/fasterxml/jackson/core/exc/a;->d:Lcom/fasterxml/jackson/core/p;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/fasterxml/jackson/core/exc/a;->e:Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic i(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/exc/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/exc/a;->m(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/exc/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j(LF3/l;)Lcom/fasterxml/jackson/core/exc/b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/exc/a;->n(LF3/l;)Lcom/fasterxml/jackson/core/exc/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public k()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/exc/a;->d:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/exc/a;->e:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public m(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/exc/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/exc/b;->b:Lcom/fasterxml/jackson/core/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public n(LF3/l;)Lcom/fasterxml/jackson/core/exc/a;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/exc/b;->c:LF3/l;

    .line 2
    .line 3
    return-object p0
.end method
