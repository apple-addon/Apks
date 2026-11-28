.class public Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;->onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d$a;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d$a;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->A3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d$a;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;

    .line 10
    .line 11
    iget-object v1, v1, Lcom/auraudio/music/Activity/UsbAudioSettingActivity$d;->a:Lcom/auraudio/music/Activity/UsbAudioSettingActivity;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/auraudio/music/Activity/UsbAudioSettingActivity;->z3(Lcom/auraudio/music/Activity/UsbAudioSettingActivity;)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
