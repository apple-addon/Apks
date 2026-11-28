.class public final synthetic Lׅ/eo1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/eo1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/eo1;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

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
    .locals 13

    .line 1
    iget v0, p0, Lׅ/eo1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/eo1;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 7
    .line 8
    const-string v1, "pref vis_full_rescan"

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {v0, v1, v2}, Lcom/maxmpz/milk/scanner/MilkScanService;->B(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    iget-object v3, p0, Lׅ/eo1;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 16
    .line 17
    sget-boolean v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const-string v4, "pref erase_and_rescan"

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v7, 0x1

    .line 24
    const/4 v8, 0x1

    .line 25
    const/4 v9, 0x0

    .line 26
    const/4 v10, 0x0

    .line 27
    const/4 v11, 0x0

    .line 28
    const/4 v12, 0x1

    .line 29
    invoke-static/range {v3 .. v12}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_1
    iget-object v0, p0, Lׅ/eo1;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 34
    .line 35
    const v1, 0x7f0d0036

    .line 36
    .line 37
    .line 38
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v1, 0x0

    .line 43
    const/4 v2, 0x0

    .line 44
    const v3, 0x7f0d0425

    .line 45
    .line 46
    .line 47
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_2
    iget-object v0, p0, Lׅ/eo1;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 52
    .line 53
    sget-object v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const/high16 v2, 0x4000000

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->finish()V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_3
    iget-object v0, p0, Lׅ/eo1;->A:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 72
    .line 73
    sget-object v1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->c:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->Х()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
