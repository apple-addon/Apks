.class public final LUa/B$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUa/B;->c(Lkotlin/Pair;LTa/m;Lz0/n;I)V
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
    c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1"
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

.field public final synthetic d:LI/c;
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
.method public constructor <init>(ZLI/c;LI/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LUa/B$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LUa/B$a;->b:Z

    .line 2
    .line 3
    iput-object p2, p0, LUa/B$a;->c:LI/c;

    .line 4
    .line 5
    iput-object p3, p0, LUa/B$a;->d:LI/c;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, LUa/B$a;

    .line 2
    .line 3
    iget-object v1, p0, LUa/B$a;->c:LI/c;

    .line 4
    .line 5
    iget-object v2, p0, LUa/B$a;->d:LI/c;

    .line 6
    .line 7
    iget-boolean p0, p0, LUa/B$a;->b:Z

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p2}, LUa/B$a;-><init>(ZLI/c;LI/c;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, LUa/B$a;->a:Ljava/lang/Object;

    .line 13
    .line 14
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
    invoke-virtual {p0, p1, p2}, LUa/B$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LUa/B$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LUa/B$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LUa/B$a;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    const/4 v1, 0x0

    .line 12
    iget-boolean v2, p0, LUa/B$a;->b:Z

    .line 13
    .line 14
    iget-object v3, p0, LUa/B$a;->d:LI/c;

    .line 15
    .line 16
    iget-object p0, p0, LUa/B$a;->c:LI/c;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    new-instance v2, LUa/B$a$a;

    .line 21
    .line 22
    invoke-direct {v2, p0, v1}, LUa/B$a$a;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v1, v1, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    new-instance p0, LUa/B$a$b;

    .line 29
    .line 30
    invoke-direct {p0, v3, v1}, LUa/B$a$b;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1, v1, v1, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v2, LUa/B$a$c;

    .line 38
    .line 39
    invoke-direct {v2, p0, v1}, LUa/B$a$c;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1, v1, v1, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 43
    .line 44
    .line 45
    new-instance p0, LUa/B$a$d;

    .line 46
    .line 47
    invoke-direct {p0, v3, v1}, LUa/B$a$d;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    invoke-static {p1, v1, v1, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 51
    .line 52
    .line 53
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0
.end method
