.class public abstract LOa/i;
.super Lja/B;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/B<",
        "TT;>;",
        "Lja/I<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/B;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract d()Ljava/lang/Throwable;
    .annotation build Lna/g;
    .end annotation
.end method

.method public abstract e()Z
.end method

.method public abstract f()Z
.end method

.method public abstract g()Z
.end method

.method public final h()LOa/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LOa/i<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lna/f;
    .end annotation

    .line 1
    instance-of v0, p0, LOa/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LOa/g;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LOa/g;-><init>(LOa/i;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
