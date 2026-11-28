.class public abstract Lr7/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/I;


# instance fields
.field public a:Z

.field public b:Ls7/a;

.field public c:Ls7/d;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public K()Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/J;->c:Ls7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final L(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/J;->b:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public N(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lr7/J;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lr7/J;->a:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Lr7/J;->h()Ls7/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lr7/J;->h()Ls7/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final h()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/J;->b:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public m(Ls7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/J;->c:Ls7/d;

    .line 2
    .line 3
    return-void
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
