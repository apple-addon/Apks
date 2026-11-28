.class public final LWc/A$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/A;->c(LWc/i;LJc/d;)LWc/i;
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

.field public final synthetic b:LJc/d;


# direct methods
.method public constructor <init>(LWc/i;LJc/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWc/A$c;->a:LWc/i;

    .line 2
    .line 3
    iput-object p2, p0, LWc/A$c;->b:LJc/d;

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
    .locals 3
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
    iget-object v0, p0, LWc/A$c;->a:LWc/i;

    .line 2
    .line 3
    new-instance v1, LWc/A$c$a;

    .line 4
    .line 5
    iget-object v2, p0, LWc/A$c;->b:LJc/d;

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, LWc/A$c$a;-><init>(LWc/j;LJc/d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-ne p1, p2, :cond_0

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 22
    .line 23
    return-object p1
.end method
