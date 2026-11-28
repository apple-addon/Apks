.class public final LWc/A$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/A;->b(LWc/i;)LWc/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LWc/i<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,112:1\n51#2,5:113\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,112:1\n51#2,5:113\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:LWc/i;


# direct methods
.method public constructor <init>(LWc/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWc/A$b;->a:LWc/i;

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
    .locals 2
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
    iget-object v0, p0, LWc/A$b;->a:LWc/i;

    .line 2
    .line 3
    invoke-static {}, Lzc/L;->w()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LWc/A$b$b;

    .line 7
    .line 8
    invoke-direct {v1, p1}, LWc/A$b$b;-><init>(LWc/j;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-ne p1, p2, :cond_0

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 23
    .line 24
    return-object p1
.end method

.method public d(LWc/j;Ljc/d;)Ljava/lang/Object;
    .locals 2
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
    new-instance v0, LWc/A$b$a;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2}, LWc/A$b$a;-><init>(LWc/A$b;Ljc/d;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-static {v0}, Lzc/I;->e(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LWc/A$b;->a:LWc/i;

    .line 15
    .line 16
    invoke-static {}, Lzc/L;->w()V

    .line 17
    .line 18
    .line 19
    new-instance v1, LWc/A$b$b;

    .line 20
    .line 21
    invoke-direct {v1, p1}, LWc/A$b$b;-><init>(LWc/j;)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-static {p1}, Lzc/I;->e(I)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0, v1, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    invoke-static {p1}, Lzc/I;->e(I)V

    .line 33
    .line 34
    .line 35
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 36
    .line 37
    return-object p1
.end method
