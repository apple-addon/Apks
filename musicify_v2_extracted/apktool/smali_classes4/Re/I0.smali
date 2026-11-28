.class public final synthetic LRe/I0;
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
    new-instance v0, Lcom/google/android/gms/internal/measurement/d6;

    .line 2
    .line 3
    new-instance v1, LRe/K0;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, LRe/I0;->a:LRe/G0;

    .line 9
    .line 10
    iput-object v2, v1, LRe/K0;->a:LRe/G0;

    .line 11
    .line 12
    iget-object p0, p0, LRe/I0;->b:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p0, v1, LRe/K0;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/d6;-><init>(LRe/K0;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
