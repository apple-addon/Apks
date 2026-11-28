.class public final synthetic Lׅ/nj0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/nj0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/nj0;->A:Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/nj0;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/nj0;->A:Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->Companion:Lׅ/oj0;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {v1, v0}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    sget-object v0, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->Companion:Lׅ/oj0;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/preference/LicenseStatusPref;->X()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
