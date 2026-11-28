.class public final synthetic LRe/M1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/I1;

.field public synthetic b:Ljava/lang/String;


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LRe/M1;->a:LRe/I1;

    .line 2
    .line 3
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/R0;->o()LRe/b0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, v1, LRe/b0;->Q:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p0, p0, LRe/M1;->b:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    iput-object p0, v1, LRe/b0;->Q:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    iget-object p0, v0, LRe/u1;->a:LRe/R0;

    .line 29
    .line 30
    invoke-virtual {p0}, LRe/R0;->o()LRe/b0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, LRe/b0;->r()V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method
