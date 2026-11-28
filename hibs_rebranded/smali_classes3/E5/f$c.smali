.class public LE5/f$c;
.super Lo4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE5/f;->s(Li4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LE5/f;


# direct methods
.method public constructor <init>(LE5/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE5/f$c;->a:LE5/f;

    .line 2
    .line 3
    invoke-direct {p0}, Lo4/b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Li4/a;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Li4/a;->b()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsDownloaded_new(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->isFromLocalCopy()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->getHelper()Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, LE5/f$c$a;

    .line 24
    .line 25
    invoke-direct {v2, p0, p1}, LE5/f$c$a;-><init>(LE5/f$c;Li4/a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->setDownLoadLisenter(Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;)Lcom/auraudio/music/helpers/PluginDownloadHelper;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, v0}, Lcom/auraudio/music/helpers/PluginDownloadHelper;->downloadPlugin(Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p1, Li4/a;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 39
    .line 40
    invoke-virtual {p1}, Li4/a;->c()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {v2, v0}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsHaveNewVersion(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    iget-object p1, p0, LE5/f$c;->a:LE5/f;

    .line 55
    .line 56
    invoke-static {p1, v0, v1}, LE5/f;->z(LE5/f;Lcom/auraudio/music/tools/DspPluginItemInfo;I)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object v0, p0, LE5/f$c;->a:LE5/f;

    .line 61
    .line 62
    invoke-static {v0, p1}, LE5/f;->y(LE5/f;Li4/a;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void
.end method
