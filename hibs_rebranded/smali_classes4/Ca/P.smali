.class public final LCa/P;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/P$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lja/J;

.field public final e:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/Q;JLjava/util/concurrent/TimeUnit;Lja/J;Lja/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Lja/Q<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/P;->a:Lja/Q;

    .line 5
    .line 6
    iput-wide p2, p0, LCa/P;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LCa/P;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, LCa/P;->d:Lja/J;

    .line 11
    .line 12
    iput-object p6, p0, LCa/P;->e:Lja/Q;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LCa/P$a;

    .line 2
    .line 3
    iget-object v1, p0, LCa/P;->e:Lja/Q;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LCa/P$a;-><init>(Lja/N;Lja/Q;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/N;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, v0, LCa/P$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    iget-object v1, p0, LCa/P;->d:Lja/J;

    .line 14
    .line 15
    iget-wide v2, p0, LCa/P;->b:J

    .line 16
    .line 17
    iget-object v4, p0, LCa/P;->c:Ljava/util/concurrent/TimeUnit;

    .line 18
    .line 19
    invoke-virtual {v1, v0, v2, v3, v4}, Lja/J;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {p1, v1}, Lsa/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Loa/c;)Z

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LCa/P;->a:Lja/Q;

    .line 27
    .line 28
    invoke-interface {p1, v0}, Lja/Q;->a(Lja/N;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
