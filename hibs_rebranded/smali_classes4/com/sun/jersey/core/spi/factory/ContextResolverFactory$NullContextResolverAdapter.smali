.class final Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/ext/ContextResolver;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NullContextResolverAdapter"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public getContext(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Not supported yet."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
