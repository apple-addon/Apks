.class public abstract Lcom/sun/jersey/spi/inject/PerRequestTypeInjectableProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/InjectableProvider;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A::",
        "Ljava/lang/annotation/Annotation;",
        "T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/inject/InjectableProvider<",
        "TA;",
        "Ljava/lang/reflect/Type;",
        ">;"
    }
.end annotation


# instance fields
.field private final t:Ljava/lang/reflect/Type;


# direct methods
.method public constructor <init>(Ljava/lang/reflect/Type;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/spi/inject/PerRequestTypeInjectableProvider;->t:Ljava/lang/reflect/Type;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public abstract getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;)Lcom/sun/jersey/spi/inject/Injectable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "TA;)",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "TT;>;"
        }
    .end annotation
.end method

.method public bridge synthetic getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 0

    .line 1
    check-cast p3, Ljava/lang/reflect/Type;

    invoke-virtual {p0, p1, p2, p3}, Lcom/sun/jersey/spi/inject/PerRequestTypeInjectableProvider;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object p1

    return-object p1
.end method

.method public final getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "TA;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lcom/sun/jersey/spi/inject/Injectable;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/spi/inject/PerRequestTypeInjectableProvider;->t:Ljava/lang/reflect/Type;

    invoke-virtual {p3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/spi/inject/PerRequestTypeInjectableProvider;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;)Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getScope()Lcom/sun/jersey/core/spi/component/ComponentScope;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/component/ComponentScope;->PerRequest:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 2
    .line 3
    return-object v0
.end method
