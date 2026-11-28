.class public LE5/f$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/DspUpgradeNewHelper$DspUpgradeHelperListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE5/f;->t(Lcom/auraudio/music/tools/DspPluginItemInfo;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/DspPluginItemInfo;

.field public final synthetic b:I

.field public final synthetic c:LE5/f;


# direct methods
.method public constructor <init>(LE5/f;Lcom/auraudio/music/tools/DspPluginItemInfo;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LE5/f$f;->c:LE5/f;

    .line 2
    .line 3
    iput-object p2, p0, LE5/f$f;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 4
    .line 5
    iput p3, p0, LE5/f$f;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public Failed()V
    .locals 2

    .line 1
    iget-object v0, p0, LE5/f$f;->c:LE5/f;

    .line 2
    .line 3
    invoke-static {v0}, LE5/f;->x(LE5/f;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x65

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public Success()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, LE5/f$f;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 11
    .line 12
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, "Version"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, LE5/f$f;->a:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getVersionNumber()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v3, p0, LE5/f$f;->c:LE5/f;

    .line 35
    .line 36
    invoke-static {v3}, LE5/f;->v(LE5/f;)Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/16 v1, 0x64

    .line 48
    .line 49
    iput v1, v0, Landroid/os/Message;->what:I

    .line 50
    .line 51
    new-instance v1, Landroid/os/Bundle;

    .line 52
    .line 53
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v2, "itemPosition"

    .line 57
    .line 58
    iget v3, p0, LE5/f$f;->b:I

    .line 59
    .line 60
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, LE5/f$f;->c:LE5/f;

    .line 67
    .line 68
    invoke-static {v1}, LE5/f;->x(LE5/f;)Landroid/os/Handler;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 73
    .line 74
    .line 75
    return-void
.end method
