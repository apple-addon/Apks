.class public Lcom/maxmpz/audioplayer/preference/SkinRestoreDefaultPreference;
.super Lcom/maxmpz/audioplayer/preference/SkinActionPreference;
.source "_"


# instance fields
.field public x:Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0806c7

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setTitle(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lׅ/f71;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    check-cast v0, Lׅ/f71;

    .line 16
    .line 17
    invoke-interface {v0}, Lׅ/f71;->getPrefHost()Lׅ/g71;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    new-instance v3, Lׅ/t0;

    .line 24
    .line 25
    const/16 v1, 0x14

    .line 26
    .line 27
    invoke-direct {v3, v1, p0}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    move-object v1, v0

    .line 32
    check-cast v1, Lׅ/yq1;

    .line 33
    .line 34
    const v2, 0x7f0806c8

    .line 35
    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-virtual/range {v1 .. v6}, Lׅ/yq1;->m(ILjava/lang/Runnable;Ljava/lang/Runnable;IZ)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public setSkinOptions(Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->setSkinInfo(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/maxmpz/audioplayer/preference/SkinRestoreDefaultPreference;->x:Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 5
    .line 6
    return-void
.end method
