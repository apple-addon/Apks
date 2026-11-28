.class public final LAa/S0$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/G;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/S0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lja/G<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LAa/S0$j<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final b:LAa/S0$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/S0$b<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/atomic/AtomicReference;LAa/S0$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LAa/S0$j<",
            "TT;>;>;",
            "LAa/S0$b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/S0$k;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    iput-object p2, p0, LAa/S0$k;->b:LAa/S0$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lja/I;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, LAa/S0$k;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LAa/S0$j;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LAa/S0$k;->b:LAa/S0$b;

    .line 12
    .line 13
    invoke-interface {v0}, LAa/S0$b;->call()LAa/S0$h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LAa/S0$j;

    .line 18
    .line 19
    invoke-direct {v1, v0}, LAa/S0$j;-><init>(LAa/S0$h;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LAa/S0$k;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {v0, v2, v1}, Landroidx/lifecycle/v;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v0, v1

    .line 33
    :cond_1
    new-instance v1, LAa/S0$d;

    .line 34
    .line 35
    invoke-direct {v1, v0, p1}, LAa/S0$d;-><init>(LAa/S0$j;Lja/I;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v1}, Lja/I;->onSubscribe(Loa/c;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, LAa/S0$j;->a(LAa/S0$d;)Z

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, LAa/S0$d;->isDisposed()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0, v1}, LAa/S0$j;->b(LAa/S0$d;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    iget-object p1, v0, LAa/S0$j;->a:LAa/S0$h;

    .line 55
    .line 56
    invoke-interface {p1, v1}, LAa/S0$h;->c(LAa/S0$d;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method
