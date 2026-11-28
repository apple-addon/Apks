.class final Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/reactive/core/Dispatchers;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2;->invoke()Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2$1;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2$1;
    .locals 2

    .line 2
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 3
    new-instance v1, Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2$1;

    invoke-direct {v1, v0}, Lru/rustore/sdk/reactive/core/Dispatchers$mainDispatcher$2$1;-><init>(Landroid/os/Handler;)V

    return-object v1
.end method
