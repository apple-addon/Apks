.class Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/lhdc/SmartLHDC;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "VolumeChange"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;->this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;->this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$000(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)Landroid/media/AudioManager;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x3

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;->this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$100()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "audio"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/media/AudioManager;

    .line 23
    .line 24
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$002(Lcom/hiby/music/sdk/lhdc/SmartLHDC;Landroid/media/AudioManager;)Landroid/media/AudioManager;

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;->this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$000(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)Landroid/media/AudioManager;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p2}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$202(Lcom/hiby/music/sdk/lhdc/SmartLHDC;I)I

    .line 38
    .line 39
    .line 40
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;->this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$200(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-lez p1, :cond_1

    .line 47
    .line 48
    iget-object p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;->this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$000(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)Landroid/media/AudioManager;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1, p2}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    iget-object p2, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;->this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 59
    .line 60
    invoke-static {p2}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$300(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-eq p1, p2, :cond_1

    .line 65
    .line 66
    iget-object p2, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;->this$0:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 67
    .line 68
    mul-int/lit8 p1, p1, 0x64

    .line 69
    .line 70
    invoke-static {p2}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->access$200(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    div-int/2addr p1, v0

    .line 75
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->setVolume(I)I

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method
