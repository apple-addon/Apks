.class public abstract LMa/c;
.super Lja/l;
.source "SourceFile"

# interfaces
.implements Lorg/reactivestreams/Processor;
.implements Lja/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/l<",
        "TT;>;",
        "Lorg/reactivestreams/Processor<",
        "TT;TT;>;",
        "Lja/q<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract G8()Ljava/lang/Throwable;
    .annotation build Lna/g;
    .end annotation
.end method

.method public abstract H8()Z
.end method

.method public abstract I8()Z
.end method

.method public abstract J8()Z
.end method

.method public final K8()LMa/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LMa/c<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lna/d;
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    instance-of v0, p0, LMa/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LMa/g;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LMa/g;-><init>(LMa/c;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
