.class public final Lcom/sun/jersey/spi/service/ServiceFinder$DefaultServiceIteratorProvider;
.super Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/spi/service/ServiceFinder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DefaultServiceIteratorProvider"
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/spi/service/ServiceFinder$ServiceIteratorProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public createClassIterator(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/util/Iterator;
    .locals 7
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
    new-instance v6, Lcom/sun/jersey/spi/service/ServiceFinder$LazyClassIterator;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v0, v6

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move v4, p4

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/sun/jersey/spi/service/ServiceFinder$LazyClassIterator;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;ZLcom/sun/jersey/spi/service/ServiceFinder$1;)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public createIterator(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/util/Iterator;
    .locals 7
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
    new-instance v6, Lcom/sun/jersey/spi/service/ServiceFinder$LazyObjectIterator;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v0, v6

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move v4, p4

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/sun/jersey/spi/service/ServiceFinder$LazyObjectIterator;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;ZLcom/sun/jersey/spi/service/ServiceFinder$1;)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method
