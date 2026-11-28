.class public final Landroidx/paging/D;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Lgi/c;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.PageEvent$Insert"
    f = "PageEvent.kt"
    l = {
        0x80
    }
    m = "map"
.end annotation


# instance fields
.field public H:I

.field public a:Loi/p;

.field public b:Landroidx/paging/C$b;

.field public c:LT4/D;

.field public d:Ljava/util/Collection;

.field public e:Ljava/util/Iterator;

.field public f:Landroidx/paging/n0;

.field public g:[I

.field public h:Ljava/util/Collection;

.field public j:Ljava/util/Iterator;

.field public k:Ljava/util/Collection;

.field public l:Ljava/util/Collection;

.field public synthetic x:Ljava/lang/Object;

.field public final synthetic y:Landroidx/paging/C$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/C$b<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/C$b;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/D;->y:Landroidx/paging/C$b;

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
    iput-object p1, p0, Landroidx/paging/D;->x:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Landroidx/paging/D;->H:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Landroidx/paging/D;->H:I

    .line 9
    .line 10
    iget-object p1, p0, Landroidx/paging/D;->y:Landroidx/paging/C$b;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Landroidx/paging/C$b;->a(LE7/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
