.class public final synthetic Lׅ/ls1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/ko1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/ko1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ls1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ls1;->B:Lׅ/ko1;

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
    .locals 10

    .line 1
    iget p1, p0, Lׅ/ls1;->В:I

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    packed-switch p1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lׅ/ls1;->B:Lׅ/ko1;

    .line 8
    .line 9
    iget-object v0, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 10
    .line 11
    sget-boolean p1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v1, "pref lrc_scan"

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v9, 0x1

    .line 23
    invoke-static/range {v0 .. v9}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 24
    .line 25
    .line 26
    return p2

    .line 27
    :pswitch_0
    iget-object p1, p0, Lׅ/ls1;->B:Lׅ/ko1;

    .line 28
    .line 29
    iget-object v0, p1, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v1, Lׅ/jq1;

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    invoke-direct {v1, p1, v2}, Lׅ/jq1;-><init>(Lׅ/yq1;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    new-instance v1, Lׅ/ns1;

    .line 41
    .line 42
    invoke-direct {v1, p1, p2}, Lׅ/ns1;-><init>(Lׅ/ko1;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 46
    .line 47
    .line 48
    return p2

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
