.class Lcom/auraudio/music/tools/AudioOptionTool$29;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/A$g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->initUI(Landroid/content/Context;Landroid/view/View;LP6/A;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public cancelDialog()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$2700()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->removeOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
