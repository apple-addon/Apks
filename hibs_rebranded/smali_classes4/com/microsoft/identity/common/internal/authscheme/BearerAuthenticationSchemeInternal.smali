.class public Lcom/microsoft/identity/common/internal/authscheme/BearerAuthenticationSchemeInternal;
.super Lcom/microsoft/identity/common/internal/authscheme/TokenAuthenticationScheme;
.source "SourceFile"

# interfaces
.implements Lcom/microsoft/identity/common/internal/authscheme/ITokenAuthenticationSchemeInternal;


# static fields
.field public static final SCHEME_BEARER:Ljava/lang/String; = "Bearer"

.field private static final serialVersionUID:J = 0xb6c77fc97418afeL


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "Bearer"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/microsoft/identity/common/internal/authscheme/TokenAuthenticationScheme;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAccessTokenForScheme(Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-object p1
.end method
