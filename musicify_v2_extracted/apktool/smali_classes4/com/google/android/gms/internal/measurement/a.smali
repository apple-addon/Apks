.class public final synthetic Lcom/google/android/gms/internal/measurement/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public synthetic a:Lcom/google/android/gms/internal/measurement/A;


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/c6;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/a;->a:Lcom/google/android/gms/internal/measurement/A;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/A;->d:Lcom/google/android/gms/internal/measurement/b;

    .line 6
    .line 7
    const-string v1, "internal.registerCallback"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/m;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iput-object p0, v0, Lcom/google/android/gms/internal/measurement/c6;->c:Lcom/google/android/gms/internal/measurement/b;

    .line 13
    .line 14
    return-object v0
.end method
