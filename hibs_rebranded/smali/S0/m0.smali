.class public final LS0/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY0/f$c;


# instance fields
.field public final a:LY0/f$c;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/util/concurrent/Executor;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:LS0/B0$g;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LY0/f$c;Ljava/util/concurrent/Executor;LS0/B0$g;)V
    .locals 1
    .param p1    # LY0/f$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # LS0/B0$g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "queryCallbackExecutor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "queryCallback"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LS0/m0;->a:LY0/f$c;

    .line 20
    .line 21
    iput-object p2, p0, LS0/m0;->b:Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    iput-object p3, p0, LS0/m0;->c:LS0/B0$g;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public a(LY0/f$b;)LY0/f;
    .locals 3
    .param p1    # LY0/f$b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LS0/l0;

    .line 7
    .line 8
    iget-object v1, p0, LS0/m0;->a:LY0/f$c;

    .line 9
    .line 10
    invoke-interface {v1, p1}, LY0/f$c;->a(LY0/f$b;)LY0/f;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v1, p0, LS0/m0;->b:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    iget-object v2, p0, LS0/m0;->c:LS0/B0$g;

    .line 17
    .line 18
    invoke-direct {v0, p1, v1, v2}, LS0/l0;-><init>(LY0/f;Ljava/util/concurrent/Executor;LS0/B0$g;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method
