.class public final Lya/D$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lya/D$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/v<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lya/D$a;


# direct methods
.method public constructor <init>(Lya/D$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lya/D$a$a;->a:Lya/D$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lya/D$a$a;->a:Lya/D$a;

    .line 2
    .line 3
    iget-object v0, v0, Lya/D$a;->a:Lja/v;

    .line 4
    .line 5
    invoke-interface {v0}, Lja/v;->onComplete()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lya/D$a$a;->a:Lya/D$a;

    .line 2
    .line 3
    iget-object v0, v0, Lya/D$a;->a:Lja/v;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lja/v;->onError(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lya/D$a$a;->a:Lya/D$a;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lsa/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lya/D$a$a;->a:Lya/D$a;

    .line 2
    .line 3
    iget-object v0, v0, Lya/D$a;->a:Lja/v;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lja/v;->onSuccess(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
