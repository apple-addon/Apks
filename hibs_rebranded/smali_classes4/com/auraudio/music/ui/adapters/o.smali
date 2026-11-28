.class public final synthetic Lcom/auraudio/music/ui/adapters/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/HideFolderAdapter;

.field public final synthetic b:Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/HideFolderAdapter;Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/o;->a:Lcom/auraudio/music/ui/adapters/HideFolderAdapter;

    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/o;->b:Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/o;->a:Lcom/auraudio/music/ui/adapters/HideFolderAdapter;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/o;->b:Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/ui/adapters/HideFolderAdapter;->c(Lcom/auraudio/music/ui/adapters/HideFolderAdapter;Lcom/auraudio/music/ui/adapters/HideFolderAdapter$ViewHolder;Landroid/view/View;)V

    return-void
.end method
