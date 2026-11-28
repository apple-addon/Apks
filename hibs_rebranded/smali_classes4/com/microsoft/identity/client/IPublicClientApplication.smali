.class public interface abstract Lcom/microsoft/identity/client/IPublicClientApplication;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/microsoft/identity/client/IPublicClientApplication$IMultipleAccountApplicationCreatedListener;,
        Lcom/microsoft/identity/client/IPublicClientApplication$ISingleAccountApplicationCreatedListener;,
        Lcom/microsoft/identity/client/IPublicClientApplication$ApplicationCreatedListener;,
        Lcom/microsoft/identity/client/IPublicClientApplication$LoadAccountsCallback;
    }
.end annotation


# virtual methods
.method public abstract acquireToken(Landroid/app/Activity;[Ljava/lang/String;Lcom/microsoft/identity/client/AuthenticationCallback;)V
    .param p1    # Landroid/app/Activity;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Lcom/microsoft/identity/client/AuthenticationCallback;
        .annotation build Lf/O;
        .end annotation
    .end param
.end method

.method public abstract acquireToken(Lcom/microsoft/identity/client/AcquireTokenParameters;)V
    .param p1    # Lcom/microsoft/identity/client/AcquireTokenParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
.end method

.method public abstract acquireTokenSilent(Lcom/microsoft/identity/client/AcquireTokenSilentParameters;)Lcom/microsoft/identity/client/IAuthenticationResult;
    .param p1    # Lcom/microsoft/identity/client/AcquireTokenSilentParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Lcom/microsoft/identity/client/exception/MsalException;
        }
    .end annotation

    .annotation build Lf/n0;
    .end annotation
.end method

.method public abstract acquireTokenSilentAsync(Lcom/microsoft/identity/client/AcquireTokenSilentParameters;)V
    .param p1    # Lcom/microsoft/identity/client/AcquireTokenSilentParameters;
        .annotation build Lf/O;
        .end annotation
    .end param
.end method

.method public abstract getConfiguration()Lcom/microsoft/identity/client/PublicClientApplicationConfiguration;
.end method

.method public abstract isSharedDevice()Z
.end method
