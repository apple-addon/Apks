.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment;->w1(Lz0/n;I)V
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
    c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$reorderableLazyGridStateForPinItems$1$1"
    f = "LibraryComposeContentFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:LV/n;

.field public synthetic b:LV/n;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/r0;

.field public final synthetic e:Lcom/apple/android/music/library3/LibraryComposeContentFragment;


# direct methods
.method public constructor <init>(Lz0/t0;Lz0/r0;Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->c:Lz0/t0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->d:Lz0/r0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->e:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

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
    check-cast p2, LV/n;

    .line 4
    .line 5
    check-cast p3, LV/n;

    .line 6
    .line 7
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    new-instance p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->c:Lz0/t0;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->d:Lz0/r0;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->e:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 16
    .line 17
    invoke-direct {p1, v0, v1, p0, p4}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;-><init>(Lz0/t0;Lz0/r0;Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->a:LV/n;

    .line 21
    .line 22
    iput-object p3, p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->b:LV/n;

    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->a:LV/n;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->b:LV/n;

    .line 9
    .line 10
    sget v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->c:Lz0/t0;

    .line 13
    .line 14
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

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
    iget-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->d:Lz0/r0;

    .line 31
    .line 32
    invoke-interface {v2}, Lz0/r0;->p()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    sub-int/2addr p1, v3

    .line 37
    invoke-interface {v0}, LV/n;->getIndex()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-interface {v2}, Lz0/r0;->p()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    sub-int/2addr v0, v2

    .line 46
    invoke-static {v1, p1, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->s(Ljava/util/ArrayList;II)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;->e:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyPinItemsChanged(Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0
.end method
