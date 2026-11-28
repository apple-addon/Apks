.class public final Lׅ/zr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/cs1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/cs1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/zr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/zr1;->B:Lׅ/cs1;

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
    .locals 7

    .line 1
    iget v0, p0, Lׅ/zr1;->В:I

    .line 2
    .line 3
    const v2, 0x7f0d015b

    .line 4
    .line 5
    .line 6
    const/4 v6, 0x1

    .line 7
    iget-object v3, p0, Lׅ/zr1;->B:Lׅ/cs1;

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object v0, p2

    .line 13
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 22
    .line 23
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const v2, 0x7f0d0310

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    move-object v1, p0

    .line 34
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return v6

    .line 38
    :pswitch_0
    iget-object v0, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 39
    .line 40
    const v1, 0x7f0d0034

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x0

    .line 48
    const-string v2, "com.maxmpz.audioplayer/decoder.ffmpeg"

    .line 49
    .line 50
    const v3, 0x7f0d050c

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return v6

    .line 57
    :pswitch_1
    iget-object v0, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 58
    .line 59
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const/4 v4, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    const v2, 0x7f0d0311

    .line 66
    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    move-object v1, p0

    .line 70
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return v6

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
