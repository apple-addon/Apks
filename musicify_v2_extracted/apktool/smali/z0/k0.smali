.class public interface abstract Lz0/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lei/e$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz0/k0$a;
    }
.end annotation


# virtual methods
.method public getKey()Lei/e$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lei/e$b<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object p0, Lz0/k0$a;->a:Lz0/k0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract o(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "Ljava/lang/Long;",
            "+TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method
