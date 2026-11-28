.class public abstract LV5/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract onComplete()V
.end method

.method public onError(Ljava/lang/String;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onNext(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation
.end method

.method public onPuase()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onStart()V
.end method

.method public onStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract updateProgress(JJ)V
.end method
