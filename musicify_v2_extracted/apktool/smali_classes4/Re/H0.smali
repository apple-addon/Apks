.class public final synthetic LRe/H0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public synthetic a:LRe/G0;


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/Z5;

    .line 2
    .line 3
    iget-object p0, p0, LRe/H0;->a:LRe/G0;

    .line 4
    .line 5
    iget-object p0, p0, LRe/G0;->l:LJi/d;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/measurement/Z5;-><init>(LJi/d;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
