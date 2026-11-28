.class public final Lac/C;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lxc/h;
    name = "LateinitKt"
.end annotation


# direct methods
.method public static final a(LJc/p;)Z
    .locals 1
    .param p0    # LJc/p;
        .annotation build Lpc/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJc/p<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lac/K;

    .line 7
    .line 8
    const-string v0, "Implementation is intrinsic"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Lac/K;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public static synthetic b(LJc/p;)V
    .locals 0
    .annotation build Lac/h0;
        version = "1.2"
    .end annotation

    .annotation build Lpc/f;
    .end annotation

    .line 1
    return-void
.end method
