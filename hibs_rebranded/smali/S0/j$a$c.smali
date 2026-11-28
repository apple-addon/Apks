.class public final LS0/j$a$c;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/j$a;->b(LS0/B0;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Ljc/d;)Ljava/lang/Object;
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
.field public final synthetic a:Landroid/os/CancellationSignal;

.field public final synthetic b:LRc/M0;


# direct methods
.method public constructor <init>(Landroid/os/CancellationSignal;LRc/M0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS0/j$a$c;->a:Landroid/os/CancellationSignal;

    .line 2
    .line 3
    iput-object p2, p0, LS0/j$a$c;->b:LRc/M0;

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

    invoke-virtual {p0, p1}, LS0/j$a$c;->invoke(Ljava/lang/Throwable;)V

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
    iget-object p1, p0, LS0/j$a$c;->a:Landroid/os/CancellationSignal;

    invoke-static {p1}, LY0/c$a;->a(Landroid/os/CancellationSignal;)V

    .line 3
    iget-object p1, p0, LS0/j$a$c;->b:LRc/M0;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-static {p1, v1, v0, v1}, LRc/M0$a;->b(LRc/M0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    return-void
.end method
