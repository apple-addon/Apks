.class public Lcom/sun/jersey/spi/inject/Errors$ErrorMessagesException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/spi/inject/Errors;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ErrorMessagesException"
.end annotation


# instance fields
.field public final messages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/sun/jersey/spi/inject/Errors$ErrorMessage;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/spi/inject/Errors$ErrorMessagesException;->messages:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Lcom/sun/jersey/spi/inject/Errors$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/spi/inject/Errors$ErrorMessagesException;-><init>(Ljava/util/List;)V

    return-void
.end method
