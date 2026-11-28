.class Lcom/sun/jersey/core/osgi/Activator$1;
.super Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/osgi/Activator;->setOSGiPackageScannerResourceProvider()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/osgi/Activator;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/osgi/Activator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/osgi/Activator$1;->this$0:Lcom/sun/jersey/core/osgi/Activator;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getResources(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/util/Enumeration;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/ClassLoader;",
            ")",
            "Ljava/util/Enumeration<",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p2, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/sun/jersey/core/osgi/Activator$1;->this$0:Lcom/sun/jersey/core/osgi/Activator;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/sun/jersey/core/osgi/Activator;->access$000(Lcom/sun/jersey/core/osgi/Activator;)Lorg/osgi/framework/BundleContext;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lorg/osgi/framework/BundleContext;->getBundles()[Lorg/osgi/framework/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    array-length v1, v0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, v1, :cond_1

    .line 20
    .line 21
    aget-object v4, v0, v3

    .line 22
    .line 23
    const-string v5, "*"

    .line 24
    .line 25
    invoke-interface {v4, p1, v5, v2}, Lorg/osgi/framework/Bundle;->findEntries(Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/Enumeration;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    invoke-static {v4}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-interface {p2, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {p2}, Ljava/util/Collections;->enumeration(Ljava/util/Collection;)Ljava/util/Enumeration;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method
