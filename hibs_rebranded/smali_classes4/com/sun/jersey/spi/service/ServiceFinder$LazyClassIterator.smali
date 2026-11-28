.class final Lcom/sun/jersey/spi/service/ServiceFinder$LazyClassIterator;
.super Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/spi/service/ServiceFinder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LazyClassIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator<",
        "TT;>;",
        "Ljava/util/Iterator<",
        "Ljava/lang/Class<",
        "TT;>;>;"
    }
.end annotation


# direct methods
.method private constructor <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/ClassLoader;",
            "Z)V"
        }
    .end annotation

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;ZLcom/sun/jersey/spi/service/ServiceFinder$1;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;ZLcom/sun/jersey/spi/service/ServiceFinder$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/sun/jersey/spi/service/ServiceFinder$LazyClassIterator;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)V

    return-void
.end method


# virtual methods
.method public next()Ljava/lang/Class;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 5
    :try_start_0
    iget-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->loader:Ljava/lang/ClassLoader;

    invoke-static {v0, v2}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->classForNameWithException(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassFormatError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v2

    goto :goto_0

    :catch_1
    move-exception v2

    goto :goto_1

    :catch_2
    move-exception v2

    goto :goto_2

    .line 6
    :goto_0
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v4, v5}, Lcom/sun/jersey/impl/SpiMessages;->PROVIDER_CLASS_COULD_NOT_BE_LOADED(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0, v2}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$800(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    .line 7
    :goto_1
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v2

    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    invoke-static {v2, v0, v4}, Lcom/sun/jersey/impl/SpiMessages;->DEPENDENT_CLASS_OF_PROVIDER_FORMAT_ERROR(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$400(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    .line 8
    :goto_2
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v2

    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    invoke-static {v2, v0, v4}, Lcom/sun/jersey/impl/SpiMessages;->DEPENDENT_CLASS_OF_PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$400(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    .line 9
    :catch_3
    iget-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    invoke-static {v0, v3}, Lcom/sun/jersey/impl/SpiMessages;->PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$400(Ljava/lang/String;Ljava/lang/String;)V

    :goto_3
    return-object v1

    .line 10
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/spi/service/ServiceFinder$LazyClassIterator;->next()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method
