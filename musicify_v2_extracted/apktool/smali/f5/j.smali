.class public final Lf5/j;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.room.coroutines.PooledConnectionImpl"
    f = "ConnectionPoolImpl.kt"
    l = {
        0x21f
    }
    m = "beginTransaction"
.end annotation


# instance fields
.field public a:Lf5/i;

.field public b:Landroidx/room/G$a;

.field public c:Lf5/e;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lf5/i;

.field public f:I


# direct methods
.method public constructor <init>(Lf5/i;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf5/j;->e:Lf5/i;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lf5/j;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lf5/j;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lf5/j;->f:I

    .line 9
    .line 10
    iget-object p1, p0, Lf5/j;->e:Lf5/i;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lf5/i;->e(Landroidx/room/G$a;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
