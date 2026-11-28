.class public final Lw0/m4;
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
        "Lw0/o4;",
        ">;",
        "Lw0/o4;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.material3.SheetState$animateTo$2"
    f = "SheetDefaults.kt"
    l = {
        0xf5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Lx0/i;

.field public synthetic c:Lx0/V;

.field public synthetic d:Lw0/o4;

.field public final synthetic e:Lw0/n4;

.field public final synthetic f:F

.field public final synthetic g:LI/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/E<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lw0/n4;FLI/E;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/n4;",
            "F",
            "LI/E<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw0/m4;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw0/m4;->e:Lw0/n4;

    .line 2
    .line 3
    iput p2, p0, Lw0/m4;->f:F

    .line 4
    .line 5
    iput-object p3, p0, Lw0/m4;->g:LI/E;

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
    .locals 3

    .line 1
    check-cast p1, Lx0/i;

    .line 2
    .line 3
    check-cast p2, Lx0/V;

    .line 4
    .line 5
    check-cast p3, Lw0/o4;

    .line 6
    .line 7
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 8
    .line 9
    new-instance v0, Lw0/m4;

    .line 10
    .line 11
    iget-object v1, p0, Lw0/m4;->e:Lw0/n4;

    .line 12
    .line 13
    iget v2, p0, Lw0/m4;->f:F

    .line 14
    .line 15
    iget-object p0, p0, Lw0/m4;->g:LI/E;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2, p0, p4}, Lw0/m4;-><init>(Lw0/n4;FLI/E;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, v0, Lw0/m4;->b:Lx0/i;

    .line 21
    .line 22
    iput-object p2, v0, Lw0/m4;->c:Lx0/V;

    .line 23
    .line 24
    iput-object p3, v0, Lw0/m4;->d:Lw0/o4;

    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Lw0/m4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lw0/m4;->a:I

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
    goto :goto_2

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
    iget-object p1, p0, Lw0/m4;->b:Lx0/i;

    .line 26
    .line 27
    iget-object v1, p0, Lw0/m4;->c:Lx0/V;

    .line 28
    .line 29
    iget-object v3, p0, Lw0/m4;->d:Lw0/o4;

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
    iget-object v3, p0, Lw0/m4;->e:Lw0/n4;

    .line 47
    .line 48
    iget-object v4, v3, Lw0/n4;->d:Lx0/v;

    .line 49
    .line 50
    iget-object v4, v4, Lx0/v;->j:Lz0/z0;

    .line 51
    .line 52
    invoke-virtual {v4}, Lz0/p1;->a()F

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_2

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    :goto_0
    move v4, v3

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iget-object v3, v3, Lw0/n4;->d:Lx0/v;

    .line 66
    .line 67
    iget-object v3, v3, Lx0/v;->j:Lz0/z0;

    .line 68
    .line 69
    invoke-virtual {v3}, Lz0/p1;->a()F

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    goto :goto_0

    .line 74
    :goto_1
    iput v4, v1, Lkotlin/jvm/internal/C;->a:F

    .line 75
    .line 76
    new-instance v8, Lw0/l4;

    .line 77
    .line 78
    invoke-direct {v8, p1, v1}, Lw0/l4;-><init>(Lx0/i;Lkotlin/jvm/internal/C;)V

    .line 79
    .line 80
    .line 81
    const/4 p1, 0x0

    .line 82
    iput-object p1, p0, Lw0/m4;->b:Lx0/i;

    .line 83
    .line 84
    iput-object p1, p0, Lw0/m4;->c:Lx0/V;

    .line 85
    .line 86
    iput v2, p0, Lw0/m4;->a:I

    .line 87
    .line 88
    iget v6, p0, Lw0/m4;->f:F

    .line 89
    .line 90
    iget-object v7, p0, Lw0/m4;->g:LI/E;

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
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0
.end method
