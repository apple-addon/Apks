.class public final synthetic Lcom/auraudio/music/ui/fragment/E1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/B1$c;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:I

.field public final synthetic d:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/B1$c;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/E1;->a:Lcom/auraudio/music/ui/fragment/B1$c;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/E1;->b:Landroid/view/View;

    iput p3, p0, Lcom/auraudio/music/ui/fragment/E1;->c:I

    iput-object p4, p0, Lcom/auraudio/music/ui/fragment/E1;->d:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/E1;->a:Lcom/auraudio/music/ui/fragment/B1$c;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/E1;->b:Landroid/view/View;

    iget v2, p0, Lcom/auraudio/music/ui/fragment/E1;->c:I

    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/E1;->d:Landroidx/recyclerview/widget/RecyclerView;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/auraudio/music/ui/fragment/B1$c;->m(Lcom/auraudio/music/ui/fragment/B1$c;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V

    return-void
.end method
