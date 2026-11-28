.class public Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$b;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$b;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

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
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppInstalledInfo;->isAddAppButton()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$b;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->u1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)LD4/a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, LD4/a;->G0()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment$b;->a:Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;

    .line 30
    .line 31
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->w1(Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;)Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/tools/AppInstalledInfo;->getPackage_name()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p2, p3, p1}, Lcom/auraudio/music/ui/fragment/AppInstalledListFragment;->A1(Landroid/content/Context;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method
