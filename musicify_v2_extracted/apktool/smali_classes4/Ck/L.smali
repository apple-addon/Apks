.class public final LCk/L;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "sh.calvin.reorderable.ReorderableLazyCollectionState"
    f = "ReorderableLazyCollection.kt"
    l = {
        0x1fc,
        0x240
    }
    m = "moveDraggingItemToEnd"
.end annotation


# instance fields
.field public a:LCk/K;

.field public b:LCk/u0$a;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LCk/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LCk/K<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public e:I


# direct methods
.method public constructor <init>(LCk/K;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LCk/L;->d:LCk/K;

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
    iput-object p1, p0, LCk/L;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LCk/L;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LCk/L;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LCk/L;->d:LCk/K;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, LCk/K;->a(LCk/K;LCk/u0$a;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
