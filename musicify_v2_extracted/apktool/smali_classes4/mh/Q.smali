.class public final Lmh/Q;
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
    c = "dev.chrisbanes.haze.RenderScriptBlurEffect$updateSurface$2$2$1"
    f = "RenderScriptBlurEffect.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lmh/U;

.field public final synthetic b:F


# direct methods
.method public constructor <init>(Lmh/U;FLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmh/U;",
            "F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lmh/Q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lmh/Q;->a:Lmh/U;

    .line 2
    .line 3
    iput p2, p0, Lmh/Q;->b:F

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lmh/Q;

    .line 2
    .line 3
    iget-object v0, p0, Lmh/Q;->a:Lmh/U;

    .line 4
    .line 5
    iget p0, p0, Lmh/Q;->b:F

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lmh/Q;-><init>(Lmh/U;FLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lmh/Q;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmh/Q;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmh/Q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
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
    iget-object p1, p0, Lmh/Q;->a:Lmh/U;

    .line 7
    .line 8
    iget-boolean v0, p1, Lmh/U;->h:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget p0, p0, Lmh/Q;->b:F

    .line 14
    .line 15
    const/high16 v0, 0x41c80000    # 25.0f

    .line 16
    .line 17
    cmpl-float v1, p0, v0

    .line 18
    .line 19
    if-lez v1, :cond_1

    .line 20
    .line 21
    move p0, v0

    .line 22
    :cond_1
    iget-object v0, p1, Lmh/U;->c:Landroid/renderscript/ScriptIntrinsicBlur;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Landroid/renderscript/ScriptIntrinsicBlur;->setRadius(F)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p1, Lmh/U;->e:Landroid/renderscript/Allocation;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Landroid/renderscript/ScriptIntrinsicBlur;->forEach(Landroid/renderscript/Allocation;)V

    .line 30
    .line 31
    .line 32
    iget-boolean v0, p1, Lmh/U;->h:Z

    .line 33
    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    iget-object p1, p1, Lmh/U;->f:Landroid/graphics/Bitmap;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroid/renderscript/Allocation;->copyTo(Landroid/graphics/Bitmap;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0
.end method
