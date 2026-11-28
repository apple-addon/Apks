.class public Lcom/microsoft/identity/client/exception/BrokerCommunicationException;
.super Lcom/microsoft/identity/common/exception/BaseException;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "io_error"

    .line 2
    .line 3
    invoke-direct {p0, v0, p1, p2}, Lcom/microsoft/identity/common/exception/BaseException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
