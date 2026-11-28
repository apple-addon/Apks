.class public final synthetic Lׅ/hu1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/js1;

.field public final synthetic А:Lcom/auris/audioplayer/preference/SettingsActivity;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/js1;Lcom/auris/audioplayer/preference/SettingsActivity;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/hu1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/hu1;->B:Lׅ/js1;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/hu1;->А:Lcom/auris/audioplayer/preference/SettingsActivity;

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
    .locals 7

    .line 1
    iget p1, p0, Lׅ/hu1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/hu1;->А:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 7
    .line 8
    const v0, 0x7f08078d

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const v1, 0x7f08078e

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const v1, 0x7f080825

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    new-instance v6, Lׅ/rp1;

    .line 34
    .line 35
    const/4 v0, 0x4

    .line 36
    invoke-direct {v6, p1, v0}, Lׅ/rp1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;I)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lׅ/hu1;->B:Lׅ/js1;

    .line 40
    .line 41
    invoke-virtual/range {v1 .. v6}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :pswitch_0
    const p1, 0x7f080539

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lׅ/hu1;->А:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const v1, 0x7f08076b

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v1, "<br><br>"

    .line 71
    .line 72
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const v1, 0x7f08076a

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    const p1, 0x7f080825

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    const p1, 0x7f080001

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    new-instance v6, Lׅ/rp1;

    .line 108
    .line 109
    const/4 p1, 0x3

    .line 110
    invoke-direct {v6, v0, p1}, Lׅ/rp1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;I)V

    .line 111
    .line 112
    .line 113
    iget-object v1, p0, Lׅ/hu1;->B:Lׅ/js1;

    .line 114
    .line 115
    invoke-virtual/range {v1 .. v6}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
