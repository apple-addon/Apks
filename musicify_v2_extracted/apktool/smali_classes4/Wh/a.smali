.class public final LWh/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWh/a$c;,
        LWh/a$b;,
        LWh/a$a;,
        LWh/a$d;
    }
.end annotation


# static fields
.field public static final a:LOh/o;

.field public static final b:LOh/b;

.field public static final c:LOh/f;

.field public static final d:LOh/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "Scheduler Supplier result can\'t be null"

    .line 2
    .line 3
    :try_start_0
    sget-object v1, LWh/a$d;->a:LOh/o;

    .line 4
    .line 5
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 6
    .line 7
    .line 8
    sput-object v1, LWh/a;->a:LOh/o;

    .line 9
    .line 10
    :try_start_1
    sget-object v1, LWh/a$a;->a:LOh/b;

    .line 11
    .line 12
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 13
    .line 14
    .line 15
    sput-object v1, LWh/a;->b:LOh/b;

    .line 16
    .line 17
    :try_start_2
    sget-object v1, LWh/a$b;->a:LOh/f;

    .line 18
    .line 19
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 20
    .line 21
    .line 22
    sput-object v1, LWh/a;->c:LOh/f;

    .line 23
    .line 24
    sget v1, LOh/p;->c:I

    .line 25
    .line 26
    :try_start_3
    sget-object v1, LWh/a$c;->a:LOh/g;

    .line 27
    .line 28
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 29
    .line 30
    .line 31
    sput-object v1, LWh/a;->d:LOh/g;

    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    invoke-static {v0}, LRh/f;->c(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    throw v0

    .line 40
    :catchall_1
    move-exception v0

    .line 41
    invoke-static {v0}, LRh/f;->c(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    throw v0

    .line 46
    :catchall_2
    move-exception v0

    .line 47
    invoke-static {v0}, LRh/f;->c(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    throw v0

    .line 52
    :catchall_3
    move-exception v0

    .line 53
    invoke-static {v0}, LRh/f;->c(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    throw v0
.end method
