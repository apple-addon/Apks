.class public final LWc/B$t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/B;->o([LWc/i;Lyc/p;)LWc/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LWc/i<",
        "TR;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,112:1\n262#2,2:113\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,112:1\n262#2,2:113\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:[LWc/i;

.field public final synthetic b:Lyc/p;


# direct methods
.method public constructor <init>([LWc/i;Lyc/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWc/B$t;->a:[LWc/i;

    .line 2
    .line 3
    iput-object p2, p0, LWc/B$t;->b:Lyc/p;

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
    .locals 5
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
            "-TR;>;",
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
    iget-object v0, p0, LWc/B$t;->a:[LWc/i;

    .line 2
    .line 3
    invoke-static {}, LWc/B;->a()Lyc/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {}, Lzc/L;->w()V

    .line 8
    .line 9
    .line 10
    new-instance v2, LWc/B$u;

    .line 11
    .line 12
    iget-object v3, p0, LWc/B$t;->b:Lyc/p;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct {v2, v3, v4}, LWc/B$u;-><init>(Lyc/p;Ljc/d;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0, v1, v2, p2}, LXc/m;->a(LWc/j;[LWc/i;Lyc/a;Lyc/q;Ljc/d;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-ne p1, p2, :cond_0

    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 30
    .line 31
    return-object p1
.end method

.method public d(LWc/j;Ljc/d;)Ljava/lang/Object;
    .locals 5
    .param p1    # LWc/j;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, LWc/B$t$a;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2}, LWc/B$t$a;-><init>(LWc/B$t;Ljc/d;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LWc/B$t;->a:[LWc/i;

    .line 15
    .line 16
    invoke-static {}, LWc/B;->a()Lyc/a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {}, Lzc/L;->w()V

    .line 21
    .line 22
    .line 23
    new-instance v2, LWc/B$u;

    .line 24
    .line 25
    iget-object v3, p0, LWc/B$t;->b:Lyc/p;

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-direct {v2, v3, v4}, LWc/B$u;-><init>(Lyc/p;Ljc/d;)V

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static {v3}, Lzc/I;->e(I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v0, v1, v2, p2}, LXc/m;->a(LWc/j;[LWc/i;Lyc/a;Lyc/q;Ljc/d;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    invoke-static {p1}, Lzc/I;->e(I)V

    .line 40
    .line 41
    .line 42
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 43
    .line 44
    return-object p1
.end method
