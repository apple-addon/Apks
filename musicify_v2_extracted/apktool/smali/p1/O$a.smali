.class public final Lp1/O$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp1/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp1/F0;

.field public final synthetic b:Lp1/P;


# direct methods
.method public constructor <init>(Lp1/F0;Lp1/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/O$a;->a:Lp1/F0;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/O$a;->b:Lp1/P;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Ljava/lang/Throwable;

    .line 3
    .line 4
    iget-object p1, p0, Lp1/O$a;->a:Lp1/F0;

    .line 5
    .line 6
    iget-object v1, p1, Lp1/F0;->c:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    iput-boolean v0, p1, Lp1/F0;->e:Z

    .line 10
    .line 11
    iget-object v2, p1, Lp1/F0;->d:LB0/c;

    .line 12
    .line 13
    iget-object v3, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    iget v2, v2, LB0/c;->c:I

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-ge v4, v2, :cond_1

    .line 19
    .line 20
    aget-object v5, v3, v4

    .line 21
    .line 22
    check-cast v5, Lo1/O0;

    .line 23
    .line 24
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    check-cast v5, LE1/w;

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    invoke-interface {v5}, LE1/w;->a()V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    goto :goto_2

    .line 38
    :cond_0
    :goto_1
    add-int/2addr v4, v0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p1, p1, Lp1/F0;->d:LB0/c;

    .line 41
    .line 42
    invoke-virtual {p1}, LB0/c;->o()V

    .line 43
    .line 44
    .line 45
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    monitor-exit v1

    .line 48
    iget-object p0, p0, Lp1/O$a;->b:Lp1/P;

    .line 49
    .line 50
    iget-object p0, p0, Lp1/P;->b:LE1/N;

    .line 51
    .line 52
    iget-object p1, p0, LE1/N;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, LE1/N;->a:LE1/E;

    .line 59
    .line 60
    invoke-interface {p0}, LE1/E;->c()V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :goto_2
    monitor-exit v1

    .line 67
    throw p0
.end method
