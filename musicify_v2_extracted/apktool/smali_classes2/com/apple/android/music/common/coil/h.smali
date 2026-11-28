.class public final Lcom/apple/android/music/common/coil/h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpArtworkFromML$2$1"
    f = "ImageUtil.kt"
    l = {
        0x44
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lz0/t0;

.field public b:I

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Landroid/content/Context;

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/apple/android/music/common/coil/h;->c:Lz0/t0;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/coil/h;->d:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/common/coil/h;->e:Lz0/t0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/common/coil/h;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/coil/h;->e:Lz0/t0;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/common/coil/h;->c:Lz0/t0;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/coil/h;->d:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {p1, p0, p2, v1, v0}, Lcom/apple/android/music/common/coil/h;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;Lz0/t0;Lz0/t0;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/coil/h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/coil/h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/coil/h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/coil/h;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/coil/h;->a:Lz0/t0;

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/common/coil/h;->e:Lz0/t0;

    .line 28
    .line 29
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/util/List;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/common/coil/h;->c:Lz0/t0;

    .line 36
    .line 37
    iput-object v1, p0, Lcom/apple/android/music/common/coil/h;->a:Lz0/t0;

    .line 38
    .line 39
    iput v2, p0, Lcom/apple/android/music/common/coil/h;->b:I

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/common/coil/h;->d:Landroid/content/Context;

    .line 42
    .line 43
    const/16 v3, 0x1f4

    .line 44
    .line 45
    invoke-static {v2, v3, v3, p1, p0}, Lcom/apple/android/music/common/coil/ImageUtilKt;->a(Landroid/content/Context;IILjava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    move-object p0, v1

    .line 53
    :goto_0
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method
