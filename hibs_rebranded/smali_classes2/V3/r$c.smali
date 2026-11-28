.class public final LV3/r$c;
.super LV3/r;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV3/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public i:LG3/m;

.field public j:Z


# direct methods
.method public constructor <init>(LG3/m;LV3/r;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p2}, LV3/r;-><init>(ILV3/r;)V

    .line 3
    .line 4
    .line 5
    iput-boolean v0, p0, LV3/r$c;->j:Z

    .line 6
    .line 7
    iput-object p1, p0, LV3/r$c;->i:LG3/m;

    .line 8
    .line 9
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
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public s()LG3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LV3/r$c;->i:LG3/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public w()Lcom/fasterxml/jackson/core/p;
    .locals 2

    .line 1
    iget-boolean v0, p0, LV3/r$c;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    add-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/fasterxml/jackson/core/o;->b:I

    .line 10
    .line 11
    iput-boolean v1, p0, LV3/r$c;->j:Z

    .line 12
    .line 13
    iget-object v0, p0, LV3/r$c;->i:LG3/m;

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/fasterxml/jackson/core/A;->l()Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, LV3/r$c;->i:LG3/m;

    .line 22
    .line 23
    return-object v0
.end method

.method public x()Lcom/fasterxml/jackson/core/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV3/r$c;->w()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public y(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method
