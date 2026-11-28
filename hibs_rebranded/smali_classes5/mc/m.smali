.class public final Lmc/m;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lyc/l;)V
    .locals 1
    .param p0    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lac/h0;
        version = "1.3"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/l<",
            "-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lmc/l;

    .line 7
    .line 8
    invoke-direct {v0}, Lmc/l;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0}, Ljc/f;->h(Lyc/l;Ljc/d;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lmc/l;->a()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
