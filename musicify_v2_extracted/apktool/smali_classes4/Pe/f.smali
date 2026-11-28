.class public final synthetic LPe/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lle/n;


# instance fields
.field public final a:LPe/a;

.field public final b:LPe/h;

.field public final c:LPe/g;

.field public final d:LEe/f;

.field public final e:LLe/q;

.field public final f:Lle/h;


# direct methods
.method public constructor <init>(LPe/a;LPe/h;LPe/g;LEe/f;LLe/q;Lle/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LPe/f;->a:LPe/a;

    .line 5
    .line 6
    iput-object p2, p0, LPe/f;->b:LPe/h;

    .line 7
    .line 8
    iput-object p3, p0, LPe/f;->c:LPe/g;

    .line 9
    .line 10
    iput-object p4, p0, LPe/f;->d:LEe/f;

    .line 11
    .line 12
    iput-object p5, p0, LPe/f;->e:LLe/q;

    .line 13
    .line 14
    iput-object p6, p0, LPe/f;->f:Lle/h;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, LPe/f;->a:LPe/a;

    .line 2
    .line 3
    iget-object v1, p0, LPe/f;->b:LPe/h;

    .line 4
    .line 5
    iget-object v2, p0, LPe/f;->c:LPe/g;

    .line 6
    .line 7
    iget-object v3, p0, LPe/f;->d:LEe/f;

    .line 8
    .line 9
    iget-object v4, p0, LPe/f;->e:LLe/q;

    .line 10
    .line 11
    iget-object p0, p0, LPe/f;->f:Lle/h;

    .line 12
    .line 13
    check-cast p1, LLe/o;

    .line 14
    .line 15
    check-cast p2, LVe/l;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    new-instance v5, LPe/j;

    .line 21
    .line 22
    new-instance v6, LPe/D;

    .line 23
    .line 24
    invoke-direct {v6, v0, v1, v2, v3}, LPe/D;-><init>(LPe/a;LPe/h;LPe/g;LEe/f;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v5, p2, v6}, LPe/j;-><init>(LVe/l;LPe/D;)V

    .line 28
    .line 29
    .line 30
    iget-object p2, v0, Lke/f;->b:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p2, v4, LLe/q;->k:Ljava/lang/String;

    .line 33
    .line 34
    iget-object p2, p1, LLe/o;->h0:LLe/n;

    .line 35
    .line 36
    monitor-enter p2

    .line 37
    :try_start_0
    iget-object p1, p1, LLe/o;->h0:LLe/n;

    .line 38
    .line 39
    invoke-virtual {p1, v4, p0, v5}, LLe/n;->a(LLe/q;Lle/h;LPe/j;)V

    .line 40
    .line 41
    .line 42
    monitor-exit p2

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p0
.end method
