.class public final synthetic Lׅ/to1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/zo1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/zo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/to1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/to1;->B:Lׅ/zo1;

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
    iget p1, p0, Lׅ/to1;->В:I

    .line 2
    .line 3
    const p2, 0x7f08021e

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0805b4

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lׅ/to1;->B:Lׅ/zo1;

    .line 14
    .line 15
    iget-object p1, v2, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 16
    .line 17
    const v3, 0x7f08058d

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    sget-object p2, Lׅ/p20;->u2:Lׅ/mt1;

    .line 33
    .line 34
    iget-boolean p2, p2, Lׅ/hh;->А:Z

    .line 35
    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    const p2, 0x7f080217

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const p2, 0x7f080246

    .line 43
    .line 44
    .line 45
    :goto_0
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    new-instance v7, Lׅ/xo1;

    .line 50
    .line 51
    invoke-direct {v7, v2, v1}, Lׅ/xo1;-><init>(Lׅ/zo1;I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual/range {v2 .. v7}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    return v1

    .line 58
    :pswitch_0
    sget-object p1, Lׅ/p20;->H:Lׅ/mt1;

    .line 59
    .line 60
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 61
    .line 62
    const/4 v2, 0x1

    .line 63
    iget-object v3, p0, Lׅ/to1;->B:Lׅ/zo1;

    .line 64
    .line 65
    if-nez p1, :cond_1

    .line 66
    .line 67
    iget-object p1, v3, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 68
    .line 69
    const v4, 0x7f08059c

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    const p2, 0x7f0805b7

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    new-instance v8, Lׅ/xo1;

    .line 92
    .line 93
    invoke-direct {v8, v3, v2}, Lׅ/xo1;-><init>(Lׅ/zo1;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual/range {v3 .. v8}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_1
    invoke-virtual {v3}, Lׅ/yq1;->e()V

    .line 101
    .line 102
    .line 103
    const/4 v1, 0x1

    .line 104
    :goto_1
    return v1

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
