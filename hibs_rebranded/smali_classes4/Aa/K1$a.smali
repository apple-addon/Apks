.class public final LAa/K1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/K1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "TU;>;"
    }
.end annotation


# instance fields
.field public final a:LAa/K1$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/K1$b<",
            "TT;TU;TR;>;"
        }
    .end annotation
.end field

.field public final synthetic b:LAa/K1;


# direct methods
.method public constructor <init>(LAa/K1;LAa/K1$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAa/K1$b<",
            "TT;TU;TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LAa/K1$a;->b:LAa/K1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LAa/K1$a;->a:LAa/K1$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    .line 1
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/K1$a;->a:LAa/K1$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LAa/K1$b;->a(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAa/K1$a;->a:LAa/K1$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/K1$a;->a:LAa/K1$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LAa/K1$b;->b(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
