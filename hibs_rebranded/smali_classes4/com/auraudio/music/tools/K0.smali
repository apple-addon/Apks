.class public final synthetic Lcom/auraudio/music/tools/K0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/HibyPayTool;

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;Landroid/widget/EditText;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/K0;->a:Lcom/auraudio/music/tools/HibyPayTool;

    iput-object p2, p0, Lcom/auraudio/music/tools/K0;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lcom/auraudio/music/tools/K0;->c:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/K0;->a:Lcom/auraudio/music/tools/HibyPayTool;

    iget-object v1, p0, Lcom/auraudio/music/tools/K0;->b:Landroid/widget/EditText;

    iget-object v2, p0, Lcom/auraudio/music/tools/K0;->c:Landroid/app/Activity;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/tools/HibyPayTool;->e(Lcom/auraudio/music/tools/HibyPayTool;Landroid/widget/EditText;Landroid/app/Activity;Landroid/view/View;)V

    return-void
.end method
