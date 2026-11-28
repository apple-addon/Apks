.class public final LV3/r$a;
.super LV3/r;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV3/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public i:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "LG3/m;",
            ">;"
        }
    .end annotation
.end field

.field public j:LG3/m;


# direct methods
.method public constructor <init>(LG3/m;LV3/r;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0, p2}, LV3/r;-><init>(ILV3/r;)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p1}, LG3/m;->q0()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LV3/r$a;->i:Ljava/util/Iterator;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic e()Lcom/fasterxml/jackson/core/o;
    .locals 1

    .line 1
    invoke-super {p0}, LV3/r;->u()LV3/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public r()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LV3/r$a;->s()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LV3/f;

    .line 6
    .line 7
    invoke-virtual {v0}, LV3/f;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public s()LG3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LV3/r$a;->j:LG3/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public w()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    iget-object v0, p0, LV3/r$a;->i:Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, LV3/r$a;->j:LG3/m;

    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 14
    .line 15
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    iput v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 18
    .line 19
    iget-object v0, p0, LV3/r$a;->i:Ljava/util/Iterator;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LG3/m;

    .line 26
    .line 27
    iput-object v0, p0, LV3/r$a;->j:LG3/m;

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/A;->l()Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public x()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV3/r$a;->w()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
