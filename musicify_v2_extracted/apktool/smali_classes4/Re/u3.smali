.class public final synthetic LRe/u3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/v3;

.field public synthetic b:Landroid/app/job/JobParameters;


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LRe/u3;->a:LRe/v3;

    .line 2
    .line 3
    iget-object v0, v0, LRe/v3;->a:Landroid/app/Service;

    .line 4
    .line 5
    check-cast v0, LRe/y3;

    .line 6
    .line 7
    iget-object p0, p0, LRe/u3;->b:Landroid/app/job/JobParameters;

    .line 8
    .line 9
    invoke-interface {v0, p0}, LRe/y3;->n(Landroid/app/job/JobParameters;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
