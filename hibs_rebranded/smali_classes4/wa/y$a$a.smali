.class public final Lwa/y$a$a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "SourceFile"

# interfaces
.implements Lja/f;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwa/y$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Loa/c;",
        ">;",
        "Lja/f;",
        "Loa/c;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x37ce7cbca0ace5dL


# instance fields
.field public final synthetic a:Lwa/y$a;


# direct methods
.method public constructor <init>(Lwa/y$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lwa/y$a$a;->a:Lwa/y$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 0

    .line 1
    invoke-static {p0}, Lsa/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Loa/c;

    .line 6
    .line 7
    invoke-static {v0}, Lsa/d;->b(Loa/c;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/y$a$a;->a:Lwa/y$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lwa/y$a;->a(Lwa/y$a$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lwa/y$a$a;->a:Lwa/y$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lwa/y$a;->b(Lwa/y$a$a;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lsa/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Loa/c;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method
