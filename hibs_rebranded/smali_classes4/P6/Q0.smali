.class public LP6/Q0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/Q0$a;
    }
.end annotation


# static fields
.field public static volatile b:LP6/Q0;


# instance fields
.field public a:LP6/Q0$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()LP6/Q0;
    .locals 2

    .line 1
    sget-object v0, LP6/Q0;->b:LP6/Q0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LP6/Q0;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LP6/Q0;->b:LP6/Q0;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LP6/Q0;

    .line 13
    .line 14
    invoke-direct {v1}, LP6/Q0;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, LP6/Q0;->b:LP6/Q0;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, LP6/Q0;->b:LP6/Q0;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public b()LP6/Q0$a;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/Q0;->a:LP6/Q0$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(LP6/Q0$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/Q0;->a:LP6/Q0$a;

    .line 2
    .line 3
    return-void
.end method
