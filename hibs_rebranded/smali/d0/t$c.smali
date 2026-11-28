.class public Ld0/t$c;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld0/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld0/t$c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/FutureTask<",
        "Ld0/t;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ld0/t$b;Ljava/lang/CharSequence;)V
    .locals 1
    .param p1    # Ld0/t$b;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ld0/t$c$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Ld0/t$c$a;-><init>(Ld0/t$b;Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
