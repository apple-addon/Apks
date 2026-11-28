.class public final LTc/j$k$a;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTc/j$k;->c(Lcd/m;Ljava/lang/Object;Ljava/lang/Object;)Lyc/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "Ljava/lang/Throwable;",
        "Lac/T0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:LTc/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/j<",
            "TE;>;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcd/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcd/m<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;LTc/j;Lcd/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LTc/j<",
            "TE;>;",
            "Lcd/m<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LTc/j$k$a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LTc/j$k$a;->b:LTc/j;

    .line 4
    .line 5
    iput-object p3, p0, LTc/j$k$a;->c:Lcd/m;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, LTc/j$k$a;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, Lac/T0;->a:Lac/T0;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 2
    iget-object p1, p0, LTc/j$k$a;->a:Ljava/lang/Object;

    invoke-static {}, LTc/k;->z()LZc/V;

    move-result-object v0

    if-eq p1, v0, :cond_0

    iget-object p1, p0, LTc/j$k$a;->b:LTc/j;

    iget-object p1, p1, LTc/j;->b:Lyc/l;

    iget-object v0, p0, LTc/j$k$a;->a:Ljava/lang/Object;

    iget-object v1, p0, LTc/j$k$a;->c:Lcd/m;

    invoke-interface {v1}, Lcd/m;->getContext()Ljc/g;

    move-result-object v1

    invoke-static {p1, v0, v1}, LZc/L;->b(Lyc/l;Ljava/lang/Object;Ljc/g;)V

    :cond_0
    return-void
.end method
