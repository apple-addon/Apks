.class Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AudioFocusChangeListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;


# direct methods
.method private constructor <init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;-><init>(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;)V

    return-void
.end method


# virtual methods
.method public onAudioFocusChange(I)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onAudioFocusChange: focusChange: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "RoonOtHbTrackUtils"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    const/4 v0, -0x3

    .line 24
    if-eq p1, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, -0x2

    .line 27
    if-eq p1, v0, :cond_2

    .line 28
    .line 29
    const/4 v0, -0x1

    .line 30
    const/4 v2, 0x0

    .line 31
    if-eq p1, v0, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    if-eq p1, v0, :cond_0

    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v2, "onAudioFocusChange: "

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 58
    .line 59
    invoke-static {p1, v2}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$1302(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Z)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils$AudioFocusChangeListener;->this$0:Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->access$1302(Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;Z)Z

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    return-void
.end method
