.class public final Lqk/n;
.super Lmk/a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Lqk/f;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lqk/f;ILqk/b;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lqk/n;->e:Lqk/f;

    .line 2
    .line 3
    iput p3, p0, Lqk/n;->f:I

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    invoke-direct {p0, p1, p2}, Lmk/a;-><init>(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object v0, p0, Lqk/n;->e:Lqk/f;

    .line 2
    .line 3
    iget-object v0, v0, Lqk/f;->l:Lqk/u;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lqk/n;->e:Lqk/f;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, Lqk/n;->e:Lqk/f;

    .line 12
    .line 13
    iget-object v1, v1, Lqk/f;->a0:Ljava/util/LinkedHashSet;

    .line 14
    .line 15
    iget p0, p0, Lqk/n;->f:I

    .line 16
    .line 17
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {v1, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    monitor-exit v0

    .line 27
    const-wide/16 v0, -0x1

    .line 28
    .line 29
    return-wide v0

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    monitor-exit v0

    .line 32
    throw p0
.end method
