.class public Lcom/auraudio/music/ui/fragment/N0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/PopupWindow$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/N0;->f2(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/N0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/N0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$a;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismiss()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$a;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/N0;->onResume()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$a;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->N1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x4

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$a;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0;->z:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
