.class public final LRe/q3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/n3;


# direct methods
.method public constructor <init>(LRe/n3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/q3;->a:LRe/n3;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object p0, p0, LRe/q3;->a:LRe/n3;

    .line 2
    .line 3
    iget-object v0, p0, LRe/n3;->c:LRe/K2;

    .line 4
    .line 5
    new-instance v1, Landroid/content/ComponentName;

    .line 6
    .line 7
    iget-object p0, p0, LRe/n3;->c:LRe/K2;

    .line 8
    .line 9
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 10
    .line 11
    iget-object p0, p0, LRe/R0;->a:Landroid/content/Context;

    .line 12
    .line 13
    const-string v2, "com.google.android.gms.measurement.AppMeasurementService"

    .line 14
    .line 15
    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, LRe/O;->g()V

    .line 19
    .line 20
    .line 21
    iget-object p0, v0, LRe/K2;->d:LRe/U;

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    iput-object p0, v0, LRe/K2;->d:LRe/U;

    .line 27
    .line 28
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v2, "Disconnected from device MeasurementService"

    .line 33
    .line 34
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 35
    .line 36
    invoke-virtual {p0, v1, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, LRe/O;->g()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, LRe/K2;->u()V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method
