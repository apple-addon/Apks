.class final Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder;
.super Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/osgi/Activator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OsgiServiceFinder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider<",
        "TT;>;"
    }
.end annotation


# static fields
.field static final defaultIterator:Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/spi/service/ServiceFinder$DefaultServiceIteratorProvider;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/spi/service/ServiceFinder$DefaultServiceIteratorProvider;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder;->defaultIterator:Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/core/osgi/Activator$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder;-><init>()V

    return-void
.end method


# virtual methods
.method public createClassIterator(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/ClassLoader;",
            "Z)",
            "Ljava/util/Iterator<",
            "Ljava/lang/Class<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/sun/jersey/core/osgi/OsgiLocator;->locateAll(Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance p1, Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder$2;

    .line 12
    .line 13
    invoke-direct {p1, p0, v0}, Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder$2;-><init>(Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object v0, Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder;->defaultIterator:Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;->createClassIterator(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public createIterator(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/ClassLoader;",
            "Z)",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/sun/jersey/core/osgi/OsgiLocator;->locateAll(Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance p3, Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder$1;

    .line 12
    .line 13
    invoke-direct {p3, p0, v0, p1, p2}, Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder$1;-><init>(Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder;Ljava/util/List;Ljava/lang/Class;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object p3

    .line 17
    :cond_0
    sget-object v0, Lcom/sun/jersey/core/osgi/Activator$OsgiServiceFinder;->defaultIterator:Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;->createIterator(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
