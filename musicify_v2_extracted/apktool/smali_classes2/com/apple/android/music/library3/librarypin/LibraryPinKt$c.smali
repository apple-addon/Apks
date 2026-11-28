.class public final Lcom/apple/android/music/library3/librarypin/LibraryPinKt$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->b(LCk/q;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Loi/a;ZLoi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$c;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$c;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/E;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v1, LCk/k0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$c;->a:Loi/a;

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    invoke-direct {v1, v0, v2}, LCk/k0;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    new-instance v3, LCk/l0;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$c;->b:Loi/a;

    .line 12
    .line 13
    const/4 v0, 0x5

    .line 14
    invoke-direct {v3, p0, v0}, LCk/l0;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    const/4 v5, 0x5

    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v0, p1

    .line 20
    move-object v4, p2

    .line 21
    invoke-static/range {v0 .. v5}, LO/n1;->e(Li1/E;LCk/k0;Lw0/K4$a;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 26
    .line 27
    if-ne p0, p1, :cond_0

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
