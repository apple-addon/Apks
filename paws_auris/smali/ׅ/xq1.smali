.class public final synthetic Lׅ/xq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Lׅ/nr1;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/j30;


# direct methods
.method public synthetic constructor <init>(ILׅ/j30;Lׅ/nr1;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/xq1;->B:I

    iput-object p3, p0, Lׅ/xq1;->A:Lׅ/nr1;

    iput-object p2, p0, Lׅ/xq1;->X:Lׅ/j30;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/j30;Lׅ/nr1;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lׅ/xq1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/xq1;->X:Lׅ/j30;

    iput-object p2, p0, Lׅ/xq1;->A:Lׅ/nr1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/xq1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/auris/audioplayer/preference/TagListPreference;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/xq1;->X:Lׅ/j30;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/j30;->q:Lׅ/ti0;

    .line 11
    .line 12
    iget v1, v1, Lׅ/qg0;->А:I

    .line 13
    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p1, v1}, Lcom/auris/audioplayer/preference/TagListPreference;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lׅ/cr1;

    .line 22
    .line 23
    iget-object v2, p0, Lׅ/xq1;->A:Lׅ/nr1;

    .line 24
    .line 25
    invoke-direct {v1, v0, v2}, Lׅ/cr1;-><init>(Lׅ/j30;Lׅ/nr1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 29
    .line 30
    .line 31
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iget-object v0, p0, Lׅ/xq1;->X:Lׅ/j30;

    .line 41
    .line 42
    if-lez p1, :cond_1

    .line 43
    .line 44
    iget-object v1, v0, Lׅ/j30;->z:Lׅ/ti0;

    .line 45
    .line 46
    iget v2, v1, Lׅ/qg0;->А:I

    .line 47
    .line 48
    if-ne v2, p1, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {v1, p1}, Lׅ/qg0;->у(I)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 55
    iget-object v1, v0, Lׅ/j30;->w:Lׅ/qi0;

    .line 56
    .line 57
    invoke-virtual {v1, p1}, Lׅ/ih;->у(Z)V

    .line 58
    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    invoke-virtual {v0, p1}, Lׅ/y40;->С(Z)V

    .line 62
    .line 63
    .line 64
    const-string p1, "set_codec_sr"

    .line 65
    .line 66
    iget-object v0, p0, Lׅ/xq1;->A:Lׅ/nr1;

    .line 67
    .line 68
    iget-object v1, v0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 69
    .line 70
    invoke-virtual {v1, p1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const/4 v1, 0x5

    .line 75
    invoke-static {v0, v1}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 76
    .line 77
    .line 78
    const/16 v1, 0x64

    .line 79
    .line 80
    invoke-virtual {v0, v1, p1}, Lׅ/nr1;->b0(ILandroid/preference/Preference;)V

    .line 81
    .line 82
    .line 83
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p1

    .line 86
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iget-object v0, p0, Lׅ/xq1;->A:Lׅ/nr1;

    .line 93
    .line 94
    iget-object v1, p0, Lׅ/xq1;->X:Lׅ/j30;

    .line 95
    .line 96
    invoke-static {v0, v1, p1}, Lׅ/nr1;->W(Lׅ/nr1;Lׅ/j30;Z)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    return-object p1

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
