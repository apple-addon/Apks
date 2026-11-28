.class public final LT4/d0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.paging.PagingDataPresenter"
    f = "PagingDataPresenter.kt"
    l = {
        0x1de
    }
    m = "presentNewList"
.end annotation


# instance fields
.field public a:Landroidx/paging/Y;

.field public b:Ljava/util/List;

.field public c:Landroidx/paging/y;

.field public d:Landroidx/paging/y;

.field public e:LT4/z;

.field public f:Landroidx/paging/S;

.field public g:I

.field public h:I

.field public j:Z

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:Landroidx/paging/Y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/Y<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public x:I


# direct methods
.method public constructor <init>(Landroidx/paging/Y;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT4/d0;->l:Landroidx/paging/Y;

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
    .locals 9

    .line 1
    iput-object p1, p0, LT4/d0;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LT4/d0;->x:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LT4/d0;->x:I

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    iget-object v0, p0, LT4/d0;->l:Landroidx/paging/Y;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    move-object v8, p0

    .line 20
    invoke-static/range {v0 .. v8}, Landroidx/paging/Y;->a(Landroidx/paging/Y;Ljava/util/List;IIZLandroidx/paging/y;Landroidx/paging/y;Landroidx/paging/F$b;Lgi/c;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
