.class public final Lׅ/gs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/js1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/js1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/gs1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/gs1;->B:Lׅ/js1;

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
    .locals 5

    .line 1
    iget v0, p0, Lׅ/gs1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/gs1;->B:Lׅ/js1;

    .line 7
    .line 8
    check-cast v0, Lׅ/vr1;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/vr1;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroid/content/SharedPreferences;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    check-cast p2, Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    xor-int/lit8 v4, p2, 0x1

    .line 32
    .line 33
    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 38
    .line 39
    .line 40
    xor-int/2addr p2, v2

    .line 41
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const-string p1, ""

    .line 51
    .line 52
    :goto_0
    const/4 v1, 0x0

    .line 53
    const-string v3, "pref switch"

    .line 54
    .line 55
    invoke-static {v0, v3, p2, p1, v1}, Lcom/auris/milk/scanner/MilkScanService;->В(Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    :cond_1
    return v2

    .line 59
    :pswitch_0
    iget-object p1, p0, Lׅ/gs1;->B:Lׅ/js1;

    .line 60
    .line 61
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 62
    .line 63
    const p2, 0x7f0d0034

    .line 64
    .line 65
    .line 66
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const/4 p2, 0x0

    .line 71
    const/4 v0, 0x0

    .line 72
    const v1, 0x7f0d00d6

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const/4 p1, 0x1

    .line 79
    return p1

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
