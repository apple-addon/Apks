.class public final LWc/A$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/A;->l(LWc/i;)LWc/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LWc/i<",
        "Lcc/P<",
        "+TT;>;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,112:1\n69#2,5:113\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,112:1\n69#2,5:113\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:LWc/i;


# direct methods
.method public constructor <init>(LWc/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWc/A$m;->a:LWc/i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LWc/j;Ljc/d;)Ljava/lang/Object;
    .locals 3
    .param p1    # LWc/j;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/j<",
            "-",
            "Lcc/P<",
            "+TT;>;>;",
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
    new-instance v0, Lzc/l0$f;

    .line 2
    .line 3
    invoke-direct {v0}, Lzc/l0$f;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LWc/A$m;->a:LWc/i;

    .line 7
    .line 8
    new-instance v2, LWc/A$n;

    .line 9
    .line 10
    invoke-direct {v2, p1, v0}, LWc/A$n;-><init>(LWc/j;Lzc/l0$f;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v1, v2, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-ne p1, p2, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 25
    .line 26
    return-object p1
.end method
