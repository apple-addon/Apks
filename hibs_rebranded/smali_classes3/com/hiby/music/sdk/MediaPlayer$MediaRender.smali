.class public abstract Lcom/hiby/music/sdk/MediaPlayer$MediaRender;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "MediaRender"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public abstract devices()I
.end method

.method public abstract displayName()Ljava/lang/String;
.end method

.method public abstract enableForceRate(Z)V
.end method

.method public abstract enableVolCtrl(ZZ)V
.end method

.method public abstract forceSampleRate(I)V
.end method

.method public abstract getCurVolLevel()I
.end method

.method public abstract getForceRate()I
.end method

.method public abstract getMaxVolLevel()I
.end method

.method public abstract getSupportRateList()[I
.end method

.method public abstract hasHwVolCtrl()Z
.end method

.method public abstract hasVolCtrl()Z
.end method

.method public abstract id()Ljava/lang/String;
.end method

.method public abstract init()V
.end method

.method public abstract isEnable()Z
.end method

.method public abstract isForceRateEnable()Z
.end method

.method public abstract isVolCtrlEnable()Z
.end method

.method public abstract setCurVolLevel(I)V
.end method

.method public abstract volDown()V
.end method

.method public abstract volUp()V
.end method
