.class public final LWc/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LWc/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LWc/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/i<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "TT;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field

.field public final c:Lyc/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/p<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LWc/i;Lyc/l;Lyc/p;)V
    .locals 0
    .param p1    # LWc/i;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/i<",
            "+TT;>;",
            "Lyc/l<",
            "-TT;+",
            "Ljava/lang/Object;",
            ">;",
            "Lyc/p<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWc/g;->a:LWc/i;

    .line 5
    .line 6
    iput-object p2, p0, LWc/g;->b:Lyc/l;

    .line 7
    .line 8
    iput-object p3, p0, LWc/g;->c:Lyc/p;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(LWc/j;Ljc/d;)Ljava/lang/Object;
    .locals 3
    .param p1    # LWc/j;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/j<",
            "-TT;>;",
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
    new-instance v0, Lzc/l0$h;

    .line 2
    .line 3
    invoke-direct {v0}, Lzc/l0$h;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LXc/u;->a:LZc/V;

    .line 7
    .line 8
    iput-object v1, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v1, p0, LWc/g;->a:LWc/i;

    .line 11
    .line 12
    new-instance v2, LWc/g$a;

    .line 13
    .line 14
    invoke-direct {v2, p0, v0, p1}, LWc/g$a;-><init>(LWc/g;Lzc/l0$h;LWc/j;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v1, v2, p2}, LWc/i;->a(LWc/j;Ljc/d;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-ne p1, p2, :cond_0

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_0
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 29
    .line 30
    return-object p1
.end method
