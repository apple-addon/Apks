.class public final Lw7/B;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/r<",
        "LNj/G;",
        "LU/l;",
        "LU/l;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$MainSheetView$reorderableLazyListState$1$1"
    f = "PlaylistEditMainSheetView.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:LU/l;

.field public synthetic b:LU/l;

.field public final synthetic c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Ld1/a;

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/p;Ld1/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Ld1/a;",
            "Lz0/t0<",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw7/B;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw7/B;->c:Loi/p;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/B;->d:Ld1/a;

    .line 4
    .line 5
    iput-object p3, p0, Lw7/B;->e:Lz0/t0;

    .line 6
    .line 7
    const/4 p1, 0x4

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, LU/l;

    .line 4
    .line 5
    check-cast p3, LU/l;

    .line 6
    .line 7
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    new-instance p1, Lw7/B;

    .line 10
    .line 11
    iget-object v0, p0, Lw7/B;->c:Loi/p;

    .line 12
    .line 13
    iget-object v1, p0, Lw7/B;->d:Ld1/a;

    .line 14
    .line 15
    iget-object p0, p0, Lw7/B;->e:Lz0/t0;

    .line 16
    .line 17
    invoke-direct {p1, v0, v1, p0, p4}, Lw7/B;-><init>(Loi/p;Ld1/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p1, Lw7/B;->a:LU/l;

    .line 21
    .line 22
    iput-object p3, p1, Lw7/B;->b:LU/l;

    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Lw7/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lw7/B;->a:LU/l;

    .line 7
    .line 8
    iget-object v0, p0, Lw7/B;->b:LU/l;

    .line 9
    .line 10
    invoke-interface {p1}, LU/l;->getIndex()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    add-int/lit8 p1, p1, -0x1

    .line 15
    .line 16
    invoke-interface {v0}, LU/l;->getIndex()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    add-int/lit8 v0, v0, -0x1

    .line 21
    .line 22
    iget-object v1, p0, Lw7/B;->e:Lz0/t0;

    .line 23
    .line 24
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Ljava/util/List;

    .line 29
    .line 30
    check-cast v2, Ljava/util/Collection;

    .line 31
    .line 32
    invoke-static {v2}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v0, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v1, v2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    new-instance v1, Ljava/lang/Integer;

    .line 47
    .line 48
    invoke-direct {v1, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lw7/B;->c:Loi/p;

    .line 57
    .line 58
    invoke-interface {v0, v1, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, Lw7/B;->d:Ld1/a;

    .line 62
    .line 63
    const/16 p1, 0x1b

    .line 64
    .line 65
    invoke-interface {p0, p1}, Ld1/a;->a(I)V

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0
.end method
