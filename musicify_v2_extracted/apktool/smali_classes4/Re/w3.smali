.class public final synthetic LRe/w3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/v3;

.field public synthetic b:LRe/m0;

.field public synthetic c:Landroid/app/job/JobParameters;


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/w3;->b:LRe/m0;

    .line 2
    .line 3
    const-string v1, "AppMeasurementJobService processed last upload request."

    .line 4
    .line 5
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LRe/w3;->a:LRe/v3;

    .line 11
    .line 12
    iget-object v0, v0, LRe/v3;->a:Landroid/app/Service;

    .line 13
    .line 14
    check-cast v0, LRe/y3;

    .line 15
    .line 16
    iget-object p0, p0, LRe/w3;->c:Landroid/app/job/JobParameters;

    .line 17
    .line 18
    invoke-interface {v0, p0}, LRe/y3;->n(Landroid/app/job/JobParameters;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
