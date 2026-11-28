.class public Lcom/auraudio/music/ui/fragment/S0$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AbsListView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/S0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/S0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/S0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$i;->a:Lcom/auraudio/music/ui/fragment/S0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/S0;Lcom/auraudio/music/ui/fragment/S0$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/S0$i;-><init>(Lcom/auraudio/music/ui/fragment/S0;)V

    return-void
.end method


# virtual methods
.method public onScroll(Landroid/widget/AbsListView;III)V
    .locals 0

    return-void
.end method

.method public onScrollStateChanged(Landroid/widget/AbsListView;I)V
    .locals 1

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    sput p1, Lcom/auraudio/music/ui/fragment/S0;->M:I

    .line 19
    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$i;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/S0;->b:Landroid/widget/ListView;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    sput p1, Lcom/auraudio/music/ui/fragment/S0;->L:I

    .line 31
    .line 32
    :cond_1
    return-void
.end method
