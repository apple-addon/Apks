.class public Lcom/auraudio/music/ui/fragment/P1$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/P1;->C1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/P1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/P1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P1$d;->a:Lcom/auraudio/music/ui/fragment/P1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemLongClick(Landroid/view/View;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1$d;->a:Lcom/auraudio/music/ui/fragment/P1;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P1;->B1(Lcom/auraudio/music/ui/fragment/P1;)Lt5/n0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    int-to-long v5, p2

    .line 9
    move-object v3, p1

    .line 10
    move v4, p2

    .line 11
    invoke-interface/range {v1 .. v6}, Lt5/p;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
