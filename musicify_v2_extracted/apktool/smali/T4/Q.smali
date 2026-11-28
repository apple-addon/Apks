.class public final LT4/Q;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.paging.PageFetcherSnapshot"
    f = "PageFetcherSnapshot.kt"
    l = {
        0x286,
        0x11c,
        0x122,
        0x29b,
        0x2b0,
        0x146,
        0x2c5,
        0x2da,
        0x162
    }
    m = "doInitialLoad"
.end annotation


# instance fields
.field public a:Landroidx/paging/H;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:LZj/c;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Landroidx/paging/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/H<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public g:I


# direct methods
.method public constructor <init>(Landroidx/paging/H;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT4/Q;->f:Landroidx/paging/H;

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
    iput-object p1, p0, LT4/Q;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LT4/Q;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LT4/Q;->g:I

    .line 9
    .line 10
    iget-object p1, p0, LT4/Q;->f:Landroidx/paging/H;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Landroidx/paging/H;->f(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
