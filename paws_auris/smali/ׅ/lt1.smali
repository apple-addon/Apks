.class public final Lׅ/lt1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/nt1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/nt1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/lt1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/lt1;->B:Lׅ/nt1;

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
    .locals 12

    .line 1
    iget p1, p0, Lׅ/lt1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lׅ/lt1;->B:Lׅ/nt1;

    .line 15
    .line 16
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 17
    .line 18
    const p2, 0x7f0d015b

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const v2, 0x7f0d0310

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    move-object v1, p0

    .line 32
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v1, p0

    .line 37
    :goto_0
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :pswitch_0
    move-object v1, p0

    .line 40
    iget-object p1, v1, Lׅ/lt1;->B:Lׅ/nt1;

    .line 41
    .line 42
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 43
    .line 44
    const p2, 0x7f0d0034

    .line 45
    .line 46
    .line 47
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/4 p2, 0x0

    .line 52
    const-string v0, "com.auris.audioplayer/decoder.ffmpeg"

    .line 53
    .line 54
    const v2, 0x7f0d050c

    .line 55
    .line 56
    .line 57
    invoke-interface {p1, v2, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :goto_1
    const/4 p1, 0x1

    .line 61
    return p1

    .line 62
    :pswitch_1
    move-object v1, p0

    .line 63
    iget-object p1, v1, Lׅ/lt1;->B:Lׅ/nt1;

    .line 64
    .line 65
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 66
    .line 67
    const p2, 0x7f0d015b

    .line 68
    .line 69
    .line 70
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    const/4 v10, 0x0

    .line 75
    const/4 v11, 0x0

    .line 76
    const v8, 0x7f0d0311

    .line 77
    .line 78
    .line 79
    const/4 v9, 0x0

    .line 80
    move-object v7, v1

    .line 81
    invoke-interface/range {v6 .. v11}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
