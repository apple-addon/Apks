.class public final LWc/A$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/A;->j(LWc/i;Lyc/q;)LWc/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LWc/i<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,112:1\n126#2,10:113\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,112:1\n126#2,10:113\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:LWc/i;

.field public final synthetic b:Lyc/q;


# direct methods
.method public constructor <init>(LWc/i;Lyc/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWc/A$k;->a:LWc/i;

    .line 2
    .line 3
    iput-object p2, p0, LWc/A$k;->b:Lyc/q;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LWc/j;Ljc/d;)Ljava/lang/Object;
    .locals 4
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
            "-TT;>;",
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
    new-instance v0, Lzc/l0$h;

    .line 2
    .line 3
    invoke-direct {v0}, Lzc/l0$h;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LXc/u;->a:LZc/V;

    .line 7
    .line 8
    iput-object v1, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v1, p0, LWc/A$k;->a:LWc/i;

    .line 11
    .line 12
    new-instance v2, LWc/A$l;

    .line 13
    .line 14
    iget-object v3, p0, LWc/A$k;->b:Lyc/q;

    .line 15
    .line 16
    invoke-direct {v2, v0, v3, p1}, LWc/A$l;-><init>(Lzc/l0$h;Lyc/q;LWc/j;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v1, v2, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-ne p1, p2, :cond_0

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 31
    .line 32
    return-object p1
.end method
