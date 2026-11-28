.class public final LRe/d1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/measurement/p0;

.field public final synthetic b:LRe/G;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/p0;LRe/G;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/d1;->a:Lcom/google/android/gms/internal/measurement/p0;

    .line 5
    .line 6
    iput-object p3, p0, LRe/d1;->b:LRe/G;

    .line 7
    .line 8
    iput-object p4, p0, LRe/d1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, LRe/d1;->d:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/d1;->d:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 4
    .line 5
    invoke-static {v0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LRe/u1;->e()LRe/o4;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lje/f;->b:Lje/f;

    .line 14
    .line 15
    iget-object v1, v1, LRe/u1;->a:LRe/R0;

    .line 16
    .line 17
    iget-object v1, v1, LRe/R0;->a:Landroid/content/Context;

    .line 18
    .line 19
    const v3, 0xbdfcb8

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1, v3}, Lje/f;->b(Landroid/content/Context;I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget-object v2, p0, LRe/d1;->a:Lcom/google/android/gms/internal/measurement/p0;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const-string v1, "Not bundling data. Service unavailable or out of date"

    .line 35
    .line 36
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 37
    .line 38
    invoke-virtual {p0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, LRe/u1;->e()LRe/o4;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const/4 v0, 0x0

    .line 46
    new-array v0, v0, [B

    .line 47
    .line 48
    invoke-virtual {p0, v2, v0}, LRe/o4;->K(Lcom/google/android/gms/internal/measurement/p0;[B)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    new-instance v1, LRe/g3;

    .line 53
    .line 54
    iget-object v3, p0, LRe/d1;->b:LRe/G;

    .line 55
    .line 56
    iget-object p0, p0, LRe/d1;->c:Ljava/lang/String;

    .line 57
    .line 58
    invoke-direct {v1, v0, v3, p0, v2}, LRe/g3;-><init>(LRe/K2;LRe/G;Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
