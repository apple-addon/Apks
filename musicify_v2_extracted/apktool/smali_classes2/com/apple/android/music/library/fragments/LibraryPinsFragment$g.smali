.class public final Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x1(Ljava/util/List;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/r<",
        "LNj/G;",
        "LV/n;",
        "LV/n;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.library.fragments.LibraryPinsFragment$LibraryPinItemsContent$reorderableLazyGridState$1$1"
    f = "LibraryPinsFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:LV/n;

.field public synthetic b:LV/n;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;->c:Lz0/t0;

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, LV/n;

    .line 4
    .line 5
    check-cast p3, LV/n;

    .line 6
    .line 7
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    new-instance p1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;->c:Lz0/t0;

    .line 12
    .line 13
    invoke-direct {p1, p0, p4}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;-><init>(Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;->a:LV/n;

    .line 17
    .line 18
    iput-object p3, p1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;->b:LV/n;

    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;->a:LV/n;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;->b:LV/n;

    .line 9
    .line 10
    sget v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;->c:Lz0/t0;

    .line 13
    .line 14
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/util/List;

    .line 19
    .line 20
    check-cast v1, Ljava/util/Collection;

    .line 21
    .line 22
    invoke-static {v1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {p1}, LV/n;->getIndex()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-interface {v0}, LV/n;->getIndex()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {v1, p1, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->s(Ljava/util/ArrayList;II)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
