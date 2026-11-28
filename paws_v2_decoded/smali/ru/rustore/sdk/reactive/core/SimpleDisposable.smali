.class public final Lru/rustore/sdk/reactive/core/SimpleDisposable;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/core/Disposable;


# instance fields
.field public volatile В:Z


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
.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lru/rustore/sdk/reactive/core/SimpleDisposable;->В:Z

    .line 3
    .line 4
    return-void
.end method

.method public final isDisposed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lru/rustore/sdk/reactive/core/SimpleDisposable;->В:Z

    .line 2
    .line 3
    return v0
.end method
