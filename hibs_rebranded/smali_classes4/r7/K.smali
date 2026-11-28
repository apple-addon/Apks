.class public Lr7/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# instance fields
.field public a:Ls7/d;

.field public b:I

.field public c:Lr7/G;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr7/G;

    .line 5
    .line 6
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr7/K;->c:Lr7/G;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lr7/I;)Z
    .locals 2

    .line 1
    iget v0, p0, Lr7/K;->b:I

    .line 2
    .line 3
    iget-object v1, p0, Lr7/K;->c:Lr7/G;

    .line 4
    .line 5
    invoke-virtual {v1}, Lr7/G;->P()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-le v0, v1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object v0, p0, Lr7/K;->a:Ls7/d;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput-object v1, p0, Lr7/K;->a:Ls7/d;

    .line 17
    .line 18
    iget-object v1, p0, Lr7/K;->c:Lr7/G;

    .line 19
    .line 20
    invoke-interface {v0, p1, v1}, Ls7/d;->w(Lr7/I;Lr7/G;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    return p1
.end method

.method public b(ILs7/d;)V
    .locals 0

    .line 1
    iput p1, p0, Lr7/K;->b:I

    .line 2
    .line 3
    iput-object p2, p0, Lr7/K;->a:Ls7/d;

    .line 4
    .line 5
    iget-object p1, p0, Lr7/K;->c:Lr7/G;

    .line 6
    .line 7
    invoke-virtual {p1}, Lr7/G;->O()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public w(Lr7/I;Lr7/G;)V
    .locals 3

    .line 1
    :cond_0
    invoke-virtual {p2}, Lr7/G;->P()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lr7/K;->b:I

    .line 6
    .line 7
    iget-object v2, p0, Lr7/K;->c:Lr7/G;

    .line 8
    .line 9
    invoke-virtual {v2}, Lr7/G;->P()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sub-int/2addr v1, v2

    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lr7/K;->c:Lr7/G;

    .line 19
    .line 20
    invoke-virtual {p2, v1, v0}, Lr7/G;->k(Lr7/G;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lr7/G;->P()I

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lr7/K;->a(Lr7/I;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lr7/K;->a:Ls7/d;

    .line 33
    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    :cond_1
    invoke-virtual {p2}, Lr7/G;->P()I

    .line 37
    .line 38
    .line 39
    return-void
.end method
