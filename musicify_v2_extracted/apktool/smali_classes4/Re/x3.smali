.class public final synthetic LRe/x3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/v3;

.field public synthetic b:I

.field public synthetic c:LRe/m0;

.field public synthetic d:Landroid/content/Intent;


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/x3;->a:LRe/v3;

    .line 2
    .line 3
    iget-object v1, v0, LRe/v3;->a:Landroid/app/Service;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    check-cast v2, LRe/y3;

    .line 7
    .line 8
    iget v3, p0, LRe/x3;->b:I

    .line 9
    .line 10
    invoke-interface {v2, v3}, LRe/y3;->l(I)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object v2, p0, LRe/x3;->c:LRe/m0;

    .line 17
    .line 18
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 19
    .line 20
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v4, "Local AppMeasurementService processed last upload request. StartId"

    .line 25
    .line 26
    invoke-virtual {v2, v3, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, LRe/v3;->a()LRe/m0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v2, "Completed wakeful intent."

    .line 34
    .line 35
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 36
    .line 37
    invoke-virtual {v0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast v1, LRe/y3;

    .line 41
    .line 42
    iget-object p0, p0, LRe/x3;->d:Landroid/content/Intent;

    .line 43
    .line 44
    invoke-interface {v1, p0}, LRe/y3;->m(Landroid/content/Intent;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method
