.class public final LRc/P$a;
.super Ljc/a;
.source "SourceFile"

# interfaces
.implements LRc/O;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LRc/P;->a(Lyc/p;)LRc/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n*L\n1#1,110:1\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n*L\n1#1,110:1\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic b:Lyc/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/p<",
            "Ljc/g;",
            "Ljava/lang/Throwable;",
            "Lac/T0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lyc/p;LRc/O$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/p<",
            "-",
            "Ljc/g;",
            "-",
            "Ljava/lang/Throwable;",
            "Lac/T0;",
            ">;",
            "LRc/O$b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LRc/P$a;->b:Lyc/p;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ljc/a;-><init>(Ljc/g$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A1(Ljc/g;Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LRc/P$a;->b:Lyc/p;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lyc/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
