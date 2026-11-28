.class public final Li1/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li1/Q;


# instance fields
.field public final a:Li1/u;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Lu1/c;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Li1/u;Lu1/c;)V
    .locals 1
    .param p1    # Li1/u;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lu1/c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "processor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "workTaskExecutor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Li1/S;->a:Li1/u;

    .line 15
    .line 16
    iput-object p2, p0, Li1/S;->b:Lu1/c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public synthetic a(Li1/A;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Li1/P;->c(Li1/Q;Li1/A;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public synthetic b(Li1/A;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Li1/P;->b(Li1/Q;Li1/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c(Li1/A;Landroidx/work/WorkerParameters$a;)V
    .locals 2
    .param p1    # Li1/A;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroidx/work/WorkerParameters$a;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    const-string v0, "workSpecId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls1/A;

    .line 7
    .line 8
    iget-object v1, p0, Li1/S;->a:Li1/u;

    .line 9
    .line 10
    invoke-direct {v0, v1, p1, p2}, Ls1/A;-><init>(Li1/u;Li1/A;Landroidx/work/WorkerParameters$a;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Li1/S;->b:Lu1/c;

    .line 14
    .line 15
    invoke-interface {p1, v0}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public d(Li1/A;I)V
    .locals 4
    .param p1    # Li1/A;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "workSpecId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Li1/S;->b:Lu1/c;

    .line 7
    .line 8
    new-instance v1, Ls1/C;

    .line 9
    .line 10
    iget-object v2, p0, Li1/S;->a:Li1/u;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v1, v2, p1, v3, p2}, Ls1/C;-><init>(Li1/u;Li1/A;ZI)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public synthetic e(Li1/A;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Li1/P;->a(Li1/Q;Li1/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final f()Li1/u;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/S;->a:Li1/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Lu1/c;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/S;->b:Lu1/c;

    .line 2
    .line 3
    return-object v0
.end method
