.class public final synthetic Lׅ/jp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/zp1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/zp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/jp1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/jp1;->B:Lׅ/zp1;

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
    .locals 9

    .line 1
    iget v0, p0, Lׅ/jp1;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    instance-of v0, p2, Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    iget-object v1, p0, Lׅ/jp1;->B:Lׅ/zp1;

    .line 12
    .line 13
    invoke-static {v1, v0}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 14
    .line 15
    .line 16
    iget v0, v1, Lׅ/zp1;->J:I

    .line 17
    .line 18
    check-cast p2, Ljava/lang/String;

    .line 19
    .line 20
    iget-object v2, v1, Lׅ/zp1;->L:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {v0, p2, v2}, Lׅ/z10;->j(ILjava/lang/String;Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    iget v4, v1, Lׅ/zp1;->J:I

    .line 29
    .line 30
    iget-object v5, v1, Lׅ/zp1;->L:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v6, 0x1

    .line 33
    const/16 v8, 0x1f4

    .line 34
    .line 35
    const-string v2, "SettingsHelperAudioOutputDeviceOpts"

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    move-object v7, p1

    .line 39
    invoke-virtual/range {v1 .. v8}, Lׅ/dp1;->b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :pswitch_0
    move-object v7, p1

    .line 45
    iget-object p1, p0, Lׅ/jp1;->B:Lׅ/zp1;

    .line 46
    .line 47
    const/16 p2, 0x64

    .line 48
    .line 49
    invoke-virtual {p1, p2, v7}, Lׅ/zp1;->g0(ILandroid/preference/Preference;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    const/4 p1, 0x1

    .line 53
    return p1

    .line 54
    :pswitch_1
    move-object v7, p1

    .line 55
    const/4 p1, 0x5

    .line 56
    iget-object p2, p0, Lׅ/jp1;->B:Lׅ/zp1;

    .line 57
    .line 58
    invoke-static {p2, p1}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 59
    .line 60
    .line 61
    const/16 p1, 0x64

    .line 62
    .line 63
    invoke-virtual {p2, p1, v7}, Lׅ/zp1;->g0(ILandroid/preference/Preference;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
