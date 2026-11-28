.class public final synthetic Lׅ/qs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/hq1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/hq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/qs1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/qs1;->A:Lׅ/hq1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/qs1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/qs1;->A:Lׅ/hq1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const-string v1, "pref vis_full_rescan"

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-static {v0, v1, v2}, Lcom/maxmpz/milk/scanner/MilkScanService;->B(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    iget-object v0, p0, Lׅ/qs1;->A:Lׅ/hq1;

    .line 18
    .line 19
    invoke-virtual {v0}, Lׅ/yq1;->h()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_1
    invoke-static {}, Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;->у()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lׅ/qs1;->A:Lׅ/hq1;

    .line 27
    .line 28
    iget-object v0, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 29
    .line 30
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lׅ/v02;->х()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
