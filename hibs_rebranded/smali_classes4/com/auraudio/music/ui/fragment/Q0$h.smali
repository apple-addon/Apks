.class public Lcom/auraudio/music/ui/fragment/Q0$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/Q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Q0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Q0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$h;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$h;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/Q0;->G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$h;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/Q0;->F1(Lcom/auraudio/music/ui/fragment/Q0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    add-int/lit8 p3, p3, -0x1

    .line 18
    .line 19
    invoke-virtual {p1, p3}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->getItem(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsDownloaded(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Q0$h;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 32
    .line 33
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsHaveNewVersion(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_0

    .line 42
    .line 43
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Q0$h;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 44
    .line 45
    invoke-static {p2, p1}, Lcom/auraudio/music/ui/fragment/Q0;->w1(Lcom/auraudio/music/ui/fragment/Q0;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance p2, Ljava/lang/Thread;

    .line 50
    .line 51
    new-instance p3, Lcom/auraudio/music/ui/fragment/Q0$f;

    .line 52
    .line 53
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/Q0$h;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 54
    .line 55
    invoke-direct {p3, p4, p1}, Lcom/auraudio/music/ui/fragment/Q0$f;-><init>(Lcom/auraudio/music/ui/fragment/Q0;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 56
    .line 57
    .line 58
    invoke-direct {p2, p3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 62
    .line 63
    .line 64
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/Q0$h;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 77
    .line 78
    invoke-virtual {p4, p2, p3, p1}, Lcom/auraudio/music/ui/fragment/Q0;->T1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
