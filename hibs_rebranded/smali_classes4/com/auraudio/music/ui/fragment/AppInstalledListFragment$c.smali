.class public Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$c;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)Z"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$c;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->t1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppInstalledInfo;->isSystemApp()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$c;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppInstalledInfo;->getPackage_name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p2, p1}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->x1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$c;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->y1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)Landroid/app/Activity;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string p2, "\u7cfb\u7edfApp\u4e0d\u80fd\u5378\u8f7d"

    .line 36
    .line 37
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    const/4 p1, 0x1

    .line 41
    return p1
.end method
