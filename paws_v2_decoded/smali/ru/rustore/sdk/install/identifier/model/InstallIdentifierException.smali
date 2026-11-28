.class public abstract Lru/rustore/sdk/install/identifier/model/InstallIdentifierException;
.super Ljava/lang/Throwable;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/install/identifier/model/InstallIdentifierException$ClientAlreadyExist;,
        Lru/rustore/sdk/install/identifier/model/InstallIdentifierException$ClientNotCreated;
    }
.end annotation


# instance fields
.field public final A:Ljava/lang/Throwable;

.field public final B:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    const/4 p4, 0x0

    if-eqz p3, :cond_0

    move-object p2, p4

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p4}, Lru/rustore/sdk/install/identifier/model/InstallIdentifierException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 3
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/model/InstallIdentifierException;->B:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/model/InstallIdentifierException;->A:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public getCause()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/model/InstallIdentifierException;->A:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/model/InstallIdentifierException;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
