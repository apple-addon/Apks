.class public final Landroidx/lifecycle/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lac/D;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<VM:",
        "Landroidx/lifecycle/Z;",
        ">",
        "Ljava/lang/Object;",
        "Lac/D<",
        "TVM;>;"
    }
.end annotation


# instance fields
.field public final a:LJc/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJc/d<",
            "TVM;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Lyc/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/a<",
            "Landroidx/lifecycle/e0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:Lyc/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/a<",
            "Landroidx/lifecycle/b0$b;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final d:Lyc/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/a<",
            "LF0/a;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public e:Landroidx/lifecycle/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TVM;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJc/d;Lyc/a;Lyc/a;)V
    .locals 8
    .param p1    # LJc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lyc/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJc/d<",
            "TVM;>;",
            "Lyc/a<",
            "+",
            "Landroidx/lifecycle/e0;",
            ">;",
            "Lyc/a<",
            "+",
            "Landroidx/lifecycle/b0$b;",
            ">;)V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 1
    const-string v0, "viewModelClass"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storeProducer"

    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "factoryProducer"

    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v7}, Landroidx/lifecycle/a0;-><init>(LJc/d;Lyc/a;Lyc/a;Lyc/a;ILzc/w;)V

    return-void
.end method

.method public constructor <init>(LJc/d;Lyc/a;Lyc/a;Lyc/a;)V
    .locals 1
    .param p1    # LJc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lyc/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lyc/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJc/d<",
            "TVM;>;",
            "Lyc/a<",
            "+",
            "Landroidx/lifecycle/e0;",
            ">;",
            "Lyc/a<",
            "+",
            "Landroidx/lifecycle/b0$b;",
            ">;",
            "Lyc/a<",
            "+",
            "LF0/a;",
            ">;)V"
        }
    .end annotation

    .annotation build Lxc/i;
    .end annotation

    .line 2
    const-string v0, "viewModelClass"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storeProducer"

    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "factoryProducer"

    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extrasProducer"

    invoke-static {p4, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/lifecycle/a0;->a:LJc/d;

    .line 5
    iput-object p2, p0, Landroidx/lifecycle/a0;->b:Lyc/a;

    .line 6
    iput-object p3, p0, Landroidx/lifecycle/a0;->c:Lyc/a;

    .line 7
    iput-object p4, p0, Landroidx/lifecycle/a0;->d:Lyc/a;

    return-void
.end method

.method public synthetic constructor <init>(LJc/d;Lyc/a;Lyc/a;Lyc/a;ILzc/w;)V
    .locals 0

    .line 8
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 9
    sget-object p4, Landroidx/lifecycle/a0$a;->a:Landroidx/lifecycle/a0$a;

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/lifecycle/a0;-><init>(LJc/d;Lyc/a;Lyc/a;Lyc/a;)V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/a0;->e:Landroidx/lifecycle/Z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public b()Landroidx/lifecycle/Z;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TVM;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/a0;->e:Landroidx/lifecycle/Z;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/lifecycle/a0;->c:Lyc/a;

    .line 6
    .line 7
    invoke-interface {v0}, Lyc/a;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/lifecycle/b0$b;

    .line 12
    .line 13
    iget-object v1, p0, Landroidx/lifecycle/a0;->b:Lyc/a;

    .line 14
    .line 15
    invoke-interface {v1}, Lyc/a;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/lifecycle/e0;

    .line 20
    .line 21
    new-instance v2, Landroidx/lifecycle/b0;

    .line 22
    .line 23
    iget-object v3, p0, Landroidx/lifecycle/a0;->d:Lyc/a;

    .line 24
    .line 25
    invoke-interface {v3}, Lyc/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, LF0/a;

    .line 30
    .line 31
    invoke-direct {v2, v1, v0, v3}, Landroidx/lifecycle/b0;-><init>(Landroidx/lifecycle/e0;Landroidx/lifecycle/b0$b;LF0/a;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Landroidx/lifecycle/a0;->a:LJc/d;

    .line 35
    .line 36
    invoke-static {v0}, Lxc/a;->d(LJc/d;)Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v2, v0}, Landroidx/lifecycle/b0;->a(Ljava/lang/Class;)Landroidx/lifecycle/Z;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Landroidx/lifecycle/a0;->e:Landroidx/lifecycle/Z;

    .line 45
    .line 46
    :cond_0
    return-object v0
.end method

.method public bridge synthetic getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/a0;->b()Landroidx/lifecycle/Z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
