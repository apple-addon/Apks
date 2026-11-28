.class public final synthetic Lcom/auraudio/music/ui/fragment/j1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/k1$a;

.field public final synthetic b:Lcom/auraudio/subsonicapi/entity/Album;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/k1$a;Lcom/auraudio/subsonicapi/entity/Album;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/j1;->a:Lcom/auraudio/music/ui/fragment/k1$a;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/j1;->b:Lcom/auraudio/subsonicapi/entity/Album;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/j1;->a:Lcom/auraudio/music/ui/fragment/k1$a;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/j1;->b:Lcom/auraudio/subsonicapi/entity/Album;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/ui/fragment/k1$a;->m(Lcom/auraudio/music/ui/fragment/k1$a;Lcom/auraudio/subsonicapi/entity/Album;Landroid/view/View;)V

    return-void
.end method
