.class public final LMf/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LMf/b$c;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:J

.field public final synthetic c:LMf/t;


# direct methods
.method public constructor <init>(LMf/t;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LMf/s;->a:J

    .line 5
    .line 6
    iput-wide p4, p0, LMf/s;->b:J

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LMf/s;->c:LMf/t;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LMf/v;)LVe/F;
    .locals 10

    .line 1
    iget-object v0, p0, LMf/s;->c:LMf/t;

    .line 2
    .line 3
    iget-object v2, v0, LMf/t;->a:LMf/p;

    .line 4
    .line 5
    iget-wide v7, p0, LMf/s;->b:J

    .line 6
    .line 7
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, v2, LMf/p;->a:LRf/B;

    .line 16
    .line 17
    const-string v3, "requestExpressIntegrityToken(%s)"

    .line 18
    .line 19
    invoke-virtual {v1, v3, v0}, LRf/B;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, LVe/l;

    .line 23
    .line 24
    invoke-direct {v3}, LVe/l;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v1, LMf/k;

    .line 28
    .line 29
    iget-wide v5, p0, LMf/s;->a:J

    .line 30
    .line 31
    move-object v9, v3

    .line 32
    move-object v4, p1

    .line 33
    invoke-direct/range {v1 .. v9}, LMf/k;-><init>(LMf/p;LVe/l;LMf/v;JJLVe/l;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, v2, LMf/p;->e:LRf/d;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    new-instance p1, LRf/E;

    .line 42
    .line 43
    invoke-direct {p1, p0, v3, v3, v1}, LRf/E;-><init>(LRf/d;LVe/l;LVe/l;LMf/o;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, LRf/d;->a()Landroid/os/Handler;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 51
    .line 52
    .line 53
    iget-object p0, v3, LVe/l;->a:LVe/F;

    .line 54
    .line 55
    return-object p0
.end method
