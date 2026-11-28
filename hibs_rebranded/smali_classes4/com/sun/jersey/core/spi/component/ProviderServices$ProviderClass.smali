.class public Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/component/ProviderServices;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ProviderClass"
.end annotation


# instance fields
.field final c:Ljava/lang/Class;

.field final isServiceClass:Z

.field final synthetic this$0:Lcom/sun/jersey/core/spi/component/ProviderServices;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/component/ProviderServices;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->this$0:Lcom/sun/jersey/core/spi/component/ProviderServices;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->c:Ljava/lang/Class;

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->isServiceClass:Z

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/spi/component/ProviderServices;Ljava/lang/Class;Z)V
    .locals 0

    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->this$0:Lcom/sun/jersey/core/spi/component/ProviderServices;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->c:Ljava/lang/Class;

    .line 6
    iput-boolean p3, p0, Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderClass;->isServiceClass:Z

    return-void
.end method
