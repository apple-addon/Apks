.class public Lcom/microsoft/identity/common/internal/providers/microsoft/microsoftsts/MicrosoftStsRefreshToken;
.super Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftRefreshToken;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/providers/microsoft/microsoftsts/MicrosoftStsTokenResponse;)V
    .locals 0
    .param p1    # Lcom/microsoft/identity/common/internal/providers/microsoft/microsoftsts/MicrosoftStsTokenResponse;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftRefreshToken;-><init>(Lcom/microsoft/identity/common/internal/providers/microsoft/MicrosoftTokenResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
