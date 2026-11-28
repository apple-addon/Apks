.class final Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MetaInjectableProvider"
.end annotation


# instance fields
.field final ac:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation
.end field

.field final cc:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field final ip:Lcom/sun/jersey/spi/inject/InjectableProvider;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/InjectableProvider;Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/InjectableProvider;",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;->ip:Lcom/sun/jersey/spi/inject/InjectableProvider;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;->ac:Ljava/lang/Class;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;->cc:Ljava/lang/Class;

    .line 9
    .line 10
    return-void
.end method
