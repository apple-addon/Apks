.class public final synthetic Lcom/auraudio/music/Activity/L2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;

.field public final synthetic b:Lq6/a;

.field public final synthetic c:Lcom/auraudio/music/peq/view/IndTextView;

.field public final synthetic d:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;Lq6/a;Lcom/auraudio/music/peq/view/IndTextView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Activity/L2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Activity/L2;->b:Lq6/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Activity/L2;->c:Lcom/auraudio/music/peq/view/IndTextView;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/Activity/L2;->d:Landroid/view/View;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/L2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/L2;->b:Lq6/a;

    iget-object v2, p0, Lcom/auraudio/music/Activity/L2;->c:Lcom/auraudio/music/peq/view/IndTextView;

    iget-object v3, p0, Lcom/auraudio/music/Activity/L2;->d:Landroid/view/View;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/auraudio/music/Activity/PEQActivity;->O3(Lcom/auraudio/music/Activity/PEQActivity;Lq6/a;Lcom/auraudio/music/peq/view/IndTextView;Landroid/view/View;Landroid/view/View;)V

    return-void
.end method
