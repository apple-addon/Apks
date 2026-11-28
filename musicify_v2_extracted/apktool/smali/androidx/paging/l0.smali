.class public final Landroidx/paging/l0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.paging.SeparatorState"
    f = "Separators.kt"
    l = {
        0x234
    }
    m = "onStaticList"
.end annotation


# instance fields
.field public a:Landroidx/paging/i0;

.field public b:Landroidx/paging/C$d;

.field public c:Ljava/util/List;

.field public d:Ljava/lang/Object;

.field public e:I

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Landroidx/paging/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/i0<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public j:I


# direct methods
.method public constructor <init>(Landroidx/paging/i0;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/l0;->h:Landroidx/paging/i0;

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
    iput-object p1, p0, Landroidx/paging/l0;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Landroidx/paging/l0;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Landroidx/paging/l0;->j:I

    .line 9
    .line 10
    iget-object p1, p0, Landroidx/paging/l0;->h:Landroidx/paging/i0;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Landroidx/paging/i0;->c(Landroidx/paging/C$d;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
