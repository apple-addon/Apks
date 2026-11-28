.class public Lnd/h;
.super Lqd/a;
.source "SourceFile"

# interfaces
.implements Lnd/g;


# instance fields
.field public final b:Lnd/f;


# direct methods
.method public constructor <init>(Lqd/f;Lnd/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lqd/a;-><init>(Lqd/f;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lnd/h;->b:Lnd/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()Lnd/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lnd/h;->b:Lnd/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Lhd/f;Ljava/lang/Object;Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lhd/f;->f()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Lnd/h;->a()Lnd/f;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1, v0, p2, p1}, Lnd/f;->c(Ljava/lang/Object;Ljava/lang/Object;Lhd/f;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method
