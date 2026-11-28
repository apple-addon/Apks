.class public final LAk/g$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/g$c;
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
    iput-object p1, p0, LAk/g$c$a;->a:LAk/g$b;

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
    iget-object p0, p0, LAk/g$c$a;->a:LAk/g$b;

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
    iget-object p0, p0, LAk/g$c$a;->a:LAk/g$b;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Ljava/util/concurrent/CompletableFuture;->complete(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
