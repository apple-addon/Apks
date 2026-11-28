.class public final LAk/g$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/g$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LAk/f<",
        "TR;>;"
    }
.end annotation

.annotation build Lorg/codehaus/mojo/animal_sniffer/IgnoreJRERequirement;
.end annotation


# instance fields
.field public final a:LAk/g$b;


# direct methods
.method public constructor <init>(LAk/g$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/g$a$a;->a:LAk/g$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(LAk/d;Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/d<",
            "TR;>;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LAk/g$a$a;->a:LAk/g$b;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Ljava/util/concurrent/CompletableFuture;->completeExceptionally(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(LAk/d;LAk/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/d<",
            "TR;>;",
            "LAk/E<",
            "TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p2, LAk/E;->a:Ljk/D;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljk/D;->c()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p0, p0, LAk/g$a$a;->a:LAk/g$b;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p2, LAk/E;->b:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/util/concurrent/CompletableFuture;->complete(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p1, LAk/n;

    .line 18
    .line 19
    invoke-direct {p1, p2}, LAk/n;-><init>(LAk/E;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/util/concurrent/CompletableFuture;->completeExceptionally(Ljava/lang/Throwable;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method
