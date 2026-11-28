.class public final synthetic Lcom/microsoft/identity/common/internal/platform/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Landroid/security/keystore/KeyInfo;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/security/keystore/KeyInfo;->isInsideSecureHardware()Z

    move-result p0

    return p0
.end method
