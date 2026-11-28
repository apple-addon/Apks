.class public final synthetic LRe/F0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public synthetic a:LRe/G0;

.field public synthetic b:Ljava/lang/String;


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/Y3;

    .line 2
    .line 3
    new-instance v1, LRe/L0;

    .line 4
    .line 5
    iget-object v2, p0, LRe/F0;->a:LRe/G0;

    .line 6
    .line 7
    iget-object p0, p0, LRe/F0;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v1, v2, p0}, LRe/L0;-><init>(LRe/G0;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p0, "internal.remoteConfig"

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/m;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, v0, Lcom/google/android/gms/internal/measurement/m;->b:Ljava/util/HashMap;

    .line 18
    .line 19
    new-instance v2, Lcom/google/android/gms/internal/measurement/n5;

    .line 20
    .line 21
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/measurement/n5;-><init>(LRe/L0;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "getValue"

    .line 25
    .line 26
    invoke-virtual {p0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    return-object v0
.end method
