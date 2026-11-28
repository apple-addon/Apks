.class public final LXc/m$c$a;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LXc/m$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:LRc/B;

.field public final synthetic b:LWc/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/j<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRc/B;LWc/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRc/B;",
            "LWc/j<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LXc/m$c$a;->a:LRc/B;

    .line 2
    .line 3
    iput-object p2, p0, LXc/m$c$a;->b:LWc/j;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, LXc/m$c$a;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, Lac/T0;->a:Lac/T0;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 2
    iget-object p1, p0, LXc/m$c$a;->a:LRc/B;

    invoke-interface {p1}, LRc/M0;->isActive()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LXc/m$c$a;->a:LRc/B;

    new-instance v0, LXc/a;

    iget-object v1, p0, LXc/m$c$a;->b:LWc/j;

    invoke-direct {v0, v1}, LXc/a;-><init>(LWc/j;)V

    invoke-interface {p1, v0}, LRc/M0;->e(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method
