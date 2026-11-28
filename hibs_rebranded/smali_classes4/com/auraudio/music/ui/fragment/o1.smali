.class public final synthetic Lcom/auraudio/music/ui/fragment/o1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/q1;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/q1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/o1;->a:Lcom/auraudio/music/ui/fragment/q1;

    return-void
.end method


# virtual methods
.method public final onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/o1;->a:Lcom/auraudio/music/ui/fragment/q1;

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-wide v4, p4

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/ui/fragment/q1;->E1(Lcom/auraudio/music/ui/fragment/q1;Landroid/widget/AdapterView;Landroid/view/View;IJ)Z

    move-result p1

    return p1
.end method
