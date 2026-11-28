.class public final LCk/N;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "sh.calvin.reorderable.ReorderableLazyCollectionState"
    f = "ReorderableLazyCollection.kt"
    l = {
        0x34e,
        0x27b,
        0x283,
        0x28b
    }
    m = "moveItems"
.end annotation


# instance fields
.field public a:LCk/K;

.field public b:Ljava/lang/Object;

.field public c:LCk/l;

.field public d:LZj/a;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LCk/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LCk/K<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public g:I


# direct methods
.method public constructor <init>(LCk/K;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LCk/N;->f:LCk/K;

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
    iput-object p1, p0, LCk/N;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LCk/N;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LCk/N;->g:I

    .line 9
    .line 10
    iget-object p1, p0, LCk/N;->f:LCk/K;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, v0, p0}, LCk/K;->b(LCk/K;LCk/l;LCk/l;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
