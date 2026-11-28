.class public final LUa/B$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUa/B;->d(Lkotlin/Pair;LTa/q;Lz0/n;I)V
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
    c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1"
    f = "MetalShaderBackground.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Z

.field public final synthetic c:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LTa/q;

.field public final synthetic e:LI/c;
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
.method public constructor <init>(ZLI/c;LTa/q;LI/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "LTa/q;",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LUa/B$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LUa/B$b;->b:Z

    .line 2
    .line 3
    iput-object p2, p0, LUa/B$b;->c:LI/c;

    .line 4
    .line 5
    iput-object p3, p0, LUa/B$b;->d:LTa/q;

    .line 6
    .line 7
    iput-object p4, p0, LUa/B$b;->e:LI/c;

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
    new-instance v0, LUa/B$b;

    .line 2
    .line 3
    iget-object v3, p0, LUa/B$b;->d:LTa/q;

    .line 4
    .line 5
    iget-object v4, p0, LUa/B$b;->e:LI/c;

    .line 6
    .line 7
    iget-boolean v1, p0, LUa/B$b;->b:Z

    .line 8
    .line 9
    iget-object v2, p0, LUa/B$b;->c:LI/c;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LUa/B$b;-><init>(ZLI/c;LTa/q;LI/c;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, LUa/B$b;->a:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LUa/B$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUa/B$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUa/B$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LUa/B$b;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    const/4 v1, 0x0

    .line 12
    iget-boolean v2, p0, LUa/B$b;->b:Z

    .line 13
    .line 14
    iget-object v3, p0, LUa/B$b;->e:LI/c;

    .line 15
    .line 16
    iget-object v4, p0, LUa/B$b;->d:LTa/q;

    .line 17
    .line 18
    iget-object p0, p0, LUa/B$b;->c:LI/c;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    new-instance v2, LUa/B$b$a;

    .line 23
    .line 24
    invoke-direct {v2, p0, v4, v1}, LUa/B$b$a;-><init>(LI/c;LTa/q;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1, v1, v1, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    new-instance p0, LUa/B$b$b;

    .line 31
    .line 32
    invoke-direct {p0, v3, v1}, LUa/B$b$b;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v1, v1, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance v2, LUa/B$b$c;

    .line 40
    .line 41
    invoke-direct {v2, p0, v4, v1}, LUa/B$b$c;-><init>(LI/c;LTa/q;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1, v1, v1, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    new-instance p0, LUa/B$b$d;

    .line 48
    .line 49
    invoke-direct {p0, v3, v1}, LUa/B$b$d;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1, v1, v1, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 53
    .line 54
    .line 55
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
