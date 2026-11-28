.class public Llc/d;
.super Llc/c;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Llc/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static h()Ljava/lang/Object;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sget-object v0, Llc/a;->a:Llc/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic i()V
    .locals 0
    .annotation build Lac/h0;
        version = "1.3"
    .end annotation

    .line 1
    return-void
.end method

.method public static final j(Lyc/l;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .annotation build Lac/h0;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lyc/l<",
            "-",
            "Ljc/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lpc/f;
    .end annotation

    .line 1
    new-instance p0, Lac/K;

    .line 2
    .line 3
    const-string p1, "Implementation of suspendCoroutineUninterceptedOrReturn is intrinsic"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lac/K;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
