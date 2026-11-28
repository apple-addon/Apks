.class public final Ll0/i;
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
        "*>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3"
    f = "AndroidTextInputSession.android.kt"
    l = {
        0x7f
    }
    m = "invokeSuspend"
    v = 0x1
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Ll0/m1;

.field public final synthetic e:Ll0/l1;

.field public final synthetic f:Ll0/p;

.field public final synthetic g:Lp1/U0;

.field public final synthetic h:LE1/q;

.field public final synthetic j:LM/a;

.field public final synthetic k:Ll0/b1$e$a$a;

.field public final synthetic l:LBa/i;

.field public final synthetic x:Lp1/p1;

.field public final synthetic y:LS/g0;


# direct methods
.method public constructor <init>(LQj/i0;Ll0/m1;Ll0/l1;Ll0/p;Lp1/U0;LE1/q;LM/a;Ll0/b1$e$a$a;LBa/i;Lp1/p1;LS/g0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll0/i;->c:LQj/i0;

    .line 2
    .line 3
    iput-object p2, p0, Ll0/i;->d:Ll0/m1;

    .line 4
    .line 5
    iput-object p3, p0, Ll0/i;->e:Ll0/l1;

    .line 6
    .line 7
    iput-object p4, p0, Ll0/i;->f:Ll0/p;

    .line 8
    .line 9
    iput-object p5, p0, Ll0/i;->g:Lp1/U0;

    .line 10
    .line 11
    iput-object p6, p0, Ll0/i;->h:LE1/q;

    .line 12
    .line 13
    iput-object p7, p0, Ll0/i;->j:LM/a;

    .line 14
    .line 15
    iput-object p8, p0, Ll0/i;->k:Ll0/b1$e$a$a;

    .line 16
    .line 17
    iput-object p9, p0, Ll0/i;->l:LBa/i;

    .line 18
    .line 19
    iput-object p10, p0, Ll0/i;->x:Lp1/p1;

    .line 20
    .line 21
    iput-object p11, p0, Ll0/i;->y:LS/g0;

    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    invoke-direct {p0, p1, p12}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 13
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
    new-instance v0, Ll0/i;

    .line 2
    .line 3
    iget-object v8, p0, Ll0/i;->k:Ll0/b1$e$a$a;

    .line 4
    .line 5
    iget-object v9, p0, Ll0/i;->l:LBa/i;

    .line 6
    .line 7
    iget-object v1, p0, Ll0/i;->c:LQj/i0;

    .line 8
    .line 9
    iget-object v2, p0, Ll0/i;->d:Ll0/m1;

    .line 10
    .line 11
    iget-object v3, p0, Ll0/i;->e:Ll0/l1;

    .line 12
    .line 13
    iget-object v4, p0, Ll0/i;->f:Ll0/p;

    .line 14
    .line 15
    iget-object v5, p0, Ll0/i;->g:Lp1/U0;

    .line 16
    .line 17
    iget-object v6, p0, Ll0/i;->h:LE1/q;

    .line 18
    .line 19
    iget-object v7, p0, Ll0/i;->j:LM/a;

    .line 20
    .line 21
    iget-object v10, p0, Ll0/i;->x:Lp1/p1;

    .line 22
    .line 23
    iget-object v11, p0, Ll0/i;->y:LS/g0;

    .line 24
    .line 25
    move-object v12, p2

    .line 26
    invoke-direct/range {v0 .. v12}, Ll0/i;-><init>(LQj/i0;Ll0/m1;Ll0/l1;Ll0/p;Lp1/U0;LE1/q;LM/a;Ll0/b1$e$a$a;LBa/i;Lp1/p1;LS/g0;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, v0, Ll0/i;->b:Ljava/lang/Object;

    .line 30
    .line 31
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
    invoke-virtual {p0, p1, p2}, Ll0/i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ll0/i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ll0/i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Ll0/i;->a:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    if-eq v2, v3, :cond_0

    .line 11
    .line 12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0

    .line 20
    :cond_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, v0, Ll0/i;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v2, LNj/G;

    .line 30
    .line 31
    sget-object v4, LNj/I;->UNDISPATCHED:LNj/I;

    .line 32
    .line 33
    new-instance v5, Ll0/i$a;

    .line 34
    .line 35
    iget-object v6, v0, Ll0/i;->d:Ll0/m1;

    .line 36
    .line 37
    iget-object v7, v0, Ll0/i;->f:Ll0/p;

    .line 38
    .line 39
    const/4 v8, 0x0

    .line 40
    invoke-direct {v5, v6, v7, v8}, Ll0/i$a;-><init>(Ll0/m1;Ll0/p;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v8, v4, v5, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    iget-object v4, v0, Ll0/i;->c:LQj/i0;

    .line 47
    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    new-instance v5, Ll0/i$b;

    .line 51
    .line 52
    invoke-direct {v5, v4, v7, v8}, Ll0/i$b;-><init>(LQj/i0;Ll0/p;Lkotlin/coroutines/Continuation;)V

    .line 53
    .line 54
    .line 55
    const/4 v4, 0x3

    .line 56
    invoke-static {v2, v8, v8, v5, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 57
    .line 58
    .line 59
    :cond_2
    new-instance v15, Ll0/B;

    .line 60
    .line 61
    iget-object v4, v0, Ll0/i;->e:Ll0/l1;

    .line 62
    .line 63
    invoke-direct {v15, v6, v4, v7, v2}, Ll0/B;-><init>(Ll0/m1;Ll0/l1;Ll0/p;LNj/G;)V

    .line 64
    .line 65
    .line 66
    new-instance v9, Ll0/g;

    .line 67
    .line 68
    iget-object v2, v0, Ll0/i;->x:Lp1/p1;

    .line 69
    .line 70
    iget-object v4, v0, Ll0/i;->y:LS/g0;

    .line 71
    .line 72
    iget-object v10, v0, Ll0/i;->d:Ll0/m1;

    .line 73
    .line 74
    iget-object v11, v0, Ll0/i;->h:LE1/q;

    .line 75
    .line 76
    iget-object v12, v0, Ll0/i;->j:LM/a;

    .line 77
    .line 78
    iget-object v13, v0, Ll0/i;->f:Ll0/p;

    .line 79
    .line 80
    iget-object v14, v0, Ll0/i;->k:Ll0/b1$e$a$a;

    .line 81
    .line 82
    iget-object v5, v0, Ll0/i;->e:Ll0/l1;

    .line 83
    .line 84
    iget-object v6, v0, Ll0/i;->l:LBa/i;

    .line 85
    .line 86
    move-object/from16 v18, v2

    .line 87
    .line 88
    move-object/from16 v19, v4

    .line 89
    .line 90
    move-object/from16 v16, v5

    .line 91
    .line 92
    move-object/from16 v17, v6

    .line 93
    .line 94
    invoke-direct/range {v9 .. v19}, Ll0/g;-><init>(Ll0/m1;LE1/q;LM/a;Ll0/p;Ll0/b1$e$a$a;Ll0/B;Ll0/l1;LBa/i;Lp1/p1;LS/g0;)V

    .line 95
    .line 96
    .line 97
    iput v3, v0, Ll0/i;->a:I

    .line 98
    .line 99
    iget-object v2, v0, Ll0/i;->g:Lp1/U0;

    .line 100
    .line 101
    invoke-interface {v2, v9, v0}, Lp1/U0;->a(Lp1/P0;Lgi/c;)Lfi/a;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    if-ne v0, v1, :cond_3

    .line 106
    .line 107
    return-object v1

    .line 108
    :cond_3
    :goto_0
    new-instance v0, Lai/h;

    .line 109
    .line 110
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 111
    .line 112
    .line 113
    throw v0
.end method
