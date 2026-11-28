.class public Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "n"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$b;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;-><init>(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Lt5/G;->OnSaveMixerValueClick()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Lt5/G;->OnTuningChangeClick()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, Lt5/G;->OnRangeChangeClick()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity$n;->a:Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->M3(Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;)Lt5/G;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, Lt5/G;->OnImportExportClick()V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void

    .line 49
    :sswitch_data_0
    .sparse-switch
        0x7f0a0410 -> :sswitch_3
        0x7f0a0562 -> :sswitch_2
        0x7f0a0563 -> :sswitch_1
        0x7f0a0759 -> :sswitch_0
    .end sparse-switch
.end method
