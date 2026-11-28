.class public final synthetic Lׅ/xo1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/zo1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/zo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/xo1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xo1;->A:Lׅ/zo1;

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
    .locals 3

    .line 1
    iget v0, p0, Lׅ/xo1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/xo1;->A:Lׅ/zo1;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/yq1;->e()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Lׅ/xo1;->A:Lׅ/zo1;

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    iput v1, v0, Lׅ/zo1;->F:I

    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Lׅ/xo1;->A:Lׅ/zo1;

    .line 19
    .line 20
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 21
    .line 22
    const-string v2, "dvc_enabled"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Landroid/preference/TwoStatePreference;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-virtual {v1, v2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-virtual {v0}, Lׅ/yq1;->e()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_2
    iget-object v0, p0, Lׅ/xo1;->A:Lׅ/zo1;

    .line 41
    .line 42
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 43
    .line 44
    const-string v2, "compensate_dvc_vol"

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroid/preference/TwoStatePreference;

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    sget-object v2, Lׅ/p20;->u2:Lׅ/mt1;

    .line 55
    .line 56
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 57
    .line 58
    xor-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 61
    .line 62
    .line 63
    :cond_1
    invoke-virtual {v0}, Lׅ/yq1;->e()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
