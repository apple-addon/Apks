.class public final Lru/rustore/sdk/imaging/model/ImageLoaderNotCreatedException;
.super Ljava/lang/Throwable;
.source "_"


# instance fields
.field public final A:Ljava/lang/Throwable;

.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 3
    iput-object p1, p0, Lru/rustore/sdk/imaging/model/ImageLoaderNotCreatedException;->B:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lru/rustore/sdk/imaging/model/ImageLoaderNotCreatedException;->A:Ljava/lang/Throwable;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2}, Lru/rustore/sdk/imaging/model/ImageLoaderNotCreatedException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/imaging/model/ImageLoaderNotCreatedException;->A:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/imaging/model/ImageLoaderNotCreatedException;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
