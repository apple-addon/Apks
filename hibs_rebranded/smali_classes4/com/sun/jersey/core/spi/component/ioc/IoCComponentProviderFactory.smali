.class public interface abstract Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ComponentProviderFactory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/core/spi/component/ComponentProviderFactory<",
        "Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProvider;",
        ">;"
    }
.end annotation


# virtual methods
.method public abstract getComponentProvider(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProvider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProvider;"
        }
    .end annotation
.end method

.method public abstract getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProvider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProvider;"
        }
    .end annotation
.end method
