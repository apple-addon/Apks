.class public final LCa/t;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCa/t$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lja/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public final b:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/Q;Lja/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/Q<",
            "+TT;>;",
            "Lja/Q<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCa/t;->a:Lja/Q;

    .line 5
    .line 6
    iput-object p2, p0, LCa/t;->b:Lja/Q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v6, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-direct {v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v7, v0, [Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    aput-object v0, v7, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    aput-object v0, v7, v1

    .line 15
    .line 16
    new-instance v8, Loa/b;

    .line 17
    .line 18
    invoke-direct {v8}, Loa/b;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v8}, Lja/N;->onSubscribe(Loa/c;)V

    .line 22
    .line 23
    .line 24
    iget-object v9, p0, LCa/t;->a:Lja/Q;

    .line 25
    .line 26
    new-instance v10, LCa/t$a;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    move-object v0, v10

    .line 30
    move-object v2, v8

    .line 31
    move-object v3, v7

    .line 32
    move-object v4, p1

    .line 33
    move-object v5, v6

    .line 34
    invoke-direct/range {v0 .. v5}, LCa/t$a;-><init>(ILoa/b;[Ljava/lang/Object;Lja/N;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v9, v10}, Lja/Q;->a(Lja/N;)V

    .line 38
    .line 39
    .line 40
    iget-object v9, p0, LCa/t;->b:Lja/Q;

    .line 41
    .line 42
    new-instance v10, LCa/t$a;

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    move-object v0, v10

    .line 46
    invoke-direct/range {v0 .. v5}, LCa/t$a;-><init>(ILoa/b;[Ljava/lang/Object;Lja/N;Ljava/util/concurrent/atomic/AtomicInteger;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v9, v10}, Lja/Q;->a(Lja/N;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
