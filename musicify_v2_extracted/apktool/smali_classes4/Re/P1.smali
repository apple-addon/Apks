.class public final synthetic LRe/P1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/I1;

.field public synthetic b:Landroid/os/Bundle;

.field public synthetic c:J


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/P1;->a:LRe/I1;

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
    invoke-virtual {v1}, LRe/b0;->q()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iget-object v2, p0, LRe/P1;->b:Landroid/os/Bundle;

    .line 21
    .line 22
    iget-wide v3, p0, LRe/P1;->c:J

    .line 23
    .line 24
    invoke-virtual {v0, v2, v1, v3, v4}, LRe/I1;->v(Landroid/os/Bundle;IJ)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v0, "Using developer consent only; google app id found"

    .line 33
    .line 34
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 35
    .line 36
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
