.class public interface abstract Lcom/microsoft/identity/common/internal/result/IBrokerResultAdapter;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract authenticationResultFromBundle(Landroid/os/Bundle;)Lcom/microsoft/identity/common/internal/result/ILocalAuthenticationResult;
.end method

.method public abstract bundleFromAuthenticationResult(Lcom/microsoft/identity/common/internal/result/ILocalAuthenticationResult;Ljava/lang/String;)Landroid/os/Bundle;
    .param p1    # Lcom/microsoft/identity/common/internal/result/ILocalAuthenticationResult;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
.end method

.method public abstract bundleFromBaseException(Lcom/microsoft/identity/common/exception/BaseException;Ljava/lang/String;)Landroid/os/Bundle;
    .param p1    # Lcom/microsoft/identity/common/exception/BaseException;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
.end method

.method public abstract getBaseExceptionFromBundle(Landroid/os/Bundle;)Lcom/microsoft/identity/common/exception/BaseException;
.end method
