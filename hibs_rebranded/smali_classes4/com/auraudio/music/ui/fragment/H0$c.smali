.class public Lcom/auraudio/music/ui/fragment/H0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter$OnRecyclerItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H0;->C1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H0$c;->a:Lcom/auraudio/music/ui/fragment/H0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/view/View;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0$c;->a:Lcom/auraudio/music/ui/fragment/H0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H0;->B1(Lcom/auraudio/music/ui/fragment/H0;)Lt5/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0$c;->a:Lcom/auraudio/music/ui/fragment/H0;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/H0;->B1(Lcom/auraudio/music/ui/fragment/H0;)Lt5/i;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    int-to-long v5, p2

    .line 17
    move-object v3, p1

    .line 18
    move v4, p2

    .line 19
    invoke-interface/range {v1 .. v6}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
