.class public final synthetic Lׅ/iq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/preference/NumberListPreference;

.field public final synthetic B:Lׅ/lo1;

.field public final synthetic X:I

.field public final synthetic x:Landroid/preference/Preference;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lׅ/lo1;Lcom/maxmpz/audioplayer/preference/NumberListPreference;ILandroid/preference/Preference;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/iq1;->B:Lׅ/lo1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/iq1;->A:Lcom/maxmpz/audioplayer/preference/NumberListPreference;

    .line 7
    .line 8
    iput p3, p0, Lׅ/iq1;->X:I

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/iq1;->x:Landroid/preference/Preference;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/iq1;->y:Ljava/lang/Object;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/iq1;->A:Lcom/maxmpz/audioplayer/preference/NumberListPreference;

    .line 2
    .line 3
    iget v1, p0, Lׅ/iq1;->X:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->setValue(I)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/iq1;->B:Lׅ/lo1;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lׅ/lo1;->V(Lcom/maxmpz/audioplayer/preference/NumberListPreference;)V

    .line 11
    .line 12
    .line 13
    sget-boolean v0, Lׅ/r9;->х:Z

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const-string v0, "volume_popup"

    .line 19
    .line 20
    iget-object v3, v1, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 21
    .line 22
    invoke-virtual {v3, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v3, Lׅ/p20;->f:Lׅ/pt1;

    .line 27
    .line 28
    iget v3, v3, Lׅ/zf0;->А:I

    .line 29
    .line 30
    if-lez v3, :cond_0

    .line 31
    .line 32
    check-cast v0, Landroid/preference/TwoStatePreference;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 35
    .line 36
    .line 37
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 38
    .line 39
    const/16 v3, 0x15

    .line 40
    .line 41
    if-eq v0, v3, :cond_2

    .line 42
    .line 43
    const/16 v3, 0x17

    .line 44
    .line 45
    if-ne v0, v3, :cond_1

    .line 46
    .line 47
    sget-boolean v0, Lׅ/p31;->В:Z

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, v1, Lׅ/yq1;->i:Lׅ/nq1;

    .line 53
    .line 54
    iget-object v2, p0, Lׅ/iq1;->x:Landroid/preference/Preference;

    .line 55
    .line 56
    iget-object v3, p0, Lׅ/iq1;->y:Ljava/lang/Object;

    .line 57
    .line 58
    invoke-virtual {v0, v2, v3}, Lׅ/nq1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    iget-object v0, v1, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 62
    .line 63
    iget-object v1, v1, Lׅ/yq1;->e:Lׅ/jq1;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    :goto_0
    invoke-virtual {v1, v2}, Lׅ/yq1;->k(Z)V

    .line 70
    .line 71
    .line 72
    return-void
.end method
