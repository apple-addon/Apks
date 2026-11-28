.class public final Lwg/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:La5/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, La5/i;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lwg/a;->a:La5/i;

    .line 7
    .line 8
    return-void
.end method

.method public static a(LVe/k;LVe/k;)LVe/F;
    .locals 4

    .line 1
    new-instance v0, LVe/a;

    .line 2
    .line 3
    invoke-direct {v0}, LVe/a;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LVe/l;

    .line 7
    .line 8
    iget-object v2, v0, LVe/a;->a:LE5/b;

    .line 9
    .line 10
    invoke-direct {v1, v2}, LVe/l;-><init>(LE5/b;)V

    .line 11
    .line 12
    .line 13
    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 17
    .line 18
    .line 19
    new-instance v3, Lo7/n;

    .line 20
    .line 21
    invoke-direct {v3, v2, v1, v0}, Lo7/n;-><init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Lwg/a;->a:La5/i;

    .line 25
    .line 26
    invoke-virtual {p0, v0, v3}, LVe/k;->i(Ljava/util/concurrent/Executor;LVe/b;)LVe/k;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0, v3}, LVe/k;->i(Ljava/util/concurrent/Executor;LVe/b;)LVe/k;

    .line 30
    .line 31
    .line 32
    iget-object p0, v1, LVe/l;->a:LVe/F;

    .line 33
    .line 34
    return-object p0
.end method
