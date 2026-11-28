.class public abstract LSc/e;
.super LRc/Y0;
.source "SourceFile"

# interfaces
.implements LRc/d0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, LRc/Y0;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LSc/e;-><init>()V

    return-void
.end method


# virtual methods
.method public B0(JLjc/d;)Ljava/lang/Object;
    .locals 0
    .param p3    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lac/k;
        level = .enum Lac/m;->b:Lac/m;
        message = "Deprecated without replacement as an internal method never intended for public use"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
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
    invoke-static {p0, p1, p2, p3}, LRc/d0$a;->a(LRc/d0;JLjc/d;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Y0(JLjava/lang/Runnable;Ljc/g;)LRc/o0;
    .locals 0
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LRc/d0$a;->b(LRc/d0;JLjava/lang/Runnable;Ljc/g;)LRc/o0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract t2()LSc/e;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method
