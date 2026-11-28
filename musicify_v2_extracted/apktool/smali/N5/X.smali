.class public final LN5/X;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LN5/p;

.field public final b:LV5/b;


# direct methods
.method public constructor <init>(LN5/p;LV5/b;)V
    .locals 1

    .line 1
    const-string v0, "processor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "workTaskExecutor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LN5/X;->a:LN5/p;

    .line 15
    .line 16
    iput-object p2, p0, LN5/X;->b:LV5/b;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(LN5/v;Landroidx/work/WorkerParameters$a;)V
    .locals 2

    .line 1
    const-string v0, "workSpecId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LN5/W;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, p2, v1}, LN5/W;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, LN5/X;->b:LV5/b;

    .line 13
    .line 14
    invoke-interface {p0, v0}, LV5/b;->c(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final b(LN5/v;I)V
    .locals 3

    .line 1
    const-string v0, "workSpecId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroidx/work/impl/utils/o;

    .line 7
    .line 8
    iget-object v1, p0, LN5/X;->a:LN5/p;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, v1, p1, v2, p2}, Landroidx/work/impl/utils/o;-><init>(LN5/p;LN5/v;ZI)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LN5/X;->b:LV5/b;

    .line 15
    .line 16
    invoke-interface {p0, v0}, LV5/b;->c(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
