.class public final LWc/y$s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/y;->k(LWc/i;Ljc/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LWc/j<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,141:1\n74#2,7:142\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,141:1\n74#2,7:142\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:Lzc/l0$h;


# direct methods
.method public constructor <init>(Lzc/l0$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWc/y$s;->a:Lzc/l0$h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 2
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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
    iget-object p2, p0, LWc/y$s;->a:Lzc/l0$h;

    .line 2
    .line 3
    iget-object v0, p2, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v1, LXc/u;->a:LZc/V;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iput-object p1, p2, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 10
    .line 11
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    iput-object v1, p2, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 15
    .line 16
    new-instance p1, LXc/a;

    .line 17
    .line 18
    invoke-direct {p1, p0}, LXc/a;-><init>(LWc/j;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method
