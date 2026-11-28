.class public final synthetic LB4/m6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB4/m6;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;

    .line 5
    .line 6
    iput-boolean p2, p0, LB4/m6;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, LB4/m6;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;

    .line 2
    .line 3
    iget-boolean v1, p0, LB4/m6;->b:Z

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;->b(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;ZLandroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
