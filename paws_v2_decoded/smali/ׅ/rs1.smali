.class public final synthetic Lׅ/rs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/hq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/hq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/rs1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/rs1;->B:Lׅ/hq1;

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
    .locals 10

    .line 1
    iget p1, p0, Lׅ/rs1;->В:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v1, p0, Lׅ/rs1;->B:Lׅ/hq1;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    packed-switch p1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p1, Lׅ/qs1;

    .line 11
    .line 12
    invoke-direct {p1, v1, v2}, Lׅ/qs1;-><init>(Lׅ/hq1;I)V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v1, v3, p1, v0}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 17
    .line 18
    .line 19
    return v2

    .line 20
    :pswitch_0
    iget-object v4, p0, Lׅ/rs1;->B:Lׅ/hq1;

    .line 21
    .line 22
    iget-object p1, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 23
    .line 24
    const v0, 0x7f080822

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    const v1, 0x7f080823

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    const v1, 0x7f0808c4

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    new-instance v9, Lׅ/qs1;

    .line 50
    .line 51
    const/4 p1, 0x2

    .line 52
    invoke-direct {v9, v4, p1}, Lׅ/qs1;-><init>(Lׅ/hq1;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual/range {v4 .. v9}, Lׅ/yq1;->E(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    return v2

    .line 59
    :pswitch_1
    iget-object p1, v1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 60
    .line 61
    const-string v1, "pref vis_rescan"

    .line 62
    .line 63
    invoke-static {p1, v1, v0}, Lcom/maxmpz/milk/scanner/MilkScanService;->B(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 64
    .line 65
    .line 66
    return v2

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
