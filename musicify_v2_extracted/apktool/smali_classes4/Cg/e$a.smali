.class public final LCg/e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCg/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Lvg/C;

.field public final b:LVe/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LVe/l<",
            "Lvg/C;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LCg/e;


# direct methods
.method public constructor <init>(LCg/e;Lvg/C;LVe/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCg/e$a;->c:LCg/e;

    .line 5
    .line 6
    iput-object p2, p0, LCg/e$a;->a:Lvg/C;

    .line 7
    .line 8
    iput-object p3, p0, LCg/e$a;->b:LVe/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LCg/e$a;->a:Lvg/C;

    .line 2
    .line 3
    iget-object v1, p0, LCg/e$a;->b:LVe/l;

    .line 4
    .line 5
    iget-object p0, p0, LCg/e$a;->c:LCg/e;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, LCg/e;->b(Lvg/C;LVe/l;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LCg/e;->i:LRe/C3;

    .line 11
    .line 12
    iget-object v0, v0, LRe/C3;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 18
    .line 19
    .line 20
    iget-wide v0, p0, LCg/e;->a:D

    .line 21
    .line 22
    const-wide v2, 0x40ed4c0000000000L    # 60000.0

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    div-double/2addr v2, v0

    .line 28
    invoke-virtual {p0}, LCg/e;->a()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    int-to-double v0, v0

    .line 33
    iget-wide v4, p0, LCg/e;->b:D

    .line 34
    .line 35
    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    mul-double/2addr v0, v2

    .line 40
    const-wide v2, 0x414b774000000000L    # 3600000.0

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->min(DD)D

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 50
    .line 51
    const-wide v2, 0x408f400000000000L    # 1000.0

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    div-double v2, v0, v2

    .line 57
    .line 58
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const-string v3, "%.2f"

    .line 67
    .line 68
    invoke-static {p0, v3, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    const-string p0, "FirebaseCrashlytics"

    .line 72
    .line 73
    const/4 v2, 0x3

    .line 74
    invoke-static {p0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 75
    .line 76
    .line 77
    double-to-long v0, v0

    .line 78
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    :catch_0
    return-void
.end method
