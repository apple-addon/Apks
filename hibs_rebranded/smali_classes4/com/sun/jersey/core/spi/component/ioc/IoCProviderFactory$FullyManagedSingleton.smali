.class Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$FullyManagedSingleton;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ComponentProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FullyManagedSingleton"
.end annotation


# instance fields
.field private final o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$FullyManagedSingleton;->o:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$FullyManagedSingleton;->o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
