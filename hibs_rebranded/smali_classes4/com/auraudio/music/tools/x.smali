.class public final synthetic Lcom/auraudio/music/tools/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:Landroid/view/View$OnClickListener;


# direct methods
.method public synthetic constructor <init>(LP6/A;Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/x;->a:LP6/A;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/x;->b:Landroid/view/View$OnClickListener;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/x;->a:LP6/A;

    iget-object v1, p0, Lcom/auraudio/music/tools/x;->b:Landroid/view/View$OnClickListener;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/tools/AudioOption;->a(LP6/A;Landroid/view/View$OnClickListener;Landroid/view/View;)V

    return-void
.end method
