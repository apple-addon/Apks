.class public Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ParametersBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;
    }
.end annotation


# instance fields
.field private color_scheme:Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;

.field private hfp_purchase:Z

.field private hires_purchases_streaming:Z

.field private hires_streaming:Z

.field private included_format_group_ids:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private label:Ljava/lang/String;

.field private lossless_streaming:Z

.field private lossy_streaming:Z

.field private mobile_streaming:Z

.field private offline_streaming:Z

.field private short_label:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getColor_scheme()Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->color_scheme:Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIncluded_format_group_ids()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->included_format_group_ids:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShort_label()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->short_label:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isHfp_purchase()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->hfp_purchase:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires_purchases_streaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->hires_purchases_streaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires_streaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->hires_streaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public isLossless_streaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->lossless_streaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public isLossy_streaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->lossy_streaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public isMobile_streaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->mobile_streaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public isOffline_streaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->offline_streaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public setColor_scheme(Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->color_scheme:Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;

    .line 2
    .line 3
    return-void
.end method

.method public setHfp_purchase(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->hfp_purchase:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHires_purchases_streaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->hires_purchases_streaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHires_streaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->hires_streaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIncluded_format_group_ids(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->included_format_group_ids:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLossless_streaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->lossless_streaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLossy_streaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->lossy_streaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setMobile_streaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->mobile_streaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOffline_streaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->offline_streaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setShort_label(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;->short_label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
