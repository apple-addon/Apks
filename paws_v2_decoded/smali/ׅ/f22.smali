.class public final Lׅ/f22;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final у:Lj$/util/concurrent/ConcurrentHashMap;


# instance fields
.field public final A:Lׅ/ev0;

.field public final B:Lׅ/ya0;

.field public final X:Ljava/lang/Object;

.field public final x:Lׅ/o12;

.field public final y:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final А:Lׅ/ul0;

.field public final В:Lׅ/j22;

.field public volatile Х:Z

.field public final х:Lׅ/ls0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/f22;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lׅ/j22;)V
    .locals 4

    .line 1
    new-instance v0, Lׅ/ya0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "tracer"

    .line 7
    .line 8
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/f22;->В:Lׅ/j22;

    .line 15
    .line 16
    iput-object v0, p0, Lׅ/f22;->B:Lׅ/ya0;

    .line 17
    .line 18
    new-instance v0, Lׅ/ul0;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, v1}, Lׅ/ul0;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lׅ/f22;->А:Lׅ/ul0;

    .line 25
    .line 26
    iget-object v0, p1, Lׅ/j22;->К:Lׅ/ev0;

    .line 27
    .line 28
    iput-object v0, p0, Lׅ/f22;->A:Lׅ/ev0;

    .line 29
    .line 30
    new-instance v1, Lׅ/ls0;

    .line 31
    .line 32
    invoke-direct {v1, p1, v0}, Lׅ/ls0;-><init>(Lׅ/j22;Lׅ/ev0;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lׅ/f22;->х:Lׅ/ls0;

    .line 36
    .line 37
    new-instance v0, Lׅ/e22;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, v1, p0}, Lׅ/e22;-><init>(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    sget-object v1, Lkotlin/LazyThreadSafetyMode;->PUBLICATION:Lkotlin/LazyThreadSafetyMode;

    .line 44
    .line 45
    invoke-static {v1, v0}, Lkotlin/LazyKt;->B(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lׅ/f22;->X:Ljava/lang/Object;

    .line 50
    .line 51
    iget-object p1, p1, Lׅ/j22;->В:Ljava/lang/String;

    .line 52
    .line 53
    sget-object v0, Lׅ/f22;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-nez v1, :cond_1

    .line 60
    .line 61
    new-instance v1, Lׅ/o12;

    .line 62
    .line 63
    const-wide v2, 0x7fffffffffffffffL

    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    invoke-direct {v1, v2, v3}, Lׅ/o12;-><init>(J)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p1, v1}, Lj$/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-nez p1, :cond_0

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    move-object v1, p1

    .line 79
    :cond_1
    :goto_0
    check-cast v1, Lׅ/o12;

    .line 80
    .line 81
    iput-object v1, p0, Lׅ/f22;->x:Lׅ/o12;

    .line 82
    .line 83
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 84
    .line 85
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 86
    .line 87
    .line 88
    iput-object p1, p0, Lׅ/f22;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 89
    .line 90
    return-void
.end method

.method public static В(Lׅ/f22;Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "e"

    .line 5
    .line 6
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-boolean v0, p0, Lׅ/f22;->Х:Z

    .line 10
    .line 11
    const-string v1, "Tracer"

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const-string p0, "Tracer is disabled"

    .line 16
    .line 17
    invoke-static {v1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lׅ/f22;->X:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v0, p0, Lׅ/f22;->A:Lׅ/ev0;

    .line 37
    .line 38
    invoke-virtual {v0}, Lׅ/ev0;->А()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const-string p0, "Feature CRASH_REPORT limited"

    .line 45
    .line 46
    invoke-static {v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    iget-object v0, p0, Lׅ/f22;->x:Lׅ/o12;

    .line 51
    .line 52
    iget-object v0, v0, Lׅ/o12;->В:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 53
    .line 54
    :cond_3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    const-string v3, "tracer"

    .line 59
    .line 60
    const/4 v4, 0x1

    .line 61
    if-ge v2, v4, :cond_4

    .line 62
    .line 63
    const-string p1, "Can\'t handle non fatal exception. Max non fatal count is reached."

    .line 64
    .line 65
    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lׅ/f22;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lׅ/f22;->В:Lׅ/j22;

    .line 74
    .line 75
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p1, Lׅ/j22;->у:Lׅ/xz1;

    .line 79
    .line 80
    iget-object p1, p1, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p1, Ljava/util/concurrent/Executor;

    .line 83
    .line 84
    new-instance v0, Lׅ/pi1;

    .line 85
    .line 86
    const/16 v1, 0x19

    .line 87
    .line 88
    invoke-direct {v0, v1, p0}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_4
    add-int/lit8 v4, v2, -0x1

    .line 96
    .line 97
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_3

    .line 102
    .line 103
    iget-object v0, p0, Lׅ/f22;->В:Lׅ/j22;

    .line 104
    .line 105
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, v0, Lׅ/j22;->у:Lׅ/xz1;

    .line 109
    .line 110
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 113
    .line 114
    new-instance v1, Lׅ/tq1;

    .line 115
    .line 116
    const/16 v2, 0x13

    .line 117
    .line 118
    invoke-direct {v1, p0, v2, p1}, Lׅ/tq1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 122
    .line 123
    .line 124
    return-void
.end method
