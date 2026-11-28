.class public Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/fragment/O0$k;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->m4(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;->c(ZLandroid/view/View;)V

    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->N3(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;)Landroid/widget/ImageButton;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LB4/m6;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, LB4/m6;-><init>(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final synthetic c(ZLandroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->O3(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;Z)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;->P3(Lcom/auraudio/music/Activity/Activity3/WifiTransferActivity;)Lcom/auraudio/music/ui/fragment/O0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/ui/fragment/O0;->k2()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method
