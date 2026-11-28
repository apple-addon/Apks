.class public final synthetic Lׅ/cu1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/vr1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/vr1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/cu1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/cu1;->B:Lׅ/vr1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 6

    .line 1
    iget p1, p0, Lׅ/cu1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lׅ/bu1;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iget-object v1, p0, Lׅ/cu1;->B:Lׅ/vr1;

    .line 10
    .line 11
    invoke-direct {p1, v1, v0}, Lׅ/bu1;-><init>(Lׅ/vr1;I)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, v2, p1, v0}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 17
    .line 18
    .line 19
    :goto_0
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :pswitch_0
    iget-object v0, p0, Lׅ/cu1;->B:Lׅ/vr1;

    .line 22
    .line 23
    iget-object p1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 24
    .line 25
    const v1, 0x7f08078d

    .line 26
    .line 27
    .line 28
    const v2, 0x7f08078d

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const v3, 0x7f08078e

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const v4, 0x7f080825

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v5, Lׅ/bu1;

    .line 54
    .line 55
    const/4 v2, 0x2

    .line 56
    invoke-direct {v5, v0, v2}, Lׅ/bu1;-><init>(Lׅ/vr1;I)V

    .line 57
    .line 58
    .line 59
    move-object v2, v3

    .line 60
    move-object v3, v4

    .line 61
    move-object v4, p1

    .line 62
    invoke-virtual/range {v0 .. v5}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :pswitch_1
    iget-object p1, p0, Lׅ/cu1;->B:Lׅ/vr1;

    .line 67
    .line 68
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 69
    .line 70
    const-string v0, "pref vis_rescan"

    .line 71
    .line 72
    const/4 v1, 0x0

    .line 73
    invoke-static {p1, v0, v1}, Lcom/auris/milk/scanner/MilkScanService;->B(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
