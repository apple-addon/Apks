.class public final Li6/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Li6/m;


# instance fields
.field public final a:Landroidx/lifecycle/u;

.field public final b:LNj/r0;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u;LNj/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li6/a;->a:Landroidx/lifecycle/u;

    .line 5
    .line 6
    iput-object p2, p0, Li6/a;->b:LNj/r0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onDestroy(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iget-object p0, p0, Li6/a;->b:LNj/r0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-interface {p0, p1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final start()V
    .locals 1

    .line 1
    iget-object v0, p0, Li6/a;->a:Landroidx/lifecycle/u;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final u()V
    .locals 1

    .line 1
    iget-object v0, p0, Li6/a;->a:Landroidx/lifecycle/u;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
