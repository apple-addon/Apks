.class public Lcom/auraudio/music/ui/fragment/Z0$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z0;->O1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Z0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0$h;->a:Lcom/auraudio/music/ui/fragment/Z0;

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
    .locals 7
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
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0$h;->a:Lcom/auraudio/music/ui/fragment/Z0;

    .line 12
    .line 13
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/ui/fragment/Z0;->S1(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    const p1, 0x7f0a04b3

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/widget/CheckBox;

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z0$h;->a:Lcom/auraudio/music/ui/fragment/Z0;

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/fragment/Z0;->r(Landroid/widget/CheckBox;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0$h;->a:Lcom/auraudio/music/ui/fragment/Z0;

    .line 32
    .line 33
    iget-object v1, v0, Lcom/auraudio/music/ui/fragment/Z0;->j:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 34
    .line 35
    move-object v2, p1

    .line 36
    move-object v3, p2

    .line 37
    move v4, p3

    .line 38
    move-wide v5, p4

    .line 39
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
