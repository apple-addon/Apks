.class public final synthetic Lcom/auraudio/music/ui/fragment/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Z$g;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/Z$g;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/b0;->a:Lcom/auraudio/music/ui/fragment/Z$g;

    iput p2, p0, Lcom/auraudio/music/ui/fragment/b0;->b:I

    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/b0;->a:Lcom/auraudio/music/ui/fragment/Z$g;

    iget v1, p0, Lcom/auraudio/music/ui/fragment/b0;->b:I

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/ui/fragment/Z$g;->n(Lcom/auraudio/music/ui/fragment/Z$g;ILandroid/view/View;)Z

    move-result p1

    return p1
.end method
