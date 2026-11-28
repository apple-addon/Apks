.class public final Lcom/apple/android/music/common/coil/d;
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
        "Li6/h;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.coil.ImageDownloader$downloadImage$result$1"
    f = "ImageDownloader.kt"
    l = {
        0x34
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Lcom/apple/android/music/common/coil/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;IILcom/apple/android/music/common/coil/a;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/coil/d;->b:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/coil/d;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/common/coil/d;->d:I

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/common/coil/d;->e:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/common/coil/d;->f:Lcom/apple/android/music/common/coil/a;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/common/coil/d;

    .line 2
    .line 3
    iget v3, p0, Lcom/apple/android/music/common/coil/d;->d:I

    .line 4
    .line 5
    iget v4, p0, Lcom/apple/android/music/common/coil/d;->e:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/common/coil/d;->b:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/common/coil/d;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/common/coil/d;->f:Lcom/apple/android/music/common/coil/a;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/coil/d;-><init>(Landroid/content/Context;Ljava/lang/String;IILcom/apple/android/music/common/coil/a;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/coil/d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/coil/d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/coil/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/coil/d;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Li6/g$a;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/coil/d;->b:Landroid/content/Context;

    .line 28
    .line 29
    invoke-direct {p1, v1}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/common/coil/d;->c:Ljava/lang/String;

    .line 33
    .line 34
    iput-object v1, p1, Li6/g$a;->c:Ljava/lang/Object;

    .line 35
    .line 36
    iget v1, p0, Lcom/apple/android/music/common/coil/d;->d:I

    .line 37
    .line 38
    iget v3, p0, Lcom/apple/android/music/common/coil/d;->e:I

    .line 39
    .line 40
    invoke-virtual {p1, v1, v3}, Li6/g$a;->e(II)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {p1, v1}, Li6/g$a;->b(Z)V

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    iput-object v3, p1, Li6/g$a;->r:Landroid/graphics/drawable/ColorDrawable;

    .line 49
    .line 50
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    iput-object v1, p1, Li6/g$a;->q:Ljava/lang/Integer;

    .line 55
    .line 56
    const-string v1, "coil_crop_code"

    .line 57
    .line 58
    invoke-static {p1, v1, v3}, Li6/g$a;->d(Li6/g$a;Ljava/lang/String;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lcom/apple/android/music/common/coil/d;->f:Lcom/apple/android/music/common/coil/a;

    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/apple/android/music/common/coil/a;->a()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v3, "coil_file_format"

    .line 68
    .line 69
    invoke-static {p1, v3, v1}, Li6/g$a;->d(Li6/g$a;Ljava/lang/String;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Li6/g$a;->a()Li6/g;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {}, Lcom/apple/android/music/common/coil/f;->a()LX5/g;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput v2, p0, Lcom/apple/android/music/common/coil/d;->a:I

    .line 81
    .line 82
    invoke-interface {v1, p1, p0}, LX5/g;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-ne p0, v0, :cond_2

    .line 87
    .line 88
    return-object v0

    .line 89
    :cond_2
    return-object p0
.end method
