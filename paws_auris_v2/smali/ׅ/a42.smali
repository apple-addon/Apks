.class public final Lׅ/a42;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static X:Ljava/lang/String;

.field public static x:Lׅ/xz1;


# instance fields
.field public A:Z

.field public final B:Lkotlin/Lazy;

.field public А:J

.field public final В:Lׅ/О;

.field public final Х:Lׅ/z32;

.field public final х:Lׅ/z32;


# direct methods
.method public constructor <init>(Lׅ/О;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/a42;->В:Lׅ/О;

    .line 5
    .line 6
    new-instance p1, Lׅ/qe1;

    .line 7
    .line 8
    const/16 v0, 0xd

    .line 9
    .line 10
    invoke-direct {p1, v0, p0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lׅ/a42;->B:Lkotlin/Lazy;

    .line 18
    .line 19
    const-wide v0, 0x7fffffffffffffffL

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    iput-wide v0, p0, Lׅ/a42;->А:J

    .line 25
    .line 26
    new-instance p1, Lׅ/z32;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-direct {p1, p0, v0}, Lׅ/z32;-><init>(Lׅ/a42;I)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lׅ/a42;->х:Lׅ/z32;

    .line 33
    .line 34
    new-instance p1, Lׅ/z32;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    invoke-direct {p1, p0, v0}, Lׅ/z32;-><init>(Lׅ/a42;I)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lׅ/a42;->Х:Lׅ/z32;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/a42;->A:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-wide v0, p0, Lׅ/a42;->А:J

    .line 6
    .line 7
    const-wide v2, 0x7fffffffffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    cmp-long v4, v0, v2

    .line 22
    .line 23
    if-lez v4, :cond_1

    .line 24
    .line 25
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 26
    .line 27
    iget-wide v1, p0, Lׅ/a42;->А:J

    .line 28
    .line 29
    iget-object v0, v0, Lׅ/u90;->В:Lׅ/v8;

    .line 30
    .line 31
    iget-object v3, p0, Lׅ/a42;->Х:Lׅ/z32;

    .line 32
    .line 33
    invoke-static {v0, v3}, Landroid/os/Message;->obtain(Landroid/os/Handler;Ljava/lang/Runnable;)Landroid/os/Message;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    const/4 v0, 0x1

    .line 42
    iput-boolean v0, p0, Lׅ/a42;->A:Z

    .line 43
    .line 44
    sget-object v0, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 45
    .line 46
    iget-object v1, p0, Lׅ/a42;->х:Lׅ/z32;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void
.end method
