.class public final LUa/B$a$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUa/B$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$2"
    f = "MetalShaderBackground.kt"
    l = {
        0x97,
        0x98,
        0x99
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LUa/B$a$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LUa/B$a$b;->b:LI/c;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, LUa/B$a$b;

    .line 2
    .line 3
    iget-object p0, p0, LUa/B$a$b;->b:LI/c;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, LUa/B$a$b;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, LUa/B$a$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUa/B$a$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUa/B$a$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LUa/B$a$b;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LUa/B$a$b;->b:LI/c;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v5, :cond_2

    .line 13
    .line 14
    if-eq v1, v4, :cond_1

    .line 15
    .line 16
    if-ne v1, v3, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_3

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iput v5, p0, LUa/B$a$b;->a:I

    .line 42
    .line 43
    invoke-virtual {v2, p0}, LI/c;->f(Lgi/i;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-ne p1, v0, :cond_4

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_4
    :goto_0
    new-instance p1, Ljava/lang/Float;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-direct {p1, v1}, Ljava/lang/Float;-><init>(F)V

    .line 54
    .line 55
    .line 56
    iput v4, p0, LUa/B$a$b;->a:I

    .line 57
    .line 58
    invoke-virtual {v2, p1, p0}, LI/c;->e(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v0, :cond_5

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    :goto_1
    sget-object p1, LUa/d;->a:Ljava/util/ArrayList;

    .line 66
    .line 67
    const/4 p1, 0x6

    .line 68
    int-to-float v1, p1

    .line 69
    new-instance v5, Ljava/lang/Float;

    .line 70
    .line 71
    invoke-direct {v5, v1}, Ljava/lang/Float;-><init>(F)V

    .line 72
    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    const/4 v2, 0x0

    .line 76
    const/16 v4, 0xbb8

    .line 77
    .line 78
    invoke-static {v4, v1, v2, p1}, LI/m;->f(IILI/B;I)LI/R0;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    sget-object v1, LI/h0;->Reverse:LI/h0;

    .line 83
    .line 84
    const/4 v2, 0x4

    .line 85
    invoke-static {p1, v1, v2}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    iput v3, p0, LUa/B$a$b;->a:I

    .line 90
    .line 91
    const/4 v7, 0x0

    .line 92
    const/16 v9, 0xc

    .line 93
    .line 94
    iget-object v4, p0, LUa/B$a$b;->b:LI/c;

    .line 95
    .line 96
    move-object v8, p0

    .line 97
    invoke-static/range {v4 .. v9}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    if-ne p0, v0, :cond_6

    .line 102
    .line 103
    :goto_2
    return-object v0

    .line 104
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
