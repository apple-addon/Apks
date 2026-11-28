.class public final Lcom/apple/android/music/common/fragment/t;
.super Landroidx/drawerlayout/widget/DrawerLayout$h;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/ComposeView;

.field public final synthetic b:Leightbitlab/com/blurview/BlurView;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/ComposeView;Leightbitlab/com/blurview/BlurView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/t;->a:Landroidx/compose/ui/platform/ComposeView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/t;->b:Leightbitlab/com/blurview/BlurView;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Landroid/view/View;F)V
    .locals 2

    .line 1
    const-string v0, "drawerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/t;->a:Landroidx/compose/ui/platform/ComposeView;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    int-to-float v1, p1

    .line 12
    sub-float/2addr v1, p2

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/t;->b:Leightbitlab/com/blurview/BlurView;

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    int-to-float p1, p1

    .line 21
    sub-float/2addr p1, p2

    .line 22
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method
