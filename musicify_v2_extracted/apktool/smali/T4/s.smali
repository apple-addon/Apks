.class public final LT4/s;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "androidx.paging.FlattenedPageController"
    f = "CachedPageEventFlow.kt"
    l = {
        0x11f
    }
    m = "getStateAsEvents"
.end annotation


# instance fields
.field public a:Landroidx/paging/k;

.field public b:LZj/c;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Landroidx/paging/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public e:I


# direct methods
.method public constructor <init>(Landroidx/paging/k;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT4/s;->d:Landroidx/paging/k;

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
    iput-object p1, p0, LT4/s;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LT4/s;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LT4/s;->e:I

    .line 9
    .line 10
    iget-object p1, p0, LT4/s;->d:Landroidx/paging/k;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Landroidx/paging/k;->a(Lgi/c;)Ljava/io/Serializable;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
