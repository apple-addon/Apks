.class public Lcom/auraudio/music/ui/fragment/AppOlineListFragment$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/AppOlineListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$d;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$d;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->u1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;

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
    check-cast p1, Lcom/auraudio/music/tools/AppOnlineInfo;

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$d;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 14
    .line 15
    invoke-static {p2, p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->z1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;Lcom/auraudio/music/tools/AppOnlineInfo;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1
.end method
