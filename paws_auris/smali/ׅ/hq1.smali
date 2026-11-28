.class public final synthetic Lׅ/hq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/nq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/nq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/hq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/hq1;->B:Lׅ/nq1;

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
    iget p1, p0, Lׅ/hq1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/hq1;->B:Lׅ/nq1;

    .line 7
    .line 8
    iget-object p1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const p2, 0x7f080502

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const p2, 0x7f080529

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const p2, 0x7f0801b7

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    sget-object p2, Lׅ/b40;->t2:Lׅ/xu1;

    .line 32
    .line 33
    iget-boolean p2, p2, Lׅ/ih;->А:Z

    .line 34
    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    const p2, 0x7f0801b0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const p2, 0x7f0801da

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    new-instance v5, Lׅ/lq1;

    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    invoke-direct {v5, v0, p1}, Lׅ/lq1;-><init>(Lׅ/nq1;I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual/range {v0 .. v5}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    return p1

    .line 58
    :pswitch_0
    sget-object p1, Lׅ/b40;->Н:Lׅ/xu1;

    .line 59
    .line 60
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 61
    .line 62
    iget-object v0, p0, Lׅ/hq1;->B:Lׅ/nq1;

    .line 63
    .line 64
    if-nez p1, :cond_1

    .line 65
    .line 66
    iget-object p1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 67
    .line 68
    const p2, 0x7f080511

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const p2, 0x7f080529

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const p2, 0x7f0801b7

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    const p2, 0x7f08052c

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    new-instance v5, Lׅ/lq1;

    .line 97
    .line 98
    const/4 p1, 0x1

    .line 99
    invoke-direct {v5, v0, p1}, Lׅ/lq1;-><init>(Lׅ/nq1;I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual/range {v0 .. v5}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 103
    .line 104
    .line 105
    const/4 p1, 0x0

    .line 106
    goto :goto_1

    .line 107
    :cond_1
    invoke-virtual {v0}, Lׅ/js1;->a()V

    .line 108
    .line 109
    .line 110
    const/4 p1, 0x1

    .line 111
    :goto_1
    return p1

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
