.class public final Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection$onServiceConnected$callback$1;
.super Lׅ/lf0;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;->onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection$onServiceConnected$callback$1;->A:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p1, "ru.vk.store.sdk.install.identifier.InstallIdentifierCallback"

    .line 7
    .line 8
    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final onError(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection$onServiceConnected$callback$1;->A:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;

    .line 2
    .line 3
    iget-object v1, v0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;->А:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;->access$getError(Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;I)Ljava/lang/Exception;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onSuccess(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection$onServiceConnected$callback$1;->A:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;

    .line 7
    .line 8
    iget-object v0, v0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProviderServiceConnection;->B:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method
