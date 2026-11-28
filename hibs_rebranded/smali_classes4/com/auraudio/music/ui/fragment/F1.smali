.class public final synthetic Lcom/auraudio/music/ui/fragment/F1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/B1$d;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/B1$f;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/B1$d;Lcom/auraudio/music/ui/fragment/B1$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/F1;->a:Lcom/auraudio/music/ui/fragment/B1$d;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/F1;->b:Lcom/auraudio/music/ui/fragment/B1$f;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/F1;->a:Lcom/auraudio/music/ui/fragment/B1$d;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/F1;->b:Lcom/auraudio/music/ui/fragment/B1$f;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/ui/fragment/B1$d;->m(Lcom/auraudio/music/ui/fragment/B1$d;Lcom/auraudio/music/ui/fragment/B1$f;Landroid/view/View;)V

    return-void
.end method
