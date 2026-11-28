.class public final synthetic Lcom/auraudio/music/tools/j1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroid/content/Context;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/j1;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/j1;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/j1;->c:LP6/A;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/j1;->a:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/tools/j1;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/tools/j1;->c:LP6/A;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->H(Ljava/util/List;Landroid/content/Context;LP6/A;Landroid/view/View;)V

    return-void
.end method
