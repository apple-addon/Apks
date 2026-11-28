.class public final synthetic LMe/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/e;


# instance fields
.field public final synthetic a:LMe/n;

.field public final synthetic b:LVe/l;


# direct methods
.method public synthetic constructor <init>(LMe/n;LVe/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMe/g;->a:LMe/n;

    .line 5
    .line 6
    iput-object p2, p0, LMe/g;->b:LVe/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(LVe/k;)V
    .locals 1

    .line 1
    iget-object p1, p0, LMe/g;->a:LMe/n;

    .line 2
    .line 3
    iget-object p0, p0, LMe/g;->b:LVe/l;

    .line 4
    .line 5
    iget-object v0, p1, LMe/n;->f:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object p1, p1, LMe/n;->e:Ljava/util/HashSet;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw p0
.end method
