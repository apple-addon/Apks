.class public final Lfc/b$d;
.super Lcc/c;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lfc/b;->d([S)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcc/c<",
        "Lac/O0;",
        ">;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# instance fields
.field public final synthetic a:[S


# direct methods
.method public constructor <init>([S)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfc/b$d;->a:[S

    .line 2
    .line 3
    invoke-direct {p0}, Lcc/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(S)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lfc/b$d;->a:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lac/P0;->f([SS)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(I)S
    .locals 1

    .line 1
    iget-object v0, p0, Lfc/b$d;->a:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lac/P0;->j([SI)S

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c(S)I
    .locals 1

    .line 1
    iget-object v0, p0, Lfc/b$d;->a:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcc/l;->kg([SS)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lac/O0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Lac/O0;

    .line 8
    .line 9
    invoke-virtual {p1}, Lac/O0;->h0()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lfc/b$d;->a(S)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public d(S)I
    .locals 1

    .line 1
    iget-object v0, p0, Lfc/b$d;->a:[S

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcc/l;->oi([SS)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lfc/b$d;->b(I)S

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Lac/O0;->b(S)Lac/O0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lfc/b$d;->a:[S

    .line 2
    .line 3
    invoke-static {v0}, Lac/P0;->l([S)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lac/O0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Lac/O0;

    .line 8
    .line 9
    invoke-virtual {p1}, Lac/O0;->h0()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lfc/b$d;->c(S)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lfc/b$d;->a:[S

    .line 2
    .line 3
    invoke-static {v0}, Lac/P0;->o([S)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lac/O0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Lac/O0;

    .line 8
    .line 9
    invoke-virtual {p1}, Lac/O0;->h0()S

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {p0, p1}, Lfc/b$d;->d(S)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method
