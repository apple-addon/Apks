.class public final LCk/T;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "sh.calvin.reorderable.ReorderableLazyCollectionState"
    f = "ReorderableLazyCollection.kt"
    l = {
        0x17e
    }
    m = "onDragStart-d-4ec7I$reordable_debug"
.end annotation


# instance fields
.field public a:LCk/K;

.field public b:Ljava/lang/Object;

.field public c:LCk/l;

.field public d:LCk/l;

.field public e:J

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LCk/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LCk/K<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public h:I


# direct methods
.method public constructor <init>(LCk/K;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LCk/T;->g:LCk/K;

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
    .locals 3

    .line 1
    iput-object p1, p0, LCk/T;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LCk/T;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LCk/T;->h:I

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    iget-object p1, p0, LCk/T;->g:LCk/K;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p1, v2, v0, v1, p0}, LCk/K;->g(Ljava/lang/Object;JLgi/c;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
