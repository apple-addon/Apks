.class public final LAa/X0$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/X0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LAa/X0$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAa/X0$c<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LAa/X0$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAa/X0$c<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAa/X0$d;->a:LAa/X0$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/X0$d;->a:LAa/X0$c;

    .line 2
    .line 3
    invoke-virtual {v0}, LAa/X0$c;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/X0$d;->a:LAa/X0$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LAa/X0$c;->e(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p1, p0, LAa/X0$d;->a:LAa/X0$c;

    .line 2
    .line 3
    invoke-virtual {p1}, LAa/X0$c;->f()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/X0$d;->a:LAa/X0$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LAa/X0$c;->g(Loa/c;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
