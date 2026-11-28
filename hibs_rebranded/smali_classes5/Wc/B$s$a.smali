.class public final LWc/B$s$a;
.super Lmc/o;
.source "SourceFile"

# interfaces
.implements Lyc/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/B$s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lmc/o;",
        "Lyc/q<",
        "LWc/j<",
        "-TR;>;[TT;",
        "Ljc/d<",
        "-",
        "Lac/T0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n*L\n1#1,332:1\n*E\n"
.end annotation

.annotation runtime Lmc/f;
    c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1$1"
    f = "Zip.kt"
    i = {}
    l = {
        0x111
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n*L\n1#1,332:1\n*E\n"
    }
.end annotation


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lyc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/q<",
            "LWc/j<",
            "-TR;>;[TT;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lyc/q;Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/q<",
            "-",
            "LWc/j<",
            "-TR;>;-[TT;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-",
            "LWc/B$s$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWc/B$s$a;->e:Lyc/q;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lmc/o;-><init>(ILjc/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LWc/j;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, Ljc/d;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, LWc/B$s$a;->p(LWc/j;[Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LWc/B$s$a;->b:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, Lac/f0;->n(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LWc/B$s$a;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LWc/j;

    .line 30
    .line 31
    iget-object v1, p0, LWc/B$s$a;->d:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, [Ljava/lang/Object;

    .line 34
    .line 35
    iget-object v3, p0, LWc/B$s$a;->e:Lyc/q;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    iput-object v4, p0, LWc/B$s$a;->c:Ljava/lang/Object;

    .line 39
    .line 40
    iput v2, p0, LWc/B$s$a;->b:I

    .line 41
    .line 42
    invoke-interface {v3, p1, v1, p0}, Lyc/q;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_2

    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_2
    :goto_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 50
    .line 51
    return-object p1
.end method

.method public final p(LWc/j;[Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 2
    .param p1    # LWc/j;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/j<",
            "-TR;>;[TT;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {}, Lzc/L;->w()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LWc/B$s$a;

    .line 5
    .line 6
    iget-object v1, p0, LWc/B$s$a;->e:Lyc/q;

    .line 7
    .line 8
    invoke-direct {v0, v1, p3}, LWc/B$s$a;-><init>(Lyc/q;Ljc/d;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, v0, LWc/B$s$a;->c:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object p2, v0, LWc/B$s$a;->d:Ljava/lang/Object;

    .line 14
    .line 15
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LWc/B$s$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final s(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object p1, p0, LWc/B$s$a;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LWc/j;

    .line 4
    .line 5
    iget-object v0, p0, LWc/B$s$a;->d:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, [Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v1, p0, LWc/B$s$a;->e:Lyc/q;

    .line 10
    .line 11
    invoke-interface {v1, p1, v0, p0}, Lyc/q;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 15
    .line 16
    return-object p1
.end method
