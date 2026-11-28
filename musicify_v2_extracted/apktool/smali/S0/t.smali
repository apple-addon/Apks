.class public final LS0/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV0/I;


# instance fields
.field public a:LF/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/H<",
            "LY0/e;",
            ">;"
        }
    .end annotation
.end field

.field public b:LV0/I;


# virtual methods
.method public final a(LY0/e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LS0/t;->b:LV0/I;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, LV0/I;->a(LY0/e;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final b()La1/k;
    .locals 1

    .line 1
    iget-object p0, p0, LS0/t;->b:LV0/I;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "GraphicsContext not provided"

    .line 7
    .line 8
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-interface {p0}, LV0/I;->b()La1/k;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final c()LY0/e;
    .locals 3

    .line 1
    iget-object v0, p0, LS0/t;->b:LV0/I;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v1, "GraphicsContext not provided"

    .line 7
    .line 8
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-interface {v0}, LV0/I;->c()LY0/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LS0/t;->a:LF/H;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    sget-object v1, LF/Q;->a:[Ljava/lang/Object;

    .line 20
    .line 21
    new-instance v1, LF/H;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-direct {v1, v2}, LF/H;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v0}, LF/H;->g(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, LS0/t;->a:LF/H;

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    invoke-virtual {v1, v0}, LF/H;->g(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public final d()V
    .locals 5

    .line 1
    iget-object v0, p0, LS0/t;->a:LF/H;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, v0, LF/P;->a:[Ljava/lang/Object;

    .line 6
    .line 7
    iget v2, v0, LF/P;->b:I

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :goto_0
    if-ge v3, v2, :cond_0

    .line 11
    .line 12
    aget-object v4, v1, v3

    .line 13
    .line 14
    check-cast v4, LY0/e;

    .line 15
    .line 16
    invoke-virtual {p0, v4}, LS0/t;->a(LY0/e;)V

    .line 17
    .line 18
    .line 19
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0}, LF/H;->j()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method
