.class public final LWc/z$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LWc/z$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LWc/j;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt$launchSharingDeferred$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,426:1\n1#2:427\n*E\n"
.end annotation

.annotation build Lzc/s0;
    value = {
        "SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt$launchSharingDeferred$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,426:1\n1#2:427\n*E\n"
    }
.end annotation


# instance fields
.field public final synthetic a:Lzc/l0$h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzc/l0$h<",
            "LWc/E<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public final synthetic b:LRc/T;

.field public final synthetic c:LRc/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/y<",
            "LWc/U<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzc/l0$h;LRc/T;LRc/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzc/l0$h<",
            "LWc/E<",
            "TT;>;>;",
            "LRc/T;",
            "LRc/y<",
            "LWc/U<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LWc/z$b$a;->a:Lzc/l0$h;

    .line 2
    .line 3
    iput-object p2, p0, LWc/z$b$a;->b:LRc/T;

    .line 4
    .line 5
    iput-object p3, p0, LWc/z$b$a;->c:LRc/y;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 3
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object p2, p0, LWc/z$b$a;->a:Lzc/l0$h;

    .line 2
    .line 3
    iget-object p2, p2, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p2, LWc/E;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, p1}, LWc/E;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    sget-object p2, Lac/T0;->a:Lac/T0;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :goto_0
    if-nez p2, :cond_1

    .line 17
    .line 18
    iget-object p2, p0, LWc/z$b$a;->b:LRc/T;

    .line 19
    .line 20
    iget-object v0, p0, LWc/z$b$a;->a:Lzc/l0$h;

    .line 21
    .line 22
    iget-object v1, p0, LWc/z$b$a;->c:LRc/y;

    .line 23
    .line 24
    invoke-static {p1}, LWc/W;->a(Ljava/lang/Object;)LWc/E;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v2, LWc/G;

    .line 29
    .line 30
    invoke-interface {p2}, LRc/T;->G()Ljc/g;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p2}, LRc/Q0;->B(Ljc/g;)LRc/M0;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-direct {v2, p1, p2}, LWc/G;-><init>(LWc/U;LRc/M0;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v1, v2}, LRc/y;->complete(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    iput-object p1, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 45
    .line 46
    :cond_1
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 47
    .line 48
    return-object p1
.end method
