.class public Lcom/auraudio/music/ui/fragment/H1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK6/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H1;->A1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H1$b;->a:Lcom/auraudio/music/ui/fragment/H1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public b(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 6

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H1$b;->a:Lcom/auraudio/music/ui/fragment/H1;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/H1;->z1(Lcom/auraudio/music/ui/fragment/H1;)Lt5/l0;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/H1$b;->a:Lcom/auraudio/music/ui/fragment/H1;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/H1;->z1(Lcom/auraudio/music/ui/fragment/H1;)Lt5/l0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    int-to-long v4, p3

    .line 17
    move-object v2, p1

    .line 18
    move v3, p3

    .line 19
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
