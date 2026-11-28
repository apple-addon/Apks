.class public final Lh0/g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lf/X;
    value = 0x18
.end annotation

.annotation build Lxc/h;
    name = "ConsumerKt"
.end annotation


# direct methods
.method public static final a(Ljc/d;)Ljava/util/function/Consumer;
    .locals 1
    .param p0    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljc/d<",
            "-TT;>;)",
            "Ljava/util/function/Consumer<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lf/X;
        value = 0x18
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, Lh0/h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lh0/h;-><init>(Ljc/d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lh0/f;->a(Ljava/lang/Object;)Ljava/util/function/Consumer;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
