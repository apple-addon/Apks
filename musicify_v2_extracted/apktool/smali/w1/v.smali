.class public final Lw1/v;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lw1/v;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    return-void
.end method

.method public static final a(LO0/i;Loi/l;)LO0/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/l<",
            "-",
            "Lw1/L;",
            "Lkotlin/Unit;",
            ">;)",
            "LO0/i;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw1/c;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lw1/c;-><init>(Loi/l;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final b(LO0/i;ZLoi/l;)LO0/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Z",
            "Loi/l<",
            "-",
            "Lw1/L;",
            "Lkotlin/Unit;",
            ">;)",
            "LO0/i;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw1/b;

    .line 2
    .line 3
    invoke-direct {v0, p2, p1}, Lw1/b;-><init>(Loi/l;Z)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
