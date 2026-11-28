.class public final synthetic Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1$EntriesMappings;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "EntriesMappings"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic entries$0:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/ObservableAccountProviderAdaptor$saveAccount$1$EntriesMappings;->entries$0:Lhi/a;

    .line 10
    .line 11
    return-void
.end method
