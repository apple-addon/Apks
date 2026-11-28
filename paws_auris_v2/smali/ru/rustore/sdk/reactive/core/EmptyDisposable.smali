.class public final Lru/rustore/sdk/reactive/core/EmptyDisposable;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/reactive/core/Disposable;


# static fields
.field public static final INSTANCE:Lru/rustore/sdk/reactive/core/EmptyDisposable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/reactive/core/EmptyDisposable;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/reactive/core/EmptyDisposable;->INSTANCE:Lru/rustore/sdk/reactive/core/EmptyDisposable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 0

    .line 1
    return-void
.end method

.method public final isDisposed()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
