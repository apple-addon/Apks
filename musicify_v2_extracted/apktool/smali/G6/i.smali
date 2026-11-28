.class public final LG6/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "LAh/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LD6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD6/a<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:LE6/a;


# direct methods
.method public constructor <init>(LD6/a;LE6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD6/a<",
            "*>;",
            "LE6/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG6/i;->a:LD6/a;

    .line 5
    .line 6
    iput-object p2, p0, LG6/i;->b:LE6/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, LAh/b;

    .line 2
    .line 3
    iget-object v0, p0, LG6/i;->a:LD6/a;

    .line 4
    .line 5
    invoke-virtual {v0}, LD6/a;->p()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LG6/i;->a:LD6/a;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LD6/a;->s(LAh/b;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LG6/i;->b:LE6/a;

    .line 14
    .line 15
    iget-object p0, p0, LG6/i;->a:LD6/a;

    .line 16
    .line 17
    monitor-enter p1

    .line 18
    :try_start_0
    iget-object v0, p1, LE6/a;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Ljava/util/HashSet;

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p1, LE6/a;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Ljava/util/HashSet;

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    :goto_0
    monitor-exit p1

    .line 39
    return-void

    .line 40
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw p0
.end method
