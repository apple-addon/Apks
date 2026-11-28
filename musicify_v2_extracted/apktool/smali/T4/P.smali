.class public final LT4/P;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.paging.PageFetcherSnapshot"
    f = "PageFetcherSnapshot.kt"
    l = {
        0x286
    }
    m = "currentPagingState"
.end annotation


# instance fields
.field public a:Landroidx/paging/H;

.field public b:Landroidx/paging/N$a;

.field public c:LZj/c;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Landroidx/paging/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/H<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public f:I


# direct methods
.method public constructor <init>(Landroidx/paging/H;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT4/P;->e:Landroidx/paging/H;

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
    iput-object p1, p0, LT4/P;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LT4/P;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LT4/P;->f:I

    .line 9
    .line 10
    iget-object p1, p0, LT4/P;->e:Landroidx/paging/H;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Landroidx/paging/H;->e(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
