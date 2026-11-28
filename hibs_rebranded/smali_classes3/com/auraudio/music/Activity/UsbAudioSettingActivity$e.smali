.class public Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/UsbAudioSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0295

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const v0, 0x7f0a09a4

    .line 11
    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const v0, 0x7f0a09ac

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 24
    .line 25
    const-class v1, Lcom/auraudio/music/Activity/Activity3/UsbSpeedSettingActivity;

    .line 26
    .line 27
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance p1, Landroid/content/Intent;

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 39
    .line 40
    const-class v1, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

    .line 41
    .line 42
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$e;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->y3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method
