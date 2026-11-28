.class public Lcom/auraudio/music/ui/fragment/Z0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0$f;->a:Lcom/auraudio/music/ui/fragment/Z0;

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
    .locals 8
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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0$f;->a:Lcom/auraudio/music/ui/fragment/Z0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/auraudio/music/ui/fragment/Z0;->u:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-boolean v1, v0, Lcom/auraudio/music/ui/fragment/Z0;->t:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v2, v0, Lcom/auraudio/music/ui/fragment/Z0;->j:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 12
    .line 13
    move-object v3, p1

    .line 14
    move-object v4, p2

    .line 15
    move v5, p3

    .line 16
    move-wide v6, p4

    .line 17
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 p1, 0x1

    .line 21
    return p1
.end method
