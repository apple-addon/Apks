.class public Lcom/google/firebase/crashlytics/FirebaseCrashlytics;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lvg/z;


# direct methods
.method public constructor <init>(Lvg/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 5
    .line 6
    return-void
.end method

.method public static getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;
    .locals 2

    .line 1
    invoke-static {}, Lkg/f;->c()Lkg/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lkg/f;->b(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    .line 17
    .line 18
    const-string v1, "FirebaseCrashlytics component is not present."

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method


# virtual methods
.method public checkForUnsentReports()LVe/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LVe/k<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 2
    .line 3
    iget-object p0, p0, Lvg/z;->h:Lvg/u;

    .line 4
    .line 5
    iget-object v0, p0, Lvg/u;->r:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-static {p0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    iget-object p0, p0, Lvg/u;->o:LVe/l;

    .line 23
    .line 24
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 25
    .line 26
    return-object p0
.end method

.method public deleteUnsentReports()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 2
    .line 3
    iget-object p0, p0, Lvg/z;->h:Lvg/u;

    .line 4
    .line 5
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    iget-object v1, p0, Lvg/u;->p:LVe/l;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lvg/u;->q:LVe/l;

    .line 13
    .line 14
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 15
    .line 16
    return-void
.end method

.method public didCrashOnPreviousExecution()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 2
    .line 3
    iget-boolean p0, p0, Lvg/z;->g:Z

    .line 4
    .line 5
    return p0
.end method

.method public isCrashlyticsCollectionEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 2
    .line 3
    iget-object p0, p0, Lvg/z;->b:Lvg/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Lvg/E;->b()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public log(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, Lvg/z;->d:J

    .line 8
    .line 9
    sub-long/2addr v0, v2

    .line 10
    iget-object v2, p0, Lvg/z;->p:Lwg/i;

    .line 11
    .line 12
    iget-object v2, v2, Lwg/i;->a:Lwg/b;

    .line 13
    .line 14
    new-instance v3, Lvg/x;

    .line 15
    .line 16
    invoke-direct {v3, p0, v0, v1, p1}, Lvg/x;-><init>(Lvg/z;JLjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v3}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public recordException(Ljava/lang/Throwable;)V
    .locals 3

    if-nez p1, :cond_0

    return-void

    .line 1
    :cond_0
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 2
    iget-object v1, p0, Lvg/z;->p:Lwg/i;

    iget-object v1, v1, Lwg/i;->a:Lwg/b;

    new-instance v2, Lvg/w;

    invoke-direct {v2, p0, p1, v0}, Lvg/w;-><init>(Lvg/z;Ljava/lang/Throwable;Ljava/util/Map;)V

    invoke-virtual {v1, v2}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    return-void
.end method

.method public recordException(Ljava/lang/Throwable;Lrg/b;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object p2, p2, Lrg/b;->a:Ljava/util/HashMap;

    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 4
    iget-object v0, p0, Lvg/z;->p:Lwg/i;

    iget-object v0, v0, Lwg/i;->a:Lwg/b;

    new-instance v1, Lvg/w;

    invoke-direct {v1, p0, p1, p2}, Lvg/w;-><init>(Lvg/z;Ljava/lang/Throwable;Ljava/util/Map;)V

    invoke-virtual {v0, v1}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    return-void
.end method

.method public sendUnsentReports()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 2
    .line 3
    iget-object p0, p0, Lvg/z;->h:Lvg/u;

    .line 4
    .line 5
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 6
    .line 7
    iget-object v1, p0, Lvg/u;->p:LVe/l;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, LVe/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lvg/u;->q:LVe/l;

    .line 13
    .line 14
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 15
    .line 16
    return-void
.end method

.method public setCrashlyticsCollectionEnabled(Ljava/lang/Boolean;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    invoke-virtual {p0, p1}, Lvg/z;->b(Ljava/lang/Boolean;)V

    return-void
.end method

.method public setCrashlyticsCollectionEnabled(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    invoke-virtual {p0, p1}, Lvg/z;->b(Ljava/lang/Boolean;)V

    return-void
.end method

.method public setCustomKey(Ljava/lang/String;D)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    invoke-static {p2, p3}, Ljava/lang/Double;->toString(D)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lvg/z;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setCustomKey(Ljava/lang/String;F)V
    .locals 0

    .line 3
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    invoke-static {p2}, Ljava/lang/Float;->toString(F)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lvg/z;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setCustomKey(Ljava/lang/String;I)V
    .locals 0

    .line 4
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    invoke-static {p2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lvg/z;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setCustomKey(Ljava/lang/String;J)V
    .locals 0

    .line 5
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lvg/z;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setCustomKey(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 6
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    invoke-virtual {p0, p1, p2}, Lvg/z;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setCustomKey(Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    invoke-static {p2}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lvg/z;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public setCustomKeys(Lrg/b;)V
    .locals 3

    .line 1
    iget-object p1, p1, Lrg/b;->a:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/util/HashMap;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lvg/z;->p:Lwg/i;

    .line 12
    .line 13
    iget-object v0, v0, Lwg/i;->a:Lwg/b;

    .line 14
    .line 15
    new-instance v1, LJ3/N0;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct {v1, p0, v2, p1}, LJ3/N0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public setUserId(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->a:Lvg/z;

    .line 2
    .line 3
    iget-object v0, p0, Lvg/z;->p:Lwg/i;

    .line 4
    .line 5
    iget-object v0, v0, Lwg/i;->a:Lwg/b;

    .line 6
    .line 7
    new-instance v1, LJ4/g1;

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    invoke-direct {v1, p0, v2, p1}, LJ4/g1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 14
    .line 15
    .line 16
    return-void
.end method
