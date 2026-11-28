.class public abstract Lnd/b;
.super Lqd/a;
.source "SourceFile"

# interfaces
.implements Lnd/g;


# instance fields
.field public final b:Lnd/g;


# direct methods
.method public constructor <init>(Lnd/g;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Lqd/b;->getContext()Lqd/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lqd/a;-><init>(Lqd/f;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lnd/b;->b:Lnd/g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Lnd/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lnd/b;->b:Lnd/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lnd/g;->a()Lnd/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public d()Lnd/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lnd/b;->b:Lnd/g;

    .line 2
    .line 3
    return-object v0
.end method
