.class public final LT4/I;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.paging.PageFetcher"
    f = "PageFetcher.kt"
    l = {
        0xd2
    }
    m = "generateNewPagingSource"
.end annotation


# instance fields
.field public a:Landroidx/paging/F;

.field public b:Landroidx/paging/b0;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Landroidx/paging/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/F<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public e:I


# direct methods
.method public constructor <init>(Landroidx/paging/F;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT4/I;->d:Landroidx/paging/F;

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
    iput-object p1, p0, LT4/I;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LT4/I;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LT4/I;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LT4/I;->d:Landroidx/paging/F;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Landroidx/paging/F;->a(Landroidx/paging/F;Landroidx/paging/b0;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
