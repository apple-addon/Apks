.class public Lcom/auraudio/music/tools/AudioFocusTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/AudioFocusTool$AudioListener;
    }
.end annotation


# instance fields
.field private logger:Lorg/apache/log4j/Logger;

.field private mAudioFocusChangeListener:Landroid/media/AudioManager$OnAudioFocusChangeListener;

.field private mAudioManager:Landroid/media/AudioManager;

.field private mContext:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/auraudio/music/tools/AudioFocusTool;

    .line 5
    .line 6
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->logger:Lorg/apache/log4j/Logger;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public releaseTheAudioFocus()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mAudioManager:Landroid/media/AudioManager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mAudioFocusChangeListener:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->abandonAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;)I

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public requestTheAudioFocus()I
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/tools/AudioFocusTool;->requestTheAudioFocus(Lcom/auraudio/music/tools/AudioFocusTool$AudioListener;)I

    move-result v0

    return v0
.end method

.method public requestTheAudioFocus(Lcom/auraudio/music/tools/AudioFocusTool$AudioListener;)I
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mAudioManager:Landroid/media/AudioManager;

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mContext:Landroid/content/Context;

    const-string v1, "audio"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    iput-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mAudioManager:Landroid/media/AudioManager;

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mAudioFocusChangeListener:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    if-nez v0, :cond_1

    .line 5
    new-instance v0, Lcom/auraudio/music/tools/AudioFocusTool$1;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/tools/AudioFocusTool$1;-><init>(Lcom/auraudio/music/tools/AudioFocusTool;Lcom/auraudio/music/tools/AudioFocusTool$AudioListener;)V

    iput-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mAudioFocusChangeListener:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    .line 6
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mAudioManager:Landroid/media/AudioManager;

    iget-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->mAudioFocusChangeListener:Landroid/media/AudioManager$OnAudioFocusChangeListener;

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1, v1}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    move-result p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioFocusTool;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "tag-n debug 9-28 AudioFocusTool requestTheAudioFocus result : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    return p1
.end method
