.class public final LY/A;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lf/X;
    value = 0x1f
.end annotation


# direct methods
.method public static final a(Ljc/d;)Landroid/os/OutcomeReceiver;
    .locals 1
    .param p0    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "E:",
            "Ljava/lang/Throwable;",
            ">(",
            "Ljc/d<",
            "-TR;>;)",
            "Landroid/os/OutcomeReceiver<",
            "TR;TE;>;"
        }
    .end annotation

    .annotation build Lf/X;
        value = 0x1f
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LY/g;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LY/g;-><init>(Ljc/d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LY/z;->a(Ljava/lang/Object;)Landroid/os/OutcomeReceiver;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
