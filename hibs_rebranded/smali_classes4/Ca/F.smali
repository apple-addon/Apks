.class public final LCa/F;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/F$e;,
        LCa/F$c;,
        LCa/F$d;,
        LCa/F$b;,
        LCa/F$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 5
    .line 6
    const-string v1, "No instances!"

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw v0
.end method

.method public static a()Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/NoSuchElementException;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LCa/F$a;->a:LCa/F$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static b(Ljava/lang/Iterable;)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/Q<",
            "+TT;>;>;)",
            "Ljava/lang/Iterable<",
            "+",
            "Lja/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LCa/F$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LCa/F$c;-><init>(Ljava/lang/Iterable;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static c()Lra/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lra/o<",
            "Lja/Q<",
            "+TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;"
        }
    .end annotation

    .line 1
    sget-object v0, LCa/F$b;->a:LCa/F$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static d()Lra/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lra/o<",
            "Lja/Q<",
            "+TT;>;",
            "Lja/B<",
            "+TT;>;>;"
        }
    .end annotation

    .line 1
    sget-object v0, LCa/F$e;->a:LCa/F$e;

    .line 2
    .line 3
    return-object v0
.end method
