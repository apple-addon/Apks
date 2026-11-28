.class public final Landroidx/paging/E;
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
    c = "androidx.paging.PageEvent$StaticList"
    f = "PageEvent.kt"
    l = {
        0x30
    }
    m = "map"
.end annotation


# instance fields
.field public a:Landroidx/paging/C$d;

.field public b:Loi/p;

.field public c:Ljava/util/Collection;

.field public d:Ljava/util/Iterator;

.field public e:Ljava/util/Collection;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Landroidx/paging/C$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/C$d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public h:I


# direct methods
.method public constructor <init>(Landroidx/paging/C$d;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/E;->g:Landroidx/paging/C$d;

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
    iput-object p1, p0, Landroidx/paging/E;->f:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Landroidx/paging/E;->h:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Landroidx/paging/E;->h:I

    .line 9
    .line 10
    iget-object p1, p0, Landroidx/paging/E;->g:Landroidx/paging/C$d;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Landroidx/paging/C$d;->a(LE7/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
