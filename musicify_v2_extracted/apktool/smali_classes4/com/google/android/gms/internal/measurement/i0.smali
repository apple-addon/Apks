.class public final synthetic Lcom/google/android/gms/internal/measurement/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public synthetic a:Lcom/google/android/gms/internal/measurement/A;


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/l3;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/i0;->a:Lcom/google/android/gms/internal/measurement/A;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/A;->c:Lcom/google/android/gms/internal/measurement/d;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/l3;-><init>(Lcom/google/android/gms/internal/measurement/d;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
