.class public final LR3/h$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LR3/K;

.field public final b:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LR3/K;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LR3/K;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/h$a;->a:LR3/K;

    .line 5
    .line 6
    invoke-static {p2}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LR3/h$a;->b:LUf/E;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/f;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LR3/h$a;->a:LR3/K;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LR3/K;->a(Landroidx/media3/exoplayer/f;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getBufferedPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, LR3/h$a;->a:LR3/K;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/K;->getBufferedPositionUs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getNextLoadPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, LR3/h$a;->a:LR3/K;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/K;->getNextLoadPositionUs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, LR3/h$a;->a:LR3/K;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/K;->isLoading()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final reevaluateBuffer(J)V
    .locals 0

    .line 1
    iget-object p0, p0, LR3/h$a;->a:LR3/K;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LR3/K;->reevaluateBuffer(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
