.class public final Lac/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljc/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lac/j;->h(Lyc/q;Ljc/d;)Ljc/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljc/d<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Continuation.kt\nkotlin/coroutines/ContinuationKt$Continuation$1\n+ 2 DeepRecursive.kt\nkotlin/DeepRecursiveScopeImpl\n*L\n1#1,161:1\n184#2,6:162\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Continuation.kt\nkotlin/coroutines/ContinuationKt$Continuation$1\n+ 2 DeepRecursive.kt\nkotlin/DeepRecursiveScopeImpl\n*L\n1#1,161:1\n184#2,6:162\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljc/g;

.field public final synthetic b:Lac/j;

.field public final synthetic c:Lyc/q;

.field public final synthetic d:Ljc/d;


# direct methods
.method public constructor <init>(Ljc/g;Lac/j;Lyc/q;Ljc/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lac/j$a;->a:Ljc/g;

    .line 2
    .line 3
    iput-object p2, p0, Lac/j$a;->b:Lac/j;

    .line 4
    .line 5
    iput-object p3, p0, Lac/j$a;->c:Lyc/q;

    .line 6
    .line 7
    iput-object p4, p0, Lac/j$a;->d:Ljc/d;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getContext()Ljc/g;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Lac/j$a;->a:Ljc/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public resumeWith(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lac/j$a;->b:Lac/j;

    .line 2
    .line 3
    iget-object v1, p0, Lac/j$a;->c:Lyc/q;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lac/j;->f(Lac/j;Lyc/q;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lac/j$a;->b:Lac/j;

    .line 9
    .line 10
    iget-object v1, p0, Lac/j$a;->d:Ljc/d;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lac/j;->e(Lac/j;Ljc/d;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lac/j$a;->b:Lac/j;

    .line 16
    .line 17
    invoke-static {v0, p1}, Lac/j;->g(Lac/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
