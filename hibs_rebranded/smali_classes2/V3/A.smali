.class public abstract LV3/A;
.super LV3/b;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LV3/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A0(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LG3/m;",
            ">;)",
            "Ljava/util/List<",
            "LG3/m;",
            ">;"
        }
    .end annotation

    .line 1
    return-object p2
.end method

.method public final D0(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    return-object p2
.end method

.method public final F0(I)LG3/m;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final G0(Ljava/lang/String;)LG3/m;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public bridge synthetic I(Ljava/lang/String;)Lcom/fasterxml/jackson/core/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/A;->g1(Ljava/lang/String;)LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final I0(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final J0(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final K0(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final L0(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public R(Lcom/fasterxml/jackson/core/m;)LG3/m;
    .locals 0

    .line 1
    invoke-static {}, LV3/q;->t1()LV3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(I)Lcom/fasterxml/jackson/core/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/A;->f1(I)LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final f1(I)LG3/m;
    .locals 0

    .line 1
    invoke-static {}, LV3/q;->t1()LV3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final g1(Ljava/lang/String;)LG3/m;
    .locals 0

    .line 1
    invoke-static {}, LV3/q;->t1()LV3/q;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic get(I)Lcom/fasterxml/jackson/core/A;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/A;->F0(I)LG3/m;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic get(Ljava/lang/String;)Lcom/fasterxml/jackson/core/A;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LV3/A;->G0(Ljava/lang/String;)LG3/m;

    move-result-object p1

    return-object p1
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public abstract l()Lcom/fasterxml/jackson/core/p;
.end method

.method public n(Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LV3/A;->l()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p3, p0, v0}, LS3/h;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/p;)LE3/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p3, p1, v0}, LS3/h;->o(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, p1, p2}, LV3/b;->j(Lcom/fasterxml/jackson/core/i;LG3/E;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3, p1, v0}, LS3/h;->v(Lcom/fasterxml/jackson/core/i;LE3/c;)LE3/c;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public n0()LG3/m;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LG3/m;",
            ">()TT;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public final s1(Ljava/lang/String;)LV3/v;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public bridge synthetic u0(Ljava/lang/String;)LG3/m;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV3/A;->s1(Ljava/lang/String;)LV3/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final w0(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LG3/m;",
            ">;)",
            "Ljava/util/List<",
            "LG3/m;",
            ">;"
        }
    .end annotation

    .line 1
    return-object p2
.end method

.method public final y0(Ljava/lang/String;)LG3/m;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method
