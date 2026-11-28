.class public final Lya/m0$a;
.super Lva/l;
.source "SourceFile"

# interfaces
.implements Lja/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lya/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lva/l<",
        "TT;>;",
        "Lja/v<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x6984808a6f073b2aL


# instance fields
.field public h:Loa/c;


# direct methods
.method public constructor <init>(Lja/I;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lva/l;-><init>(Lja/I;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .line 1
    invoke-super {p0}, Lva/l;->dispose()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lya/m0$a;->h:Loa/c;

    .line 5
    .line 6
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onComplete()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lva/l;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lva/l;->g(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lya/m0$a;->h:Loa/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lsa/d;->h(Loa/c;Loa/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lya/m0$a;->h:Loa/c;

    .line 10
    .line 11
    iget-object p1, p0, Lva/l;->a:Lja/I;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lva/l;->b(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
