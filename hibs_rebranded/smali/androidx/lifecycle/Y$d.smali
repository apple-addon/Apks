.class public final synthetic Landroidx/lifecycle/Y$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/H;
.implements Lzc/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/Y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lyc/l;


# direct methods
.method public constructor <init>(Lyc/l;)V
    .locals 1

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/lifecycle/Y$d;->a:Lyc/l;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lac/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lac/v<",
            "*>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/Y$d;->a:Lyc/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic e(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/Y$d;->a:Lyc/l;

    invoke-interface {v0, p1}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of v0, p1, Landroidx/lifecycle/H;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    instance-of v0, p1, Lzc/D;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/lifecycle/Y$d;->a()Lac/v;

    move-result-object v0

    check-cast p1, Lzc/D;

    invoke-interface {p1}, Lzc/D;->a()Lac/v;

    move-result-object p1

    invoke-static {v0, p1}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 1

    invoke-virtual {p0}, Landroidx/lifecycle/Y$d;->a()Lac/v;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
