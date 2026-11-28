.class public interface abstract Lcom/sun/jersey/spi/inject/InjectableProviderContext;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;
    }
.end annotation


# virtual methods
.method public abstract getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Lcom/sun/jersey/core/spi/component/ComponentScope;)Lcom/sun/jersey/spi/inject/Injectable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            "C:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "TA;TC;",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ")",
            "Lcom/sun/jersey/spi/inject/Injectable;"
        }
    .end annotation
.end method

.method public abstract getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Ljava/util/List;)Lcom/sun/jersey/spi/inject/Injectable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            "C:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "TA;TC;",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ">;)",
            "Lcom/sun/jersey/spi/inject/Injectable;"
        }
    .end annotation
.end method

.method public abstract getInjectableWithScope(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Ljava/util/List;)Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            "C:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "TA;TC;",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ">;)",
            "Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;"
        }
    .end annotation
.end method

.method public abstract isAnnotationRegistered(Ljava/lang/Class;Ljava/lang/Class;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation
.end method

.method public abstract isInjectableProviderRegistered(Ljava/lang/Class;Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentScope;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ")Z"
        }
    .end annotation
.end method
