.class public final LUa/Y$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUa/Y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistArtworkProvider$1$1$1"
    f = "PlaylistEditBackground.kt"
    l = {
        0x2f2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lz0/t0;

.field public b:I

.field public final synthetic c:Li6/g;

.field public final synthetic d:I

.field public final synthetic e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Li6/g;ILoi/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li6/g;",
            "I",
            "Loi/a<",
            "LV0/y;",
            ">;",
            "Lz0/t0<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LUa/Y$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LUa/Y$a;->c:Li6/g;

    .line 2
    .line 3
    iput p2, p0, LUa/Y$a;->d:I

    .line 4
    .line 5
    iput-object p3, p0, LUa/Y$a;->e:Loi/a;

    .line 6
    .line 7
    iput-object p4, p0, LUa/Y$a;->f:Lz0/t0;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LUa/Y$a;

    .line 2
    .line 3
    iget-object v3, p0, LUa/Y$a;->e:Loi/a;

    .line 4
    .line 5
    iget-object v4, p0, LUa/Y$a;->f:Lz0/t0;

    .line 6
    .line 7
    iget-object v1, p0, LUa/Y$a;->c:Li6/g;

    .line 8
    .line 9
    iget v2, p0, LUa/Y$a;->d:I

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LUa/Y$a;-><init>(Li6/g;ILoi/a;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LUa/Y$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUa/Y$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUa/Y$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LUa/Y$a;->b:I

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
    iget-object v0, p0, LUa/Y$a;->a:Lz0/t0;

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    move-object v9, p0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LUa/Y$a;->e:Loi/a;

    .line 29
    .line 30
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, LV0/y;

    .line 35
    .line 36
    iget-wide v7, p1, LV0/y;->a:J

    .line 37
    .line 38
    iget-object p1, p0, LUa/Y$a;->f:Lz0/t0;

    .line 39
    .line 40
    iput-object p1, p0, LUa/Y$a;->a:Lz0/t0;

    .line 41
    .line 42
    iput v2, p0, LUa/Y$a;->b:I

    .line 43
    .line 44
    sget-object v1, LUa/X;->a:Lz0/T;

    .line 45
    .line 46
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 47
    .line 48
    iget-object v3, p0, LUa/Y$a;->c:Li6/g;

    .line 49
    .line 50
    iget v4, p0, LUa/Y$a;->d:I

    .line 51
    .line 52
    const/16 v6, 0x18

    .line 53
    .line 54
    move-object v9, p0

    .line 55
    invoke-static/range {v3 .. v9}, LUa/X;->d(Li6/g;ILandroid/graphics/Bitmap$Config;IJLgi/c;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-ne p0, v0, :cond_2

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    move-object v0, p1

    .line 63
    move-object p1, p0

    .line 64
    :goto_0
    check-cast p1, Landroid/graphics/Bitmap;

    .line 65
    .line 66
    sget-object p0, LUa/X;->a:Lz0/T;

    .line 67
    .line 68
    const-string p0, "bitmap"

    .line 69
    .line 70
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 74
    .line 75
    const/16 v1, 0x19

    .line 76
    .line 77
    invoke-static {p0, p1, v1}, Lcom/google/android/renderscript/Toolkit;->a(Lcom/google/android/renderscript/Toolkit;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    iget p1, v9, LUa/Y$a;->d:I

    .line 82
    .line 83
    invoke-static {p0, p1, p1}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method
