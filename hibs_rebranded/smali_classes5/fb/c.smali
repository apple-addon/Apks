.class public final Lfb/c;
.super Lfb/d;
.source "SourceFile"

# interfaces
.implements Ldb/d;


# instance fields
.field public c:Ldb/j;


# direct methods
.method public constructor <init>(Lfb/a;Ldb/j;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lfb/d;-><init>(Ldb/d;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lfb/c;->c:Ldb/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getCredentials()Ldb/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lfb/c;->c:Ldb/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;Ljava/lang/Throwable;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lfb/c;->getCredentials()Ldb/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LLb/c0;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, LLb/c0;

    .line 11
    .line 12
    invoke-interface {v0}, LLb/c0;->D()LLb/b;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iput-object v0, p0, Lfb/c;->c:Ldb/j;

    .line 19
    .line 20
    return v2

    .line 21
    :cond_0
    invoke-static {}, LLb/u;->a()LLb/u;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    instance-of v1, p2, LLb/K;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    check-cast p2, LLb/K;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    invoke-static {v0, p1, p2}, LLb/u;->e(LLb/u;Ljava/lang/String;LLb/K;)LLb/z;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    iput-object p1, p0, Lfb/c;->c:Ldb/j;

    .line 42
    .line 43
    return v2

    .line 44
    :cond_2
    const/4 p1, 0x0

    .line 45
    return p1
.end method
