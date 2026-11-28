.class public final Lׅ/vq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/yq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/vq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/vq1;->B:Lׅ/yq1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 6

    .line 1
    iget v0, p0, Lׅ/vq1;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/vq1;->B:Lׅ/yq1;

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lׅ/hq1;

    .line 11
    .line 12
    iget-object v0, v2, Lׅ/hq1;->m:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Landroid/content/SharedPreferences;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    check-cast p2, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    xor-int/lit8 v5, p2, 0x1

    .line 33
    .line 34
    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 39
    .line 40
    .line 41
    xor-int/2addr p2, v3

    .line 42
    iget-object v0, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const-string p1, ""

    .line 52
    .line 53
    :goto_0
    const-string v2, "pref switch"

    .line 54
    .line 55
    invoke-static {v0, v2, p2, p1, v1}, Lcom/maxmpz/milk/scanner/MilkScanService;->В(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    :cond_1
    return v3

    .line 59
    :pswitch_0
    iget-object p1, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 60
    .line 61
    const p2, 0x7f0d0034

    .line 62
    .line 63
    .line 64
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const p2, 0x7f0d00d6

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-interface {p1, p2, v1, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return v3

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
