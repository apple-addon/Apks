.class public final LTf/s;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LTf/s$c;,
        LTf/s$b;,
        LTf/s$a;
    }
.end annotation


# direct methods
.method public static a(LTf/r;)LTf/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LTf/r<",
            "TT;>;)",
            "LTf/r<",
            "TT;>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, LTf/s$b;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    instance-of v0, p0, LTf/s$a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    instance-of v0, p0, Ljava/io/Serializable;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    new-instance v0, LTf/s$a;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LTf/s$a;-><init>(LTf/r;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    new-instance v0, LTf/s$b;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p0, v0, LTf/s$b;->a:LTf/r;

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_2
    return-object p0
.end method
