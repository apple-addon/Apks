.class public LP3/a$a;
.super LI3/h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI3/h<",
        "LP3/a;",
        "LP3/a$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(LP3/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LI3/h;-><init>(LG3/u;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public q0(LB3/e;Z)LP3/a$a;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p2, p0, LI3/h;->a:LG3/u;

    .line 6
    .line 7
    check-cast p2, LP3/a;

    .line 8
    .line 9
    invoke-virtual {p1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-array v1, v1, [Lcom/fasterxml/jackson/core/l$a;

    .line 14
    .line 15
    aput-object p1, v1, v0

    .line 16
    .line 17
    invoke-virtual {p2, v1}, LG3/u;->K0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p2, p0, LI3/h;->a:LG3/u;

    .line 22
    .line 23
    check-cast p2, LP3/a;

    .line 24
    .line 25
    invoke-virtual {p1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-array v1, v1, [Lcom/fasterxml/jackson/core/l$a;

    .line 30
    .line 31
    aput-object p1, v1, v0

    .line 32
    .line 33
    invoke-virtual {p2, v1}, LG3/u;->C0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;

    .line 34
    .line 35
    .line 36
    :goto_0
    return-object p0
.end method

.method public r0(LB3/g;Z)LP3/a$a;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p2, p0, LI3/h;->a:LG3/u;

    .line 6
    .line 7
    check-cast p2, LP3/a;

    .line 8
    .line 9
    invoke-virtual {p1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-array v1, v1, [Lcom/fasterxml/jackson/core/i$b;

    .line 14
    .line 15
    aput-object p1, v1, v0

    .line 16
    .line 17
    invoke-virtual {p2, v1}, LG3/u;->J0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p2, p0, LI3/h;->a:LG3/u;

    .line 22
    .line 23
    check-cast p2, LP3/a;

    .line 24
    .line 25
    invoke-virtual {p1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-array v1, v1, [Lcom/fasterxml/jackson/core/i$b;

    .line 30
    .line 31
    aput-object p1, v1, v0

    .line 32
    .line 33
    invoke-virtual {p2, v1}, LG3/u;->A0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;

    .line 34
    .line 35
    .line 36
    :goto_0
    return-object p0
.end method

.method public varargs s0([LB3/e;)LP3/a$a;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v1, :cond_0

    .line 6
    .line 7
    aget-object v4, p1, v3

    .line 8
    .line 9
    iget-object v5, p0, LI3/h;->a:LG3/u;

    .line 10
    .line 11
    check-cast v5, LP3/a;

    .line 12
    .line 13
    invoke-virtual {v4}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    new-array v6, v0, [Lcom/fasterxml/jackson/core/l$a;

    .line 18
    .line 19
    aput-object v4, v6, v2

    .line 20
    .line 21
    invoke-virtual {v5, v6}, LG3/u;->C0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;

    .line 22
    .line 23
    .line 24
    add-int/2addr v3, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object p0
.end method

.method public varargs t0([LB3/g;)LP3/a$a;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v1, :cond_0

    .line 6
    .line 7
    aget-object v4, p1, v3

    .line 8
    .line 9
    iget-object v5, p0, LI3/h;->a:LG3/u;

    .line 10
    .line 11
    check-cast v5, LP3/a;

    .line 12
    .line 13
    invoke-virtual {v4}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    new-array v6, v0, [Lcom/fasterxml/jackson/core/i$b;

    .line 18
    .line 19
    aput-object v4, v6, v2

    .line 20
    .line 21
    invoke-virtual {v5, v6}, LG3/u;->A0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;

    .line 22
    .line 23
    .line 24
    add-int/2addr v3, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object p0
.end method

.method public varargs u0([LB3/e;)LP3/a$a;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v1, :cond_0

    .line 6
    .line 7
    aget-object v4, p1, v3

    .line 8
    .line 9
    iget-object v5, p0, LI3/h;->a:LG3/u;

    .line 10
    .line 11
    check-cast v5, LP3/a;

    .line 12
    .line 13
    invoke-virtual {v4}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    new-array v6, v0, [Lcom/fasterxml/jackson/core/l$a;

    .line 18
    .line 19
    aput-object v4, v6, v2

    .line 20
    .line 21
    invoke-virtual {v5, v6}, LG3/u;->K0([Lcom/fasterxml/jackson/core/l$a;)LG3/u;

    .line 22
    .line 23
    .line 24
    add-int/2addr v3, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object p0
.end method

.method public varargs v0([LB3/g;)LP3/a$a;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    if-ge v3, v1, :cond_0

    .line 6
    .line 7
    aget-object v4, p1, v3

    .line 8
    .line 9
    iget-object v5, p0, LI3/h;->a:LG3/u;

    .line 10
    .line 11
    check-cast v5, LP3/a;

    .line 12
    .line 13
    invoke-virtual {v4}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    new-array v6, v0, [Lcom/fasterxml/jackson/core/i$b;

    .line 18
    .line 19
    aput-object v4, v6, v2

    .line 20
    .line 21
    invoke-virtual {v5, v6}, LG3/u;->J0([Lcom/fasterxml/jackson/core/i$b;)LG3/u;

    .line 22
    .line 23
    .line 24
    add-int/2addr v3, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object p0
.end method
