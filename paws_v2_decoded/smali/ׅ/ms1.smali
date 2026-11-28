.class public final synthetic Lׅ/ms1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/ko1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ko1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ms1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ms1;->B:Lׅ/ko1;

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
    iget p1, p0, Lׅ/ms1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lׅ/ns1;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object v1, p0, Lׅ/ms1;->B:Lׅ/ko1;

    .line 10
    .line 11
    invoke-direct {p1, v1, v0}, Lׅ/ns1;-><init>(Lׅ/ko1;I)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v2, p1, v0}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 16
    .line 17
    .line 18
    :goto_0
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :pswitch_0
    iget-object p1, p0, Lׅ/ms1;->B:Lׅ/ko1;

    .line 21
    .line 22
    iget-object v0, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    const/4 v5, 0x0

    .line 26
    const-string v1, "pref rescan_lyrics_tags"

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-static/range {v0 .. v5}, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->B(Landroid/content/Context;Ljava/lang/String;ZZZI)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
