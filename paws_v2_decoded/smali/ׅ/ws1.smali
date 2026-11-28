.class public final synthetic Lׅ/ws1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/yq1;

.field public final synthetic А:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yq1;Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/ws1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ws1;->B:Lׅ/yq1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/ws1;->А:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 9

    .line 1
    iget p1, p0, Lׅ/ws1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const v1, 0x7f0808c4

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Lׅ/ws1;->А:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    const p1, 0x7f080822

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const v3, 0x7f080823

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    new-instance v8, Lׅ/eo1;

    .line 35
    .line 36
    const/4 p1, 0x4

    .line 37
    invoke-direct {v8, v2, p1}, Lׅ/eo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 38
    .line 39
    .line 40
    iget-object v3, p0, Lׅ/ws1;->B:Lׅ/yq1;

    .line 41
    .line 42
    invoke-virtual/range {v3 .. v8}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 43
    .line 44
    .line 45
    return v0

    .line 46
    :pswitch_0
    const p1, 0x7f0805c4

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    new-instance p1, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const v3, 0x7f080800

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v3, "<br><br>"

    .line 69
    .line 70
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const v3, 0x7f0807ff

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    const p1, 0x7f080001

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    new-instance v8, Lׅ/eo1;

    .line 103
    .line 104
    const/4 p1, 0x3

    .line 105
    invoke-direct {v8, v2, p1}, Lׅ/eo1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 106
    .line 107
    .line 108
    iget-object v3, p0, Lׅ/ws1;->B:Lׅ/yq1;

    .line 109
    .line 110
    invoke-virtual/range {v3 .. v8}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 111
    .line 112
    .line 113
    return v0

    .line 114
    nop

    .line 115
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
