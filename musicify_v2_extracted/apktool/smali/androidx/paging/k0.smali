.class public final Landroidx/paging/k0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.paging.SeparatorState"
    f = "Separators.kt"
    l = {
        0x133,
        0x172,
        0x17e,
        0x184,
        0x190,
        0x199,
        0x1af,
        0x1b8,
        0x1c5,
        0x1d0
    }
    m = "onInsert"
.end annotation


# instance fields
.field public H:I

.field public synthetic L:Ljava/lang/Object;

.field public final synthetic M:Landroidx/paging/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/i0<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public Q:I

.field public a:Landroidx/paging/i0;

.field public b:Landroidx/paging/C$b;

.field public c:Ljava/util/ArrayList;

.field public d:Ljava/util/ArrayList;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public j:Ljava/lang/Object;

.field public k:Ljava/util/ArrayList;

.field public l:Z

.field public x:I

.field public y:I


# direct methods
.method public constructor <init>(Landroidx/paging/i0;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/k0;->M:Landroidx/paging/i0;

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
    iput-object p1, p0, Landroidx/paging/k0;->L:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Landroidx/paging/k0;->Q:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Landroidx/paging/k0;->Q:I

    .line 9
    .line 10
    iget-object p1, p0, Landroidx/paging/k0;->M:Landroidx/paging/i0;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Landroidx/paging/i0;->b(Landroidx/paging/C$b;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
