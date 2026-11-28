.class Lcom/auraudio/music/tools/Util$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/Util;->notifyRoonNotSupport(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Landroid/app/Activity;",
        ">;"
    }
.end annotation


# instance fields
.field private mDisposable:Loa/c;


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

.method private cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/Util$9;->mDisposable:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/Util$9;->mDisposable:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/Util$9;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/Util$9;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onNext(Landroid/app/Activity;)V
    .locals 0

    .line 2
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/Util$9;->onNext(Landroid/app/Activity;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/Util$9;->mDisposable:Loa/c;

    .line 2
    .line 3
    return-void
.end method
