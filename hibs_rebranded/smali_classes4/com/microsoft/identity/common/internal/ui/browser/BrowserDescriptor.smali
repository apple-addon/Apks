.class public Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x33fbcc887b36e2d2L


# instance fields
.field private mPackageName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "browser_package_name"
    .end annotation
.end field

.field private mSignatureHashes:Ljava/util/Set;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "browser_signature_hashes"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mVersionLowerBound:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "browser_version_lower_bound"
    .end annotation
.end field

.field private mVersionUpperBound:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "browser_version_upper_bound"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mPackageName:Ljava/lang/String;

    .line 8
    invoke-static {p2}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mSignatureHashes:Ljava/util/Set;

    .line 9
    iput-object p3, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mVersionLowerBound:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mVersionUpperBound:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/util/Set;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mPackageName:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mSignatureHashes:Ljava/util/Set;

    .line 4
    iput-object p3, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mVersionLowerBound:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mVersionUpperBound:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public matches(Lcom/microsoft/identity/common/internal/ui/browser/Browser;)Z
    .locals 3
    .param p1    # Lcom/microsoft/identity/common/internal/ui/browser/Browser;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mPackageName:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/ui/browser/Browser;->getPackageName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mSignatureHashes:Ljava/util/Set;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/ui/browser/Browser;->getSignatureHashes()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v0, v2}, Ljava/util/Set;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mVersionLowerBound:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/microsoft/identity/common/internal/util/StringUtil;->isEmpty(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/ui/browser/Browser;->getVersion()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mVersionLowerBound:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v0, v2}, Lcom/microsoft/identity/common/internal/util/StringUtil;->compareSemanticVersion(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/4 v2, -0x1

    .line 47
    if-ne v0, v2, :cond_2

    .line 48
    .line 49
    return v1

    .line 50
    :cond_2
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mVersionUpperBound:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/microsoft/identity/common/internal/util/StringUtil;->isEmpty(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/4 v2, 0x1

    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/microsoft/identity/common/internal/ui/browser/Browser;->getVersion()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/ui/browser/BrowserDescriptor;->mVersionUpperBound:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {p1, v0}, Lcom/microsoft/identity/common/internal/util/StringUtil;->compareSemanticVersion(Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-ne p1, v2, :cond_3

    .line 70
    .line 71
    return v1

    .line 72
    :cond_3
    return v2
.end method
