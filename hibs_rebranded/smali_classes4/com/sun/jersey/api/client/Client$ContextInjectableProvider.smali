.class Lcom/sun/jersey/api/client/Client$ContextInjectableProvider;
.super Lcom/sun/jersey/spi/inject/SingletonTypeInjectableProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/Client;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ContextInjectableProvider"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/sun/jersey/spi/inject/SingletonTypeInjectableProvider<",
        "Ljavax/ws/rs/core/Context;",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/reflect/Type;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            "TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/spi/inject/SingletonTypeInjectableProvider;-><init>(Ljava/lang/reflect/Type;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
