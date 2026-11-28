.class public final LRe/v2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/measurement/p0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;Lcom/google/android/gms/internal/measurement/p0;Ljava/lang/String;Ljava/lang/String;Z)V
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
    iput-object p2, p0, LRe/v2;->a:Lcom/google/android/gms/internal/measurement/p0;

    .line 5
    .line 6
    iput-object p3, p0, LRe/v2;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, LRe/v2;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p5, p0, LRe/v2;->d:Z

    .line 11
    .line 12
    iput-object p1, p0, LRe/v2;->e:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object v0, p0, LRe/v2;->e:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 4
    .line 5
    invoke-static {v0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {v2, v0}, LRe/K2;->B(Z)LRe/k4;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    new-instance v1, LRe/S2;

    .line 15
    .line 16
    iget-boolean v6, p0, LRe/v2;->d:Z

    .line 17
    .line 18
    iget-object v7, p0, LRe/v2;->a:Lcom/google/android/gms/internal/measurement/p0;

    .line 19
    .line 20
    iget-object v3, p0, LRe/v2;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v4, p0, LRe/v2;->c:Ljava/lang/String;

    .line 23
    .line 24
    invoke-direct/range {v1 .. v7}, LRe/S2;-><init>(LRe/K2;Ljava/lang/String;Ljava/lang/String;LRe/k4;ZLcom/google/android/gms/internal/measurement/p0;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v1}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
