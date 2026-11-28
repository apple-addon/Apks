.class public final Lx0/k;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/r<",
        "Lx0/i;",
        "Lx0/V<",
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.material3.internal.AnchoredDraggableKt$animateTo$2"
    f = "AnchoredDraggable.kt"
    l = {
        0x2aa
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Lx0/i;

.field public synthetic c:Lx0/V;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lx0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/v<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:F


# direct methods
.method public constructor <init>(Lx0/v;FLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/v<",
            "Ljava/lang/Object;",
            ">;F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lx0/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lx0/k;->e:Lx0/v;

    .line 2
    .line 3
    iput p2, p0, Lx0/k;->f:F

    .line 4
    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lx0/i;

    .line 2
    .line 3
    check-cast p2, Lx0/V;

    .line 4
    .line 5
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance v0, Lx0/k;

    .line 8
    .line 9
    iget-object v1, p0, Lx0/k;->e:Lx0/v;

    .line 10
    .line 11
    iget p0, p0, Lx0/k;->f:F

    .line 12
    .line 13
    invoke-direct {v0, v1, p0, p4}, Lx0/k;-><init>(Lx0/v;FLkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v0, Lx0/k;->b:Lx0/i;

    .line 17
    .line 18
    iput-object p2, v0, Lx0/k;->c:Lx0/V;

    .line 19
    .line 20
    iput-object p3, v0, Lx0/k;->d:Ljava/lang/Object;

    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Lx0/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lx0/k;->a:I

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
    goto :goto_1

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
    iget-object p1, p0, Lx0/k;->b:Lx0/i;

    .line 26
    .line 27
    iget-object v1, p0, Lx0/k;->c:Lx0/V;

    .line 28
    .line 29
    iget-object v3, p0, Lx0/k;->d:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-interface {v1, v3}, Lx0/V;->c(Ljava/lang/Object;)F

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    new-instance v1, Lkotlin/jvm/internal/C;

    .line 42
    .line 43
    invoke-direct {v1}, Lkotlin/jvm/internal/C;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v3, p0, Lx0/k;->e:Lx0/v;

    .line 47
    .line 48
    iget-object v4, v3, Lx0/v;->j:Lz0/z0;

    .line 49
    .line 50
    invoke-virtual {v4}, Lz0/p1;->a()F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    const/4 v4, 0x0

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    iget-object v4, v3, Lx0/v;->j:Lz0/z0;

    .line 63
    .line 64
    invoke-virtual {v4}, Lz0/p1;->a()F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    :goto_0
    iput v4, v1, Lkotlin/jvm/internal/C;->a:F

    .line 69
    .line 70
    iget-object v3, v3, Lx0/v;->c:LI/A0;

    .line 71
    .line 72
    iget-object v3, v3, LI/A0;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v3, Lw0/n4;

    .line 75
    .line 76
    iget-object v7, v3, Lw0/n4;->c:LI/l;

    .line 77
    .line 78
    new-instance v8, Lx0/j;

    .line 79
    .line 80
    invoke-direct {v8, p1, v1}, Lx0/j;-><init>(Lx0/i;Lkotlin/jvm/internal/C;)V

    .line 81
    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    iput-object p1, p0, Lx0/k;->b:Lx0/i;

    .line 85
    .line 86
    iput-object p1, p0, Lx0/k;->c:Lx0/V;

    .line 87
    .line 88
    iput v2, p0, Lx0/k;->a:I

    .line 89
    .line 90
    iget v6, p0, Lx0/k;->f:F

    .line 91
    .line 92
    move-object v9, p0

    .line 93
    invoke-static/range {v4 .. v9}, LI/v0;->a(FFFLI/l;Loi/p;Lgi/i;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-ne p0, v0, :cond_3

    .line 98
    .line 99
    return-object v0

    .line 100
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0
.end method
